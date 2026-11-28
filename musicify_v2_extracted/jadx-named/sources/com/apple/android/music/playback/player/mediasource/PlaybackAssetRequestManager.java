package com.apple.android.music.playback.player.mediasource;

import android.os.Looper;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackAssetRequestManager implements ThreadFactory, AssetRequestCallback {
    private static final String TAG = "PlaybackAssetRequestManager";
    private static final long THREAD_KEEP_ALIVE_TIME = 90000;
    private final AssetFlavorSelector flavorSelector;
    private final PlaybackLeaseManager leaseManager;
    private final MediaPlayerContext playerContext;
    private final ExecutorService requestExecutor = new ThreadPoolExecutor(2, 2, THREAD_KEEP_ALIVE_TIME, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), this);
    private final Map<String, Future> tasksByMediaItem = new C1199a(6);
    private final Map<String, List<AssetRequestCallback>> callbacksByMediaItem = new C1199a(6);

    public PlaybackAssetRequestManager(MediaPlayerContext mediaPlayerContext, AssetFlavorSelector assetFlavorSelector, PlaybackLeaseManager playbackLeaseManager) {
        this.playerContext = mediaPlayerContext;
        this.flavorSelector = assetFlavorSelector;
        this.leaseManager = playbackLeaseManager;
    }

    private BaseAssetRequest createRequest(PlayerMediaItem playerMediaItem, Looper looper, PlaybackLeaseManager playbackLeaseManager, AssetRequestCallback assetRequestCallback, boolean z10) {
        int playbackEndpointType = playerMediaItem.getPlaybackEndpointType();
        if (playbackEndpointType == 0) {
            playerMediaItem.getPlaybackEndpointType();
            return null;
        }
        if (playbackEndpointType == 1) {
            return new PurchaseAssetRequest(playerMediaItem, this.playerContext, playbackLeaseManager, this.flavorSelector, looper, assetRequestCallback);
        }
        if (playbackEndpointType == 2) {
            return new MatchAssetRequest(playerMediaItem, this.playerContext, playbackLeaseManager, this.flavorSelector, looper, assetRequestCallback);
        }
        if (playbackEndpointType != 3) {
            return null;
        }
        return this.playerContext.shouldUseLeaseForSubscriptionPlayback() ? new LeaseAssetRequest(playerMediaItem, this.playerContext, playbackLeaseManager, this.flavorSelector, looper, assetRequestCallback) : new AccountLessAssetRequest(playerMediaItem, this.playerContext, playbackLeaseManager, this.flavorSelector, looper, assetRequestCallback);
    }

    private static String keyForMediaItem(PlayerMediaItem playerMediaItem) {
        return playerMediaItem.getPlaybackEndpointType() + "_" + playerMediaItem.getPlaybackStoreId();
    }

    private IOException shouldAssetRequestCompletionContinue(PlayerMediaItem playerMediaItem, MediaAssetInfo mediaAssetInfo) {
        return this.playerContext.getPlaybackStoreConfiguration().shouldAssetRequestCompletionContinue(playerMediaItem, mediaAssetInfo);
    }

    public void cancelAssetRequest(PlayerMediaItem playerMediaItem) {
        synchronized (this) {
            try {
                String strKeyForMediaItem = keyForMediaItem(playerMediaItem);
                this.tasksByMediaItem.size();
                Future futureRemove = this.tasksByMediaItem.remove(strKeyForMediaItem);
                if (futureRemove != null) {
                    futureRemove.cancel(true);
                }
                this.tasksByMediaItem.size();
                Objects.toString(this.requestExecutor);
                List<AssetRequestCallback> listRemove = this.callbacksByMediaItem.remove(strKeyForMediaItem);
                if (listRemove != null) {
                    Iterator<AssetRequestCallback> it = listRemove.iterator();
                    while (it.hasNext()) {
                        it.next().onAssetRequestCancelled(playerMediaItem);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public AssetFlavorSelector getFlavorSelector() {
        return this.flavorSelector;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Objects.toString(runnable);
        return new Thread(runnable, "PlaybackAssetRequestManager:Executor");
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestComplete(PlayerMediaItem playerMediaItem, MediaAssetInfo mediaAssetInfo) {
        synchronized (this) {
            try {
                String strKeyForMediaItem = keyForMediaItem(playerMediaItem);
                this.tasksByMediaItem.size();
                List<AssetRequestCallback> listRemove = this.callbacksByMediaItem.remove(strKeyForMediaItem);
                if (listRemove != null) {
                    IOException iOExceptionShouldAssetRequestCompletionContinue = shouldAssetRequestCompletionContinue(playerMediaItem, mediaAssetInfo);
                    for (AssetRequestCallback assetRequestCallback : listRemove) {
                        if (iOExceptionShouldAssetRequestCompletionContinue == null) {
                            mediaAssetInfo.getDownloadUrl();
                            mediaAssetInfo.getAssetDownloadName();
                            assetRequestCallback.onAssetRequestComplete(playerMediaItem, mediaAssetInfo);
                        } else {
                            assetRequestCallback.onAssetRequestError(playerMediaItem, iOExceptionShouldAssetRequestCompletionContinue);
                        }
                    }
                    this.tasksByMediaItem.remove(strKeyForMediaItem);
                }
                this.tasksByMediaItem.size();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestError(PlayerMediaItem playerMediaItem, IOException iOException) {
        synchronized (this) {
            try {
                String strKeyForMediaItem = keyForMediaItem(playerMediaItem);
                this.tasksByMediaItem.size();
                List<AssetRequestCallback> listRemove = this.callbacksByMediaItem.remove(strKeyForMediaItem);
                if (listRemove != null) {
                    Iterator<AssetRequestCallback> it = listRemove.iterator();
                    while (it.hasNext()) {
                        it.next().onAssetRequestError(playerMediaItem, iOException);
                    }
                }
                this.tasksByMediaItem.remove(strKeyForMediaItem);
                this.tasksByMediaItem.size();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void requestAsset(PlayerMediaItem playerMediaItem, AssetRequestCallback assetRequestCallback, long j10, boolean z10) throws Throwable {
        Throwable th2;
        PlaybackAssetRequestManager playbackAssetRequestManager;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalArgumentException("requestAsset must be called from a thread with an associated looper");
        }
        synchronized (this) {
            try {
                try {
                    String strKeyForMediaItem = keyForMediaItem(playerMediaItem);
                    if (this.tasksByMediaItem.containsKey(strKeyForMediaItem)) {
                        try {
                            this.callbacksByMediaItem.get(strKeyForMediaItem).add(assetRequestCallback);
                            playbackAssetRequestManager = this;
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    } else {
                        playbackAssetRequestManager = this;
                        BaseAssetRequest baseAssetRequestCreateRequest = playbackAssetRequestManager.createRequest(playerMediaItem, looperMyLooper, this.leaseManager, this, z10);
                        if (baseAssetRequestCreateRequest == null) {
                            assetRequestCallback.onAssetRequestError(playerMediaItem, new IOException("Unsupported asset endpoint type"));
                            return;
                        }
                        Future<?> futureSubmit = playbackAssetRequestManager.requestExecutor.submit(baseAssetRequestCreateRequest);
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(assetRequestCallback);
                        playbackAssetRequestManager.tasksByMediaItem.put(strKeyForMediaItem, futureSubmit);
                        playbackAssetRequestManager.callbacksByMediaItem.put(strKeyForMediaItem, arrayList);
                        String.format("requestAsset() scheduled request for itemTitle: %s, key: %s numOfTasks: %d, requestExecutor: %s", playerMediaItem.getTitle(), strKeyForMediaItem, Integer.valueOf(playbackAssetRequestManager.tasksByMediaItem.size()), playbackAssetRequestManager.requestExecutor);
                    }
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        throw th2;
    }
}
