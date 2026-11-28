package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastQueueItem {
    private java.lang.String containerId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f47013id;

    public CastQueueItem() {
            r0 = this;
            r0.<init>()
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof com.apple.android.music.player.mediarouter.cast.CastQueueItem
            if (r2 != 0) goto Ld
            return r1
        Ld:
            java.lang.String r2 = r4.f47013id
            if (r2 != 0) goto L19
            r3 = r5
            com.apple.android.music.player.mediarouter.cast.CastQueueItem r3 = (com.apple.android.music.player.mediarouter.cast.CastQueueItem) r3
            java.lang.String r3 = r3.f47013id
            if (r3 == 0) goto L19
            return r1
        L19:
            if (r2 == 0) goto L27
            r3 = r5
            com.apple.android.music.player.mediarouter.cast.CastQueueItem r3 = (com.apple.android.music.player.mediarouter.cast.CastQueueItem) r3
            java.lang.String r3 = r3.f47013id
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L27
            return r1
        L27:
            java.lang.String r4 = r4.containerId
            if (r4 != 0) goto L33
            r2 = r5
            com.apple.android.music.player.mediarouter.cast.CastQueueItem r2 = (com.apple.android.music.player.mediarouter.cast.CastQueueItem) r2
            java.lang.String r2 = r2.containerId
            if (r2 == 0) goto L33
            return r1
        L33:
            if (r4 == 0) goto L40
            com.apple.android.music.player.mediarouter.cast.CastQueueItem r5 = (com.apple.android.music.player.mediarouter.cast.CastQueueItem) r5
            java.lang.String r5 = r5.containerId
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L40
            return r1
        L40:
            return r0
    }

    public java.lang.String getContainerId() {
            r0 = this;
            java.lang.String r0 = r0.containerId
            return r0
    }

    public java.lang.String getItemId() {
            r0 = this;
            java.lang.String r0 = r0.f47013id
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f47013id
            if (r0 == 0) goto Lb
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            goto Ld
        Lb:
            r0 = 17
        Ld:
            java.lang.String r1 = r1.containerId
            if (r1 == 0) goto L19
            int r0 = r0 * 31
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
        L19:
            return r0
    }
}
