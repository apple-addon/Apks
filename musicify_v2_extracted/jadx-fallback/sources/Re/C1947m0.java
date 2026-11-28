package Re;

/* JADX INFO: renamed from: Re.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1947m0 extends Re.AbstractC2002x1 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Re.C1957o0 f17987H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f17988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f17990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Re.C1957o0 f17991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.C1957o0 f17992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Re.C1957o0 f17993h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Re.C1957o0 f17994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Re.C1957o0 f17995k;
    public final Re.C1957o0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Re.C1957o0 f17996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Re.C1957o0 f17997y;

    public C1947m0(Re.R0 r4) {
            r3 = this;
            r3.<init>(r4)
            r4 = 0
            r3.f17988c = r4
            r0 = -1
            r3.f17989d = r0
            Re.o0 r0 = new Re.o0
            r1 = 6
            r0.<init>(r3, r1, r4, r4)
            r3.f17991f = r0
            Re.o0 r0 = new Re.o0
            r2 = 1
            r0.<init>(r3, r1, r2, r4)
            r3.f17992g = r0
            Re.o0 r0 = new Re.o0
            r0.<init>(r3, r1, r4, r2)
            r3.f17993h = r0
            Re.o0 r0 = new Re.o0
            r1 = 5
            r0.<init>(r3, r1, r4, r4)
            r3.f17994j = r0
            Re.o0 r0 = new Re.o0
            r0.<init>(r3, r1, r2, r4)
            r3.f17995k = r0
            Re.o0 r0 = new Re.o0
            r0.<init>(r3, r1, r4, r2)
            r3.l = r0
            Re.o0 r0 = new Re.o0
            r1 = 4
            r0.<init>(r3, r1, r4, r4)
            r3.f17996x = r0
            Re.o0 r0 = new Re.o0
            r1 = 3
            r0.<init>(r3, r1, r4, r4)
            r3.f17997y = r0
            Re.o0 r0 = new Re.o0
            r1 = 2
            r0.<init>(r3, r1, r4, r4)
            r3.f17987H = r0
            return
    }

    public static Re.C1952n0 m(java.lang.String r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            Re.n0 r0 = new Re.n0
            r0.<init>(r1)
            return r0
    }

    public static java.lang.String n(java.lang.Object r10, boolean r11) {
            java.lang.String r0 = ""
            if (r10 != 0) goto L5
            return r0
        L5:
            boolean r1 = r10 instanceof java.lang.Integer
            if (r1 == 0) goto L14
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            long r1 = (long) r10
            java.lang.Long r10 = java.lang.Long.valueOf(r1)
        L14:
            boolean r1 = r10 instanceof java.lang.Long
            r2 = 0
            java.lang.String r3 = "-"
            if (r1 == 0) goto L8d
            if (r11 != 0) goto L22
            java.lang.String r10 = java.lang.String.valueOf(r10)
            return r10
        L22:
            r11 = r10
            java.lang.Long r11 = (java.lang.Long) r11
            long r4 = r11.longValue()
            long r4 = java.lang.Math.abs(r4)
            r6 = 100
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto L38
            java.lang.String r10 = java.lang.String.valueOf(r10)
            return r10
        L38:
            java.lang.String r10 = java.lang.String.valueOf(r10)
            char r10 = r10.charAt(r2)
            r1 = 45
            if (r10 != r1) goto L45
            r0 = r3
        L45:
            long r10 = r11.longValue()
            long r10 = java.lang.Math.abs(r10)
            java.lang.String r10 = java.lang.String.valueOf(r10)
            int r11 = r10.length()
            int r11 = r11 + (-1)
            double r1 = (double) r11
            r3 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r1 = java.lang.Math.pow(r3, r1)
            long r1 = java.lang.Math.round(r1)
            int r10 = r10.length()
            double r10 = (double) r10
            double r10 = java.lang.Math.pow(r3, r10)
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r10 = r10 - r3
            long r10 = java.lang.Math.round(r10)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r1)
            java.lang.String r1 = "..."
            r3.append(r1)
            r3.append(r0)
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            return r10
        L8d:
            boolean r1 = r10 instanceof java.lang.Boolean
            if (r1 == 0) goto L96
            java.lang.String r10 = java.lang.String.valueOf(r10)
            return r10
        L96:
            boolean r1 = r10 instanceof java.lang.Throwable
            if (r1 == 0) goto L10c
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            if (r11 == 0) goto La9
            java.lang.Class r11 = r10.getClass()
            java.lang.String r11 = r11.getName()
            goto Lad
        La9:
            java.lang.String r11 = r10.toString()
        Lad:
            r1.<init>(r11)
            java.lang.Class<Re.R0> r11 = Re.R0.class
            java.lang.String r11 = r11.getCanonicalName()
            boolean r3 = android.text.TextUtils.isEmpty(r11)
            r4 = -1
            r5 = 46
            if (r3 == 0) goto Lc1
        Lbf:
            r11 = r0
            goto Lcc
        Lc1:
            int r3 = r11.lastIndexOf(r5)
            if (r3 != r4) goto Lc8
            goto Lbf
        Lc8:
            java.lang.String r11 = r11.substring(r2, r3)
        Lcc:
            java.lang.StackTraceElement[] r10 = r10.getStackTrace()
            int r3 = r10.length
            r6 = r2
        Ld2:
            if (r6 >= r3) goto L107
            r7 = r10[r6]
            boolean r8 = r7.isNativeMethod()
            if (r8 != 0) goto L104
            java.lang.String r8 = r7.getClassName()
            if (r8 == 0) goto L104
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 == 0) goto Lea
        Le8:
            r8 = r0
            goto Lf5
        Lea:
            int r9 = r8.lastIndexOf(r5)
            if (r9 != r4) goto Lf1
            goto Le8
        Lf1:
            java.lang.String r8 = r8.substring(r2, r9)
        Lf5:
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto L104
            java.lang.String r10 = ": "
            r1.append(r10)
            r1.append(r7)
            goto L107
        L104:
            int r6 = r6 + 1
            goto Ld2
        L107:
            java.lang.String r10 = r1.toString()
            return r10
        L10c:
            boolean r0 = r10 instanceof Re.C1952n0
            if (r0 == 0) goto L115
            Re.n0 r10 = (Re.C1952n0) r10
            java.lang.String r10 = r10.f18008a
            return r10
        L115:
            if (r11 == 0) goto L118
            return r3
        L118:
            java.lang.String r10 = java.lang.String.valueOf(r10)
            return r10
    }

    public static java.lang.String o(boolean r2, java.lang.String r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            java.lang.String r0 = ""
            if (r3 != 0) goto L5
            r3 = r0
        L5:
            java.lang.String r4 = n(r4, r2)
            java.lang.String r5 = n(r5, r2)
            java.lang.String r2 = n(r6, r2)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L21
            r6.append(r3)
            java.lang.String r0 = ": "
        L21:
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r1 = ", "
            if (r3 != 0) goto L30
            r6.append(r0)
            r6.append(r4)
            r0 = r1
        L30:
            boolean r3 = android.text.TextUtils.isEmpty(r5)
            if (r3 != 0) goto L3d
            r6.append(r0)
            r6.append(r5)
            goto L3e
        L3d:
            r1 = r0
        L3e:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L4a
            r6.append(r1)
            r6.append(r2)
        L4a:
            java.lang.String r2 = r6.toString()
            return r2
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void p(int r8, boolean r9, boolean r10, java.lang.String r11, java.lang.Object r12, java.lang.Object r13, java.lang.Object r14) {
            r7 = this;
            r0 = 0
            if (r9 != 0) goto L14
            boolean r9 = r7.q(r8)
            if (r9 == 0) goto L14
            java.lang.String r9 = o(r0, r11, r12, r13, r14)
            java.lang.String r1 = r7.v()
            android.util.Log.println(r8, r1, r9)
        L14:
            if (r10 != 0) goto L52
            r9 = 5
            if (r8 < r9) goto L52
            p283ne.C5538m.h(r11)
            Re.R0 r9 = r7.f18141a
            Re.O0 r9 = r9.f17601k
            r10 = 6
            if (r9 != 0) goto L2d
            java.lang.String r7 = r7.v()
            java.lang.String r8 = "Scheduler not set. Not logging error/warn"
            android.util.Log.println(r10, r7, r8)
            return
        L2d:
            boolean r1 = r9.f18207b
            if (r1 != 0) goto L3b
            java.lang.String r7 = r7.v()
            java.lang.String r8 = "Scheduler not initialized. Not logging error/warn"
            android.util.Log.println(r10, r7, r8)
            return
        L3b:
            if (r8 >= 0) goto L3e
            r8 = r0
        L3e:
            r10 = 9
            if (r8 < r10) goto L44
            r8 = 8
        L44:
            r2 = r8
            Re.l0 r0 = new Re.l0
            r1 = r7
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.r(r0)
        L52:
            return
    }

    public final boolean q(int r1) {
            r0 = this;
            java.lang.String r0 = r0.v()
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            return r0
    }

    public final Re.C1957o0 r() {
            r0 = this;
            Re.o0 r0 = r0.f17997y
            return r0
    }

    public final Re.C1957o0 s() {
            r0 = this;
            Re.o0 r0 = r0.f17991f
            return r0
    }

    public final Re.C1957o0 t() {
            r0 = this;
            Re.o0 r0 = r0.f17987H
            return r0
    }

    public final Re.C1957o0 u() {
            r0 = this;
            Re.o0 r0 = r0.f17994j
            return r0
    }

    public final java.lang.String v() {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = r1.f17990e     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L13
            Re.R0 r0 = r1.f18141a     // Catch: java.lang.Throwable -> L11
            java.lang.String r0 = r0.f17589d     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto Lc
            goto Le
        Lc:
            java.lang.String r0 = "FA"
        Le:
            r1.f17990e = r0     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r0 = move-exception
            goto L1c
        L13:
            java.lang.String r0 = r1.f17990e     // Catch: java.lang.Throwable -> L11
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> L11
            java.lang.String r0 = r1.f17990e     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            return r0
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r0
    }
}
