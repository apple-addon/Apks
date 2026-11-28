package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends K4.g.C0092g<K4.C1624d.h> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K4.g.h f10615f;

    public n(java.lang.String r1, K4.g.h r2) {
            r0 = this;
            r0.f10615f = r2
            r0.<init>(r1)
            return
    }

    @Override // K4.g.C0092g
    public final void a() {
            r0 = this;
            K4.g$h r0 = r0.f10615f
            android.service.media.MediaBrowserService$Result r0 = r0.f10601a
            r0.detach()
            return
    }

    @Override // K4.g.C0092g
    public final void d(K4.C1624d.h r3) {
            r2 = this;
            K4.d$h r3 = (K4.C1624d.h) r3
            K4.g$h r2 = r2.f10615f
            if (r3 != 0) goto Lb
            r3 = 0
            r2.a(r3)
            return
        Lb:
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1 = 0
            r3.writeToParcel(r0, r1)
            r2.a(r0)
            return
    }
}
