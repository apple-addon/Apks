package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements Re.InterfaceC1976s0, p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f3096a;

    public S() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            r2.f3096a = r0
            return
    }

    public /* synthetic */ S(java.lang.Object r1) {
            r0 = this;
            r0.f3096a = r1
            r0.<init>()
            return
    }

    @Override // Re.InterfaceC1976s0
    public void a(java.lang.String r7, int r8, java.io.IOException r9, byte[] r10, java.util.Map r11) {
            r6 = this;
            java.lang.Object r6 = r6.f3096a
            r0 = r6
            Re.c4 r0 = (Re.c4) r0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.y(r1, r2, r3, r4, r5)
            return
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            Ve.l r5 = (Ve.l) r5
            ge.K r4 = (p146ge.K) r4
            android.os.IInterface r0 = r4.z()
            ge.j r0 = (p146ge.C5001j) r0
            ke.c r1 = com.google.android.gms.internal.cast.C4498s2.a()
            java.lang.Object r3 = r3.f3096a
            be.Q r3 = (p038be.Q) r3
            android.os.Parcel r2 = r0.s()
            be.P r3 = r3.l
            com.google.android.gms.internal.cast.C4369c0.c(r2, r3)
            com.google.android.gms.internal.cast.C4369c0.b(r2, r1)
            r3 = 18
            r0.M3(r2, r3)
            android.os.IInterface r3 = r4.z()
            ge.j r3 = (p146ge.C5001j) r3
            ke.c r4 = com.google.android.gms.internal.cast.C4498s2.a()
            android.os.Parcel r0 = r3.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r4)
            r4 = 17
            r3.M3(r0, r4)
            r3 = 0
            r5.b(r3)
            return
    }
}
