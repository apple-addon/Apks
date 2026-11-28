package android.support.v4.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$SearchResultReceiver extends p067d.b {
    @Override // p067d.b
    public final void a(int r4, android.os.Bundle r5) {
            r3 = this;
            r3 = 0
            if (r5 == 0) goto Lb
            android.support.v4.media.session.MediaSessionCompat.a(r5)
            r5.isEmpty()     // Catch: android.os.BadParcelableException -> La
            goto Lb
        La:
            r5 = r3
        Lb:
            if (r4 != 0) goto L33
            if (r5 == 0) goto L33
            java.lang.String r4 = "search_results"
            boolean r0 = r5.containsKey(r4)
            if (r0 == 0) goto L33
            android.os.Parcelable[] r4 = r5.getParcelableArray(r4)
            r4.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = r4.length
            r5.<init>(r0)
            int r0 = r4.length
            r1 = 0
        L26:
            if (r1 >= r0) goto L32
            r2 = r4[r1]
            android.support.v4.media.MediaBrowserCompat$MediaItem r2 = (android.support.v4.media.MediaBrowserCompat$MediaItem) r2
            r5.add(r2)
            int r1 = r1 + 1
            goto L26
        L32:
            throw r3
        L33:
            throw r3
    }
}
