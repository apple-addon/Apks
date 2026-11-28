package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F2 extends Re.AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Re.D2 f17247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Re.D2 f17248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Re.D2 f17249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f17250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.A0 f17251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f17252h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Re.D2 f17253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Re.D2 f17254k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.Object f17255x;

    public F2(Re.R0 r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f17255x = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            r0.f17250f = r1
            return
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final Re.D2 p(boolean r1) {
            r0 = this;
            r0.n()
            r0.g()
            if (r1 != 0) goto Lb
            Re.D2 r0 = r0.f17249e
            return r0
        Lb:
            Re.D2 r1 = r0.f17249e
            if (r1 == 0) goto L10
            return r1
        L10:
            Re.D2 r0 = r0.f17254k
            return r0
    }

    public final void q(Re.D2 r18, Re.D2 r19, long r20, boolean r22, android.os.Bundle r23) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r5 = r23
            r0.g()
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L30
            long r8 = r1.f17227c
            long r10 = r2.f17227c
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 != 0) goto L30
            java.lang.String r8 = r2.f17226b
            java.lang.String r9 = r1.f17226b
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 == 0) goto L30
            java.lang.String r8 = r2.f17225a
            java.lang.String r9 = r1.f17225a
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 != 0) goto L2e
            goto L30
        L2e:
            r8 = r6
            goto L31
        L30:
            r8 = r7
        L31:
            if (r22 == 0) goto L38
            Re.D2 r9 = r0.f17249e
            if (r9 == 0) goto L38
            r6 = r7
        L38:
            boolean r9 = r1.f17229e
            Re.R0 r10 = r0.f18141a
            if (r8 == 0) goto Lbc
            android.os.Bundle r8 = new android.os.Bundle
            if (r5 == 0) goto L47
            r8.<init>(r5)
        L45:
            r14 = r8
            goto L4b
        L47:
            r8.<init>()
            goto L45
        L4b:
            Re.o4.z(r1, r14, r7)
            if (r2 == 0) goto L69
            java.lang.String r5 = r2.f17225a
            if (r5 == 0) goto L59
            java.lang.String r8 = "_pn"
            r14.putString(r8, r5)
        L59:
            java.lang.String r5 = r2.f17226b
            if (r5 == 0) goto L62
            java.lang.String r8 = "_pc"
            r14.putString(r8, r5)
        L62:
            java.lang.String r5 = "_pi"
            long r11 = r2.f17227c
            r14.putLong(r5, r11)
        L69:
            if (r6 == 0) goto L85
            Re.B3 r2 = r0.l()
            Re.H3 r2 = r2.f17193f
            r22 = 0
            long r11 = r2.f17293b
            long r11 = r3 - r11
            r2.f17293b = r3
            int r2 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r2 <= 0) goto L87
            Re.o4 r2 = r0.e()
            r2.C(r14, r11)
            goto L87
        L85:
            r22 = 0
        L87:
            Re.j r2 = r10.f17595g
            boolean r2 = r2.t()
            if (r2 != 0) goto L96
            java.lang.String r2 = "_mst"
            r11 = 1
            r14.putLong(r2, r11)
        L96:
            if (r9 == 0) goto L9c
            java.lang.String r2 = "app"
        L9a:
            r15 = r2
            goto L9f
        L9c:
            java.lang.String r2 = "auto"
            goto L9a
        L9f:
            se.a r2 = r10.f17572H
            r2.getClass()
            long r11 = java.lang.System.currentTimeMillis()
            if (r9 == 0) goto Lb2
            long r7 = r1.f17230f
            int r5 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r5 == 0) goto Lb2
            r12 = r7
            goto Lb3
        Lb2:
            r12 = r11
        Lb3:
            Re.I1 r11 = r0.h()
            java.lang.String r16 = "_vs"
            r11.p(r12, r14, r15, r16)
        Lbc:
            if (r6 == 0) goto Lc4
            Re.D2 r5 = r0.f17249e
            r2 = 1
            r0.r(r5, r2, r3)
        Lc4:
            r0.f17249e = r1
            if (r9 == 0) goto Lca
            r0.f17254k = r1
        Lca:
            Re.K2 r0 = J3.C1344j.d(r10)
            Re.e3 r2 = new Re.e3
            r2.<init>(r0, r1)
            r0.t(r2)
            return
    }

    public final void r(Re.D2 r5, boolean r6, long r7) {
            r4 = this;
            Re.R0 r0 = r4.f18141a
            Re.w r1 = r0.f17575Q
            Re.R0.d(r1)
            se.a r0 = r0.f17572H
            r0.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            r1.m(r2)
            r0 = 0
            if (r5 == 0) goto L1c
            boolean r1 = r5.f17228d
            if (r1 == 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = r0
        L1d:
            Re.B3 r4 = r4.l()
            Re.H3 r4 = r4.f17193f
            boolean r4 = r4.a(r7, r1, r6)
            if (r4 == 0) goto L2d
            if (r5 == 0) goto L2d
            r5.f17228d = r0
        L2d:
            return
    }

    public final void s(com.google.android.gms.internal.measurement.A0 r6, android.os.Bundle r7) {
            r5 = this;
            Re.R0 r0 = r5.f18141a
            Re.j r0 = r0.f17595g
            boolean r0 = r0.t()
            if (r0 != 0) goto Lb
            goto L16
        Lb:
            if (r7 != 0) goto Le
            goto L16
        Le:
            java.lang.String r0 = "com.google.app_measurement.screen_service"
            android.os.Bundle r7 = r7.getBundle(r0)
            if (r7 != 0) goto L17
        L16:
            return
        L17:
            Re.D2 r0 = new Re.D2
            java.lang.String r1 = "name"
            java.lang.String r1 = r7.getString(r1)
            java.lang.String r2 = "referrer_name"
            java.lang.String r2 = r7.getString(r2)
            java.lang.String r3 = "id"
            long r3 = r7.getLong(r3)
            r0.<init>(r1, r2, r3)
            java.util.concurrent.ConcurrentHashMap r5 = r5.f17250f
            int r6 = r6.f53383a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.put(r6, r0)
            return
    }

    public final void t(java.lang.String r13, Re.D2 r14, boolean r15) {
            r12 = this;
            Re.D2 r2 = r12.f17247c
            if (r2 != 0) goto L8
            Re.D2 r2 = r12.f17248d
        L6:
            r3 = r2
            goto Lb
        L8:
            Re.D2 r2 = r12.f17247c
            goto L6
        Lb:
            java.lang.String r2 = r14.f17226b
            if (r2 != 0) goto L28
            if (r13 == 0) goto L17
            java.lang.String r2 = r12.u(r13)
        L15:
            r6 = r2
            goto L19
        L17:
            r2 = 0
            goto L15
        L19:
            Re.D2 r4 = new Re.D2
            java.lang.String r5 = r14.f17225a
            long r7 = r14.f17227c
            boolean r9 = r14.f17229e
            long r10 = r14.f17230f
            r4.<init>(r5, r6, r7, r9, r10)
            r2 = r4
            goto L29
        L28:
            r2 = r14
        L29:
            Re.D2 r0 = r12.f17247c
            r12.f17248d = r0
            r12.f17247c = r2
            Re.R0 r0 = r12.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            Re.O0 r7 = r12.k()
            Re.H2 r0 = new Re.H2
            r1 = r12
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r6)
            r7.r(r0)
            return
    }

    public final java.lang.String u(java.lang.String r3) {
            r2 = this;
            if (r3 != 0) goto L5
            java.lang.String r2 = "Activity"
            return r2
        L5:
            java.lang.String r0 = "\\."
            java.lang.String[] r3 = r3.split(r0)
            int r0 = r3.length
            if (r0 <= 0) goto L14
            int r0 = r3.length
            int r0 = r0 + (-1)
            r3 = r3[r0]
            goto L16
        L14:
            java.lang.String r3 = ""
        L16:
            int r0 = r3.length()
            Re.R0 r2 = r2.f18141a
            Re.j r1 = r2.f17595g
            r1.getClass()
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 <= r1) goto L30
            Re.j r2 = r2.f17595g
            r2.getClass()
            r2 = 0
            java.lang.String r2 = r3.substring(r2, r1)
            return r2
        L30:
            return r3
    }

    public final Re.D2 v(com.google.android.gms.internal.measurement.A0 r6) {
            r5 = this;
            p283ne.C5538m.h(r6)
            java.util.concurrent.ConcurrentHashMap r0 = r5.f17250f
            int r1 = r6.f53383a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            Re.D2 r0 = (Re.D2) r0
            if (r0 != 0) goto L33
            java.lang.String r0 = r6.f53384b
            java.lang.String r0 = r5.u(r0)
            Re.D2 r1 = new Re.D2
            Re.o4 r2 = r5.e()
            long r2 = r2.r0()
            r4 = 0
            r1.<init>(r4, r0, r2)
            java.util.concurrent.ConcurrentHashMap r0 = r5.f17250f
            int r6 = r6.f53383a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.put(r6, r1)
            r0 = r1
        L33:
            Re.D2 r6 = r5.f17253j
            if (r6 == 0) goto L3a
            Re.D2 r5 = r5.f17253j
            return r5
        L3a:
            return r0
    }
}
