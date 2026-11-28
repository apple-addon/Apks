package p423ue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static android.content.Context f76874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.Boolean f76875c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76876a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f76876a = r1
            r0.<init>()
            return
    }

    public static final void b(N8.d r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 133446276(0x7f43a84, float:3.6747432E-34)
            z0.q r7 = r11.i(r0)
            boolean r11 = r7.C(r10)
            r0 = 2
            if (r11 == 0) goto L10
            r11 = 4
            goto L11
        L10:
            r11 = r0
        L11:
            r11 = r11 | r12
            r1 = r11 & 3
            if (r1 != r0) goto L22
            boolean r0 = r7.j()
            if (r0 != 0) goto L1d
            goto L22
        L1d:
            r7.I()
            r1 = r10
            goto L70
        L22:
            r0 = 407573934(0x184b15ae, float:2.624808E-24)
            r7.P(r0)
            java.lang.Object r0 = r7.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L39
            Vb.O r0 = new Vb.O
            r2 = 6
            r0.<init>(r2)
            r7.t(r0)
        L39:
            r4 = r0
            oi.a r4 = (p308oi.a) r4
            r0 = 0
            r7.Y(r0)
            r2 = 407575797(0x184b1cf5, float:2.6251755E-24)
            r7.P(r2)
            boolean r2 = r7.C(r10)
            java.lang.Object r3 = r7.A()
            if (r2 != 0) goto L52
            if (r3 != r1) goto L5c
        L52:
            I.A0 r3 = new I.A0
            r1 = 15
            r3.<init>(r10, r1)
            r7.t(r3)
        L5c:
            r5 = r3
            oi.a r5 = (p308oi.a) r5
            r7.Y(r0)
            r11 = r11 & 14
            r8 = r11 | 3504(0xdb0, float:4.91E-42)
            r3 = 0
            r6 = 0
            java.lang.String r2 = "OpenInAppleClassical"
            r9 = 32
            r1 = r10
            G.b.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L70:
            z0.S0 r10 = r7.a0()
            if (r10 == 0) goto L7e
            com.apple.android.music.commerce.fragments.Z r11 = new com.apple.android.music.commerce.fragments.Z
            r0 = 3
            r11.<init>(r12, r0, r1)
            r10.f85921d = r11
        L7e:
            return
    }

    public static final void c(int r3, int r4) {
            if (r3 < 0) goto L5
            if (r3 >= r4) goto L5
            return
        L5:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r3 = J3.r.d(r3, r4, r1, r2)
            r0.<init>(r3)
            throw r0
    }

    public static void d(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static final void e(int r3, int r4) {
            if (r3 < 0) goto L5
            if (r3 > r4) goto L5
            return
        L5:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r3 = J3.r.d(r3, r4, r1, r2)
            r0.<init>(r3)
            throw r0
    }

    public static final void f(int r4, int r5, int r6) {
            java.lang.String r0 = "fromIndex: "
            if (r4 < 0) goto L15
            if (r5 > r6) goto L15
            if (r4 > r5) goto L9
            return
        L9:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r1 = " > toIndex: "
            java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
            r6.<init>(r4)
            throw r6
        L15:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = ", toIndex: "
            java.lang.String r3 = ", size: "
            java.lang.StringBuilder r4 = A.e.d(r0, r4, r2, r5, r3)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
    }

    public static final void g(p295o5.a r4) {
            ci.b r0 = Bd.c.i()
            java.lang.String r1 = "SELECT name FROM sqlite_master WHERE type = 'trigger'"
            o5.c r1 = r4.J0(r1)
        La:
            boolean r2 = r1.H0()     // Catch: java.lang.Throwable -> L19
            r3 = 0
            if (r2 == 0) goto L1b
            java.lang.String r2 = r1.y0(r3)     // Catch: java.lang.Throwable -> L19
            r0.add(r2)     // Catch: java.lang.Throwable -> L19
            goto La
        L19:
            r4 = move-exception
            goto L4a
        L1b:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19
            r1.close()
            ci.b r0 = Bd.c.d(r0)
            java.util.ListIterator r0 = r0.listIterator(r3)
        L28:
            r1 = r0
            ci.b$b r1 = (p064ci.b.C0454b) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L49
            java.lang.Object r1 = r1.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "room_fts_content_sync_"
            boolean r2 = Gj.w.E(r1, r2, r3)
            if (r2 == 0) goto L28
            java.lang.String r2 = "DROP TRIGGER IF EXISTS "
            java.lang.String r1 = r2.concat(r1)
            H1.a.j(r1, r4)
            goto L28
        L49:
            return
        L4a:
            throw r4     // Catch: java.lang.Throwable -> L4b
        L4b:
            r0 = move-exception
            N5.b0.b(r1, r4)
            throw r0
    }

    public static final p108ei.e h(androidx.room.w r1, boolean r2, p150gi.c r3) {
            boolean r0 = r1.inCompatibilityMode$room_runtime_release()
            if (r0 == 0) goto L1e
            ei.e r3 = r3.getContext()
            androidx.room.D$a r0 = androidx.room.D.f33617a
            ei.e$a r3 = r3.get(r0)
            androidx.room.D r3 = (androidx.room.D) r3
            if (r2 == 0) goto L19
            ei.e r1 = r1.getTransactionContext$room_runtime_release()
            return r1
        L19:
            ei.e r1 = r1.getQueryContext()
            return r1
        L1e:
            Nj.G r1 = r1.getCoroutineScope()
            ei.e r1 = r1.getCoroutineContext()
            return r1
    }

    public static synchronized boolean i(android.content.Context r3) {
            java.lang.Class<ue.a> r0 = p423ue.a.class
            monitor-enter(r0)
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L18
            android.content.Context r1 = p423ue.a.f76874b     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L1a
            java.lang.Boolean r2 = p423ue.a.f76875c     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto L1a
            if (r1 == r3) goto L12
            goto L1a
        L12:
            boolean r3 = r2.booleanValue()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            return r3
        L18:
            r3 = move-exception
            goto L33
        L1a:
            r1 = 0
            p423ue.a.f76875c = r1     // Catch: java.lang.Throwable -> L18
            android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: java.lang.Throwable -> L18
            boolean r1 = r1.isInstantApp()     // Catch: java.lang.Throwable -> L18
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L18
            p423ue.a.f76875c = r1     // Catch: java.lang.Throwable -> L18
            p423ue.a.f76874b = r3     // Catch: java.lang.Throwable -> L18
            boolean r3 = r1.booleanValue()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            return r3
        L33:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r3
    }

    public static final java.lang.Object j(androidx.room.w r7, boolean r8, boolean r9, p308oi.l r10) {
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r7, r0)
            r7.assertNotMainThread()
            r7.assertNotSuspendingTransaction()
            j5.a r1 = new j5.a
            r3 = 0
            r2 = r7
            r5 = r8
            r6 = r9
            r4 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r7 = p116f5.o.a(r1)
            return r7
    }

    public static final java.lang.Object k(androidx.room.w r13, kotlin.coroutines.Continuation r14, p308oi.l r15, boolean r16, boolean r17) {
            boolean r0 = r14 instanceof p197j5.c
            if (r0 == 0) goto L14
            r0 = r14
            j5.c r0 = (p197j5.c) r0
            int r1 = r0.f60181f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f60181f = r1
        L12:
            r14 = r0
            goto L1a
        L14:
            j5.c r0 = new j5.c
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r0 = r14.f60180e
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f60181f
            r2 = 3
            r3 = 2
            r7 = 1
            if (r1 == 0) goto L4b
            if (r1 == r7) goto L47
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            p020ai.r.b(r0)
            return r0
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            boolean r13 = r14.f60179d
            boolean r1 = r14.f60178c
            oi.l r3 = r14.f60177b
            androidx.room.w r4 = r14.f60176a
            p020ai.r.b(r0)
            r12 = r13
            r11 = r1
            r10 = r3
            r8 = r4
            goto L90
        L47:
            p020ai.r.b(r0)
            return r0
        L4b:
            p020ai.r.b(r0)
            boolean r0 = r13.inCompatibilityMode$room_runtime_release()
            if (r0 == 0) goto L76
            boolean r0 = r13.isOpenInternal()
            if (r0 == 0) goto L76
            boolean r0 = r13.inTransaction()
            if (r0 == 0) goto L76
            j5.d r0 = new j5.d
            r2 = 0
            r1 = r13
            r3 = r15
            r5 = r16
            r4 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r14.f60181f = r7
            java.lang.Object r13 = r13.useConnection$room_runtime_release(r5, r0, r14)
            if (r13 != r6) goto L75
            goto La5
        L75:
            return r13
        L76:
            r5 = r16
            r4 = r17
            r14.f60176a = r13
            r14.f60177b = r15
            r14.f60178c = r5
            r14.f60179d = r4
            r14.f60181f = r3
            ei.e r3 = h(r13, r4, r14)
            if (r3 != r6) goto L8b
            goto La5
        L8b:
            r8 = r13
            r10 = r15
            r0 = r3
            r12 = r4
            r11 = r5
        L90:
            ei.e r0 = (p108ei.e) r0
            j5.b r7 = new j5.b
            r9 = 0
            r7.<init>(r8, r9, r10, r11, r12)
            r13 = 0
            r14.f60176a = r13
            r14.f60177b = r13
            r14.f60181f = r2
            java.lang.Object r13 = Nj.C1699g.f(r0, r7, r14)
            if (r13 != r6) goto La6
        La5:
            return r6
        La6:
            return r13
    }

    public static final Sb.C2214i5 l(com.apple.android.music.mediaapi.models.MediaEntity r7, int r8, p506z0.InterfaceC6988n r9, int r10, int r11) {
            r0 = 615523627(0x24b0252b, float:7.63908E-17)
            r9.P(r0)
            r0 = r11 & 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            r11 = r11 & 4
            r3 = 100
            if (r11 == 0) goto L16
            r8 = r3
        L16:
            r11 = -544968758(0xffffffffdf846fca, float:-1.9086136E19)
            r9.P(r11)
            java.lang.Object r11 = r9.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r4) goto L31
            Sb.i5 r11 = new Sb.i5
            r11.<init>()
            if (r8 == r3) goto L2e
            r11.l(r8, r2)
        L2e:
            r9.t(r11)
        L31:
            Sb.i5 r11 = (Sb.C2214i5) r11
            r9.J()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r3 = -544964862(0xffffffffdf847f02, float:-1.9094704E19)
            r9.P(r3)
            java.lang.Object r3 = r9.A()
            if (r3 != r4) goto L4d
            Sb.p5 r3 = new Sb.p5
            r5 = 0
            r3.<init>(r11, r5)
            r9.t(r3)
        L4d:
            oi.l r3 = (p308oi.l) r3
            r9.J()
            p506z0.V.c(r8, r3, r9)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            r3 = -544960612(0xffffffffdf848f9c, float:-1.910405E19)
            r9.P(r3)
            boolean r3 = r9.C(r7)
            r5 = r10 & 112(0x70, float:1.57E-43)
            r5 = r5 ^ 48
            r6 = 32
            if (r5 <= r6) goto L71
            boolean r5 = r9.c(r0)
            if (r5 != 0) goto L77
        L71:
            r10 = r10 & 48
            if (r10 != r6) goto L76
            goto L77
        L76:
            r1 = r2
        L77:
            r10 = r3 | r1
            java.lang.Object r1 = r9.A()
            if (r10 != 0) goto L81
            if (r1 != r4) goto L89
        L81:
            Sb.q5 r1 = new Sb.q5
            r1.<init>(r11, r7, r0)
            r9.t(r1)
        L89:
            oi.l r1 = (p308oi.l) r1
            r9.J()
            p506z0.V.a(r7, r8, r1, r9)
            r9.J()
            return r11
    }

    public static com.google.android.gms.internal.measurement.C4601g m(com.google.android.gms.internal.measurement.C4601g r7, com.google.android.gms.internal.measurement.C4646m2 r8, com.google.android.gms.internal.measurement.r r9, java.lang.Boolean r10, java.lang.Boolean r11) {
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            java.util.Iterator r1 = r7.H()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L5c
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            boolean r3 = r7.F(r2)
            if (r3 == 0) goto L9
            com.google.android.gms.internal.measurement.q r3 = r7.u(r2)
            com.google.android.gms.internal.measurement.j r4 = new com.google.android.gms.internal.measurement.j
            double r5 = (double) r2
            java.lang.Double r5 = java.lang.Double.valueOf(r5)
            r4.<init>(r5)
            r5 = 3
            com.google.android.gms.internal.measurement.q[] r5 = new com.google.android.gms.internal.measurement.InterfaceC4671q[r5]
            r6 = 0
            r5[r6] = r3
            r3 = 1
            r5[r3] = r4
            r3 = 2
            r5[r3] = r7
            java.util.List r3 = java.util.Arrays.asList(r5)
            com.google.android.gms.internal.measurement.q r3 = r9.a(r8, r3)
            java.lang.Boolean r4 = r3.f()
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L4c
            goto L5c
        L4c:
            if (r11 == 0) goto L58
            java.lang.Boolean r4 = r3.f()
            boolean r4 = r4.equals(r11)
            if (r4 == 0) goto L9
        L58:
            r0.E(r2, r3)
            goto L9
        L5c:
            return r0
    }

    public static com.google.android.gms.internal.measurement.InterfaceC4671q n(com.google.android.gms.internal.measurement.C4601g r10, com.google.android.gms.internal.measurement.C4646m2 r11, java.util.ArrayList r12, boolean r13) {
            java.lang.String r0 = "reduce"
            r1 = 1
            com.google.android.gms.internal.measurement.C4735z1.j(r1, r0, r12)
            r2 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r2, r0, r12)
            r0 = 0
            java.lang.Object r3 = r12.get(r0)
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r4 = r11.f53817b
            com.google.android.gms.internal.measurement.q r3 = r4.a(r11, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            if (r4 == 0) goto La3
            int r4 = r12.size()
            if (r4 != r2) goto L3a
            java.lang.Object r12 = r12.get(r1)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r4 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r4.a(r11, r12)
            boolean r4 = r12 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r4 != 0) goto L32
            goto L41
        L32:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Failed to parse initial value"
            r10.<init>(r11)
            throw r10
        L3a:
            int r12 = r10.A()
            if (r12 == 0) goto L9b
            r12 = 0
        L41:
            com.google.android.gms.internal.measurement.m r3 = (com.google.android.gms.internal.measurement.AbstractC4643m) r3
            int r4 = r10.A()
            if (r13 == 0) goto L4b
            r5 = r0
            goto L4d
        L4b:
            int r5 = r4 + (-1)
        L4d:
            if (r13 == 0) goto L51
            int r4 = r4 - r1
            goto L52
        L51:
            r4 = r0
        L52:
            if (r13 == 0) goto L56
            r13 = r1
            goto L57
        L56:
            r13 = -1
        L57:
            if (r12 != 0) goto L5e
            com.google.android.gms.internal.measurement.q r12 = r10.u(r5)
            goto L98
        L5e:
            int r6 = r4 - r5
            int r6 = r6 * r13
            if (r6 < 0) goto L9a
            boolean r6 = r10.F(r5)
            if (r6 == 0) goto L98
            com.google.android.gms.internal.measurement.q r6 = r10.u(r5)
            com.google.android.gms.internal.measurement.j r7 = new com.google.android.gms.internal.measurement.j
            double r8 = (double) r5
            java.lang.Double r8 = java.lang.Double.valueOf(r8)
            r7.<init>(r8)
            r8 = 4
            com.google.android.gms.internal.measurement.q[] r8 = new com.google.android.gms.internal.measurement.InterfaceC4671q[r8]
            r8[r0] = r12
            r8[r1] = r6
            r8[r2] = r7
            r12 = 3
            r8[r12] = r10
            java.util.List r12 = java.util.Arrays.asList(r8)
            com.google.android.gms.internal.measurement.q r12 = r3.a(r11, r12)
            boolean r6 = r12 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r6 != 0) goto L90
            goto L98
        L90:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Reduce operation failed"
            r10.<init>(r11)
            throw r10
        L98:
            int r5 = r5 + r13
            goto L5e
        L9a:
            return r12
        L9b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Empty array with no initial value error"
            r10.<init>(r11)
            throw r10
        La3:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Callback should be a method"
            r10.<init>(r11)
            throw r10
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f76876a
            switch(r2) {
                case 2: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.S()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            java.lang.String r2 = r2.M()
            return r2
    }
}
