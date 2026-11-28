package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends K4.g.C0092g<java.util.List<K4.C1624d.h>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K4.g.h f10610f;

    public l(java.lang.String r1, K4.g.h r2) {
            r0 = this;
            r0.f10610f = r2
            r0.<init>(r1)
            return
    }

    @Override // K4.g.C0092g
    public final void a() {
            r0 = this;
            K4.g$h r0 = r0.f10610f
            android.service.media.MediaBrowserService$Result r0 = r0.f10601a
            r0.detach()
            return
    }

    @Override // K4.g.C0092g
    public final void d(java.util.List<K4.C1624d.h> r5) {
            r4 = this;
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L6
            r5 = 0
            goto L2c
        L6:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L13:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r5.next()
            K4.d$h r1 = (K4.C1624d.h) r1
            android.os.Parcel r2 = android.os.Parcel.obtain()
            r3 = 0
            r1.writeToParcel(r2, r3)
            r0.add(r2)
            goto L13
        L2b:
            r5 = r0
        L2c:
            K4.g$h r4 = r4.f10610f
            r4.a(r5)
            return
    }
}
