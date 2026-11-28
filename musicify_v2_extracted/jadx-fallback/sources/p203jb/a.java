package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public jb.a.c f61008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f61009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f61010d;

    /* JADX INFO: renamed from: jb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0727a extends java.lang.Enum<p203jb.a.EnumC0727a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p203jb.a.EnumC0727a[] $VALUES = null;
        public static final p203jb.a.EnumC0727a Cancelled = null;
        public static final p203jb.a.EnumC0727a CreateAccount = null;
        public static final p203jb.a.EnumC0727a Failed = null;
        public static final p203jb.a.EnumC0727a UseExisting = null;

        static {
                jb.a$a r0 = new jb.a$a
                java.lang.String r1 = "Failed"
                r2 = 0
                r0.<init>(r1, r2)
                p203jb.a.EnumC0727a.Failed = r0
                jb.a$a r1 = new jb.a$a
                java.lang.String r2 = "UseExisting"
                r3 = 1
                r1.<init>(r2, r3)
                p203jb.a.EnumC0727a.UseExisting = r1
                jb.a$a r2 = new jb.a$a
                java.lang.String r3 = "CreateAccount"
                r4 = 2
                r2.<init>(r3, r4)
                p203jb.a.EnumC0727a.CreateAccount = r2
                jb.a$a r3 = new jb.a$a
                java.lang.String r4 = "Cancelled"
                r5 = 3
                r3.<init>(r4, r5)
                p203jb.a.EnumC0727a.Cancelled = r3
                jb.a$a[] r0 = new p203jb.a.EnumC0727a[]{r0, r1, r2, r3}
                p203jb.a.EnumC0727a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p203jb.a.EnumC0727a.$ENTRIES = r0
                return
        }

        public EnumC0727a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p169hi.a<p203jb.a.EnumC0727a> a() {
                hi.a r0 = p203jb.a.EnumC0727a.$ENTRIES
                return r0
        }

        public static p203jb.a.EnumC0727a valueOf(java.lang.String r1) {
                java.lang.Class<jb.a$a> r0 = p203jb.a.EnumC0727a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                jb.a$a r1 = (p203jb.a.EnumC0727a) r1
                return r1
        }

        public static p203jb.a.EnumC0727a[] values() {
                jb.a$a[] r0 = p203jb.a.EnumC0727a.$VALUES
                java.lang.Object r0 = r0.clone()
                jb.a$a[] r0 = (p203jb.a.EnumC0727a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f61011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f61012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f61013c;

        public b() {
                r2 = this;
                r0 = 15
                r1 = 0
                r2.<init>(r1, r1, r0)
                return
        }

        public b(java.lang.String r3, java.lang.String r4, int r5) {
                r2 = this;
                r0 = r5 & 1
                java.lang.String r1 = ""
                if (r0 == 0) goto L7
                r3 = r1
            L7:
                r0 = r5 & 2
                if (r0 == 0) goto Lc
                r4 = r1
            Lc:
                r5 = r5 & 4
                if (r5 == 0) goto L12
                r5 = 0
                goto L13
            L12:
                r5 = 1
            L13:
                r2.<init>()
                r2.f61011a = r3
                r2.f61012b = r4
                r2.f61013c = r5
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<jb.a.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ jb.a.c[] $VALUES = null;
        public static final jb.a.c Authenticating = null;
        public static final jb.a.c Idle = null;

        static {
                jb.a$c r0 = new jb.a$c
                java.lang.String r1 = "Idle"
                r2 = 0
                r0.<init>(r1, r2)
                jb.a.c.Idle = r0
                jb.a$c r1 = new jb.a$c
                java.lang.String r2 = "Authenticating"
                r3 = 1
                r1.<init>(r2, r3)
                jb.a.c.Authenticating = r1
                jb.a$c[] r0 = new jb.a.c[]{r0, r1}
                jb.a.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                jb.a.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static jb.a.c valueOf(java.lang.String r1) {
                java.lang.Class<jb.a$c> r0 = jb.a.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                jb.a$c r1 = (jb.a.c) r1
                return r1
        }

        public static jb.a.c[] values() {
                jb.a$c[] r0 = jb.a.c.$VALUES
                java.lang.Object r0 = r0.clone()
                jb.a$c[] r0 = (jb.a.c[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61014a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f61015b = null;

        static {
                jb.a$a[] r0 = p203jb.a.EnumC0727a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                jb.a$a r2 = p203jb.a.EnumC0727a.Cancelled     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                jb.a$a r3 = p203jb.a.EnumC0727a.CreateAccount     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                jb.a$a r4 = p203jb.a.EnumC0727a.UseExisting     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                jb.a$a r5 = p203jb.a.EnumC0727a.Failed     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                jb.a.d.f61014a = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode[] r0 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r5 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.InvalidCredentials     // Catch: java.lang.NoSuchFieldError -> L3c
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NeedsHSA2VerificationCode     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotAgreedToTerms     // Catch: java.lang.NoSuchFieldError -> L4c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4c
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L4c
            L4c:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotITunesStoreAccount     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.StoreFrontChanged     // Catch: java.lang.NoSuchFieldError -> L5d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5d
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5d
            L5d:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Success     // Catch: java.lang.NoSuchFieldError -> L66
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L66
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L66
            L66:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Cancelled     // Catch: java.lang.NoSuchFieldError -> L6f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6f
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6f
            L6f:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.FailedToStart     // Catch: java.lang.NoSuchFieldError -> L79
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L79
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L79
            L79:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Unknown     // Catch: java.lang.NoSuchFieldError -> L83
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L83
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L83
            L83:
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotYetBeenUsedWithAppStore     // Catch: java.lang.NoSuchFieldError -> L8d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8d
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8d
            L8d:
                jb.a.d.f61015b = r0
                return
        }
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.lang.Class<jb.a> r0 = p203jb.a.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f61007a = r0
            jb.a$c r0 = jb.a.c.Idle
            r1.f61008b = r0
            java.lang.String r0 = ""
            r1.f61009c = r0
            r1.f61010d = r0
            return
    }

    public final java.lang.Object a(p457wb.h r28, p150gi.c r29) {
            r27 = this;
            r0 = r29
            boolean r1 = r0 instanceof p203jb.b
            if (r1 == 0) goto L17
            r1 = r0
            jb.b r1 = (p203jb.b) r1
            int r2 = r1.f61026x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f61026x = r2
            r2 = r27
            goto L1e
        L17:
            jb.b r1 = new jb.b
            r2 = r27
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f61025k
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r1.f61026x
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 0
            java.lang.String r9 = ""
            r10 = 1
            if (r4 == 0) goto Lac
            if (r4 == r10) goto L9a
            if (r4 == r7) goto L76
            if (r4 == r6) goto L55
            if (r4 != r5) goto L4d
            int r2 = r1.f61022g
            java.lang.Object r4 = r1.f61020e
            kotlin.jvm.internal.B r4 = (kotlin.jvm.internal.B) r4
            java.lang.Object r12 = r1.f61019d
            jb.a$b r12 = (jb.a.b) r12
            com.apple.android.music.storeapi.model.ErrorCode r13 = r1.f61018c
            wb.h r14 = r1.f61017b
            jb.a r15 = r1.f61016a
            p020ai.r.b(r0)
            r6 = r5
            r18 = r10
            goto L28d
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            int r2 = r1.f61024j
            int r4 = r1.f61023h
            int r12 = r1.f61022g
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus r13 = r1.f61021f
            java.lang.Object r14 = r1.f61020e
            jb.a$b r14 = (jb.a.b) r14
            java.lang.Object r15 = r1.f61019d
            java.lang.String r15 = (java.lang.String) r15
            com.apple.android.music.storeapi.model.ErrorCode r11 = r1.f61018c
            wb.h r6 = r1.f61017b
            jb.a r5 = r1.f61016a
            p020ai.r.b(r0)
            r18 = r10
            r8 = r14
            r7 = 3
            r14 = r6
            r6 = 4
            goto L2fc
        L76:
            int r2 = r1.f61024j
            int r4 = r1.f61023h
            int r5 = r1.f61022g
            java.lang.Object r6 = r1.f61020e
            jb.a$b r6 = (jb.a.b) r6
            java.lang.Object r11 = r1.f61019d
            java.lang.String r11 = (java.lang.String) r11
            com.apple.android.music.storeapi.model.ErrorCode r12 = r1.f61018c
            wb.h r13 = r1.f61017b
            jb.a r14 = r1.f61016a
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r15 = r4
            r4 = r2
            r2 = r5
            r5 = r15
            r15 = r14
            r14 = r13
            r13 = r12
            r12 = r6
            goto L156
        L97:
            r0 = move-exception
            goto L32a
        L9a:
            int r2 = r1.f61023h
            int r4 = r1.f61022g
            java.lang.Object r5 = r1.f61019d
            java.lang.String r5 = (java.lang.String) r5
            com.apple.android.music.storeapi.model.ErrorCode r6 = r1.f61018c
            wb.h r11 = r1.f61017b
            jb.a r12 = r1.f61016a
            p020ai.r.b(r0)
            goto Le9
        Lac:
            p020ai.r.b(r0)
            com.apple.android.music.storeapi.model.ErrorCode r16 = new com.apple.android.music.storeapi.model.ErrorCode
            r18 = 0
            r19 = 0
            r17 = 0
            r20 = 7
            r21 = 0
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r28
            r12 = r8
            r5 = r9
            r11 = r10
            r6 = r16
            r4 = 0
        Lc6:
            java.lang.String r13 = r2.f61007a
            if (r11 == 0) goto Lef
            r1.f61016a = r2
            r1.f61017b = r0
            r1.f61018c = r6
            r1.f61019d = r5
            r1.f61020e = r8
            r1.f61021f = r8
            r1.f61022g = r4
            r1.f61023h = r10
            r1.f61026x = r10
            java.lang.Object r11 = r2.c(r0, r1)
            if (r11 != r3) goto Le4
            goto L2ef
        Le4:
            r12 = r11
            r11 = r0
            r0 = r12
            r12 = r2
            r2 = r10
        Le9:
            jb.a$b r0 = (jb.a.b) r0
            r14 = r12
            r12 = r0
            r0 = r11
            goto Lf1
        Lef:
            r14 = r2
            r2 = r10
        Lf1:
            if (r12 == 0) goto L36c
            boolean r11 = r12.f61013c
            if (r11 == 0) goto L111
            com.apple.android.music.storeapi.model.ErrorCode r16 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r17 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            r18 = 0
            r19 = 0
            r20 = 6
            r21 = 0
            r16.<init>(r17, r18, r19, r20, r21)
            r11 = r5
            r18 = r10
            r2 = r14
            r19 = r16
        L10c:
            r5 = 0
            r6 = 4
            r7 = 3
            goto L35b
        L111:
            java.lang.String r11 = r12.f61011a
            int r13 = r11.length()
            if (r13 <= 0) goto L343
            java.lang.String r13 = r12.f61012b
            int r15 = r13.length()
            if (r15 <= 0) goto L343
            r14.f61009c = r11
            java.lang.String r11 = A.c.d(r13, r5)
            r14.f61010d = r11
            jb.a$c r13 = jb.a.c.Authenticating
            r14.f61008b = r13
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r13 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            java.lang.String r13 = r14.f61009c     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61016a = r14     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61017b = r0     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61018c = r6     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61019d = r5     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61020e = r12     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61021f = r8     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61022g = r4     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61023h = r10     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61024j = r2     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            r1.f61026x = r7     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            java.lang.Object r11 = Hb.b.a(r13, r11, r4, r1)     // Catch: java.lang.Exception -> L97 p457wb.t -> L331
            if (r11 != r3) goto L14d
            goto L2ef
        L14d:
            r13 = r4
            r4 = r2
            r2 = r13
            r13 = r6
            r15 = r14
            r14 = r0
            r0 = r11
            r11 = r5
            r5 = r10
        L156:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus r0 = (com.apple.android.music.storeapi.model.responses.AuthenticateStatus) r0     // Catch: java.lang.Exception -> L325 p457wb.t -> L328
            java.lang.String r6 = r15.f61007a
            java.util.Objects.toString(r0)
            java.lang.String r6 = "<this>"
            kotlin.jvm.internal.l.g(r0, r6)
            java.lang.String r6 = r0.getFailureType()
            r8 = 9008(0x2330, float:1.2623E-41)
            r18 = r10
            r10 = -128(0xffffffffffffff80, float:NaN)
            if (r6 == 0) goto L1b2
            java.lang.Integer r6 = Gj.v.q(r6)
            if (r6 == 0) goto L1b2
            int r6 = r6.intValue()
            r7 = -5000(0xffffffffffffec78, float:NaN)
            if (r6 == r7) goto L19c
            if (r6 == r10) goto L199
            if (r6 == 0) goto L196
            r7 = 5001(0x1389, float:7.008E-42)
            if (r6 == r7) goto L193
            if (r6 == r8) goto L190
            r7 = 9009(0x2331, float:1.2624E-41)
            if (r6 == r7) goto L18d
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Unknown
            goto L1b0
        L18d:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotITunesStoreAccount
            goto L1b0
        L190:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotAgreedToTerms
            goto L1b0
        L193:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotYetBeenUsedWithAppStore
            goto L1b0
        L196:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Success
            goto L1b0
        L199:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.StoreFrontChanged
            goto L1b0
        L19c:
            java.lang.Integer r6 = r0.getErrorCode()
            if (r6 != 0) goto L1a3
            goto L1ae
        L1a3:
            int r6 = r6.intValue()
            r7 = -22947(0xffffffffffffa65d, float:NaN)
            if (r6 != r7) goto L1ae
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NeedsHSA2VerificationCode
            goto L1b0
        L1ae:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.InvalidCredentials
        L1b0:
            if (r6 != 0) goto L1ea
        L1b2:
            java.lang.Integer r6 = r0.getStatus()
            if (r6 != 0) goto L1b9
            goto L1c2
        L1b9:
            int r7 = r6.intValue()
            if (r7 != 0) goto L1c2
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Success
            goto L1ea
        L1c2:
            if (r6 != 0) goto L1c5
            goto L1ce
        L1c5:
            int r7 = r6.intValue()
            if (r7 != r10) goto L1ce
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.StoreFrontChanged
            goto L1ea
        L1ce:
            if (r6 != 0) goto L1d1
            goto L1da
        L1d1:
            int r7 = r6.intValue()
            if (r7 != r8) goto L1da
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotAgreedToTerms
            goto L1ea
        L1da:
            if (r6 != 0) goto L1dd
            goto L1e8
        L1dd:
            int r6 = r6.intValue()
            r7 = 9009(0x2331, float:1.2624E-41)
            if (r6 != r7) goto L1e8
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotITunesStoreAccount
            goto L1ea
        L1e8:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Unknown
        L1ea:
            int[] r7 = jb.a.d.f61015b
            int r6 = r6.ordinal()
            r6 = r7[r6]
            switch(r6) {
                case 1: goto L2d3;
                case 2: goto L26b;
                case 3: goto L25b;
                case 4: goto L24b;
                case 5: goto L236;
                case 6: goto L236;
                case 7: goto L218;
                case 8: goto L218;
                case 9: goto L218;
                case 10: goto L1fb;
                default: goto L1f5;
            }
        L1f5:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1fb:
            com.apple.android.music.storeapi.model.ErrorCode r4 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.NotYetBeenUsedWithAppStore
            java.lang.String r7 = r0.getCustomerMessage()
            if (r7 != 0) goto L206
            r7 = r9
        L206:
            java.lang.Integer r0 = r0.getErrorCode()
            r4.<init>(r6, r7, r0)
        L20d:
            r19 = r4
            r10 = r5
            r0 = r14
            r5 = 0
            r6 = 4
            r7 = 3
            r4 = r2
            r2 = r15
            goto L35b
        L218:
            com.apple.android.music.storeapi.model.ErrorCode r4 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.DefaultFailure
            java.lang.String r7 = r0.getCustomerMessage()
            if (r7 != 0) goto L223
            r7 = r9
        L223:
            java.lang.Integer r0 = r0.getErrorCode()
            r4.<init>(r6, r7, r0)
            java.lang.String r0 = r15.f61007a
            java.lang.String r6 = "Failed auth attempt"
            int r0 = android.util.Log.e(r0, r6)
            Nj.K.c(r0)
            goto L20d
        L236:
            com.apple.android.music.storeapi.model.ErrorCode r19 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r20 = com.apple.android.music.storeapi.model.Error.Success
            r21 = 0
            r22 = 0
            r23 = 6
            r24 = 0
            r19.<init>(r20, r21, r22, r23, r24)
            r4 = r2
            r10 = r5
            r0 = r14
            r2 = r15
            goto L10c
        L24b:
            com.apple.android.music.storeapi.model.ErrorCode r4 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.NoITunesAccount
            java.lang.String r7 = r0.getCustomerMessage()
            java.lang.Integer r0 = r0.getErrorCode()
            r4.<init>(r6, r7, r0)
            goto L20d
        L25b:
            com.apple.android.music.storeapi.model.ErrorCode r4 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.NotAgreedToTerms
            java.lang.String r7 = r0.getCustomerMessage()
            java.lang.Integer r0 = r0.getErrorCode()
            r4.<init>(r6, r7, r0)
            goto L20d
        L26b:
            kotlin.jvm.internal.B r4 = new kotlin.jvm.internal.B
            r4.<init>()
            I.x0 r0 = new I.x0
            r5 = 8
            r0.<init>(r4, r5)
            r1.f61016a = r15
            r1.f61017b = r14
            r1.f61018c = r13
            r1.f61019d = r12
            r1.f61020e = r4
            r1.f61022g = r2
            r6 = 4
            r1.f61026x = r6
            java.lang.Object r0 = r15.d(r0, r1)
            if (r0 != r3) goto L28d
            goto L2ef
        L28d:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L29a
            int r5 = r0.length()
            if (r5 <= 0) goto L29a
            r5 = r18
            goto L29b
        L29a:
            r5 = 0
        L29b:
            if (r5 == 0) goto L2a1
            kotlin.jvm.internal.l.d(r0)
            goto L2c9
        L2a1:
            boolean r0 = r4.f62965a
            if (r0 == 0) goto L2b7
            com.apple.android.music.storeapi.model.ErrorCode r19 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r20 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            r21 = 0
            r22 = 0
            r23 = 6
            r24 = 0
            r19.<init>(r20, r21, r22, r23, r24)
            r13 = r19
            goto L2c8
        L2b7:
            com.apple.android.music.storeapi.model.ErrorCode r20 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r21 = com.apple.android.music.storeapi.model.Error.NoHSA2Code
            java.lang.String r22 = "The user did not enter an HSA2 code."
            r23 = 0
            r24 = 4
            r25 = 0
            r20.<init>(r21, r22, r23, r24, r25)
            r13 = r20
        L2c8:
            r0 = r9
        L2c9:
            r11 = r0
            r4 = r2
            r19 = r13
            r0 = r14
            r2 = r15
            r7 = 3
            r10 = 0
            goto L35b
        L2d3:
            r6 = 4
            r1.f61016a = r15
            r1.f61017b = r14
            r1.f61018c = r13
            r1.f61019d = r11
            r1.f61020e = r12
            r1.f61021f = r0
            r1.f61022g = r2
            r1.f61023h = r5
            r1.f61024j = r4
            r7 = 3
            r1.f61026x = r7
            java.lang.Object r8 = r15.e(r0, r1)
            if (r8 != r3) goto L2f0
        L2ef:
            return r3
        L2f0:
            r26 = r13
            r13 = r0
            r0 = r8
            r8 = r12
            r12 = r2
            r2 = r4
            r4 = r5
            r5 = r15
            r15 = r11
            r11 = r26
        L2fc:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L316
            com.apple.android.music.storeapi.model.ErrorCode r11 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r0 = com.apple.android.music.storeapi.model.Error.AuthNoMoreRetries
            java.lang.String r2 = "Should not retry after invalid password "
            java.lang.String r2 = F9.c.a(r12, r2)
            java.lang.Integer r10 = r13.getErrorCode()
            r11.<init>(r0, r2, r10)
            r2 = 0
        L316:
            r5.f61009c = r9
            r5.f61010d = r9
            r0 = r5
            r5 = r2
            r2 = r0
            r10 = r4
            r19 = r11
            r4 = r12
            r0 = r14
            r11 = r15
            r12 = r8
            goto L35b
        L325:
            r0 = move-exception
            r14 = r15
            goto L32a
        L328:
            r14 = r15
            goto L331
        L32a:
            java.lang.String r1 = r14.f61007a
            jb.a$c r1 = jb.a.c.Idle
            r14.f61008b = r1
            throw r0
        L331:
            java.lang.String r0 = r14.f61007a
            jb.a$c r0 = jb.a.c.Idle
            r14.f61008b = r0
            com.apple.android.music.storeapi.model.ErrorCode r1 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r2 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L343:
            r18 = r10
            r6 = 4
            r7 = 3
            com.apple.android.music.storeapi.model.ErrorCode r19 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r20 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            r21 = 0
            r22 = 0
            r23 = 6
            r24 = 0
            r19.<init>(r20, r21, r22, r23, r24)
            r11 = r5
            r2 = r14
            r10 = r18
            r5 = 0
        L35b:
            int r4 = r4 + 1
            if (r5 != 0) goto L362
            java.lang.String r0 = r2.f61007a
            return r19
        L362:
            r5 = r11
            r6 = r19
            r7 = 2
            r8 = 0
            r11 = r10
            r10 = r18
            goto Lc6
        L36c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Logic error"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object b(boolean r13, p150gi.c r14) {
            r12 = this;
            boolean r0 = r14 instanceof p203jb.c
            if (r0 == 0) goto L13
            r0 = r14
            jb.c r0 = (p203jb.c) r0
            int r1 = r0.f61031e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61031e = r1
            goto L18
        L13:
            jb.c r0 = new jb.c
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f61029c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61031e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            jb.a r12 = r0.f61027a
            p020ai.r.b(r14)
            goto Lc2
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            com.apple.android.music.storeapi.model.ErrorCode r12 = r0.f61028b
            jb.a r13 = r0.f61027a
            p020ai.r.b(r14)
            r5 = r12
            r12 = r13
            goto L8b
        L3f:
            p020ai.r.b(r14)
            com.apple.android.music.storeapi.model.ErrorCode r5 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.NotImplemented
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            jb.a$c r14 = r12.f61008b
            jb.a$c r2 = jb.a.c.Authenticating
            if (r14 != r2) goto L5f
            com.apple.android.music.storeapi.model.ErrorCode r6 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r7 = com.apple.android.music.storeapi.model.Error.AuthInProgress
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            return r6
        L5f:
            lb.a r14 = Oc.c.h()
            nb.a r14 = r14.e()
            nb.a$a r6 = p280nb.a.EnumC0778a.Authenticating
            r14.b(r6)
            r12.f61008b = r2
            if (r13 != 0) goto L8e
            lb.b r13 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r13 = r13.a()
            com.apple.android.music.storeapi.model.Account r13 = r13.activeAccount()
            if (r13 != 0) goto L8e
            r0.f61027a = r12
            r0.f61028b = r5
            r0.f61031e = r4
            java.lang.Object r14 = r12.f(r0)
            if (r14 != r1) goto L8b
            goto Lc1
        L8b:
            jb.a$a r14 = (p203jb.a.EnumC0727a) r14
            goto L90
        L8e:
            jb.a$a r14 = p203jb.a.EnumC0727a.UseExisting
        L90:
            int[] r13 = jb.a.d.f61014a
            int r14 = r14.ordinal()
            r13 = r13[r14]
            if (r13 == r4) goto Ld3
            if (r13 == r3) goto Lc6
            r14 = 3
            if (r13 == r14) goto Lb4
            r14 = 4
            if (r13 != r14) goto Lae
            java.lang.String r13 = r12.f61007a
            java.lang.String r14 = "Create/Login dialog failed."
            int r13 = android.util.Log.e(r13, r14)
            Nj.K.c(r13)
            goto Ldf
        Lae:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        Lb4:
            r0.f61027a = r12
            r13 = 0
            r0.f61028b = r13
            r0.f61031e = r3
            java.lang.Object r14 = r12.a(r13, r0)
            if (r14 != r1) goto Lc2
        Lc1:
            return r1
        Lc2:
            r5 = r14
            com.apple.android.music.storeapi.model.ErrorCode r5 = (com.apple.android.music.storeapi.model.ErrorCode) r5
            goto Ldf
        Lc6:
            com.apple.android.music.storeapi.model.ErrorCode r6 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r7 = com.apple.android.music.storeapi.model.Error.AuthCreateAccount
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r5 = r6
            goto Ldf
        Ld3:
            com.apple.android.music.storeapi.model.ErrorCode r0 = new com.apple.android.music.storeapi.model.ErrorCode
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            r5 = r0
        Ldf:
            jb.a$c r13 = jb.a.c.Idle
            r12.f61008b = r13
            return r5
    }

    public final java.lang.Object c(p457wb.h r10, p150gi.c r11) {
            r9 = this;
            boolean r0 = r11 instanceof p203jb.d
            if (r0 == 0) goto L13
            r0 = r11
            jb.d r0 = (p203jb.d) r0
            int r1 = r0.f61035d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61035d = r1
            goto L18
        L13:
            jb.d r0 = new jb.d
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f61033b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61035d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            jb.a r9 = r0.f61032a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> Ldc
            goto Ld7
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            p020ai.r.b(r11)
            java.util.Objects.toString(r10)
            yb.a r11 = new yb.a
            r11.<init>()
            lb.a r2 = Oc.c.h()
            nb.a r2 = r2.e()
            g7.b r2 = (p139g7.b) r2
            java.util.Map<java.lang.String, ? extends java.lang.Object> r2 = r2.f58655b
            if (r2 == 0) goto L4e
            r11.f85198h = r2
        L4e:
            yb.c$b r2 = yb.c.b.Authentication
            java.lang.String r5 = "kind"
            kotlin.jvm.internal.l.g(r2, r5)
            r11.f85191a = r2
            java.lang.String r2 = ""
            if (r10 == 0) goto L65
            yb.c r5 = r10.f82258a
            if (r5 == 0) goto L65
            java.lang.String r5 = r5.f85195e
            if (r5 != 0) goto L66
            r5 = r2
            goto L66
        L65:
            r5 = r3
        L66:
            r11.f85195e = r5
            if (r10 == 0) goto L74
            yb.c r5 = r10.f82258a
            if (r5 == 0) goto L74
            java.lang.String r5 = r5.f85196f
            if (r5 != 0) goto L76
            r5 = r2
            goto L76
        L74:
            java.lang.String r5 = "Apple ID Password"
        L76:
            r11.f85196f = r5
            yb.b r5 = new yb.b
            r6 = 0
            if (r10 == 0) goto L93
            yb.c r7 = r10.f82258a
            if (r7 == 0) goto L93
            java.util.ArrayList r7 = r7.f85192b
            if (r7 == 0) goto L93
            java.lang.Object r7 = p042bi.v.e0(r6, r7)
            yb.b r7 = (p496yb.b) r7
            if (r7 == 0) goto L93
            java.lang.String r7 = r7.f85187a
            if (r7 != 0) goto L95
            r7 = r2
            goto L95
        L93:
            java.lang.String r7 = "Cancel"
        L95:
            yb.b$b r8 = p496yb.b.EnumC0893b.Cancel
            r5.<init>(r7, r8, r6)
            java.util.ArrayList r7 = r11.f85192b
            r7.add(r5)
            yb.b r5 = new yb.b
            if (r10 == 0) goto Lba
            yb.c r10 = r10.f82258a
            if (r10 == 0) goto Lba
            java.util.ArrayList r10 = r10.f85192b
            if (r10 == 0) goto Lba
            java.lang.Object r10 = p042bi.v.e0(r4, r10)
            yb.b r10 = (p496yb.b) r10
            if (r10 == 0) goto Lba
            java.lang.String r10 = r10.f85187a
            if (r10 != 0) goto Lb8
            goto Lbc
        Lb8:
            r2 = r10
            goto Lbc
        Lba:
            java.lang.String r2 = "Ok"
        Lbc:
            yb.b$b r10 = p496yb.b.EnumC0893b.Action
            r5.<init>(r2, r10, r6)
            r7.add(r5)
            lb.a r10 = Oc.c.h()     // Catch: java.lang.Exception -> Ldc
            nb.a r10 = r10.e()     // Catch: java.lang.Exception -> Ldc
            r0.f61032a = r9     // Catch: java.lang.Exception -> Ldc
            r0.f61035d = r4     // Catch: java.lang.Exception -> Ldc
            java.lang.Object r11 = r10.f(r11, r3, r0)     // Catch: java.lang.Exception -> Ldc
            if (r11 != r1) goto Ld7
            return r1
        Ld7:
            yb.d r11 = (p496yb.d) r11     // Catch: java.lang.Exception -> Ldc
            java.lang.String r9 = r9.f61007a     // Catch: java.lang.Exception -> Ldc
            goto Le5
        Ldc:
            java.lang.String r9 = r9.f61007a
            yb.d r11 = new yb.d
            r11.<init>()
            r11.f85202c = r4
        Le5:
            boolean r9 = r11.f85202c
            if (r9 == 0) goto Lea
            goto L134
        Lea:
            yb.b r9 = r11.f85200a
            if (r9 == 0) goto Lf1
            yb.b$b r10 = r9.f85190d
            goto Lf2
        Lf1:
            r10 = r3
        Lf2:
            yb.b$b r0 = p496yb.b.EnumC0893b.Cancel
            if (r10 != r0) goto Lf7
            goto L134
        Lf7:
            if (r9 == 0) goto Lfc
            yb.b$b r9 = r9.f85190d
            goto Lfd
        Lfc:
            r9 = r3
        Lfd:
            yb.b$b r10 = p496yb.b.EnumC0893b.Action
            if (r9 != r10) goto L134
            java.util.LinkedHashMap r9 = r11.f85201b
            java.lang.String r10 = "password"
            java.lang.Object r10 = r9.getOrDefault(r10, r3)
            boolean r11 = r10 instanceof java.lang.String
            if (r11 == 0) goto L110
            java.lang.String r10 = (java.lang.String) r10
            goto L111
        L110:
            r10 = r3
        L111:
            java.lang.String r11 = "username"
            java.lang.Object r9 = r9.getOrDefault(r11, r3)
            boolean r11 = r9 instanceof java.lang.String
            if (r11 == 0) goto L11e
            java.lang.String r9 = (java.lang.String) r9
            goto L11f
        L11e:
            r9 = r3
        L11f:
            if (r9 == 0) goto L12c
            if (r10 != 0) goto L124
            goto L12c
        L124:
            jb.a$b r11 = new jb.a$b
            r0 = 12
            r11.<init>(r9, r10, r0)
            goto L133
        L12c:
            jb.a$b r11 = new jb.a$b
            r9 = 15
            r11.<init>(r3, r3, r9)
        L133:
            return r11
        L134:
            jb.a$b r9 = new jb.a$b
            r10 = 11
            r9.<init>(r3, r3, r10)
            return r9
    }

    public final java.lang.Object d(I.C1273x0 r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof p203jb.e
            if (r0 == 0) goto L13
            r0 = r10
            jb.e r0 = (p203jb.e) r0
            int r1 = r0.f61040e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61040e = r1
            goto L18
        L13:
            jb.e r0 = new jb.e
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f61038c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61040e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            oi.a r9 = r0.f61037b
            jb.a r8 = r0.f61036a
            p020ai.r.b(r10)
            goto L8b
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            p020ai.r.b(r10)
            yb.a r10 = new yb.a
            r10.<init>()
            yb.c$b r2 = yb.c.b.HSA2Code
            java.lang.String r5 = "kind"
            kotlin.jvm.internal.l.g(r2, r5)
            r10.f85191a = r2
            java.lang.String r2 = "Enter Code"
            r10.f85195e = r2
            java.lang.String r2 = "Code"
            r10.f85196f = r2
            yb.b r2 = new yb.b
            yb.b$b r5 = p496yb.b.EnumC0893b.Cancel
            r6 = 0
            java.lang.String r7 = "Cancel"
            r2.<init>(r7, r5, r6)
            java.util.ArrayList r5 = r10.f85192b
            r5.add(r2)
            yb.b r2 = new yb.b
            java.lang.String r6 = "Ok"
            yb.b$b r7 = p496yb.b.EnumC0893b.Action
            r2.<init>(r6, r7, r4)
            r5.add(r2)
            yb.e r2 = new yb.e
            yb.e$a r5 = yb.e.a.Default
            r6 = 8
            r2.<init>(r5, r6)
            java.util.ArrayList r5 = r10.f85193c
            r5.add(r2)
            lb.a r2 = Oc.c.h()
            nb.a r2 = r2.e()
            r0.f61036a = r8
            r0.f61037b = r9
            r0.f61040e = r4
            java.lang.Object r10 = r2.f(r10, r3, r0)
            if (r10 != r1) goto L8b
            return r1
        L8b:
            yb.d r10 = (p496yb.d) r10
            java.lang.String r8 = r8.f61007a
            boolean r8 = r10.f85202c
            if (r8 == 0) goto L97
            r9.invoke()
            return r3
        L97:
            yb.b r8 = r10.f85200a
            if (r8 == 0) goto L9e
            yb.b$b r9 = r8.f85190d
            goto L9f
        L9e:
            r9 = r3
        L9f:
            yb.b$b r0 = p496yb.b.EnumC0893b.Cancel
            if (r9 != r0) goto La4
            goto Lc0
        La4:
            if (r8 == 0) goto La9
            yb.b$b r8 = r8.f85190d
            goto Laa
        La9:
            r8 = r3
        Laa:
            yb.b$b r9 = p496yb.b.EnumC0893b.Action
            if (r8 != r9) goto Lc0
            java.util.LinkedHashMap r8 = r10.f85201b
            java.util.Objects.toString(r8)
            java.lang.String r9 = "code"
            java.lang.Object r8 = r8.getOrDefault(r9, r3)
            boolean r9 = r8 instanceof java.lang.String
            if (r9 == 0) goto Lc0
            java.lang.String r8 = (java.lang.String) r8
            return r8
        Lc0:
            return r3
    }

    public final java.lang.Object e(com.apple.android.music.storeapi.model.responses.AuthenticateStatus r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof p203jb.f
            if (r0 == 0) goto L13
            r0 = r10
            jb.f r0 = (p203jb.f) r0
            int r1 = r0.f61044d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61044d = r1
            goto L18
        L13:
            jb.f r0 = new jb.f
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f61042b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61044d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            jb.a r8 = r0.f61041a
            p020ai.r.b(r10)
            goto L82
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            p020ai.r.b(r10)
            java.lang.String r10 = r9.getCustomerMessage()
            if (r10 == 0) goto La0
            int r10 = r10.length()
            if (r10 != 0) goto L42
            goto La0
        L42:
            lb.a r10 = Oc.c.h()
            nb.a r10 = r10.e()
            yb.c r2 = new yb.c
            r2.<init>()
            java.lang.String r9 = r9.getCustomerMessage()
            r2.f85196f = r9
            yb.b r9 = new yb.b
            java.lang.String r5 = "AUTHENTICATE_RETRY_BUTTON_CANCEL"
            java.lang.String r5 = r10.a(r5)
            yb.b$b r6 = p496yb.b.EnumC0893b.Cancel
            r9.<init>(r5, r6, r3)
            java.util.ArrayList r5 = r2.f85192b
            r5.add(r9)
            yb.b r9 = new yb.b
            java.lang.String r6 = "AUTHENTICATE_RETRY_BUTTON_RETRY"
            java.lang.String r6 = r10.a(r6)
            yb.b$b r7 = p496yb.b.EnumC0893b.Action
            r9.<init>(r6, r7, r3)
            r5.add(r9)
            r0.f61041a = r8
            r0.f61044d = r4
            java.lang.Object r10 = r10.g(r2, r0)
            if (r10 != r1) goto L82
            return r1
        L82:
            yb.d r10 = (p496yb.d) r10
            java.lang.String r8 = r8.f61007a
            boolean r8 = r10.f85202c
            if (r8 == 0) goto L8d
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L8d:
            yb.b r8 = r10.f85200a
            if (r8 != 0) goto L94
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L94:
            yb.b$b r9 = p496yb.b.EnumC0893b.Cancel
            yb.b$b r8 = r8.f85190d
            if (r8 != r9) goto L9b
            r3 = r4
        L9b:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        La0:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
    }

    public final java.lang.Object f(p150gi.c r11) {
            r10 = this;
            boolean r0 = r11 instanceof p203jb.g
            if (r0 == 0) goto L13
            r0 = r11
            jb.g r0 = (p203jb.g) r0
            int r1 = r0.f61047c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61047c = r1
            goto L18
        L13:
            jb.g r0 = new jb.g
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r10 = r0.f61045a
            fi.a r11 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f61047c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r10)
            goto L9b
        L27:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L2f:
            p020ai.r.b(r10)
            lb.a r10 = Oc.c.h()
            nb.a r10 = r10.e()
            java.lang.String r1 = "EMPTY_ACCOUNT_BUTTON_USE_EXISTING"
            java.lang.String r1 = r10.a(r1)
            java.lang.String r3 = "EMPTY_ACCOUNT_BUTTON_CREATE_ACCOUNT"
            java.lang.String r3 = r10.a(r3)
            java.lang.String r4 = "EMPTY_ACCOUNT_BUTTON_CANCEL"
            java.lang.String r4 = r10.a(r4)
            java.lang.String r5 = "EMPTY_ACCOUNT_TITLE"
            java.lang.String r5 = r10.a(r5)
            yb.c r6 = new yb.c
            r6.<init>()
            yb.c$c r7 = p496yb.c.EnumC0895c.Vertical
            java.lang.String r8 = "style"
            kotlin.jvm.internal.l.g(r7, r8)
            r6.f85199i = r7
            yb.b r7 = new yb.b
            yb.b$b r8 = p496yb.b.EnumC0893b.Action
            jb.a$a r9 = p203jb.a.EnumC0727a.UseExisting
            int r9 = r9.ordinal()
            r7.<init>(r1, r8, r9)
            java.util.ArrayList r1 = r6.f85192b
            r1.add(r7)
            yb.b r7 = new yb.b
            jb.a$a r9 = p203jb.a.EnumC0727a.CreateAccount
            int r9 = r9.ordinal()
            r7.<init>(r3, r8, r9)
            r1.add(r7)
            yb.b r3 = new yb.b
            yb.b$b r7 = p496yb.b.EnumC0893b.Cancel
            jb.a$a r8 = p203jb.a.EnumC0727a.Cancelled
            int r8 = r8.ordinal()
            r3.<init>(r4, r7, r8)
            r1.add(r3)
            r6.f85196f = r5
            r0.f61047c = r2
            java.lang.Object r10 = r10.g(r6, r0)
            if (r10 != r11) goto L9b
            return r11
        L9b:
            yb.d r10 = (p496yb.d) r10
            boolean r11 = r10.f85202c
            if (r11 == 0) goto La4
            jb.a$a r10 = p203jb.a.EnumC0727a.Cancelled
            return r10
        La4:
            yb.b r10 = r10.f85200a
            if (r10 == 0) goto Lb3
            hi.a r11 = p203jb.a.EnumC0727a.a()
            int r10 = r10.f85189c
            java.lang.Object r10 = r11.get(r10)
            return r10
        Lb3:
            jb.a$a r10 = p203jb.a.EnumC0727a.Failed
            return r10
    }
}
