package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3373a;

    public /* synthetic */ g(Ee.l r1, Xd.d r2) {
            r0 = this;
            r0.<init>()
            r0.f3373a = r2
            return
    }

    public /* synthetic */ g(java.lang.Object r1) {
            r0 = this;
            r0.f3373a = r1
            r0.<init>()
            return
    }

    public boolean a() {
            r1 = this;
            java.lang.Object r1 = r1.f3373a
            Re.R0 r1 = (Re.R0) r1
            java.lang.String r0 = r1.f17585b
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1a
            Re.m0 r1 = r1.f17600j
            Re.R0.h(r1)
            r0 = 3
            boolean r1 = r1.q(r0)
            if (r1 == 0) goto L1a
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Ee.m r3 = (Ee.m) r3
            Ve.l r4 = (Ve.l) r4
            Ee.j r0 = new Ee.j
            r0.<init>(r4)
            android.os.IInterface r3 = r3.z()
            Ee.z r3 = (Ee.z) r3
            java.lang.Object r2 = r2.f3373a
            Xd.d r2 = (Xd.d) r2
            android.os.Parcel r4 = r3.s()
            int r1 = Ee.q.f3384a
            r4.writeStrongBinder(r0)
            Ee.q.c(r4, r2)
            r2 = 3
            r3.A(r4, r2)
            return
    }
}
