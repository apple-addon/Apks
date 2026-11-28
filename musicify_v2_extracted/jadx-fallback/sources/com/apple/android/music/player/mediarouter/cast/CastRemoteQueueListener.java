package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueListener;", "Lde/d$a;", "Lde/d;", "mediaQueue", "<init>", "(Lde/d;)V", "", "mediaQueueWillChange", "()V", "mediaQueueChanged", "itemsReloaded", "", "insertIndex", "insertCount", "itemsInsertedInRange", "(II)V", "", "indexes", "itemsUpdatedAtIndexes", "([I)V", "itemsRemovedAtIndexes", "Lde/d;", "getMediaQueue", "()Lde/d;", "", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastRemoteQueueListener extends p082de.C4925d.a {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final p082de.C4925d mediaQueue;

    public CastRemoteQueueListener(p082de.C4925d r2) {
            r1 = this;
            java.lang.String r0 = "mediaQueue"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.mediaQueue = r2
            java.lang.String r2 = "CastQueueListener"
            r1.TAG = r2
            return
    }

    public final p082de.C4925d getMediaQueue() {
            r0 = this;
            de.d r0 = r0.mediaQueue
            return r0
    }

    @Override // p082de.C4925d.a
    public void itemsInsertedInRange(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // p082de.C4925d.a
    public void itemsReloaded() {
            r1 = this;
            de.d r0 = r1.mediaQueue
            r0.b()
            de.d r1 = r1.mediaQueue
            r1.c()
            return
    }

    @Override // p082de.C4925d.a
    public void itemsRemovedAtIndexes(int[] r3) {
            r2 = this;
            java.lang.String r2 = "indexes"
            kotlin.jvm.internal.l.g(r3, r2)
            int r2 = r3.length
            r0 = 0
        L7:
            if (r0 >= r2) goto Le
            r1 = r3[r0]
            int r0 = r0 + 1
            goto L7
        Le:
            return
    }

    @Override // p082de.C4925d.a
    public void itemsUpdatedAtIndexes(int[] r5) {
            r4 = this;
            java.lang.String r0 = "indexes"
            kotlin.jvm.internal.l.g(r5, r0)
            super.itemsUpdatedAtIndexes(r5)
            int r0 = r5.length
            r1 = 0
        La:
            if (r1 >= r0) goto L16
            r2 = r5[r1]
            de.d r3 = r4.mediaQueue
            r3.d(r2)
            int r1 = r1 + 1
            goto La
        L16:
            return
    }

    @Override // p082de.C4925d.a
    public void mediaQueueChanged() {
            r1 = this;
            de.d r0 = r1.mediaQueue
            r0.b()
            de.d r1 = r1.mediaQueue
            r1.c()
            return
    }

    @Override // p082de.C4925d.a
    public void mediaQueueWillChange() {
            r0 = this;
            return
    }
}
