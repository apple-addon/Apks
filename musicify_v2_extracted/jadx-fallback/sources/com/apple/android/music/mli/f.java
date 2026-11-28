package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class f {
    public static final com.apple.android.music.mli.f.c Companion = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p044bk.c<java.lang.Object>[] f45484h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.mli.f.b f45485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f45486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f45487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Integer f45488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f45489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f45490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f45491g;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<com.apple.android.music.mli.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.mli.f.a f45492a = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.mli.f$a r0 = new com.apple.android.music.mli.f$a
                r0.<init>()
                com.apple.android.music.mli.f.a.f45492a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.mli.MLIPayload"
                r3 = 7
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "actionType"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "sessionID"
                r1.j(r0, r2)
                java.lang.String r0 = "replyIdentifier"
                r1.j(r0, r2)
                java.lang.String r0 = "reason"
                r1.j(r0, r2)
                java.lang.String r0 = "state"
                r1.j(r0, r2)
                java.lang.String r0 = "client_id"
                r1.j(r0, r2)
                java.lang.String r0 = "scope"
                r1.j(r0, r2)
                com.apple.android.music.mli.f.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r8 = this;
                r8 = 0
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mli.f.f45484h
                r0 = r0[r8]
                bk.c r0 = p066ck.a.b(r0)
                fk.o0 r1 = fk.o0.f58340a
                bk.c r2 = p066ck.a.b(r1)
                bk.c r3 = p066ck.a.b(r1)
                fk.J r4 = fk.J.f58272a
                bk.c r4 = p066ck.a.b(r4)
                bk.c r5 = p066ck.a.b(r1)
                bk.c r6 = p066ck.a.b(r1)
                bk.c r1 = p066ck.a.b(r1)
                r7 = 7
                bk.c[] r7 = new p044bk.c[r7]
                r7[r8] = r0
                r8 = 1
                r7[r8] = r2
                r8 = 2
                r7[r8] = r3
                r8 = 3
                r7[r8] = r4
                r8 = 4
                r7[r8] = r5
                r8 = 5
                r7[r8] = r6
                r8 = 6
                r7[r8] = r1
                return r7
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r17) {
                r16 = this;
                r0 = r17
                java.lang.String r1 = "decoder"
                kotlin.jvm.internal.l.g(r0, r1)
                dk.e r1 = com.apple.android.music.mli.f.a.descriptor
                ek.a r0 = r0.e(r1)
                bk.c<java.lang.Object>[] r2 = com.apple.android.music.mli.f.f45484h
                r3 = 1
                r4 = 0
                r6 = r3
                r7 = r4
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
            L1a:
                if (r6 == 0) goto L84
                int r15 = r0.v0(r1)
                switch(r15) {
                    case -1: goto L82;
                    case 0: goto L76;
                    case 1: goto L6a;
                    case 2: goto L5d;
                    case 3: goto L50;
                    case 4: goto L43;
                    case 5: goto L36;
                    case 6: goto L29;
                    default: goto L23;
                }
            L23:
                bk.k r0 = new bk.k
                r0.<init>(r15)
                throw r0
            L29:
                fk.o0 r15 = fk.o0.f58340a
                r5 = 6
                java.lang.Object r5 = r0.z0(r1, r5, r15, r14)
                r14 = r5
                java.lang.String r14 = (java.lang.String) r14
                r7 = r7 | 64
                goto L1a
            L36:
                fk.o0 r5 = fk.o0.f58340a
                r15 = 5
                java.lang.Object r5 = r0.z0(r1, r15, r5, r13)
                r13 = r5
                java.lang.String r13 = (java.lang.String) r13
                r7 = r7 | 32
                goto L1a
            L43:
                fk.o0 r5 = fk.o0.f58340a
                r15 = 4
                java.lang.Object r5 = r0.z0(r1, r15, r5, r12)
                r12 = r5
                java.lang.String r12 = (java.lang.String) r12
                r7 = r7 | 16
                goto L1a
            L50:
                fk.J r5 = fk.J.f58272a
                r15 = 3
                java.lang.Object r5 = r0.z0(r1, r15, r5, r11)
                r11 = r5
                java.lang.Integer r11 = (java.lang.Integer) r11
                r7 = r7 | 8
                goto L1a
            L5d:
                fk.o0 r5 = fk.o0.f58340a
                r15 = 2
                java.lang.Object r5 = r0.z0(r1, r15, r5, r10)
                r10 = r5
                java.lang.String r10 = (java.lang.String) r10
                r7 = r7 | 4
                goto L1a
            L6a:
                fk.o0 r5 = fk.o0.f58340a
                java.lang.Object r5 = r0.z0(r1, r3, r5, r9)
                r9 = r5
                java.lang.String r9 = (java.lang.String) r9
                r7 = r7 | 2
                goto L1a
            L76:
                r5 = r2[r4]
                java.lang.Object r5 = r0.z0(r1, r4, r5, r8)
                r8 = r5
                com.apple.android.music.mli.f$b r8 = (com.apple.android.music.mli.f.b) r8
                r7 = r7 | 1
                goto L1a
            L82:
                r6 = r4
                goto L1a
            L84:
                r0.c(r1)
                com.apple.android.music.mli.f r0 = new com.apple.android.music.mli.f
                r0.<init>()
                r1 = r7 & 1
                if (r1 != 0) goto L94
                r1 = 0
                r0.f45485a = r1
                goto L97
            L94:
                r1 = 0
                r0.f45485a = r8
            L97:
                r2 = r7 & 2
                if (r2 != 0) goto L9e
                r0.f45486b = r1
                goto La0
            L9e:
                r0.f45486b = r9
            La0:
                r2 = r7 & 4
                if (r2 != 0) goto La7
                r0.f45487c = r1
                goto La9
            La7:
                r0.f45487c = r10
            La9:
                r2 = r7 & 8
                if (r2 != 0) goto Lb0
                r0.f45488d = r1
                goto Lb2
            Lb0:
                r0.f45488d = r11
            Lb2:
                r2 = r7 & 16
                if (r2 != 0) goto Lb9
                r0.f45489e = r1
                goto Lbb
            Lb9:
                r0.f45489e = r12
            Lbb:
                r2 = r7 & 32
                if (r2 != 0) goto Lc2
                r0.f45490f = r1
                goto Lc4
            Lc2:
                r0.f45490f = r13
            Lc4:
                r2 = r7 & 64
                if (r2 != 0) goto Lcb
                r0.f45491g = r1
                return r0
            Lcb:
                r0.f45491g = r14
                return r0
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.mli.f.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                com.apple.android.music.mli.f r5 = (com.apple.android.music.mli.f) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = com.apple.android.music.mli.f.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                com.apple.android.music.mli.f$c r0 = com.apple.android.music.mli.f.Companion
                boolean r0 = r4.u0(r3)
                com.apple.android.music.mli.f$b r1 = r5.f45485a
                if (r0 == 0) goto L1d
                goto L1f
            L1d:
                if (r1 == 0) goto L27
            L1f:
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mli.f.f45484h
                r2 = 0
                r0 = r0[r2]
                r4.Z(r3, r2, r0, r1)
            L27:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f45486b
                if (r0 == 0) goto L30
                goto L32
            L30:
                if (r1 == 0) goto L38
            L32:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 1
                r4.Z(r3, r2, r0, r1)
            L38:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f45487c
                if (r0 == 0) goto L41
                goto L43
            L41:
                if (r1 == 0) goto L49
            L43:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 2
                r4.Z(r3, r2, r0, r1)
            L49:
                boolean r0 = r4.u0(r3)
                java.lang.Integer r1 = r5.f45488d
                if (r0 == 0) goto L52
                goto L54
            L52:
                if (r1 == 0) goto L5a
            L54:
                fk.J r0 = fk.J.f58272a
                r2 = 3
                r4.Z(r3, r2, r0, r1)
            L5a:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f45489e
                if (r0 == 0) goto L63
                goto L65
            L63:
                if (r1 == 0) goto L6b
            L65:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 4
                r4.Z(r3, r2, r0, r1)
            L6b:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f45490f
                if (r0 == 0) goto L74
                goto L76
            L74:
                if (r1 == 0) goto L7c
            L76:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 5
                r4.Z(r3, r2, r0, r1)
            L7c:
                boolean r0 = r4.u0(r3)
                java.lang.String r5 = r5.f45491g
                if (r0 == 0) goto L85
                goto L87
            L85:
                if (r5 == 0) goto L8d
            L87:
                fk.o0 r0 = fk.o0.f58340a
                r1 = 6
                r4.Z(r3, r1, r0, r5)
            L8d:
                r4.c(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.mli.f.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mli.f.b[] $VALUES = null;
        public static final com.apple.android.music.mli.f.b dismissWebView = null;
        public static final com.apple.android.music.mli.f.b generateAuthorizationCode = null;
        public static final com.apple.android.music.mli.f.b listenToAuthenticationSessionDidDismiss = null;
        public static final com.apple.android.music.mli.f.b listenToDismissSelected = null;
        public static final com.apple.android.music.mli.f.b showAlert = null;

        static {
                com.apple.android.music.mli.f$b r0 = new com.apple.android.music.mli.f$b
                java.lang.String r1 = "dismissWebView"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.mli.f.b.dismissWebView = r0
                com.apple.android.music.mli.f$b r1 = new com.apple.android.music.mli.f$b
                java.lang.String r2 = "generateAuthorizationCode"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.mli.f.b.generateAuthorizationCode = r1
                com.apple.android.music.mli.f$b r2 = new com.apple.android.music.mli.f$b
                java.lang.String r3 = "listenToAuthenticationSessionDidDismiss"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.mli.f.b.listenToAuthenticationSessionDidDismiss = r2
                com.apple.android.music.mli.f$b r3 = new com.apple.android.music.mli.f$b
                java.lang.String r4 = "listenToDismissSelected"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.mli.f.b.listenToDismissSelected = r3
                com.apple.android.music.mli.f$b r4 = new com.apple.android.music.mli.f$b
                java.lang.String r5 = "showAlert"
                r6 = 4
                r4.<init>(r5, r6)
                com.apple.android.music.mli.f.b.showAlert = r4
                com.apple.android.music.mli.f$b[] r0 = new com.apple.android.music.mli.f.b[]{r0, r1, r2, r3, r4}
                com.apple.android.music.mli.f.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mli.f.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.mli.f.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mli.f$b> r0 = com.apple.android.music.mli.f.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mli.f$b r1 = (com.apple.android.music.mli.f.b) r1
                return r1
        }

        public static com.apple.android.music.mli.f.b[] values() {
                com.apple.android.music.mli.f$b[] r0 = com.apple.android.music.mli.f.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mli.f$b[] r0 = (com.apple.android.music.mli.f.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mli.f> serializer() {
                r0 = this;
                com.apple.android.music.mli.f$a r0 = com.apple.android.music.mli.f.a.f45492a
                return r0
        }
    }

    static {
            r0 = 0
            com.apple.android.music.mli.f$c r1 = new com.apple.android.music.mli.f$c
            r1.<init>()
            com.apple.android.music.mli.f.Companion = r1
            java.lang.String r1 = "com.apple.android.music.mli.MLIPayload.ActionType"
            com.apple.android.music.mli.f$b[] r2 = com.apple.android.music.mli.f.b.values()
            fk.y r1 = L0.a.k(r1, r2)
            r2 = 7
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            r1 = 2
            r2[r1] = r0
            r1 = 3
            r2[r1] = r0
            r1 = 4
            r2[r1] = r0
            r1 = 5
            r2[r1] = r0
            r1 = 6
            r2[r1] = r0
            com.apple.android.music.mli.f.f45484h = r2
            return
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }
}
