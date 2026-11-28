package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I1 extends Re.AbstractC1932j0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f17415H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Re.C2007y1 f17416L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f17417M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f17418Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Re.t4 f17419T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f17420U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Re.C1919g2 f17421V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Re.U1 f17422W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Re.C1904d2 f17423X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final G5.m f17424Y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Re.C1973r2 f17425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Re.E1 f17426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArraySet f17427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.String> f17429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Object f17430h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17432k;
    public Re.C1889a2 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Re.W1 f17433x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.util.PriorityQueue<Re.O3> f17434y;

    public I1(Re.R0 r4) {
            r3 = this;
            r3.<init>(r4)
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r3.f17427e = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.f17430h = r0
            r0 = 0
            r3.f17431j = r0
            r0 = 1
            r3.f17432k = r0
            r3.f17420U = r0
            G5.m r0 = new G5.m
            r0.<init>(r3)
            r3.f17424Y = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r3.f17429g = r0
            Re.y1 r0 = Re.C2007y1.f18228c
            r3.f17416L = r0
            r0 = -1
            r3.f17418Q = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r1 = 0
            r0.<init>(r1)
            r3.f17417M = r0
            Re.t4 r0 = new Re.t4
            r0.<init>(r4)
            r3.f17419T = r0
            return
    }

    public static void u(Re.I1 r4, Re.C2007y1 r5, long r6, boolean r8, boolean r9) {
            r4.g()
            r4.n()
            Re.x0 r8 = r4.d()
            Re.y1 r8 = r8.s()
            long r0 = r4.f17418Q
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            int r1 = r5.f18230b
            if (r0 > 0) goto L2a
            int r8 = r8.f18230b
            boolean r8 = Re.C2007y1.h(r8, r1)
            if (r8 == 0) goto L2a
            Re.m0 r4 = r4.j()
            java.lang.String r6 = "Dropped out-of-date consent setting, proposed settings"
            Re.o0 r4 = r4.f17996x
            r4.a(r5, r6)
            return
        L2a:
            Re.x0 r8 = r4.d()
            r8.g()
            android.content.SharedPreferences r0 = r8.q()
            r2 = 100
            java.lang.String r3 = "consent_source"
            int r0 = r0.getInt(r3, r2)
            boolean r0 = Re.C2007y1.h(r1, r0)
            if (r0 == 0) goto Lb7
            android.content.SharedPreferences r8 = r8.q()
            android.content.SharedPreferences$Editor r8 = r8.edit()
            java.lang.String r0 = "consent_settings"
            java.lang.String r2 = r5.l()
            r8.putString(r0, r2)
            r8.putInt(r3, r1)
            r8.apply()
            Re.m0 r8 = r4.j()
            java.lang.String r0 = "Setting storage consent(FE)"
            Re.o0 r8 = r8.f17987H
            r8.a(r5, r0)
            r4.f17418Q = r6
            Re.R0 r4 = r4.f18141a
            Re.K2 r5 = J3.C1344j.d(r4)
            boolean r6 = r5.y()
            if (r6 != 0) goto L74
            goto L81
        L74:
            Re.o4 r5 = r5.e()
            int r5 = r5.n0()
            r6 = 241200(0x3ae30, float:3.37993E-40)
            if (r5 < r6) goto L90
        L81:
            Re.K2 r5 = J3.C1344j.d(r4)
            Re.N2 r6 = new Re.N2
            r6.<init>()
            r6.f17489a = r5
            r5.t(r6)
            goto La8
        L90:
            Re.K2 r5 = J3.C1344j.d(r4)
            boolean r6 = r5.x()
            if (r6 == 0) goto La8
            r6 = 0
            Re.k4 r6 = r5.B(r6)
            Re.N1 r7 = new Re.N1
            r8 = 1
            r7.<init>(r5, r8, r6)
            r5.t(r7)
        La8:
            if (r9 == 0) goto Lb6
            Re.K2 r4 = r4.s()
            java.util.concurrent.atomic.AtomicReference r5 = new java.util.concurrent.atomic.AtomicReference
            r5.<init>()
            r4.s(r5)
        Lb6:
            return
        Lb7:
            Re.m0 r4 = r4.j()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            Re.o0 r4 = r4.f17996x
            java.lang.String r6 = "Lower precedence consent source ignored, proposed source"
            r4.a(r5, r6)
            return
    }

    public final void A(java.lang.String r15, java.lang.String r16, android.os.Bundle r17, boolean r18, boolean r19, long r20) {
            r14 = this;
            if (r15 != 0) goto L4
            java.lang.String r15 = "app"
        L4:
            r2 = r15
            if (r17 != 0) goto Le
            android.os.Bundle r15 = new android.os.Bundle
            r15.<init>()
            r5 = r15
            goto L10
        Le:
            r5 = r17
        L10:
            java.lang.String r15 = "screen_view"
            r3 = r16
            boolean r15 = java.util.Objects.equals(r3, r15)
            r0 = 0
            if (r15 == 0) goto L124
            Re.F2 r4 = r14.i()
            java.lang.Object r15 = r4.f17255x
            monitor-enter(r15)
            boolean r14 = r4.l     // Catch: java.lang.Throwable -> L33
            if (r14 != 0) goto L37
            Re.m0 r14 = r4.j()     // Catch: java.lang.Throwable -> L33
            Re.o0 r14 = r14.l     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "Cannot log screen view event when the app is in the background."
            r14.b(r0)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L33
            return
        L33:
            r0 = move-exception
            r14 = r0
            goto L122
        L37:
            java.lang.String r14 = "screen_name"
            java.lang.String r7 = r5.getString(r14)     // Catch: java.lang.Throwable -> L33
            r14 = 500(0x1f4, float:7.0E-43)
            if (r7 == 0) goto L69
            int r1 = r7.length()     // Catch: java.lang.Throwable -> L33
            if (r1 <= 0) goto L54
            int r1 = r7.length()     // Catch: java.lang.Throwable -> L33
            Re.R0 r2 = r4.f18141a     // Catch: java.lang.Throwable -> L33
            Re.j r2 = r2.f17595g     // Catch: java.lang.Throwable -> L33
            r2.getClass()     // Catch: java.lang.Throwable -> L33
            if (r1 <= r14) goto L69
        L54:
            Re.m0 r14 = r4.j()     // Catch: java.lang.Throwable -> L33
            Re.o0 r14 = r14.l     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "Invalid screen name length for screen view. Length"
            int r1 = r7.length()     // Catch: java.lang.Throwable -> L33
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L33
            r14.a(r1, r0)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L33
            return
        L69:
            java.lang.String r1 = "screen_class"
            java.lang.String r1 = r5.getString(r1)     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L99
            int r2 = r1.length()     // Catch: java.lang.Throwable -> L33
            if (r2 <= 0) goto L84
            int r2 = r1.length()     // Catch: java.lang.Throwable -> L33
            Re.R0 r3 = r4.f18141a     // Catch: java.lang.Throwable -> L33
            Re.j r3 = r3.f17595g     // Catch: java.lang.Throwable -> L33
            r3.getClass()     // Catch: java.lang.Throwable -> L33
            if (r2 <= r14) goto L99
        L84:
            Re.m0 r14 = r4.j()     // Catch: java.lang.Throwable -> L33
            Re.o0 r14 = r14.l     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "Invalid screen class length for screen view. Length"
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L33
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L33
            r14.a(r1, r0)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L33
            return
        L99:
            if (r1 != 0) goto Laa
            com.google.android.gms.internal.measurement.A0 r14 = r4.f17251g     // Catch: java.lang.Throwable -> L33
            if (r14 == 0) goto La7
            java.lang.String r14 = r14.f53384b     // Catch: java.lang.Throwable -> L33
            java.lang.String r14 = r4.u(r14)     // Catch: java.lang.Throwable -> L33
        La5:
            r1 = r14
            goto Laa
        La7:
            java.lang.String r14 = "Activity"
            goto La5
        Laa:
            r8 = r1
            Re.D2 r14 = r4.f17247c     // Catch: java.lang.Throwable -> L33
            boolean r1 = r4.f17252h     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto Ld2
            if (r14 == 0) goto Ld2
            r4.f17252h = r0     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = r14.f17226b     // Catch: java.lang.Throwable -> L33
            boolean r0 = java.util.Objects.equals(r0, r8)     // Catch: java.lang.Throwable -> L33
            java.lang.String r14 = r14.f17225a     // Catch: java.lang.Throwable -> L33
            boolean r14 = java.util.Objects.equals(r14, r7)     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto Ld2
            if (r14 == 0) goto Ld2
            Re.m0 r14 = r4.j()     // Catch: java.lang.Throwable -> L33
            Re.o0 r14 = r14.l     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "Ignoring call to log screen view event with duplicate parameters."
            r14.b(r0)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L33
            return
        Ld2:
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L33
            Re.m0 r14 = r4.j()
            Re.o0 r14 = r14.f17987H
            java.lang.String r15 = "Logging screen view with name, class"
            if (r7 != 0) goto Le0
            java.lang.String r0 = "null"
            goto Le1
        Le0:
            r0 = r7
        Le1:
            if (r8 != 0) goto Le6
            java.lang.String r1 = "null"
            goto Le7
        Le6:
            r1 = r8
        Le7:
            r14.c(r15, r0, r1)
            Re.D2 r14 = r4.f17247c
            if (r14 != 0) goto Lf1
            Re.D2 r14 = r4.f17248d
            goto Lf3
        Lf1:
            Re.D2 r14 = r4.f17247c
        Lf3:
            Re.D2 r6 = new Re.D2
            Re.o4 r15 = r4.e()
            long r9 = r15.r0()
            r11 = 1
            r12 = r20
            r6.<init>(r7, r8, r9, r11, r12)
            r4.f17247c = r6
            r4.f17248d = r14
            r4.f17253j = r6
            Re.R0 r15 = r4.f18141a
            se.a r15 = r15.f17572H
            r15.getClass()
            long r8 = android.os.SystemClock.elapsedRealtime()
            Re.O0 r15 = r4.k()
            Re.E2 r3 = new Re.E2
            r7 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            r15.r(r3)
            return
        L122:
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L33
            throw r14
        L124:
            if (r19 == 0) goto L133
            Re.E1 r15 = r14.f17426d
            if (r15 == 0) goto L133
            boolean r15 = Re.o4.m0(r3)
            if (r15 == 0) goto L131
            goto L133
        L131:
            r8 = r0
            goto L135
        L133:
            r15 = 1
            r8 = r15
        L135:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>(r5)
            java.util.Set r15 = r6.keySet()
            java.util.Iterator r15 = r15.iterator()
        L142:
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto L1a1
            java.lang.Object r1 = r15.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r6.get(r1)
            boolean r5 = r4 instanceof android.os.Bundle
            if (r5 == 0) goto L161
            android.os.Bundle r5 = new android.os.Bundle
            android.os.Bundle r4 = (android.os.Bundle) r4
            r5.<init>(r4)
            r6.putBundle(r1, r5)
            goto L142
        L161:
            boolean r1 = r4 instanceof android.os.Parcelable[]
            if (r1 == 0) goto L17f
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
            r1 = r0
        L168:
            int r5 = r4.length
            if (r1 >= r5) goto L142
            r5 = r4[r1]
            boolean r5 = r5 instanceof android.os.Bundle
            if (r5 == 0) goto L17c
            android.os.Bundle r5 = new android.os.Bundle
            r7 = r4[r1]
            android.os.Bundle r7 = (android.os.Bundle) r7
            r5.<init>(r7)
            r4[r1] = r5
        L17c:
            int r1 = r1 + 1
            goto L168
        L17f:
            boolean r1 = r4 instanceof java.util.List
            if (r1 == 0) goto L142
            java.util.List r4 = (java.util.List) r4
            r1 = r0
        L186:
            int r5 = r4.size()
            if (r1 >= r5) goto L142
            java.lang.Object r5 = r4.get(r1)
            boolean r7 = r5 instanceof android.os.Bundle
            if (r7 == 0) goto L19e
            android.os.Bundle r7 = new android.os.Bundle
            android.os.Bundle r5 = (android.os.Bundle) r5
            r7.<init>(r5)
            r4.set(r1, r7)
        L19e:
            int r1 = r1 + 1
            goto L186
        L1a1:
            Re.O0 r15 = r14.k()
            Re.c2 r0 = new Re.c2
            r1 = r14
            r9 = r18
            r7 = r19
            r4 = r20
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            r15.r(r0)
            return
    }

    public final void B(java.lang.String r12, java.lang.String r13, java.lang.Object r14, boolean r15, long r16) {
            r11 = this;
            if (r12 != 0) goto L5
            java.lang.String r2 = "app"
            goto L6
        L5:
            r2 = r12
        L6:
            r4 = 0
            r5 = 24
            if (r15 == 0) goto L14
            Re.o4 r6 = r11.e()
            int r6 = r6.a0(r13)
            goto L37
        L14:
            Re.o4 r6 = r11.e()
            java.lang.String r7 = "user property"
            boolean r8 = r6.i0(r7, r13)
            r9 = 6
            if (r8 != 0) goto L23
        L21:
            r6 = r9
            goto L37
        L23:
            java.lang.String[] r8 = Re.F1.f17244b
            r10 = 0
            boolean r8 = r6.X(r7, r8, r10, r13)
            if (r8 != 0) goto L2f
            r6 = 15
            goto L37
        L2f:
            boolean r6 = r6.Q(r5, r7, r13)
            if (r6 != 0) goto L36
            goto L21
        L36:
            r6 = r4
        L37:
            G5.m r7 = r11.f17424Y
            Re.R0 r8 = r11.f18141a
            r9 = 1
            if (r6 == 0) goto L5c
            r11.e()
            java.lang.String r0 = Re.o4.x(r5, r13, r9)
            if (r13 == 0) goto L4b
            int r4 = r13.length()
        L4b:
            r8.t()
            r1 = 0
            java.lang.String r2 = "_ev"
            r15 = r0
            r12 = r1
            r14 = r2
            r16 = r4
            r13 = r6
            r11 = r7
            Re.o4.A(r11, r12, r13, r14, r15, r16)
            return
        L5c:
            r6 = r7
            if (r14 == 0) goto Lac
            Re.o4 r7 = r11.e()
            int r7 = r7.m(r14, r13)
            if (r7 == 0) goto L91
            r11.e()
            java.lang.String r1 = Re.o4.x(r5, r13, r9)
            boolean r2 = r14 instanceof java.lang.String
            if (r2 != 0) goto L78
            boolean r2 = r14 instanceof java.lang.CharSequence
            if (r2 == 0) goto L80
        L78:
            java.lang.String r0 = java.lang.String.valueOf(r14)
            int r4 = r0.length()
        L80:
            r8.t()
            r0 = 0
            java.lang.String r2 = "_ev"
            r12 = r0
            r15 = r1
            r14 = r2
            r16 = r4
            r11 = r6
            r13 = r7
            Re.o4.A(r11, r12, r13, r14, r15, r16)
            return
        L91:
            Re.o4 r4 = r11.e()
            java.lang.Object r4 = r4.g0(r14, r13)
            if (r4 == 0) goto Lab
            Re.O0 r7 = r11.k()
            Re.f2 r0 = new Re.f2
            r1 = r11
            r3 = r13
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r7.r(r0)
        Lab:
            return
        Lac:
            Re.O0 r7 = r11.k()
            Re.f2 r0 = new Re.f2
            r4 = 0
            r1 = r11
            r3 = r13
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r7.r(r0)
            return
    }

    @android.annotation.TargetApi(30)
    public final java.util.PriorityQueue<Re.O3> C() {
            r4 = this;
            java.util.PriorityQueue<Re.O3> r0 = r4.f17434y
            if (r0 != 0) goto L1a
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            Re.K1 r1 = new Re.K1
            r1.<init>()
            Re.J1 r2 = new Re.J1
            r3 = 0
            r2.<init>(r3)
            java.util.Comparator r1 = java.util.Comparator.comparing(r1, r2)
            r0.<init>(r1)
            r4.f17434y = r0
        L1a:
            java.util.PriorityQueue<Re.O3> r4 = r4.f17434y
            return r4
    }

    public final void D() {
            r7 = this;
            r7.g()
            r7.n()
            Re.R0 r0 = r7.f18141a
            boolean r1 = r0.l()
            if (r1 != 0) goto L10
            goto Lb5
        L10:
            java.lang.String r1 = "google_analytics_deferred_deep_link_enabled"
            Re.j r2 = r0.f17595g
            java.lang.Boolean r1 = r2.q(r1)
            if (r1 == 0) goto L39
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L39
            Re.m0 r1 = r7.j()
            java.lang.String r2 = "Deferred Deep Link feature enabled."
            Re.o0 r1 = r1.f17997y
            r1.b(r2)
            Re.O0 r1 = r7.k()
            Re.R1 r2 = new Re.R1
            r2.<init>()
            r2.f17604a = r7
            r1.r(r2)
        L39:
            Re.K2 r1 = J3.C1344j.d(r0)
            r2 = 1
            Re.k4 r2 = r1.B(r2)
            Re.R0 r3 = r1.f18141a
            Re.e0 r3 = r3.p()
            r4 = 0
            byte[] r5 = new byte[r4]
            r6 = 3
            r3.q(r6, r5)
            Re.C1 r3 = new Re.C1
            r5 = 1
            r3.<init>(r1, r5, r2)
            r1.t(r3)
            r7.f17420U = r4
            Re.x0 r1 = r7.d()
            r1.g()
            android.content.SharedPreferences r2 = r1.q()
            r3 = 0
            java.lang.String r4 = "previous_os_version"
            java.lang.String r2 = r2.getString(r4, r3)
            Re.R0 r3 = r1.f18141a
            Re.A r3 = r3.n()
            r3.h()
            java.lang.String r3 = android.os.Build.VERSION.RELEASE
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L91
            boolean r5 = r3.equals(r2)
            if (r5 != 0) goto L91
            android.content.SharedPreferences r1 = r1.q()
            android.content.SharedPreferences$Editor r1 = r1.edit()
            r1.putString(r4, r3)
            r1.apply()
        L91:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto Lb5
            Re.A r0 = r0.n()
            r0.h()
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto Lb5
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "_po"
            r0.putString(r1, r2)
            java.lang.String r1 = "auto"
            java.lang.String r2 = "_ou"
            r7.K(r1, r2, r0)
        Lb5:
            return
    }

    public final void E() {
            r2 = this;
            Re.R0 r0 = r2.f18141a
            android.content.Context r1 = r0.f17583a
            android.content.Context r1 = r1.getApplicationContext()
            boolean r1 = r1 instanceof android.app.Application
            if (r1 == 0) goto L1d
            Re.r2 r1 = r2.f17425c
            if (r1 == 0) goto L1d
            android.content.Context r0 = r0.f17583a
            android.content.Context r0 = r0.getApplicationContext()
            android.app.Application r0 = (android.app.Application) r0
            Re.r2 r2 = r2.f17425c
            r0.unregisterActivityLifecycleCallbacks(r2)
        L1d:
            return
    }

    public final void F() {
            r8 = this;
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.R0 r0 = r8.f18141a
            Re.j r0 = r0.f17595g
            Re.S<java.lang.Boolean> r1 = Re.I.f17339V0
            r2 = 0
            boolean r0 = r0.r(r2, r1)
            if (r0 != 0) goto L11
            return
        L11:
            Re.O0 r0 = r8.k()
            boolean r0 = r0.t()
            if (r0 == 0) goto L27
            Re.m0 r8 = r8.j()
            java.lang.String r0 = "Cannot get trigger URIs from analytics worker thread"
            Re.o0 r8 = r8.f17991f
            r8.b(r0)
            return
        L27:
            boolean r0 = Re.C1906e.g()
            if (r0 == 0) goto L39
            Re.m0 r8 = r8.j()
            java.lang.String r0 = "Cannot get trigger URIs from main thread"
            Re.o0 r8 = r8.f17991f
            r8.b(r0)
            return
        L39:
            r8.n()
            Re.m0 r0 = r8.j()
            java.lang.String r1 = "Getting trigger URIs (FE)"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            r3.<init>()
            Re.O0 r2 = r8.k()
            Re.L1 r7 = new Re.L1
            r7.<init>()
            r7.f17471a = r8
            r7.f17472b = r3
            r4 = 10000(0x2710, double:4.9407E-320)
            java.lang.String r6 = "get trigger URIs"
            r2.n(r3, r4, r6, r7)
            java.lang.Object r0 = r3.get()
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L74
            Re.m0 r8 = r8.j()
            java.lang.String r0 = "Timed out waiting for get trigger URIs"
            Re.o0 r8 = r8.f17991f
            r8.b(r0)
            return
        L74:
            Re.O0 r1 = r8.k()
            Re.O1 r2 = new Re.O1
            r2.<init>()
            r2.f17498a = r8
            r2.f17499b = r0
            r1.r(r2)
            return
    }

    public final void G() {
            r34 = this;
            r0 = r34
            r0.g()
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Handle tcf update."
            Re.o0 r1 = r1.f17997y
            r1.b(r2)
            Re.x0 r1 = r0.d()
            android.content.SharedPreferences r1 = r1.p()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            Re.S<java.lang.Boolean> r3 = Re.I.f17380k1
            r4 = 0
            java.lang.Object r5 = r3.a(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.String r7 = "CmpSdkID"
            java.lang.String r8 = "PolicyVersion"
            java.lang.String r9 = "EnableAdvertiserConsentMode"
            java.lang.String r10 = "gdprApplies"
            java.lang.String r11 = "1"
            java.lang.String r12 = "0"
            java.lang.String r13 = "Version"
            java.lang.String r14 = ""
            if (r5 == 0) goto L1c3
            Re.K3 r2 = new Re.K3
            r2.<init>(r1)
            Re.I3 r1 = new Re.I3
            com.google.android.gms.internal.measurement.P2 r5 = com.google.android.gms.internal.measurement.P2.zza
            Uf.m0 r15 = r2.f17455b
            java.lang.Object r16 = r15.get(r5)
            com.google.android.gms.internal.measurement.O2 r16 = (com.google.android.gms.internal.measurement.O2) r16
            com.google.android.gms.internal.measurement.P2 r4 = com.google.android.gms.internal.measurement.P2.zzc
            java.lang.Object r17 = r15.get(r4)
            com.google.android.gms.internal.measurement.O2 r17 = (com.google.android.gms.internal.measurement.O2) r17
            com.google.android.gms.internal.measurement.P2 r6 = com.google.android.gms.internal.measurement.P2.zzd
            java.lang.Object r19 = r15.get(r6)
            com.google.android.gms.internal.measurement.O2 r19 = (com.google.android.gms.internal.measurement.O2) r19
            r20 = r11
            com.google.android.gms.internal.measurement.P2 r11 = com.google.android.gms.internal.measurement.P2.zze
            java.lang.Object r15 = r15.get(r11)
            com.google.android.gms.internal.measurement.O2 r15 = (com.google.android.gms.internal.measurement.O2) r15
            r21 = r12
            Uf.G$a r12 = Uf.G.a()
            r22 = r15
            java.lang.String r15 = "2"
            r12.d(r13, r15)
            boolean r15 = r2.f17465m
            if (r15 == 0) goto L7d
            r15 = r20
        L7a:
            r23 = r13
            goto L80
        L7d:
            r15 = r21
            goto L7a
        L80:
            java.lang.String r13 = "VendorConsent"
            r12.d(r13, r15)
            boolean r13 = r2.f17466n
            if (r13 == 0) goto L8c
            r13 = r20
            goto L8e
        L8c:
            r13 = r21
        L8e:
            java.lang.String r15 = "VendorLegitimateInterest"
            r12.d(r15, r13)
            int r13 = r2.f17460g
            r15 = 1
            if (r13 != r15) goto L9b
            r13 = r20
            goto L9d
        L9b:
            r13 = r21
        L9d:
            r12.d(r10, r13)
            int r10 = r2.f17459f
            if (r10 != r15) goto La7
            r10 = r20
            goto La9
        La7:
            r10 = r21
        La9:
            r12.d(r9, r10)
            int r9 = r2.f17461h
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r12.d(r8, r9)
            int r8 = r2.f17458e
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r12.d(r7, r8)
            int r7 = r2.f17462i
            if (r7 != r15) goto Lc5
            r7 = r20
            goto Lc7
        Lc5:
            r7 = r21
        Lc7:
            java.lang.String r8 = "PurposeOneTreatment"
            r12.d(r8, r7)
            java.lang.String r7 = "PublisherCC"
            java.lang.String r8 = r2.f17463j
            r12.d(r7, r8)
            if (r16 == 0) goto Lda
            int r7 = r16.a()
            goto Le0
        Lda:
            com.google.android.gms.internal.measurement.O2 r7 = com.google.android.gms.internal.measurement.O2.zzd
            int r7 = r7.a()
        Le0:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "PublisherRestrictions1"
            r12.d(r8, r7)
            if (r17 == 0) goto Lf0
            int r7 = r17.a()
            goto Lf6
        Lf0:
            com.google.android.gms.internal.measurement.O2 r7 = com.google.android.gms.internal.measurement.O2.zzd
            int r7 = r7.a()
        Lf6:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "PublisherRestrictions3"
            r12.d(r8, r7)
            if (r19 == 0) goto L106
            int r7 = r19.a()
            goto L10c
        L106:
            com.google.android.gms.internal.measurement.O2 r7 = com.google.android.gms.internal.measurement.O2.zzd
            int r7 = r7.a()
        L10c:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "PublisherRestrictions4"
            r12.d(r8, r7)
            if (r22 == 0) goto L11c
            int r7 = r22.a()
            goto L122
        L11c:
            com.google.android.gms.internal.measurement.O2 r7 = com.google.android.gms.internal.measurement.O2.zzd
            int r7 = r7.a()
        L122:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "PublisherRestrictions7"
            r12.d(r8, r7)
            java.lang.String r7 = r2.e(r5)
            java.lang.String r8 = r2.e(r4)
            java.lang.String r9 = r2.e(r6)
            java.lang.String r10 = r2.e(r11)
            java.lang.String r13 = "Purpose1"
            Fi.i.c(r13, r7)
            java.lang.String r15 = "Purpose3"
            Fi.i.c(r15, r8)
            r25 = r7
            java.lang.String r7 = "Purpose4"
            Fi.i.c(r7, r9)
            r28 = r7
            java.lang.String r7 = "Purpose7"
            Fi.i.c(r7, r10)
            r30 = r7
            r27 = r8
            r29 = r9
            r31 = r10
            r24 = r13
            r26 = r15
            java.lang.Object[] r7 = new java.lang.Object[]{r24, r25, r26, r27, r28, r29, r30, r31}
            r8 = 4
            r9 = 0
            Uf.m0 r7 = Uf.m0.j(r8, r7, r9)
            Uf.G$a r7 = r12.f(r7)
            boolean r5 = r2.h(r5)
            if (r5 == 0) goto L176
            r25 = r20
            goto L178
        L176:
            r25 = r21
        L178:
            boolean r4 = r2.h(r4)
            if (r4 == 0) goto L181
            r27 = r20
            goto L183
        L181:
            r27 = r21
        L183:
            boolean r4 = r2.h(r6)
            if (r4 == 0) goto L18c
            r29 = r20
            goto L18e
        L18c:
            r29 = r21
        L18e:
            boolean r4 = r2.h(r11)
            if (r4 == 0) goto L197
            r31 = r20
            goto L199
        L197:
            r31 = r21
        L199:
            java.lang.String r4 = new java.lang.String
            char[] r2 = r2.f17457d
            r4.<init>(r2)
            java.lang.String r26 = "AuthorizePurpose3"
            java.lang.String r28 = "AuthorizePurpose4"
            java.lang.String r24 = "AuthorizePurpose1"
            java.lang.String r30 = "AuthorizePurpose7"
            java.lang.String r32 = "PurposeDiagnostics"
            r33 = r4
            java.lang.Object[] r2 = new java.lang.Object[]{r24, r25, r26, r27, r28, r29, r30, r31, r32, r33}
            r4 = 5
            r9 = 0
            Uf.m0 r2 = Uf.m0.j(r4, r2, r9)
            Uf.G$a r2 = r7.f(r2)
            Uf.G r2 = r2.c()
            r1.<init>(r2)
            goto L23d
        L1c3:
            r20 = r11
            r21 = r12
            r23 = r13
            java.lang.String r4 = "IABTCF_VendorConsents"
            java.lang.String r4 = Re.K3.d(r1, r4)
            boolean r5 = r14.equals(r4)
            if (r5 != 0) goto L1ea
            int r5 = r4.length()
            r6 = 754(0x2f2, float:1.057E-42)
            if (r5 <= r6) goto L1ea
            char r4 = r4.charAt(r6)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "GoogleConsent"
            r2.put(r5, r4)
        L1ea:
            java.lang.String r4 = "IABTCF_gdprApplies"
            int r4 = Re.K3.a(r1, r4)
            r5 = -1
            if (r4 == r5) goto L1fa
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r2.put(r10, r4)
        L1fa:
            java.lang.String r4 = "IABTCF_EnableAdvertiserConsentMode"
            int r4 = Re.K3.a(r1, r4)
            if (r4 == r5) goto L209
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r2.put(r9, r4)
        L209:
            java.lang.String r4 = "IABTCF_PolicyVersion"
            int r4 = Re.K3.a(r1, r4)
            if (r4 == r5) goto L218
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r2.put(r8, r4)
        L218:
            java.lang.String r4 = "IABTCF_PurposeConsents"
            java.lang.String r4 = Re.K3.d(r1, r4)
            boolean r6 = r14.equals(r4)
            if (r6 != 0) goto L229
            java.lang.String r6 = "PurposeConsents"
            r2.put(r6, r4)
        L229:
            java.lang.String r4 = "IABTCF_CmpSdkID"
            int r1 = Re.K3.a(r1, r4)
            if (r1 == r5) goto L238
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r2.put(r7, r1)
        L238:
            Re.I3 r1 = new Re.I3
            r1.<init>(r2)
        L23d:
            Re.m0 r2 = r0.j()
            java.lang.String r4 = "Tcf preferences read"
            Re.o0 r2 = r2.f17987H
            r2.a(r1, r4)
            Re.R0 r2 = r0.f18141a
            Re.j r4 = r2.f17595g
            r9 = 0
            boolean r3 = r4.r(r9, r3)
            se.a r2 = r2.f17572H
            java.lang.String r4 = "_tcf"
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_tcfd"
            r7 = -30
            java.lang.String r8 = "Consent generated from Tcf"
            if (r3 == 0) goto L36c
            Re.x0 r3 = r0.d()
            r3.g()
            android.content.SharedPreferences r3 = r3.q()
            java.lang.String r9 = "stored_tcf_param"
            java.lang.String r3 = r3.getString(r9, r14)
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            boolean r10 = android.text.TextUtils.isEmpty(r3)
            if (r10 == 0) goto L281
            Re.I3 r3 = new Re.I3
            r3.<init>(r9)
            goto L2b6
        L281:
            java.lang.String r10 = ";"
            java.lang.String[] r3 = r3.split(r10)
            int r10 = r3.length
            r11 = 0
            r12 = r11
        L28a:
            if (r12 >= r10) goto L2b1
            r13 = r3[r12]
            java.lang.String r14 = "="
            java.lang.String[] r13 = r13.split(r14)
            int r14 = r13.length
            r15 = 2
            if (r14 < r15) goto L2ac
            Uf.l0 r14 = Re.K3.f17453o
            r15 = r13[r11]
            boolean r14 = r14.contains(r15)
            if (r14 == 0) goto L2ac
            r14 = r13[r11]
            r18 = 1
            r13 = r13[r18]
            r9.put(r14, r13)
            goto L2ae
        L2ac:
            r18 = 1
        L2ae:
            int r12 = r12 + 1
            goto L28a
        L2b1:
            Re.I3 r3 = new Re.I3
            r3.<init>(r9)
        L2b6:
            Re.x0 r9 = r0.d()
            boolean r9 = r9.n(r1)
            if (r9 == 0) goto L3a0
            android.os.Bundle r9 = r1.a()
            Re.m0 r10 = r0.j()
            Re.o0 r10 = r10.f17987H
            r10.a(r9, r8)
            android.os.Bundle r8 = android.os.Bundle.EMPTY
            if (r9 == r8) goto L2db
            r2.getClass()
            long r10 = java.lang.System.currentTimeMillis()
            r0.v(r9, r7, r10)
        L2db:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.util.HashMap r7 = r3.f17438a
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L2f5
            r8 = r23
            java.lang.Object r7 = r7.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L2f5
            r7 = r20
            goto L2f7
        L2f5:
            r7 = r21
        L2f7:
            android.os.Bundle r8 = r1.a()
            android.os.Bundle r3 = r3.a()
            int r9 = r8.size()
            int r10 = r3.size()
            if (r9 == r10) goto L30a
            goto L33c
        L30a:
            java.lang.String r9 = "ad_storage"
            java.lang.String r10 = r8.getString(r9)
            java.lang.String r9 = r3.getString(r9)
            boolean r9 = java.util.Objects.equals(r10, r9)
            if (r9 != 0) goto L31b
            goto L33c
        L31b:
            java.lang.String r9 = "ad_personalization"
            java.lang.String r10 = r8.getString(r9)
            java.lang.String r9 = r3.getString(r9)
            boolean r9 = java.util.Objects.equals(r10, r9)
            if (r9 != 0) goto L32c
            goto L33c
        L32c:
            java.lang.String r9 = "ad_user_data"
            java.lang.String r8 = r8.getString(r9)
            java.lang.String r3 = r3.getString(r9)
            boolean r3 = java.util.Objects.equals(r8, r3)
            if (r3 != 0) goto L33f
        L33c:
            r11 = r20
            goto L341
        L33f:
            r11 = r21
        L341:
            java.lang.String r3 = r7.concat(r11)
            java.lang.String r7 = "_tcfm"
            r2.putString(r7, r3)
            java.util.HashMap r3 = r1.f17438a
            java.lang.String r7 = "PurposeDiagnostics"
            java.lang.Object r3 = r3.get(r7)
            java.lang.String r3 = (java.lang.String) r3
            boolean r7 = android.text.TextUtils.isEmpty(r3)
            if (r7 == 0) goto L35c
            java.lang.String r3 = "200000"
        L35c:
            java.lang.String r7 = "_tcfd2"
            r2.putString(r7, r3)
            java.lang.String r1 = r1.b()
            r2.putString(r6, r1)
            r0.K(r5, r4, r2)
            return
        L36c:
            Re.x0 r3 = r0.d()
            boolean r3 = r3.n(r1)
            if (r3 == 0) goto L3a0
            android.os.Bundle r3 = r1.a()
            Re.m0 r9 = r0.j()
            Re.o0 r9 = r9.f17987H
            r9.a(r3, r8)
            android.os.Bundle r8 = android.os.Bundle.EMPTY
            if (r3 == r8) goto L391
            r2.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            r0.v(r3, r7, r8)
        L391:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r1 = r1.b()
            r2.putString(r6, r1)
            r0.K(r5, r4, r2)
        L3a0:
            return
    }

    @android.annotation.TargetApi(30)
    public final void H() {
            r6 = this;
            r6.g()
            r0 = 0
            r6.f17415H = r0
            java.util.PriorityQueue r1 = r6.C()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L63
            boolean r1 = r6.f17431j
            if (r1 == 0) goto L15
            goto L63
        L15:
            java.util.PriorityQueue r1 = r6.C()
            java.lang.Object r1 = r1.poll()
            Re.O3 r1 = (Re.O3) r1
            if (r1 != 0) goto L22
            goto L63
        L22:
            Re.o4 r2 = r6.e()
            Z4.a r2 = r2.s0()
            if (r2 != 0) goto L2d
            goto L63
        L2d:
            r3 = 1
            r6.f17431j = r3
            Re.m0 r3 = r6.j()
            Re.o0 r3 = r3.f17987H
            java.lang.String r4 = "Registering trigger URI"
            java.lang.String r5 = r1.f17504a
            r3.a(r5, r4)
            android.net.Uri r3 = android.net.Uri.parse(r5)
            Zf.q r2 = r2.b(r3)
            if (r2 != 0) goto L51
            r6.f17431j = r0
            java.util.PriorityQueue r6 = r6.C()
            r6.add(r1)
            return
        L51:
            Re.Y1 r0 = new Re.Y1
            r0.<init>(r6)
            Re.X1 r3 = new Re.X1
            r3.<init>(r6, r1)
            Zf.m$a r6 = new Zf.m$a
            r6.<init>(r2, r3)
            r2.o(r6, r0)
        L63:
            return
    }

    public final void I() {
            r14 = this;
            r14.g()
            Re.x0 r0 = r14.d()
            Re.A0 r0 = r0.f18184H
            java.lang.String r0 = r0.a()
            Re.R0 r1 = r14.f18141a
            if (r0 == 0) goto L50
            java.lang.String r2 = "unset"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L2c
            se.a r0 = r1.f17572H
            r0.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = "_npa"
            r5 = 0
            java.lang.String r6 = "app"
            r2 = r14
            r2.q(r3, r5, r6, r7)
            goto L51
        L2c:
            r2 = r14
            java.lang.String r14 = "true"
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L38
            r3 = 1
            goto L3a
        L38:
            r3 = 0
        L3a:
            java.lang.Long r11 = java.lang.Long.valueOf(r3)
            se.a r14 = r1.f17572H
            r14.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.String r12 = "app"
            java.lang.String r13 = "_npa"
            r8 = r2
            r8.q(r9, r11, r12, r13)
            goto L51
        L50:
            r2 = r14
        L51:
            boolean r14 = r1.i()
            if (r14 == 0) goto L80
            boolean r14 = r2.f17420U
            if (r14 == 0) goto L80
            Re.m0 r14 = r2.j()
            java.lang.String r0 = "Recording app launch after enabling measurement for the first time (FE)"
            Re.o0 r14 = r14.f17997y
            r14.b(r0)
            r2.D()
            Re.B3 r14 = r2.l()
            Re.J3 r14 = r14.f17192e
            r14.a()
            Re.O0 r14 = r2.k()
            Re.u0 r0 = new Re.u0
            r1 = 1
            r0.<init>(r2, r1)
            r14.r(r0)
            return
        L80:
            Re.m0 r14 = r2.j()
            java.lang.String r0 = "Updating Scion state (FE)"
            Re.o0 r14 = r14.f17997y
            r14.b(r0)
            Re.K2 r14 = r1.s()
            r14.g()
            r14.n()
            r0 = 1
            Re.k4 r0 = r14.B(r0)
            Re.f3 r1 = new Re.f3
            r1.<init>(r14, r0)
            r14.t(r1)
            return
    }

    public final void J(java.lang.String r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r0 = r0.f17429g
            r0.set(r1)
            return
    }

    public final void K(java.lang.String r8, java.lang.String r9, android.os.Bundle r10) {
            r7 = this;
            r7.g()
            Re.R0 r0 = r7.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r1 = r7
            r5 = r8
            r6 = r9
            r4 = r10
            r1.p(r2, r4, r5, r6)
            return
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void p(long r11, android.os.Bundle r13, java.lang.String r14, java.lang.String r15) {
            r10 = this;
            r10.g()
            Re.E1 r0 = r10.f17426d
            if (r0 == 0) goto L11
            boolean r0 = Re.o4.m0(r15)
            if (r0 == 0) goto Le
            goto L11
        Le:
            r0 = 0
        Lf:
            r8 = r0
            goto L13
        L11:
            r0 = 1
            goto Lf
        L13:
            r9 = 1
            r7 = 1
            r1 = r10
            r4 = r11
            r6 = r13
            r2 = r14
            r3 = r15
            r1.y(r2, r3, r4, r6, r7, r8, r9)
            return
    }

    public final void q(long r10, java.lang.Object r12, java.lang.String r13, java.lang.String r14) {
            r9 = this;
            p283ne.C5538m.e(r13)
            p283ne.C5538m.e(r14)
            r9.g()
            r9.n()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto L67
            boolean r0 = r12 instanceof java.lang.String
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L4c
            r0 = r12
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L4c
            java.util.Locale r12 = java.util.Locale.ENGLISH
            java.lang.String r12 = r0.toLowerCase(r12)
            java.lang.String r14 = "false"
            boolean r12 = r14.equals(r12)
            r2 = 1
            if (r12 == 0) goto L35
            r4 = r2
            goto L37
        L35:
            r4 = 0
        L37:
            java.lang.Long r12 = java.lang.Long.valueOf(r4)
            Re.x0 r0 = r9.d()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L45
            java.lang.String r14 = "true"
        L45:
            Re.A0 r0 = r0.f18184H
            r0.b(r14)
        L4a:
            r14 = r1
            goto L5a
        L4c:
            if (r12 != 0) goto L5a
            Re.x0 r14 = r9.d()
            Re.A0 r14 = r14.f18184H
            java.lang.String r0 = "unset"
            r14.b(r0)
            goto L4a
        L5a:
            Re.m0 r0 = r9.j()
            java.lang.String r1 = "non_personalized_ads(_npa)"
            Re.o0 r0 = r0.f17987H
            java.lang.String r2 = "Setting user property(FE)"
            r0.c(r2, r1, r12)
        L67:
            r6 = r12
            r7 = r14
            Re.R0 r12 = r9.f18141a
            boolean r14 = r12.i()
            if (r14 != 0) goto L7d
            Re.m0 r9 = r9.j()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            Re.o0 r9 = r9.f17987H
            r9.b(r10)
            return
        L7d:
            boolean r9 = r12.l()
            if (r9 != 0) goto L84
            return
        L84:
            Re.i4 r3 = new Re.i4
            r4 = r10
            r8 = r13
            r3.<init>(r4, r6, r7, r8)
            Re.K2 r9 = J3.C1344j.d(r12)
            Re.R0 r10 = r9.f18141a
            Re.e0 r10 = r10.p()
            r10.getClass()
            android.os.Parcel r11 = android.os.Parcel.obtain()
            r12 = 0
            r3.writeToParcel(r11, r12)
            byte[] r13 = r11.marshall()
            r11.recycle()
            int r11 = r13.length
            r14 = 131072(0x20000, float:1.83671E-40)
            r0 = 1
            if (r11 <= r14) goto Lb9
            Re.m0 r10 = r10.j()
            java.lang.String r11 = "User property too long for local database. Sending directly to service"
            Re.o0 r10 = r10.f17992g
            r10.b(r11)
            goto Lbd
        Lb9:
            boolean r12 = r10.q(r0, r13)
        Lbd:
            Re.k4 r10 = r9.B(r0)
            Re.W2 r11 = new Re.W2
            r11.<init>(r9, r10, r12, r3)
            r9.t(r11)
            return
    }

    public final void r(Re.C2005y r3, boolean r4) {
            r2 = this;
            O5.a r0 = new O5.a
            r1 = 2
            r0.<init>(r2, r1, r3)
            if (r4 == 0) goto Lf
            r2.g()
            r0.run()
            return
        Lf:
            Re.O0 r2 = r2.k()
            r2.r(r0)
            return
    }

    public final void s(Re.C2007y1 r6) {
            r5 = this;
            r5.g()
            Re.y1$a r0 = Re.C2007y1.a.zzb
            boolean r0 = r6.i(r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L15
            Re.y1$a r0 = Re.C2007y1.a.zza
            boolean r6 = r6.i(r0)
            if (r6 != 0) goto L21
        L15:
            Re.R0 r6 = r5.f18141a
            Re.K2 r6 = r6.s()
            boolean r6 = r6.x()
            if (r6 == 0) goto L23
        L21:
            r6 = r2
            goto L24
        L23:
            r6 = r1
        L24:
            Re.R0 r0 = r5.f18141a
            Re.O0 r3 = r0.f17601k
            Re.R0.h(r3)
            r3.g()
            boolean r0 = r0.f17592e0
            if (r6 == r0) goto L70
            Re.R0 r0 = r5.f18141a
            Re.O0 r3 = r0.f17601k
            Re.R0.h(r3)
            r3.g()
            r0.f17592e0 = r6
            Re.x0 r0 = r5.d()
            r0.g()
            android.content.SharedPreferences r3 = r0.q()
            java.lang.String r4 = "measurement_enabled_from_api"
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L5e
            android.content.SharedPreferences r0 = r0.q()
            boolean r0 = r0.getBoolean(r4, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L5f
        L5e:
            r0 = 0
        L5f:
            if (r6 == 0) goto L69
            if (r0 == 0) goto L69
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L70
        L69:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r5.x(r6, r1)
        L70:
            return
    }

    public final void t(Re.C2007y1 r14, boolean r15) {
            r13 = this;
            r13.n()
            int r0 = r14.f18230b
            r1 = -10
            if (r0 == r1) goto L36
            java.util.EnumMap<Re.y1$a, Re.A1> r2 = r14.f18229a
            Re.y1$a r3 = Re.C2007y1.a.zza
            java.lang.Object r2 = r2.get(r3)
            Re.A1 r2 = (Re.A1) r2
            if (r2 != 0) goto L17
            Re.A1 r2 = Re.A1.zza
        L17:
            Re.A1 r3 = Re.A1.zza
            if (r2 != r3) goto L36
            java.util.EnumMap<Re.y1$a, Re.A1> r2 = r14.f18229a
            Re.y1$a r4 = Re.C2007y1.a.zzb
            java.lang.Object r2 = r2.get(r4)
            Re.A1 r2 = (Re.A1) r2
            if (r2 != 0) goto L28
            r2 = r3
        L28:
            if (r2 != r3) goto L36
            Re.m0 r13 = r13.j()
            Re.o0 r13 = r13.l
            java.lang.String r14 = "Ignoring empty consent settings"
            r13.b(r14)
            return
        L36:
            java.lang.Object r2 = r13.f17430h
            monitor-enter(r2)
            Re.y1 r3 = r13.f17416L     // Catch: java.lang.Throwable -> L87
            int r3 = r3.f18230b     // Catch: java.lang.Throwable -> L87
            boolean r3 = Re.C2007y1.h(r0, r3)     // Catch: java.lang.Throwable -> L87
            r4 = 0
            if (r3 == 0) goto L97
            Re.y1 r3 = r13.f17416L     // Catch: java.lang.Throwable -> L87
            java.util.EnumMap<Re.y1$a, Re.A1> r5 = r14.f18229a     // Catch: java.lang.Throwable -> L87
            java.util.Set r6 = r5.keySet()     // Catch: java.lang.Throwable -> L87
            Re.y1$a[] r7 = new Re.C2007y1.a[r4]     // Catch: java.lang.Throwable -> L87
            java.lang.Object[] r6 = r6.toArray(r7)     // Catch: java.lang.Throwable -> L87
            Re.y1$a[] r6 = (Re.C2007y1.a[]) r6     // Catch: java.lang.Throwable -> L87
            int r7 = r6.length     // Catch: java.lang.Throwable -> L87
            r8 = r4
        L56:
            r9 = 1
            if (r8 >= r7) goto L74
            r10 = r6[r8]     // Catch: java.lang.Throwable -> L87
            java.lang.Object r11 = r5.get(r10)     // Catch: java.lang.Throwable -> L87
            Re.A1 r11 = (Re.A1) r11     // Catch: java.lang.Throwable -> L87
            java.util.EnumMap<Re.y1$a, Re.A1> r12 = r3.f18229a     // Catch: java.lang.Throwable -> L87
            java.lang.Object r10 = r12.get(r10)     // Catch: java.lang.Throwable -> L87
            Re.A1 r10 = (Re.A1) r10     // Catch: java.lang.Throwable -> L87
            Re.A1 r12 = Re.A1.zzc     // Catch: java.lang.Throwable -> L87
            if (r11 != r12) goto L71
            if (r10 == r12) goto L71
            r3 = r9
            goto L75
        L71:
            int r8 = r8 + 1
            goto L56
        L74:
            r3 = r4
        L75:
            Re.y1$a r5 = Re.C2007y1.a.zzb     // Catch: java.lang.Throwable -> L87
            boolean r6 = r14.i(r5)     // Catch: java.lang.Throwable -> L87
            if (r6 == 0) goto L8b
            Re.y1 r6 = r13.f17416L     // Catch: java.lang.Throwable -> L87
            boolean r5 = r6.i(r5)     // Catch: java.lang.Throwable -> L87
            if (r5 != 0) goto L8b
            r4 = r9
            goto L8b
        L87:
            r0 = move-exception
            r13 = r0
            goto Lf2
        L8b:
            Re.y1 r5 = r13.f17416L     // Catch: java.lang.Throwable -> L87
            Re.y1 r14 = r14.j(r5)     // Catch: java.lang.Throwable -> L87
            r13.f17416L = r14     // Catch: java.lang.Throwable -> L87
            r8 = r4
            r4 = r9
        L95:
            r5 = r14
            goto L9a
        L97:
            r3 = r4
            r8 = r3
            goto L95
        L9a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L87
            if (r4 != 0) goto La9
            Re.m0 r13 = r13.j()
            Re.o0 r13 = r13.f17996x
            java.lang.String r14 = "Ignoring lower-priority consent settings, proposed settings"
            r13.a(r5, r14)
            return
        La9:
            java.util.concurrent.atomic.AtomicLong r14 = r13.f17417M
            long r6 = r14.getAndIncrement()
            if (r3 == 0) goto Lcc
            r14 = 0
            r13.J(r14)
            Re.q2 r3 = new Re.q2
            r4 = r13
            r3.<init>(r4, r5, r6, r8)
            if (r15 == 0) goto Lc4
            r4.g()
            r3.run()
            return
        Lc4:
            Re.O0 r13 = r4.k()
            r13.s(r3)
            return
        Lcc:
            r4 = r13
            Re.p2 r3 = new Re.p2
            r3.<init>(r4, r5, r6, r8)
            if (r15 == 0) goto Ldb
            r4.g()
            r3.run()
            return
        Ldb:
            r13 = 30
            if (r0 == r13) goto Lea
            if (r0 != r1) goto Le2
            goto Lea
        Le2:
            Re.O0 r13 = r4.k()
            r13.r(r3)
            return
        Lea:
            Re.O0 r13 = r4.k()
            r13.s(r3)
            return
        Lf2:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L87
            throw r13
    }

    public final void v(android.os.Bundle r9, int r10, long r11) {
            r8 = this;
            r8.n()
            Re.y1 r0 = Re.C2007y1.f18228c
            Re.z1 r0 = Re.EnumC2012z1.zza
            Re.y1$a[] r0 = Re.EnumC2012z1.e(r0)
            int r1 = r0.length
            r2 = 0
        Ld:
            r3 = 0
            if (r2 >= r1) goto L3e
            r4 = r0[r2]
            java.lang.String r5 = r4.zze
            boolean r5 = r9.containsKey(r5)
            if (r5 == 0) goto L3b
            java.lang.String r4 = r4.zze
            java.lang.String r4 = r9.getString(r4)
            if (r4 == 0) goto L3b
            java.lang.String r5 = "granted"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L2d
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            goto L37
        L2d:
            java.lang.String r5 = "denied"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L37
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L37:
            if (r3 != 0) goto L3b
            r3 = r4
            goto L3e
        L3b:
            int r2 = r2 + 1
            goto Ld
        L3e:
            if (r3 == 0) goto L56
            Re.m0 r0 = r8.j()
            java.lang.String r1 = "Ignoring invalid consent setting"
            Re.o0 r0 = r0.l
            r0.a(r3, r1)
            Re.m0 r0 = r8.j()
            java.lang.String r1 = "Valid consent values are 'granted', 'denied'"
            Re.o0 r0 = r0.l
            r0.b(r1)
        L56:
            Re.O0 r0 = r8.k()
            boolean r0 = r0.t()
            Re.y1 r1 = Re.C2007y1.b(r10, r9)
            java.util.EnumMap<Re.y1$a, Re.A1> r2 = r1.f18229a
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        L6c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L7f
            java.lang.Object r3 = r2.next()
            Re.A1 r3 = (Re.A1) r3
            Re.A1 r4 = Re.A1.zza
            if (r3 == r4) goto L6c
            r8.t(r1, r0)
        L7f:
            Re.y r1 = Re.C2005y.a(r10, r9)
            java.util.EnumMap<Re.y1$a, Re.A1> r2 = r1.f18222e
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        L8d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La0
            java.lang.Object r3 = r2.next()
            Re.A1 r3 = (Re.A1) r3
            Re.A1 r4 = Re.A1.zza
            if (r3 == r4) goto L8d
            r8.r(r1, r0)
        La0:
            java.lang.Boolean r9 = Re.C2005y.c(r9)
            if (r9 == 0) goto Lcf
            r1 = -30
            if (r10 != r1) goto Lae
            java.lang.String r10 = "tcf"
        Lac:
            r2 = r10
            goto Lb1
        Lae:
            java.lang.String r10 = "app"
            goto Lac
        Lb1:
            if (r0 == 0) goto Lc0
            java.lang.String r6 = "allow_personalized_ads"
            java.lang.String r4 = r9.toString()
            r1 = r8
            r5 = r2
            r2 = r11
            r1.q(r2, r4, r5, r6)
            return
        Lc0:
            r1 = r8
            r5 = r2
            r2 = r11
            java.lang.String r4 = r9.toString()
            r6 = r2
            r2 = r5
            r5 = 0
            java.lang.String r3 = "allow_personalized_ads"
            r1.B(r2, r3, r4, r5, r6)
        Lcf:
            return
    }

    public final void w(android.os.Bundle r13, long r14) {
            r12 = this;
            p283ne.C5538m.h(r13)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r13)
            java.lang.String r13 = "app_id"
            java.lang.String r1 = r0.getString(r13)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L1f
            Re.m0 r1 = r12.j()
            java.lang.String r2 = "Package name should be null when calling setConditionalUserProperty"
            Re.o0 r1 = r1.f17994j
            r1.b(r2)
        L1f:
            r0.remove(r13)
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r2 = 0
            B3.h.s(r0, r13, r1, r2)
            java.lang.String r13 = "origin"
            B3.h.s(r0, r13, r1, r2)
            java.lang.String r3 = "name"
            B3.h.s(r0, r3, r1, r2)
            java.lang.String r4 = "value"
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            B3.h.s(r0, r4, r5, r2)
            java.lang.String r5 = "trigger_event_name"
            B3.h.s(r0, r5, r1, r2)
            r6 = 0
            java.lang.Long r8 = java.lang.Long.valueOf(r6)
            java.lang.String r9 = "trigger_timeout"
            java.lang.Class<java.lang.Long> r10 = java.lang.Long.class
            B3.h.s(r0, r9, r10, r8)
            java.lang.String r8 = "timed_out_event_name"
            B3.h.s(r0, r8, r1, r2)
            java.lang.String r8 = "timed_out_event_params"
            java.lang.Class<android.os.Bundle> r11 = android.os.Bundle.class
            B3.h.s(r0, r8, r11, r2)
            java.lang.String r8 = "triggered_event_name"
            B3.h.s(r0, r8, r1, r2)
            java.lang.String r8 = "triggered_event_params"
            B3.h.s(r0, r8, r11, r2)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "time_to_live"
            B3.h.s(r0, r7, r10, r6)
            java.lang.String r6 = "expired_event_name"
            B3.h.s(r0, r6, r1, r2)
            java.lang.String r1 = "expired_event_params"
            B3.h.s(r0, r1, r11, r2)
            java.lang.String r1 = r0.getString(r3)
            p283ne.C5538m.e(r1)
            java.lang.String r13 = r0.getString(r13)
            p283ne.C5538m.e(r13)
            java.lang.Object r13 = r0.get(r4)
            p283ne.C5538m.h(r13)
            java.lang.String r13 = "creation_timestamp"
            r0.putLong(r13, r14)
            java.lang.String r13 = r0.getString(r3)
            java.lang.Object r14 = r0.get(r4)
            Re.o4 r15 = r12.e()
            int r15 = r15.a0(r13)
            Re.R0 r1 = r12.f18141a
            if (r15 == 0) goto Lb4
            Re.m0 r12 = r12.j()
            Re.f0 r14 = r1.f17603y
            java.lang.String r13 = r14.g(r13)
            Re.o0 r12 = r12.f17991f
            java.lang.String r14 = "Invalid conditional user property name"
            r12.a(r13, r14)
            return
        Lb4:
            Re.o4 r15 = r12.e()
            int r15 = r15.m(r14, r13)
            if (r15 == 0) goto Ld0
            Re.m0 r12 = r12.j()
            Re.f0 r15 = r1.f17603y
            java.lang.String r13 = r15.g(r13)
            Re.o0 r12 = r12.f17991f
            java.lang.String r15 = "Invalid conditional user property value"
            r12.c(r15, r13, r14)
            return
        Ld0:
            Re.o4 r15 = r12.e()
            java.lang.Object r15 = r15.g0(r14, r13)
            if (r15 != 0) goto Lec
            Re.m0 r12 = r12.j()
            Re.f0 r15 = r1.f17603y
            java.lang.String r13 = r15.g(r13)
            Re.o0 r12 = r12.f17991f
            java.lang.String r15 = "Unable to normalize conditional user property value"
            r12.c(r15, r13, r14)
            return
        Lec:
            B3.h.t(r0, r15)
            long r14 = r0.getLong(r9)
            java.lang.String r2 = r0.getString(r5)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = 1
            r5 = 15552000000(0x39ef8b000, double:7.683708924E-314)
            if (r2 != 0) goto L122
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 > 0) goto L10c
            int r2 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r2 >= 0) goto L122
        L10c:
            Re.m0 r12 = r12.j()
            Re.f0 r0 = r1.f17603y
            java.lang.String r13 = r0.g(r13)
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            Re.o0 r12 = r12.f17991f
            java.lang.String r15 = "Invalid conditional user property timeout"
            r12.c(r15, r13, r14)
            return
        L122:
            long r14 = r0.getLong(r7)
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 > 0) goto L13c
            int r2 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r2 >= 0) goto L12f
            goto L13c
        L12f:
            Re.O0 r13 = r12.k()
            Re.h2 r14 = new Re.h2
            r14.<init>(r12, r0)
            r13.r(r14)
            return
        L13c:
            Re.m0 r12 = r12.j()
            Re.f0 r0 = r1.f17603y
            java.lang.String r13 = r0.g(r13)
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            Re.o0 r12 = r12.f17991f
            java.lang.String r15 = "Invalid conditional user property time to live"
            r12.c(r15, r13, r14)
            return
    }

    public final void x(java.lang.Boolean r4, boolean r5) {
            r3 = this;
            r3.g()
            r3.n()
            Re.m0 r0 = r3.j()
            java.lang.String r1 = "Setting app measurement enabled (FE)"
            Re.o0 r0 = r0.f17997y
            r0.a(r4, r1)
            Re.x0 r0 = r3.d()
            r0.g()
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "measurement_enabled"
            if (r4 == 0) goto L2c
            boolean r2 = r4.booleanValue()
            r0.putBoolean(r1, r2)
            goto L2f
        L2c:
            r0.remove(r1)
        L2f:
            r0.apply()
            if (r5 == 0) goto L55
            Re.x0 r5 = r3.d()
            r5.g()
            android.content.SharedPreferences r5 = r5.q()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            java.lang.String r0 = "measurement_enabled_from_api"
            if (r4 == 0) goto L4f
            boolean r1 = r4.booleanValue()
            r5.putBoolean(r0, r1)
            goto L52
        L4f:
            r5.remove(r0)
        L52:
            r5.apply()
        L55:
            Re.R0 r5 = r3.f18141a
            Re.O0 r0 = r5.f17601k
            Re.R0.h(r0)
            r0.g()
            boolean r5 = r5.f17592e0
            if (r5 != 0) goto L6d
            if (r4 == 0) goto L6c
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L6c
            goto L6d
        L6c:
            return
        L6d:
            r3.I()
            return
    }

    public final void y(java.lang.String r23, java.lang.String r24, long r25, android.os.Bundle r27, boolean r28, boolean r29, boolean r30) {
            r22 = this;
            r1 = r22
            r7 = r23
            r8 = r24
            r9 = r27
            r10 = r30
            r11 = 1
            p283ne.C5538m.e(r7)
            p283ne.C5538m.h(r9)
            r1.g()
            r1.n()
            Re.R0 r12 = r1.f18141a
            boolean r0 = r12.i()
            if (r0 != 0) goto L2b
            Re.m0 r0 = r1.j()
            java.lang.String r1 = "Event not sent since app measurement is disabled"
            Re.o0 r0 = r0.f17997y
            r0.b(r1)
            return
        L2b:
            Re.b0 r0 = r12.o()
            java.util.List<java.lang.String> r0 = r0.f17722k
            if (r0 == 0) goto L45
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto L45
            Re.m0 r0 = r1.j()
            java.lang.String r1 = "Dropping non-safelisted event. event name, origin"
            Re.o0 r0 = r0.f17997y
            r0.c(r1, r8, r7)
            return
        L45:
            boolean r0 = r1.f17428f
            r13 = 0
            if (r0 != 0) goto L8d
            r1.f17428f = r11
            boolean r0 = r12.f17591e     // Catch: java.lang.ClassNotFoundException -> L82
            android.content.Context r2 = r12.f17583a
            java.lang.String r3 = "com.google.android.gms.tagmanager.TagManagerService"
            if (r0 != 0) goto L5d
            java.lang.ClassLoader r0 = r2.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L82
            java.lang.Class r0 = java.lang.Class.forName(r3, r11, r0)     // Catch: java.lang.ClassNotFoundException -> L82
            goto L61
        L5d:
            java.lang.Class r0 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L82
        L61:
            java.lang.String r3 = "initialize"
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.Exception -> L75
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r3, r4)     // Catch: java.lang.Exception -> L75
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L75
            r0.invoke(r13, r2)     // Catch: java.lang.Exception -> L75
            goto L8d
        L75:
            r0 = move-exception
            Re.m0 r2 = r1.j()     // Catch: java.lang.ClassNotFoundException -> L82
            Re.o0 r2 = r2.f17994j     // Catch: java.lang.ClassNotFoundException -> L82
            java.lang.String r3 = "Failed to invoke Tag Manager's initialize() method"
            r2.a(r0, r3)     // Catch: java.lang.ClassNotFoundException -> L82
            goto L8d
        L82:
            Re.m0 r0 = r1.j()
            java.lang.String r2 = "Tag Manager is not found and thus will not be used"
            Re.o0 r0 = r0.f17996x
            r0.b(r2)
        L8d:
            java.lang.String r0 = "_cmp"
            boolean r0 = r0.equals(r8)
            se.a r14 = r12.f17572H
            if (r0 == 0) goto Lb1
            java.lang.String r0 = "gclid"
            boolean r2 = r9.containsKey(r0)
            if (r2 == 0) goto Lb1
            java.lang.String r4 = r9.getString(r0)
            r14.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r5 = "auto"
            java.lang.String r6 = "_lgclid"
            r1.q(r2, r4, r5, r6)
        Lb1:
            r15 = 0
            if (r28 == 0) goto Lcf
            java.lang.String[] r0 = Re.o4.f18043k
            r0 = r0[r15]
            boolean r0 = r0.equals(r8)
            if (r0 != 0) goto Lcf
            Re.o4 r0 = r1.e()
            Re.x0 r2 = r1.d()
            Re.z0 r2 = r2.f18196b0
            android.os.Bundle r2 = r2.a()
            r0.D(r9, r2)
        Lcf:
            Re.f0 r0 = r12.f17603y
            G5.m r2 = r1.f17424Y
            r3 = 40
            if (r10 != 0) goto L13a
            java.lang.String r4 = "_iap"
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto L13a
            Re.o4 r4 = r12.f17602x
            Re.R0.g(r4)
            java.lang.String r5 = "event"
            boolean r6 = r4.i0(r5, r8)
            r16 = 2
            if (r6 != 0) goto Lef
            goto L105
        Lef:
            java.lang.String[] r6 = Re.D1.f17220b
            java.lang.String[] r13 = Re.D1.f17221c
            boolean r6 = r4.X(r5, r6, r13, r8)
            if (r6 != 0) goto Lfc
            r16 = 13
            goto L105
        Lfc:
            boolean r4 = r4.Q(r3, r5, r8)
            if (r4 != 0) goto L103
            goto L105
        L103:
            r16 = r15
        L105:
            if (r16 == 0) goto L13a
            Re.m0 r1 = r1.j()
            java.lang.String r0 = r0.c(r8)
            Re.o0 r1 = r1.f17993h
            java.lang.String r4 = "Invalid public event name. Event will not be logged (FE)"
            r1.a(r0, r4)
            r12.t()
            java.lang.String r0 = Re.o4.x(r3, r8, r11)
            if (r8 == 0) goto L123
            int r15 = r8.length()
        L123:
            r12.t()
            r1 = 0
            java.lang.String r3 = "_ev"
            r26 = r0
            r23 = r1
            r22 = r2
            r25 = r3
            r27 = r15
            r24 = r16
            Re.o4.A(r22, r23, r24, r25, r26, r27)
            goto L4c8
        L13a:
            Re.F2 r4 = r1.i()
            Re.D2 r4 = r4.p(r15)
            java.lang.String r5 = "_sc"
            if (r4 == 0) goto L14e
            boolean r6 = r9.containsKey(r5)
            if (r6 != 0) goto L14e
            r4.f17228d = r11
        L14e:
            if (r28 == 0) goto L154
            if (r10 != 0) goto L154
            r6 = r11
            goto L155
        L154:
            r6 = r15
        L155:
            Re.o4.z(r4, r9, r6)
            java.lang.String r4 = "am"
            boolean r13 = r4.equals(r7)
            boolean r4 = Re.o4.m0(r8)
            if (r28 == 0) goto L1ad
            Re.E1 r6 = r1.f17426d
            if (r6 == 0) goto L1ad
            if (r4 != 0) goto L1ad
            if (r13 != 0) goto L1ad
            Re.m0 r2 = r1.j()
            java.lang.String r3 = r0.c(r8)
            java.lang.String r0 = r0.b(r9)
            Re.o0 r2 = r2.f17997y
            java.lang.String r4 = "Passing event to registered event handler (FE)"
            r2.c(r4, r3, r0)
            Re.E1 r0 = r1.f17426d
            p283ne.C5538m.h(r0)
            Re.E1 r0 = r1.f17426d
            r6 = r0
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$b r6 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.b) r6
            r6.getClass()
            com.google.android.gms.internal.measurement.u0 r0 = r6.f54216a     // Catch: android.os.RemoteException -> L198
            r1 = r25
            r4 = r7
            r5 = r8
            r3 = r9
            r0.m1(r1, r3, r4, r5)     // Catch: android.os.RemoteException -> L198
            goto L4c8
        L198:
            r0 = move-exception
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1 = r6.f54217b
            Re.R0 r1 = r1.f54212f
            if (r1 == 0) goto L4c8
            Re.m0 r1 = r1.f17600j
            Re.R0.h(r1)
            java.lang.String r2 = "Event interceptor threw exception"
            Re.o0 r1 = r1.f17994j
            r1.a(r0, r2)
            goto L4c8
        L1ad:
            boolean r4 = r12.l()
            if (r4 != 0) goto L1b5
            goto L4c8
        L1b5:
            Re.o4 r4 = r1.e()
            int r4 = r4.n(r8)
            if (r4 == 0) goto L1f1
            Re.m0 r5 = r1.j()
            java.lang.String r0 = r0.c(r8)
            Re.o0 r5 = r5.f17993h
            java.lang.String r6 = "Invalid event name. Event will not be logged (FE)"
            r5.a(r0, r6)
            r1.e()
            java.lang.String r0 = Re.o4.x(r3, r8, r11)
            if (r8 == 0) goto L1db
            int r15 = r8.length()
        L1db:
            r12.t()
            java.lang.String r1 = "_ev"
            r3 = 0
            r26 = r0
            r25 = r1
            r22 = r2
            r23 = r3
            r24 = r4
            r27 = r15
            Re.o4.A(r22, r23, r24, r25, r26, r27)
            return
        L1f1:
            java.lang.String r0 = "_o"
            java.lang.String r2 = "_sn"
            java.lang.String r3 = "_si"
            java.lang.String[] r2 = new java.lang.String[]{r0, r2, r5, r3}
            java.util.List r2 = java.util.Arrays.asList(r2)
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            Re.o4 r3 = r1.e()
            android.os.Bundle r9 = r3.u(r8, r9, r2, r10)
            p283ne.C5538m.h(r9)
            Re.F2 r2 = r1.i()
            Re.D2 r2 = r2.p(r15)
            java.lang.String r10 = "_ae"
            if (r2 == 0) goto L247
            boolean r2 = r10.equals(r8)
            if (r2 == 0) goto L247
            Re.B3 r2 = r1.l()
            Re.H3 r2 = r2.f17193f
            Re.B3 r5 = r2.f17295d
            Re.R0 r5 = r5.f18141a
            se.a r5 = r5.f17572H
            r5.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            r27 = 0
            long r3 = r2.f17293b
            long r3 = r5 - r3
            r2.f17293b = r5
            int r2 = (r3 > r27 ? 1 : (r3 == r27 ? 0 : -1))
            if (r2 <= 0) goto L249
            Re.o4 r2 = r1.e()
            r2.C(r9, r3)
            goto L249
        L247:
            r27 = 0
        L249:
            java.lang.String r2 = "auto"
            boolean r2 = r2.equals(r7)
            java.lang.String r3 = "_ffr"
            if (r2 != 0) goto L2a1
            java.lang.String r2 = "_ssr"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L2a1
            Re.o4 r2 = r1.e()
            java.lang.String r3 = r9.getString(r3)
            int r4 = p384se.g.f75684a
            if (r3 == 0) goto L279
            java.lang.String r4 = r3.trim()
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L272
            goto L279
        L272:
            if (r3 == 0) goto L27a
            java.lang.String r3 = r3.trim()
            goto L27a
        L279:
            r3 = 0
        L27a:
            Re.x0 r4 = r2.d()
            Re.A0 r4 = r4.f18193Y
            java.lang.String r4 = r4.a()
            boolean r4 = java.util.Objects.equals(r3, r4)
            if (r4 == 0) goto L297
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "Not logging duplicate session_start_with_rollout event"
            Re.o0 r0 = r0.f17997y
            r0.b(r1)
            goto L4c8
        L297:
            Re.x0 r2 = r2.d()
            Re.A0 r2 = r2.f18193Y
            r2.b(r3)
            goto L2be
        L2a1:
            boolean r2 = r10.equals(r8)
            if (r2 == 0) goto L2be
            Re.o4 r2 = r1.e()
            Re.x0 r2 = r2.d()
            Re.A0 r2 = r2.f18193Y
            java.lang.String r2 = r2.a()
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L2be
            r9.putString(r3, r2)
        L2be:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r9)
            Re.S<java.lang.Boolean> r3 = Re.I.f17350a1
            Re.j r4 = r12.f17595g
            r5 = 0
            boolean r3 = r4.r(r5, r3)
            if (r3 == 0) goto L2db
            Re.B3 r3 = r1.l()
            r3.g()
            boolean r3 = r3.f17191d
            goto L2e5
        L2db:
            Re.x0 r3 = r1.d()
            Re.w0 r3 = r3.f18190V
            boolean r3 = r3.b()
        L2e5:
            Re.x0 r4 = r1.d()
            Re.y0 r4 = r4.f18187Q
            long r16 = r4.a()
            int r4 = (r16 > r27 ? 1 : (r16 == r27 ? 0 : -1))
            if (r4 <= 0) goto L367
            Re.x0 r4 = r1.d()
            r16 = r11
            r17 = r12
            r11 = r25
            boolean r4 = r4.m(r11)
            if (r4 == 0) goto L35b
            if (r3 == 0) goto L35b
            Re.m0 r3 = r1.j()
            java.lang.String r4 = "Current session is expired, remove the session number, ID, and engagement time"
            Re.o0 r3 = r3.f17987H
            r3.b(r4)
            r14.getClass()
            r4 = r2
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = "_sid"
            r18 = r4
            r4 = 0
            r19 = r5
            java.lang.String r5 = "auto"
            r20 = r13
            r21 = r18
            r18 = r14
            r13 = r27
            r27 = r21
            r1.q(r2, r4, r5, r6)
            r18.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = "_sno"
            r4 = 0
            java.lang.String r5 = "auto"
            r1 = r22
            r1.q(r2, r4, r5, r6)
            r18.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = "_se"
            r4 = 0
            java.lang.String r5 = "auto"
            r1 = r22
            r1.q(r2, r4, r5, r6)
            r6 = r1
            Re.x0 r1 = r6.d()
            Re.y0 r1 = r1.f18188T
            r1.b(r13)
            goto L375
        L35b:
            r6 = r1
            r19 = r5
            r20 = r13
            r18 = r14
        L362:
            r13 = r27
            r27 = r2
            goto L375
        L367:
            r6 = r1
            r19 = r5
            r16 = r11
            r17 = r12
            r20 = r13
            r18 = r14
            r11 = r25
            goto L362
        L375:
            java.lang.String r1 = "extend_session"
            long r1 = r9.getLong(r1, r13)
            r3 = 1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L399
            Re.m0 r1 = r6.j()
            java.lang.String r2 = "EXTEND_SESSION param attached: initiate a new session or extend the current active session"
            Re.o0 r1 = r1.f17987H
            r1.b(r2)
            r13 = r17
            Re.B3 r1 = r13.l
            Re.R0.e(r1)
            Re.J3 r1 = r1.f17192e
            r1.b(r11)
            goto L39b
        L399:
            r13 = r17
        L39b:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Set r2 = r9.keySet()
            r1.<init>(r2)
            java.util.Collections.sort(r1)
            int r2 = r1.size()
            r3 = r15
        L3ac:
            if (r3 >= r2) goto L3f6
            java.lang.Object r4 = r1.get(r3)
            int r3 = r3 + 1
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L3f4
            r6.e()
            java.lang.Object r5 = r9.get(r4)
            boolean r14 = r5 instanceof android.os.Bundle
            if (r14 == 0) goto L3ca
            android.os.Bundle r5 = (android.os.Bundle) r5
            android.os.Bundle[] r5 = new android.os.Bundle[]{r5}
            goto L3ef
        L3ca:
            boolean r14 = r5 instanceof android.os.Parcelable[]
            if (r14 == 0) goto L3da
            android.os.Parcelable[] r5 = (android.os.Parcelable[]) r5
            int r14 = r5.length
            java.lang.Class<android.os.Bundle[]> r15 = android.os.Bundle[].class
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r14, r15)
            android.os.Bundle[] r5 = (android.os.Bundle[]) r5
            goto L3ef
        L3da:
            boolean r14 = r5 instanceof java.util.ArrayList
            if (r14 == 0) goto L3ed
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r14 = r5.size()
            android.os.Bundle[] r14 = new android.os.Bundle[r14]
            java.lang.Object[] r5 = r5.toArray(r14)
            android.os.Bundle[] r5 = (android.os.Bundle[]) r5
            goto L3ef
        L3ed:
            r5 = r19
        L3ef:
            if (r5 == 0) goto L3f4
            r9.putParcelableArray(r4, r5)
        L3f4:
            r15 = 0
            goto L3ac
        L3f6:
            r9 = 0
        L3f7:
            int r1 = r27.size()
            if (r9 >= r1) goto L4a6
            r14 = r27
            java.lang.Object r1 = r14.get(r9)
            android.os.Bundle r1 = (android.os.Bundle) r1
            if (r9 == 0) goto L40a
            java.lang.String r2 = "_ep"
            goto L40b
        L40a:
            r2 = r8
        L40b:
            r1.putString(r0, r7)
            if (r29 == 0) goto L418
            Re.o4 r3 = r6.e()
            android.os.Bundle r1 = r3.t(r1)
        L418:
            r15 = r1
            r1 = r0
            Re.G r0 = new Re.G
            r3 = r1
            r1 = r2
            Re.F r2 = new Re.F
            r2.<init>(r15)
            r4 = r7
            r7 = r3
            r3 = r4
            r4 = r11
            r0.<init>(r1, r2, r3, r4)
            Re.K2 r1 = r13.s()
            r1.getClass()
            r1.g()
            r1.n()
            Re.R0 r2 = r1.f18141a
            Re.e0 r2 = r2.p()
            r2.getClass()
            android.os.Parcel r3 = android.os.Parcel.obtain()
            r4 = 0
            r0.writeToParcel(r3, r4)
            byte[] r4 = r3.marshall()
            r3.recycle()
            int r3 = r4.length
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r3 <= r5) goto L463
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Event is too long for local database. Sending event directly to service"
            Re.o0 r2 = r2.f17992g
            r2.b(r3)
            r4 = 0
        L460:
            r2 = r16
            goto L469
        L463:
            r3 = 0
            boolean r4 = r2.q(r3, r4)
            goto L460
        L469:
            Re.k4 r3 = r1.B(r2)
            Re.h3 r2 = new Re.h3
            r2.<init>(r1, r3, r4, r0)
            r1.t(r2)
            if (r20 != 0) goto L497
            java.util.concurrent.CopyOnWriteArraySet r0 = r6.f17427e
            java.util.Iterator r11 = r0.iterator()
        L47d:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L497
            java.lang.Object r0 = r11.next()
            Re.H1 r0 = (Re.H1) r0
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>(r15)
            r4 = r23
            r1 = r25
            r5 = r8
            r0.a(r1, r3, r4, r5)
            goto L47d
        L497:
            r16 = 1
            int r9 = r9 + 1
            r11 = r25
            r0 = r7
            r27 = r14
            r16 = 1
            r7 = r23
            goto L3f7
        L4a6:
            Re.F2 r0 = r6.i()
            r3 = 0
            Re.D2 r0 = r0.p(r3)
            if (r0 == 0) goto L4c8
            boolean r0 = r10.equals(r8)
            if (r0 == 0) goto L4c8
            Re.B3 r0 = r6.l()
            r18.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            Re.H3 r0 = r0.f17193f
            r3 = 1
            r0.a(r1, r3, r3)
        L4c8:
            return
    }

    public final void z(java.lang.String r5, java.lang.String r6, android.os.Bundle r7) {
            r4 = this;
            Re.R0 r0 = r4.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            p283ne.C5538m.e(r5)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "name"
            r2.putString(r3, r5)
            java.lang.String r5 = "creation_timestamp"
            r2.putLong(r5, r0)
            if (r6 == 0) goto L29
            java.lang.String r5 = "expired_event_name"
            r2.putString(r5, r6)
            java.lang.String r5 = "expired_event_params"
            r2.putBundle(r5, r7)
        L29:
            Re.O0 r5 = r4.k()
            Re.k2 r6 = new Re.k2
            r6.<init>(r4, r2)
            r5.r(r6)
            return
    }
}
