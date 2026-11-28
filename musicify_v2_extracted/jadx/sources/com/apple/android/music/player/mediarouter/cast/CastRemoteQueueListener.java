package com.apple.android.music.player.mediarouter.cast;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p082de.C4925d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;", "Lde/d$a;", "Lde/d;", "mediaQueue", "<init>", "(Lde/d;)V", "", "mediaQueueWillChange", "()V", "mediaQueueChanged", "itemsReloaded", "", "insertIndex", "insertCount", "itemsInsertedInRange", "(II)V", "", "indexes", "itemsUpdatedAtIndexes", "([I)V", "itemsRemovedAtIndexes", "Lde/d;", "getMediaQueue", "()Lde/d;", "", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastRemoteQueueListener extends C4925d.a {
    public static final int $stable = 8;
    private final String TAG;
    private final C4925d mediaQueue;

    public CastRemoteQueueListener(C4925d mediaQueue) {
        l.g(mediaQueue, "mediaQueue");
        this.mediaQueue = mediaQueue;
        this.TAG = "CastQueueListener";
    }

    public final C4925d getMediaQueue() {
        return this.mediaQueue;
    }

    @Override // p082de.C4925d.a
    public void itemsReloaded() {
        this.mediaQueue.b();
        this.mediaQueue.c();
    }

    @Override // p082de.C4925d.a
    public void itemsRemovedAtIndexes(int[] indexes) {
        l.g(indexes, "indexes");
        for (int i10 : indexes) {
        }
    }

    @Override // p082de.C4925d.a
    public void itemsUpdatedAtIndexes(int[] indexes) {
        l.g(indexes, "indexes");
        super.itemsUpdatedAtIndexes(indexes);
        for (int i10 : indexes) {
            this.mediaQueue.d(i10);
        }
    }

    @Override // p082de.C4925d.a
    public void mediaQueueChanged() {
        this.mediaQueue.b();
        this.mediaQueue.c();
    }

    @Override // p082de.C4925d.a
    public void mediaQueueWillChange() {
    }

    @Override // p082de.C4925d.a
    public void itemsInsertedInRange(int insertIndex, int insertCount) {
    }
}
