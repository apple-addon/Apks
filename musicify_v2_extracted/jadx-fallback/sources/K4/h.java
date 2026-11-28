package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends K4.g.C0092g<K4.C1624d.h> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10605f;

    public h(java.lang.Object r1, p067d.b r2) {
            r0 = this;
            r0.f10605f = r2
            r0.<init>(r1)
            return
    }

    @Override // K4.g.C0092g
    @android.annotation.SuppressLint({"RestrictedApi"})
    public final void d(K4.C1624d.h r3) {
            r2 = this;
            K4.d$h r3 = (K4.C1624d.h) r3
            int r0 = r2.f10600e
            r0 = r0 & 2
            d.b r2 = r2.f10605f
            if (r0 == 0) goto L10
            r3 = -1
            r0 = 0
            r2.b(r3, r0)
            return
        L10:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Parcelable$Creator<android.support.v4.media.MediaBrowserCompat$MediaItem> r1 = android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR
            android.os.Parcelable r3 = K4.C1623c.a(r3, r1)
            java.lang.String r1 = "media_item"
            r0.putParcelable(r1, r3)
            r3 = 0
            r2.b(r3, r0)
            return
    }
}
