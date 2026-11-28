package p515z9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p515z9.b f87289a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static z9.b.a[] f87290b;

    /* JADX INFO: compiled from: MusicApp */
    @p044bk.h
    public static final class a {
        public static final z9.b.a.C0922b Companion = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f87291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f87292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gj.n f87293c;

        /* JADX INFO: renamed from: z9.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p020ai.InterfaceC2824d
        public /* synthetic */ class C0921a implements fk.C<z9.b.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final z9.b.a.C0921a f87294a = null;
            private static final p088dk.e descriptor = null;

            static {
                    z9.b$a$a r0 = new z9.b$a$a
                    r0.<init>()
                    z9.b.a.C0921a.f87294a = r0
                    fk.b0 r1 = new fk.b0
                    java.lang.String r2 = "com.apple.android.music.mediaapi.others.MediaApiUrlUtil.MediaApiRegex"
                    r3 = 2
                    r1.<init>(r2, r0, r3)
                    java.lang.String r0 = "feature"
                    r2 = 1
                    r1.j(r0, r2)
                    java.lang.String r0 = "pattern"
                    r1.j(r0, r2)
                    z9.b.a.C0921a.descriptor = r1
                    return
            }

            @Override // fk.C
            public final p044bk.c<?>[] childSerializers() {
                    r3 = this;
                    fk.o0 r3 = fk.o0.f58340a
                    bk.c r0 = p066ck.a.b(r3)
                    bk.c r3 = p066ck.a.b(r3)
                    r1 = 2
                    bk.c[] r1 = new p044bk.c[r1]
                    r2 = 0
                    r1[r2] = r0
                    r0 = 1
                    r1[r0] = r3
                    return r1
            }

            @Override // p044bk.b
            public final java.lang.Object deserialize(ek.c r9) {
                    r8 = this;
                    java.lang.String r8 = "decoder"
                    kotlin.jvm.internal.l.g(r9, r8)
                    dk.e r8 = z9.b.a.C0921a.descriptor
                    ek.a r9 = r9.e(r8)
                    r0 = 1
                    r1 = 0
                    r2 = 0
                    r4 = r0
                    r5 = r1
                    r3 = r2
                L11:
                    if (r4 == 0) goto L3c
                    int r6 = r9.v0(r8)
                    r7 = -1
                    if (r6 == r7) goto L3a
                    if (r6 == 0) goto L2f
                    if (r6 != r0) goto L29
                    fk.o0 r6 = fk.o0.f58340a
                    java.lang.Object r3 = r9.z0(r8, r0, r6, r3)
                    java.lang.String r3 = (java.lang.String) r3
                    r5 = r5 | 2
                    goto L11
                L29:
                    bk.k r8 = new bk.k
                    r8.<init>(r6)
                    throw r8
                L2f:
                    fk.o0 r6 = fk.o0.f58340a
                    java.lang.Object r2 = r9.z0(r8, r1, r6, r2)
                    java.lang.String r2 = (java.lang.String) r2
                    r5 = r5 | 1
                    goto L11
                L3a:
                    r4 = r1
                    goto L11
                L3c:
                    r9.c(r8)
                    z9.b$a r8 = new z9.b$a
                    r8.<init>(r5, r2, r3)
                    return r8
            }

            @Override // p044bk.j, p044bk.b
            public final p088dk.e getDescriptor() {
                    r0 = this;
                    dk.e r0 = z9.b.a.C0921a.descriptor
                    return r0
            }

            @Override // p044bk.j
            public final void serialize(ek.d r4, java.lang.Object r5) {
                    r3 = this;
                    z9.b$a r5 = (z9.b.a) r5
                    java.lang.String r3 = "encoder"
                    kotlin.jvm.internal.l.g(r4, r3)
                    java.lang.String r3 = "value"
                    kotlin.jvm.internal.l.g(r5, r3)
                    dk.e r3 = z9.b.a.C0921a.descriptor
                    ek.b r4 = r4.mo562e(r3)
                    z9.b$a$b r0 = z9.b.a.Companion
                    boolean r0 = r4.u0(r3)
                    java.lang.String r1 = r5.f87291a
                    if (r0 == 0) goto L1d
                    goto L1f
                L1d:
                    if (r1 == 0) goto L25
                L1f:
                    fk.o0 r0 = fk.o0.f58340a
                    r2 = 0
                    r4.Z(r3, r2, r0, r1)
                L25:
                    boolean r0 = r4.u0(r3)
                    java.lang.String r5 = r5.f87292b
                    if (r0 == 0) goto L2e
                    goto L30
                L2e:
                    if (r5 == 0) goto L36
                L30:
                    fk.o0 r0 = fk.o0.f58340a
                    r1 = 1
                    r4.Z(r3, r1, r0, r5)
                L36:
                    r4.c(r3)
                    return
            }
        }

        /* JADX INFO: renamed from: z9.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0922b {
            public C0922b() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<z9.b.a> serializer() {
                    r0 = this;
                    z9.b$a$a r0 = z9.b.a.C0921a.f87294a
                    return r0
            }
        }

        static {
                z9.b$a$b r0 = new z9.b$a$b
                r0.<init>()
                z9.b.a.Companion = r0
                return
        }

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f87291a = r0
                r1.f87292b = r0
                r1.f87293c = r0
                return
        }

        public /* synthetic */ a(int r3, java.lang.String r4, java.lang.String r5) {
                r2 = this;
                r2.<init>()
                r0 = r3 & 1
                r1 = 0
                if (r0 != 0) goto Lb
                r2.f87291a = r1
                goto Ld
            Lb:
                r2.f87291a = r4
            Ld:
                r3 = r3 & 2
                if (r3 != 0) goto L14
                r2.f87292b = r1
                goto L16
            L14:
                r2.f87292b = r5
            L16:
                r2.f87293c = r1
                java.lang.String r3 = r2.f87292b
                if (r3 == 0) goto L2c
                int r3 = r3.length()
                if (r3 != 0) goto L23
                goto L2c
            L23:
                Gj.n r3 = new Gj.n     // Catch: java.lang.Exception -> L2c
                java.lang.String r4 = r2.f87292b     // Catch: java.lang.Exception -> L2c
                r3.<init>(r4)     // Catch: java.lang.Exception -> L2c
                r2.f87293c = r3     // Catch: java.lang.Exception -> L2c
            L2c:
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof z9.b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                z9.b$a r5 = (z9.b.a) r5
                java.lang.String r1 = r5.f87291a
                java.lang.String r3 = r4.f87291a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f87292b
                java.lang.String r3 = r5.f87292b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                Gj.n r4 = r4.f87293c
                Gj.n r5 = r5.f87293c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f87291a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r3.f87292b
                if (r2 != 0) goto L13
                r2 = r0
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r1 = r1 + r2
                int r1 = r1 * 31
                Gj.n r3 = r3.f87293c
                if (r3 != 0) goto L1f
                goto L23
            L1f:
                int r0 = r3.hashCode()
            L23:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                Gj.n r0 = r3.f87293c
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "MediaApiRegex(feature="
                r1.<init>(r2)
                java.lang.String r2 = r3.f87291a
                r1.append(r2)
                java.lang.String r2 = ", pattern="
                r1.append(r2)
                java.lang.String r3 = r3.f87292b
                r1.append(r3)
                java.lang.String r3 = ", regex="
                r1.append(r3)
                r1.append(r0)
                java.lang.String r3 = ")"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }
    }

    /* JADX INFO: renamed from: z9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0923b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f87295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f87296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f87297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f87298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f87299e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f87300f;

        public C0923b() {
                r7 = this;
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r0 = r7
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        public C0923b(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
                r0 = this;
                r0.<init>()
                r0.f87295a = r1
                r0.f87296b = r2
                r0.f87297c = r3
                r0.f87298d = r4
                r0.f87299e = r5
                r0.f87300f = r6
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p515z9.b.C0923b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                z9.b$b r5 = (p515z9.b.C0923b) r5
                java.lang.String r1 = r5.f87295a
                java.lang.String r3 = r4.f87295a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f87296b
                java.lang.String r3 = r5.f87296b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f87297c
                java.lang.String r3 = r5.f87297c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r4.f87298d
                java.lang.String r3 = r5.f87298d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                java.lang.String r1 = r4.f87299e
                java.lang.String r3 = r5.f87299e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                java.lang.String r4 = r4.f87300f
                java.lang.String r5 = r5.f87300f
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L4e
                return r2
            L4e:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f87295a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r3.f87296b
                if (r2 != 0) goto L13
                r2 = r0
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r2 = r3.f87297c
                if (r2 != 0) goto L20
                r2 = r0
                goto L24
            L20:
                int r2 = r2.hashCode()
            L24:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r2 = r3.f87298d
                if (r2 != 0) goto L2d
                r2 = r0
                goto L31
            L2d:
                int r2 = r2.hashCode()
            L31:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r2 = r3.f87299e
                if (r2 != 0) goto L3a
                r2 = r0
                goto L3e
            L3a:
                int r2 = r2.hashCode()
            L3e:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r3 = r3.f87300f
                if (r3 != 0) goto L46
                goto L4a
            L46:
                int r0 = r3.hashCode()
            L4a:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MediaApiUrlData(featureName="
                r0.<init>(r1)
                java.lang.String r1 = r2.f87295a
                r0.append(r1)
                java.lang.String r1 = ", id="
                r0.append(r1)
                java.lang.String r1 = r2.f87296b
                r0.append(r1)
                java.lang.String r1 = ", countryCode="
                r0.append(r1)
                java.lang.String r1 = r2.f87297c
                r0.append(r1)
                java.lang.String r1 = ", genre="
                r0.append(r1)
                java.lang.String r1 = r2.f87298d
                r0.append(r1)
                java.lang.String r1 = ", trackId="
                r0.append(r1)
                java.lang.String r1 = r2.f87299e
                r0.append(r1)
                java.lang.String r1 = ", chartId="
                r0.append(r1)
                java.lang.String r2 = r2.f87300f
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    static {
            z9.b r0 = new z9.b
            r0.<init>()
            p515z9.b.f87289a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<z9.b> r1 = p515z9.b.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String b(java.lang.String r0, Gj.k.b r1) {
            Gj.h r0 = r1.v(r0)     // Catch: java.lang.Exception -> L9
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.f5553a     // Catch: java.lang.Exception -> L9
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final java.io.Serializable a(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p515z9.c
            if (r0 == 0) goto L13
            r0 = r6
            z9.c r0 = (p515z9.c) r0
            int r1 = r0.f87303c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87303c = r1
            goto L18
        L13:
            z9.c r0 = new z9.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.f87301a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f87303c
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            p020ai.r.b(r5)
            goto L60
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r5)
            z9.b$a[] r5 = p515z9.b.f87290b
            if (r5 != 0) goto La4
            com.apple.android.music.storeapi.model.BagConfig r5 = H.C1151a.b()
            if (r5 == 0) goto L47
            java.lang.String r1 = "url-regex-map"
            java.lang.Object r5 = J3.C1358q.a(r5, r1, r3)
            java.lang.String r5 = (java.lang.String) r5
            goto L48
        L47:
            r5 = 0
        L48:
            if (r5 == 0) goto La4
            int r1 = r5.length()
            if (r1 != 0) goto L51
            goto La4
        L51:
            w9.a r1 = E.a.h()
            r0.f87303c = r2
            w9.Q r1 = (p455w9.Q) r1
            java.lang.Object r5 = r1.K0(r5, r0)
            if (r5 != r6) goto L60
            return r6
        L60:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto La4
            int r6 = r5.length()
            if (r6 != 0) goto L6b
            goto La4
        L6b:
            gk.r r6 = p474x9.C6790d1.a.f83405a
            r6.getClass()
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<z9.b$a> r2 = z9.b.a.class
            vi.d r1 = r1.b(r2)
            z9.b$a$b r2 = z9.b.a.Companion
            bk.c r2 = r2.serializer()
            r0.<init>(r1, r2)
            java.lang.Object r5 = r6.b(r0, r5)
            z9.b$a[] r5 = (z9.b.a[]) r5
            p515z9.b.f87290b = r5
            if (r5 == 0) goto La4
            int r6 = r5.length
            r0 = 0
        L8f:
            if (r0 >= r6) goto La4
            r1 = r5[r0]
            java.lang.String r2 = r1.f87291a
            Gj.n r2 = new Gj.n
            java.lang.String r4 = r1.f87292b
            if (r4 != 0) goto L9c
            r4 = r3
        L9c:
            r2.<init>(r4)
            r1.f87293c = r2
            int r0 = r0 + 1
            goto L8f
        La4:
            z9.b$a[] r5 = p515z9.b.f87290b
            return r5
    }

    public final java.lang.Object c(java.lang.String r12, p150gi.c r13) {
            r11 = this;
            boolean r0 = r13 instanceof p515z9.d
            if (r0 == 0) goto L13
            r0 = r13
            z9.d r0 = (p515z9.d) r0
            int r1 = r0.f87307d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87307d = r1
            goto L18
        L13:
            z9.d r0 = new z9.d
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f87305b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f87307d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.String r12 = r0.f87304a
            p020ai.r.b(r13)
            goto L3f
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            p020ai.r.b(r13)
            r0.f87304a = r12
            r0.f87307d = r3
            java.io.Serializable r13 = r11.a(r0)
            if (r13 != r1) goto L3f
            return r1
        L3f:
            z9.b$a[] r13 = (z9.b.a[]) r13
            r11 = 0
            if (r13 == 0) goto L8c
            int r0 = r13.length
            r1 = 0
        L46:
            if (r1 >= r0) goto L8c
            r2 = r13[r1]
            Gj.n r3 = r2.f87293c
            if (r3 == 0) goto L57
            Gj.k r3 = r3.b(r12)
            if (r3 == 0) goto L57
            Gj.k$b r3 = r3.f5557c
            goto L58
        L57:
            r3 = r11
        L58:
            if (r3 == 0) goto L85
            z9.b$b r4 = new z9.b$b
            z9.b r5 = p515z9.b.f87289a
            r5.getClass()
            java.lang.String r5 = "id"
            java.lang.String r6 = b(r5, r3)
            java.lang.String r5 = "cc"
            java.lang.String r7 = b(r5, r3)
            java.lang.String r5 = "genre"
            java.lang.String r8 = b(r5, r3)
            java.lang.String r5 = "trackId"
            java.lang.String r9 = b(r5, r3)
            java.lang.String r5 = "chartId"
            java.lang.String r10 = b(r5, r3)
            java.lang.String r5 = r2.f87291a
            r4.<init>(r5, r6, r7, r8, r9, r10)
            goto L86
        L85:
            r4 = r11
        L86:
            if (r4 != 0) goto L8b
            int r1 = r1 + 1
            goto L46
        L8b:
            return r4
        L8c:
            return r11
    }
}
