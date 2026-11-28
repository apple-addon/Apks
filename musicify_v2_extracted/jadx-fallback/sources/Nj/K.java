package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements Re.Q {
    public static final float b(float r2, float r3) {
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 >= 0) goto L7
            return r1
        L7:
            float r2 = r2 - r3
            r3 = 1000593162(0x3ba3d70a, float:0.005)
            float r2 = r2 * r3
            float r1 = r1 - r2
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L13
            return r2
        L13:
            return r1
    }

    public static final void c(int r1) {
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r1)
            return
    }

    public static java.util.ArrayList d(byte[] r6) {
            r0 = 11
            r0 = r6[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 8
            int r0 = r0 << r1
            r2 = 10
            r2 = r6[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r0 = r0 | r2
            long r2 = (long) r0
            r4 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r2 = r2 * r4
            r4 = 48000(0xbb80, double:2.3715E-319)
            long r2 = r2 / r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r4 = 3
            r0.<init>(r4)
            r0.add(r6)
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r6 = r6.order(r4)
            java.nio.ByteBuffer r6 = r6.putLong(r2)
            byte[] r6 = r6.array()
            r0.add(r6)
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r6 = r6.order(r1)
            r1 = 80000000(0x4c4b400, double:3.95252517E-316)
            java.nio.ByteBuffer r6 = r6.putLong(r1)
            byte[] r6 = r6.array()
            r0.add(r6)
            return r0
    }

    public static final java.lang.String e(java.lang.Object r0) {
            int r0 = java.lang.System.identityHashCode(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            return r0
    }

    public static long f(byte r5, byte r6) {
            r0 = r5 & 255(0xff, float:3.57E-43)
            r1 = 3
            r5 = r5 & r1
            r2 = 1
            if (r5 == 0) goto Lf
            r3 = 2
            if (r5 == r2) goto L10
            if (r5 == r3) goto L10
            r3 = r6 & 63
            goto L10
        Lf:
            r3 = r2
        L10:
            int r5 = r0 >> 3
            r6 = r5 & 3
            r0 = 16
            if (r5 < r0) goto L1c
            r5 = 2500(0x9c4, float:3.503E-42)
            int r5 = r5 << r6
            goto L2e
        L1c:
            r0 = 12
            r4 = 10000(0x2710, float:1.4013E-41)
            if (r5 < r0) goto L26
            r5 = r5 & r2
            int r5 = r4 << r5
            goto L2e
        L26:
            if (r6 != r1) goto L2c
            r5 = 60000(0xea60, float:8.4078E-41)
            goto L2e
        L2c:
            int r5 = r4 << r6
        L2e:
            long r0 = (long) r3
            long r5 = (long) r5
            long r0 = r0 * r5
            return r0
    }

    public static final void g() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid applier"
            r0.<init>(r1)
            throw r0
    }

    public static final p506z0.D1 h(U.L r2, p506z0.InterfaceC6988n r3) {
            java.lang.String r0 = "listState"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -1869755743(0xffffffff908dcaa1, float:-5.5926893E-29)
            r3.P(r0)
            r0 = -941569878(0xffffffffc7e0c8aa, float:-115089.33)
            r3.P(r0)
            boolean r0 = r3.O(r2)
            java.lang.Object r1 = r3.A()
            if (r0 != 0) goto L1f
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L2c
        L1f:
            F7.o r0 = new F7.o
            r1 = 6
            r0.<init>(r2, r1)
            z0.M r1 = C4.f.f(r0)
            r3.t(r1)
        L2c:
            z0.D1 r1 = (p506z0.D1) r1
            r3.J()
            r3.J()
            return r1
    }

    public static final p242la.C5389x1 i(U.L r5, I.C1231c r6, p506z0.InterfaceC6988n r7) {
            java.lang.String r0 = "overscrollOffset"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = -342470352(0xffffffffeb965130, float:-3.6344454E26)
            r7.P(r0)
            java.lang.Object r0 = r7.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L22
            z0.S r0 = p506z0.V.f85954a
            ei.e r0 = r7.p()
            z0.e1 r2 = new z0.e1
            r2.<init>(r0)
            r7.t(r2)
            r0 = r2
        L22:
            Nj.G r0 = (Nj.G) r0
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r7.y(r2)
            O1.c r2 = (O1.c) r2
            r3 = 1128792064(0x43480000, float:200.0)
            float r2 = r2.A1(r3)
            r3 = -2005892162(0xffffffff887083be, float:-7.2377235E-34)
            r7.P(r3)
            boolean r3 = r7.O(r5)
            boolean r4 = r7.O(r6)
            r3 = r3 | r4
            boolean r4 = r7.O(r0)
            r3 = r3 | r4
            boolean r4 = r7.d(r2)
            r3 = r3 | r4
            java.lang.Object r4 = r7.A()
            if (r3 != 0) goto L53
            if (r4 != r1) goto L5b
        L53:
            la.x1 r4 = new la.x1
            r4.<init>(r6, r0, r5, r2)
            r7.t(r4)
        L5b:
            la.x1 r4 = (p242la.C5389x1) r4
            r7.J()
            r7.J()
            return r4
    }

    public static final p506z0.D1 j(p506z0.D1 r6, long r7, p506z0.InterfaceC6988n r9, int r10, int r11) {
            java.lang.String r0 = "scrollOffset"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 615316671(0x24acfcbf, float:7.502128E-17)
            r9.P(r0)
            r11 = r11 & 4
            if (r11 == 0) goto L12
            r11 = 1127481344(0x43340000, float:180.0)
            goto L14
        L12:
            r11 = 1120403456(0x42c80000, float:100.0)
        L14:
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r9.y(r0)
            O1.c r0 = (O1.c) r0
            float r0 = r0.getDensity()
            r1 = -1234838639(0xffffffffb665db91, float:-3.4251464E-6)
            r9.P(r1)
            boolean r1 = r9.d(r0)
            boolean r2 = r9.f(r7)
            r3 = 0
            r4 = 1
            r1 = r1 | r2
            boolean r2 = r9.O(r6)
            r1 = r1 | r2
            r2 = r10 & 896(0x380, float:1.256E-42)
            r2 = r2 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r2 <= r5) goto L44
            boolean r2 = r9.d(r11)
            if (r2 != 0) goto L48
        L44:
            r10 = r10 & 384(0x180, float:5.38E-43)
            if (r10 != r5) goto L4a
        L48:
            r10 = r4
            goto L4b
        L4a:
            r10 = r3
        L4b:
            r10 = r10 | r1
            java.lang.Object r1 = r9.A()
            if (r10 != 0) goto L56
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r10) goto L6e
        L56:
            float r7 = F3.m.D(r7)
            r8 = 1025758986(0x3d23d70a, float:0.04)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto L62
            r3 = r4
        L62:
            la.w1 r7 = new la.w1
            r7.<init>(r3, r6, r0, r11)
            z0.M r1 = C4.f.f(r7)
            r9.t(r1)
        L6e:
            z0.D1 r1 = (p506z0.D1) r1
            r9.J()
            r9.J()
            return r1
    }

    public static void k(com.apple.android.music.common.activity.BaseActivity r2, java.lang.String r3) {
            boolean r0 = com.apple.android.music.utils.C4153i.v(r2)
            if (r0 == 0) goto L7
            goto L11
        L7:
            androidx.fragment.app.H r0 = r2.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L12
        L11:
            return
        L12:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "intent_fragment_redeem_code"
            r0.putString(r1, r3)
            r3 = 2131362834(0x7f0a0412, float:1.834546E38)
            M9.p.b(r2, r3, r0)
            return
    }

    public static final java.lang.String l(kotlin.coroutines.Continuation r3) {
            boolean r0 = r3 instanceof Uj.C2508g
            if (r0 == 0) goto Lb
            Uj.g r3 = (Uj.C2508g) r3
            java.lang.String r3 = r3.toString()
            return r3
        Lb:
            r0 = 64
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L24
            r1.<init>()     // Catch: java.lang.Throwable -> L24
            r1.append(r3)     // Catch: java.lang.Throwable -> L24
            r1.append(r0)     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = e(r3)     // Catch: java.lang.Throwable -> L24
            r1.append(r2)     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r1 = move-exception
            ai.q$a r1 = p020ai.r.a(r1)
        L29:
            java.lang.Throwable r2 = p020ai.q.a(r1)
            if (r2 != 0) goto L30
            goto L4e
        L30:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r3 = e(r3)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
        L4e:
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    public static /* synthetic */ boolean m(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1, com.google.android.gms.internal.play_billing.AbstractC4757e0 r2, java.lang.Object r3, java.lang.Object r4) {
        L0:
            boolean r0 = r1.compareAndSet(r2, r3, r4)
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            java.lang.Object r0 = r1.get(r2)
            if (r0 == r3) goto L0
            java.lang.Object r0 = r1.get(r2)
            if (r0 == r3) goto L0
            r1 = 0
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            com.google.android.gms.internal.measurement.t5 r0 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.w5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r0
            boolean r0 = r0.b()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
