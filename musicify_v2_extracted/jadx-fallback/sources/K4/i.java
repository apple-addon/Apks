package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends K4.g.C0092g<java.util.List<K4.C1624d.h>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10606f;

    public i(java.lang.Object r1, p067d.b r2) {
            r0 = this;
            r0.f10606f = r2
            r0.<init>(r1)
            return
    }

    @Override // K4.g.C0092g
    @android.annotation.SuppressLint({"RestrictedApi"})
    public final void d(java.util.List<K4.C1624d.h> r4) {
            r3 = this;
            java.util.List r4 = (java.util.List) r4
            int r0 = r3.f10600e
            r0 = r0 & 4
            d.b r3 = r3.f10606f
            if (r0 != 0) goto L2a
            if (r4 != 0) goto Ld
            goto L2a
        Ld:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Parcelable$Creator<android.support.v4.media.MediaBrowserCompat$MediaItem> r1 = android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR
            java.util.ArrayList r4 = K4.C1623c.b(r4, r1)
            r1 = 0
            android.support.v4.media.MediaBrowserCompat$MediaItem[] r2 = new android.support.v4.media.MediaBrowserCompat$MediaItem[r1]
            java.lang.Object[] r4 = r4.toArray(r2)
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
            java.lang.String r2 = "search_results"
            r0.putParcelableArray(r2, r4)
            r3.b(r1, r0)
            return
        L2a:
            r4 = -1
            r0 = 0
            r3.b(r4, r0)
            return
    }
}
