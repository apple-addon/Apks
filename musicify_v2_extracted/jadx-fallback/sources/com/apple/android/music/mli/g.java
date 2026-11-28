package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class g {
    public static final com.apple.android.music.mli.g.b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.mli.g.c f45493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f45494b;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<com.apple.android.music.mli.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.mli.g.a f45495a = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.mli.g$a r0 = new com.apple.android.music.mli.g$a
                r0.<init>()
                com.apple.android.music.mli.g.a.f45495a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.mli.MLIResponsePayload"
                r3 = 2
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "response"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "replyIdentifier"
                r1.j(r0, r2)
                com.apple.android.music.mli.g.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r3 = this;
                com.apple.android.music.mli.g$c$a r3 = com.apple.android.music.mli.g.c.a.f45499a
                bk.c r3 = p066ck.a.b(r3)
                fk.o0 r0 = fk.o0.f58340a
                bk.c r0 = p066ck.a.b(r0)
                r1 = 2
                bk.c[] r1 = new p044bk.c[r1]
                r2 = 0
                r1[r2] = r3
                r3 = 1
                r1[r3] = r0
                return r1
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r10) {
                r9 = this;
                java.lang.String r9 = "decoder"
                kotlin.jvm.internal.l.g(r10, r9)
                dk.e r9 = com.apple.android.music.mli.g.a.descriptor
                ek.a r10 = r10.e(r9)
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = r0
                r4 = r1
                r5 = r2
                r6 = r5
            L12:
                if (r3 == 0) goto L3d
                int r7 = r10.v0(r9)
                r8 = -1
                if (r7 == r8) goto L3b
                if (r7 == 0) goto L30
                if (r7 != r0) goto L2a
                fk.o0 r7 = fk.o0.f58340a
                java.lang.Object r6 = r10.z0(r9, r0, r7, r6)
                java.lang.String r6 = (java.lang.String) r6
                r4 = r4 | 2
                goto L12
            L2a:
                bk.k r9 = new bk.k
                r9.<init>(r7)
                throw r9
            L30:
                com.apple.android.music.mli.g$c$a r7 = com.apple.android.music.mli.g.c.a.f45499a
                java.lang.Object r5 = r10.z0(r9, r1, r7, r5)
                com.apple.android.music.mli.g$c r5 = (com.apple.android.music.mli.g.c) r5
                r4 = r4 | 1
                goto L12
            L3b:
                r3 = r1
                goto L12
            L3d:
                r10.c(r9)
                com.apple.android.music.mli.g r9 = new com.apple.android.music.mli.g
                r9.<init>()
                r10 = r4 & 1
                if (r10 != 0) goto L4c
                r9.f45493a = r2
                goto L4e
            L4c:
                r9.f45493a = r5
            L4e:
                r10 = r4 & 2
                if (r10 != 0) goto L55
                r9.f45494b = r2
                return r9
            L55:
                r9.f45494b = r6
                return r9
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.mli.g.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                com.apple.android.music.mli.g r5 = (com.apple.android.music.mli.g) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = com.apple.android.music.mli.g.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                com.apple.android.music.mli.g$b r0 = com.apple.android.music.mli.g.Companion
                boolean r0 = r4.u0(r3)
                if (r0 == 0) goto L1b
                goto L1f
            L1b:
                com.apple.android.music.mli.g$c r0 = r5.f45493a
                if (r0 == 0) goto L27
            L1f:
                com.apple.android.music.mli.g$c$a r0 = com.apple.android.music.mli.g.c.a.f45499a
                com.apple.android.music.mli.g$c r1 = r5.f45493a
                r2 = 0
                r4.Z(r3, r2, r0, r1)
            L27:
                boolean r0 = r4.u0(r3)
                if (r0 == 0) goto L2e
                goto L32
            L2e:
                java.lang.String r0 = r5.f45494b
                if (r0 == 0) goto L3a
            L32:
                fk.o0 r0 = fk.o0.f58340a
                java.lang.String r5 = r5.f45494b
                r1 = 1
                r4.Z(r3, r1, r0, r5)
            L3a:
                r4.c(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mli.g> serializer() {
                r0 = this;
                com.apple.android.music.mli.g$a r0 = com.apple.android.music.mli.g.a.f45495a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p044bk.h
    public static final class c {
        public static final com.apple.android.music.mli.g.c.b Companion = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f45496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f45497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f45498c;

        /* JADX INFO: compiled from: MusicApp */
        @p020ai.InterfaceC2824d
        public /* synthetic */ class a implements fk.C<com.apple.android.music.mli.g.c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.mli.g.c.a f45499a = null;
            private static final p088dk.e descriptor = null;

            static {
                    com.apple.android.music.mli.g$c$a r0 = new com.apple.android.music.mli.g$c$a
                    r0.<init>()
                    com.apple.android.music.mli.g.c.a.f45499a = r0
                    fk.b0 r1 = new fk.b0
                    java.lang.String r2 = "com.apple.android.music.mli.MLIResponsePayload.Response"
                    r3 = 3
                    r1.<init>(r2, r0, r3)
                    java.lang.String r0 = "authorizationCode"
                    r2 = 1
                    r1.j(r0, r2)
                    java.lang.String r0 = "state"
                    r1.j(r0, r2)
                    java.lang.String r0 = "params"
                    r1.j(r0, r2)
                    com.apple.android.music.mli.g.c.a.descriptor = r1
                    return
            }

            @Override // fk.C
            public final p044bk.c<?>[] childSerializers() {
                    r4 = this;
                    fk.o0 r4 = fk.o0.f58340a
                    bk.c r0 = p066ck.a.b(r4)
                    bk.c r1 = p066ck.a.b(r4)
                    bk.c r4 = p066ck.a.b(r4)
                    r2 = 3
                    bk.c[] r2 = new p044bk.c[r2]
                    r3 = 0
                    r2[r3] = r0
                    r0 = 1
                    r2[r0] = r1
                    r0 = 2
                    r2[r0] = r4
                    return r2
            }

            @Override // p044bk.b
            public final java.lang.Object deserialize(ek.c r11) {
                    r10 = this;
                    java.lang.String r10 = "decoder"
                    kotlin.jvm.internal.l.g(r11, r10)
                    dk.e r10 = com.apple.android.music.mli.g.c.a.descriptor
                    ek.a r11 = r11.e(r10)
                    r0 = 1
                    r1 = 0
                    r2 = 0
                    r3 = r0
                    r4 = r1
                    r5 = r2
                    r6 = r5
                    r7 = r6
                L13:
                    if (r3 == 0) goto L4c
                    int r8 = r11.v0(r10)
                    r9 = -1
                    if (r8 == r9) goto L4a
                    if (r8 == 0) goto L3f
                    if (r8 == r0) goto L34
                    r9 = 2
                    if (r8 != r9) goto L2e
                    fk.o0 r8 = fk.o0.f58340a
                    java.lang.Object r7 = r11.z0(r10, r9, r8, r7)
                    java.lang.String r7 = (java.lang.String) r7
                    r4 = r4 | 4
                    goto L13
                L2e:
                    bk.k r10 = new bk.k
                    r10.<init>(r8)
                    throw r10
                L34:
                    fk.o0 r8 = fk.o0.f58340a
                    java.lang.Object r6 = r11.z0(r10, r0, r8, r6)
                    java.lang.String r6 = (java.lang.String) r6
                    r4 = r4 | 2
                    goto L13
                L3f:
                    fk.o0 r8 = fk.o0.f58340a
                    java.lang.Object r5 = r11.z0(r10, r1, r8, r5)
                    java.lang.String r5 = (java.lang.String) r5
                    r4 = r4 | 1
                    goto L13
                L4a:
                    r3 = r1
                    goto L13
                L4c:
                    r11.c(r10)
                    com.apple.android.music.mli.g$c r10 = new com.apple.android.music.mli.g$c
                    r10.<init>()
                    r11 = r4 & 1
                    if (r11 != 0) goto L5b
                    r10.f45496a = r2
                    goto L5d
                L5b:
                    r10.f45496a = r5
                L5d:
                    r11 = r4 & 2
                    if (r11 != 0) goto L64
                    r10.f45497b = r2
                    goto L66
                L64:
                    r10.f45497b = r6
                L66:
                    r11 = r4 & 4
                    if (r11 != 0) goto L6d
                    r10.f45498c = r2
                    return r10
                L6d:
                    r10.f45498c = r7
                    return r10
            }

            @Override // p044bk.j, p044bk.b
            public final p088dk.e getDescriptor() {
                    r0 = this;
                    dk.e r0 = com.apple.android.music.mli.g.c.a.descriptor
                    return r0
            }

            @Override // p044bk.j
            public final void serialize(ek.d r4, java.lang.Object r5) {
                    r3 = this;
                    com.apple.android.music.mli.g$c r5 = (com.apple.android.music.mli.g.c) r5
                    java.lang.String r3 = "encoder"
                    kotlin.jvm.internal.l.g(r4, r3)
                    java.lang.String r3 = "value"
                    kotlin.jvm.internal.l.g(r5, r3)
                    dk.e r3 = com.apple.android.music.mli.g.c.a.descriptor
                    ek.b r4 = r4.mo562e(r3)
                    com.apple.android.music.mli.g$c$b r0 = com.apple.android.music.mli.g.c.Companion
                    boolean r0 = r4.u0(r3)
                    if (r0 == 0) goto L1b
                    goto L1f
                L1b:
                    java.lang.String r0 = r5.f45496a
                    if (r0 == 0) goto L27
                L1f:
                    fk.o0 r0 = fk.o0.f58340a
                    java.lang.String r1 = r5.f45496a
                    r2 = 0
                    r4.Z(r3, r2, r0, r1)
                L27:
                    boolean r0 = r4.u0(r3)
                    if (r0 == 0) goto L2e
                    goto L32
                L2e:
                    java.lang.String r0 = r5.f45497b
                    if (r0 == 0) goto L3a
                L32:
                    fk.o0 r0 = fk.o0.f58340a
                    java.lang.String r1 = r5.f45497b
                    r2 = 1
                    r4.Z(r3, r2, r0, r1)
                L3a:
                    boolean r0 = r4.u0(r3)
                    if (r0 == 0) goto L41
                    goto L45
                L41:
                    java.lang.String r0 = r5.f45498c
                    if (r0 == 0) goto L4d
                L45:
                    fk.o0 r0 = fk.o0.f58340a
                    java.lang.String r5 = r5.f45498c
                    r1 = 2
                    r4.Z(r3, r1, r0, r5)
                L4d:
                    r4.c(r3)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            public b() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.android.music.mli.g.c> serializer() {
                    r0 = this;
                    com.apple.android.music.mli.g$c$a r0 = com.apple.android.music.mli.g.c.a.f45499a
                    return r0
            }
        }

        static {
                com.apple.android.music.mli.g$c$b r0 = new com.apple.android.music.mli.g$c$b
                r0.<init>()
                com.apple.android.music.mli.g.c.Companion = r0
                return
        }

        public c() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.mli.g$b r0 = new com.apple.android.music.mli.g$b
            r0.<init>()
            com.apple.android.music.mli.g.Companion = r0
            return
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }
}
