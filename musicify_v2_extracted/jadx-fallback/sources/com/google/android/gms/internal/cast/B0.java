package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B0 implements p245le.InterfaceC5409n, p348qj.InterfaceC6246i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f52868a;

    public B0() {
            r4 = this;
            java.lang.String r0 = "requestHolderFactory"
            r1 = 0
            kotlin.jvm.internal.l.g(r1, r0)
            r4.<init>()
            r0 = 0
            ui.f r0 = p425ui.j.n(r0, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
            r3 = r0
            ui.e r3 = (p425ui.e) r3
            boolean r3 = r3.f76981c
            if (r3 != 0) goto L2c
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>(r2)
            r4.f52868a = r0
            return
        L2c:
            bi.D r0 = (p042bi.D) r0
            r0.a()
            throw r1
    }

    public /* synthetic */ B0(java.lang.Object r1) {
            r0 = this;
            r0.f52868a = r1
            r0.<init>()
            return
    }

    @Override // p348qj.InterfaceC6246i
    public p348qj.C6245h a(p087dj.b r3) {
            r2 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r2 = r2.f52868a
            Ei.O r2 = (Ei.O) r2
            dj.c r0 = r3.f56893a
            java.util.ArrayList r2 = Ei.N.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r2.next()
            Ei.I r0 = (Ei.I) r0
            boolean r1 = r0 instanceof p348qj.AbstractC6252o
            if (r1 == 0) goto L13
            qj.o r0 = (p348qj.AbstractC6252o) r0
            qj.G r0 = r0.M0()
            qj.h r0 = r0.a(r3)
            if (r0 == 0) goto L13
            return r0
        L30:
            r2 = 0
            return r2
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            Ve.l r3 = (Ve.l) r3
            com.google.android.gms.internal.cast.U0 r2 = (com.google.android.gms.internal.cast.U0) r2
            com.google.android.gms.internal.cast.A0 r0 = new com.google.android.gms.internal.cast.A0
            java.lang.Object r1 = r1.f52868a
            com.google.android.gms.internal.cast.C0 r1 = (com.google.android.gms.internal.cast.C0) r1
            r0.<init>(r1, r3)
            android.os.IInterface r1 = r2.z()
            com.google.android.gms.internal.cast.P0 r1 = (com.google.android.gms.internal.cast.P0) r1
            android.os.Parcel r2 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r2, r0)
            r3 = 2
            r1.j1(r2, r3)
            return
    }
}
