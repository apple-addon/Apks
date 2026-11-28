package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends K4.g.C0092g<java.util.List<K4.C1624d.h>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K4.g.h f10616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f10617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ K4.g.e f10618h;

    public o(K4.g.e r1, java.lang.String r2, K4.g.h r3, android.os.Bundle r4) {
            r0 = this;
            r0.f10618h = r1
            r0.f10616f = r3
            r0.f10617g = r4
            r0.<init>(r2)
            return
    }

    @Override // K4.g.C0092g
    public final void a() {
            r0 = this;
            K4.g$h r0 = r0.f10616f
            android.service.media.MediaBrowserService$Result r0 = r0.f10601a
            r0.detach()
            return
    }

    @Override // K4.g.C0092g
    public final void d(java.util.List<K4.C1624d.h> r5) {
            r4 = this;
            java.util.List r5 = (java.util.List) r5
            K4.g$h r0 = r4.f10616f
            if (r5 != 0) goto Lb
            r4 = 0
            r0.a(r4)
            return
        Lb:
            int r1 = r4.f10600e
            r1 = r1 & 1
            if (r1 == 0) goto L1b
            K4.g$e r1 = r4.f10618h
            K4.g r1 = r1.f10593e
            android.os.Bundle r4 = r4.f10617g
            java.util.List r5 = K4.g.a(r5, r4)
        L1b:
            java.util.ArrayList r4 = new java.util.ArrayList
            r1 = 0
            if (r5 != 0) goto L22
            r2 = r1
            goto L26
        L22:
            int r2 = r5.size()
        L26:
            r4.<init>(r2)
            if (r5 == 0) goto L46
            java.util.Iterator r5 = r5.iterator()
        L2f:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r5.next()
            K4.d$h r2 = (K4.C1624d.h) r2
            android.os.Parcel r3 = android.os.Parcel.obtain()
            r2.writeToParcel(r3, r1)
            r4.add(r3)
            goto L2f
        L46:
            r0.a(r4)
            return
    }
}
