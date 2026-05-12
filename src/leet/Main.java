package leet;

import java.util.*;

class Twitter {

    private static int time = 0;

    class Tweet {
        int id;
        int time;

        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    Map<Integer, Set<Integer>> followMap;
    Map<Integer, List<Tweet>> tweetMap;

    public Twitter() {
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.get(userId).add(new Tweet(tweetId, time++));
    }

    public List<Integer> getNewsFeed(int userId) {

        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>(
                (a, b) -> b.time - a.time
        );

        followMap.putIfAbsent(userId, new HashSet<>());
        followMap.get(userId).add(userId); // user follows himself

        for (int followee : followMap.get(userId)) {
            if (tweetMap.containsKey(followee)) {
                for (Tweet tweet : tweetMap.get(followee)) {
                    maxHeap.offer(tweet);
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        int count = 0;

        while (!maxHeap.isEmpty() && count < 10) {
            result.add(maxHeap.poll().id);
            count++;
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        followMap.putIfAbsent(followerId, new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followMap.containsKey(followerId)) {
            followMap.get(followerId).remove(followeeId);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Twitter twitter = new Twitter();

        // User 1 posts a tweet
        twitter.postTweet(1, 101);

        // User 2 posts tweets
        twitter.postTweet(2, 201);
        twitter.postTweet(2, 202);

        // User 1 follows User 2
        twitter.follow(1, 2);

        // Get news feed for User 1
        System.out.println("User 1 Feed: " + twitter.getNewsFeed(1));

        // User 1 unfollows User 2
        twitter.unfollow(1, 2);

        // Get news feed again
        System.out.println("User 1 Feed After Unfollow: " + twitter.getNewsFeed(1));
    }
}
