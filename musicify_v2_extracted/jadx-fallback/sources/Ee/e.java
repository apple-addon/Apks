package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements p245le.InterfaceC5409n, Ve.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p227ke.f f3370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3371b;

    public /* synthetic */ e(p227ke.f r1, java.lang.Object r2) {
            r0 = this;
            r0.f3370a = r1
            r0.f3371b = r2
            r0.<init>()
            return
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            Ee.m r4 = (Ee.m) r4
            Ve.l r5 = (Ve.l) r5
            ke.f r0 = r3.f3370a
            Ee.l r0 = (Ee.l) r0
            Ee.k r1 = new Ee.k
            r1.<init>(r5)
            android.os.IInterface r4 = r4.z()
            Ee.z r4 = (Ee.z) r4
            android.os.Parcel r5 = r4.s()
            int r2 = Ee.q.f3384a
            r5.writeStrongBinder(r1)
            java.lang.Object r3 = r3.f3371b
            Xd.c r3 = (Xd.c) r3
            Ee.q.c(r5, r3)
            java.lang.String r3 = r0.l
            r5.writeString(r3)
            r3 = 4
            r4.A(r5, r3)
            return
    }

    @Override // Ve.h
    public void onCanceled() {
            r1 = this;
            java.lang.Object r0 = r1.f3371b
            Pe.g r0 = (Pe.g) r0
            ke.f r1 = r1.f3370a
            Pe.a r1 = (Pe.C1817a) r1
            r1.f(r0)
            return
    }
}
