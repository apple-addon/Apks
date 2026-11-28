package android.support.v4.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends p067d.b {
    @Override // p067d.b
    public final void a(int r2, android.os.Bundle r3) {
            r1 = this;
            r1 = 0
            if (r3 == 0) goto Lb
            android.support.v4.media.session.MediaSessionCompat.a(r3)
            r3.isEmpty()     // Catch: android.os.BadParcelableException -> La
            goto Lb
        La:
            r3 = r1
        Lb:
            if (r2 != 0) goto L26
            if (r3 == 0) goto L26
            java.lang.String r2 = "media_item"
            boolean r0 = r3.containsKey(r2)
            if (r0 == 0) goto L26
            android.os.Parcelable r2 = r3.getParcelable(r2)
            if (r2 == 0) goto L23
            boolean r3 = r2 instanceof android.support.v4.media.MediaBrowserCompat$MediaItem
            if (r3 == 0) goto L22
            goto L23
        L22:
            throw r1
        L23:
            android.support.v4.media.MediaBrowserCompat$MediaItem r2 = (android.support.v4.media.MediaBrowserCompat$MediaItem) r2
            throw r1
        L26:
            throw r1
    }
}
