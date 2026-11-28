package p301ob;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements java.lang.AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.foothill.impl.b f67245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ob.b.a f67246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f67247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.foothill.javanative.FPDIInterface.FPDIContextRef f67248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p301ob.b.EnumC0789b f67249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile java.lang.Exception f67250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Zj.c f67251g;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<ob.b.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ ob.b.a[] $VALUES = null;
        public static final ob.b.a Basic = null;
        public static final ob.b.a Basic_Prime = null;
        public static final ob.b.a Full = null;

        static {
                ob.b$a r0 = new ob.b$a
                java.lang.String r1 = "Basic"
                r2 = 0
                r0.<init>(r1, r2)
                ob.b.a.Basic = r0
                ob.b$a r1 = new ob.b$a
                java.lang.String r2 = "Full"
                r3 = 1
                r1.<init>(r2, r3)
                ob.b.a.Full = r1
                ob.b$a r2 = new ob.b$a
                java.lang.String r3 = "Basic_Prime"
                r4 = 2
                r2.<init>(r3, r4)
                ob.b.a.Basic_Prime = r2
                ob.b$a[] r0 = new ob.b.a[]{r0, r1, r2}
                ob.b.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                ob.b.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static ob.b.a valueOf(java.lang.String r1) {
                java.lang.Class<ob.b$a> r0 = ob.b.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ob.b$a r1 = (ob.b.a) r1
                return r1
        }

        public static ob.b.a[] values() {
                ob.b$a[] r0 = ob.b.a.$VALUES
                java.lang.Object r0 = r0.clone()
                ob.b$a[] r0 = (ob.b.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: ob.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0789b extends java.lang.Enum<p301ob.b.EnumC0789b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ p301ob.b.EnumC0789b[] $VALUES = null;
        public static final p301ob.b.EnumC0789b Established = null;
        public static final p301ob.b.EnumC0789b Invalid = null;

        static {
                ob.b$b r0 = new ob.b$b
                java.lang.String r1 = "Invalid"
                r2 = 0
                r0.<init>(r1, r2)
                p301ob.b.EnumC0789b.Invalid = r0
                ob.b$b r1 = new ob.b$b
                java.lang.String r2 = "Established"
                r3 = 1
                r1.<init>(r2, r3)
                p301ob.b.EnumC0789b.Established = r1
                ob.b$b[] r0 = new p301ob.b.EnumC0789b[]{r0, r1}
                p301ob.b.EnumC0789b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                p301ob.b.EnumC0789b.$ENTRIES = r0
                return
        }

        public EnumC0789b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p301ob.b.EnumC0789b valueOf(java.lang.String r1) {
                java.lang.Class<ob.b$b> r0 = p301ob.b.EnumC0789b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ob.b$b r1 = (p301ob.b.EnumC0789b) r1
                return r1
        }

        public static p301ob.b.EnumC0789b[] values() {
                ob.b$b[] r0 = p301ob.b.EnumC0789b.$VALUES
                java.lang.Object r0 = r0.clone()
                ob.b$b[] r0 = (p301ob.b.EnumC0789b[]) r0
                return r0
        }
    }

    public b(com.apple.android.music.foothill.impl.b r2, ob.b.a r3) {
            r1 = this;
            java.lang.String r0 = "sessionType"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f67245a = r2
            r1.f67246b = r3
            java.lang.Class<ob.b> r2 = p301ob.b.class
            java.lang.String r2 = r2.getSimpleName()
            r1.f67247c = r2
            ob.b$b r2 = p301ob.b.EnumC0789b.Invalid
            r1.f67249e = r2
            Zj.c r2 = Zj.d.a()
            r1.f67251g = r2
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Uj.d r2 = Nj.H.a(r2)
            ob.a r3 = new ob.a
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }

    public final java.lang.Object a(ob.b.a r14, p150gi.c r15) {
            r13 = this;
            boolean r0 = r15 instanceof p301ob.c
            if (r0 == 0) goto L13
            r0 = r15
            ob.c r0 = (p301ob.c) r0
            int r1 = r0.f67256e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67256e = r1
            goto L18
        L13:
            ob.c r0 = new ob.c
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f67254c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67256e
            java.lang.String r3 = "session"
            r4 = 1
            java.lang.String r5 = "getBytes(...)"
            r6 = 2
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L43
            if (r2 != r6) goto L3b
            com.apple.android.music.foothill.javanative.FPDIInterface$FPDIContextRef r13 = r0.f67253b
            ob.b r14 = r0.f67252a
            p020ai.r.b(r15)     // Catch: java.lang.Exception -> L35
            r8 = r13
            r13 = r14
            goto L15f
        L35:
            r0 = move-exception
            r13 = r0
            r4 = r13
            r13 = r14
            goto L18c
        L3b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L43:
            com.apple.android.music.foothill.javanative.FPDIInterface$FPDIContextRef r13 = r0.f67253b
            ob.b r14 = r0.f67252a
            p020ai.r.b(r15)     // Catch: java.lang.Exception -> L35
            r8 = r13
            r13 = r14
            goto L110
        L4e:
            p020ai.r.b(r15)
            java.util.Objects.toString(r14)
            r13.close()     // Catch: java.lang.Exception -> L59
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L59
        L59:
            com.apple.android.music.foothill.javanative.FPDIInterface$FPDIAttrRef r15 = new com.apple.android.music.foothill.javanative.FPDIInterface$FPDIAttrRef     // Catch: java.lang.Exception -> L8d
            r15.<init>()     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.javanative.FPDIInterface$FPDIContextRef r2 = new com.apple.android.music.foothill.javanative.FPDIInterface$FPDIContextRef     // Catch: java.lang.Exception -> L8d
            r2.<init>()     // Catch: java.lang.Exception -> L8d
            r13.f67248d = r2     // Catch: java.lang.Exception -> L8d
            ob.b$a r7 = ob.b.a.Full     // Catch: java.lang.Exception -> L8d
            if (r14 != r7) goto L90
            com.apple.android.music.foothill.impl.b r8 = r13.f67245a     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.javanative.FPDIInterface$FPDIFunctionPointers r9 = new com.apple.android.music.foothill.javanative.FPDIInterface$FPDIFunctionPointers     // Catch: java.lang.Exception -> L8d
            r9.<init>()     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.impl.FPDIImpl$FPDIPlatformInit$1 r10 = new com.apple.android.music.foothill.impl.FPDIImpl$FPDIPlatformInit$1     // Catch: java.lang.Exception -> L8d
            r10.<init>(r8)     // Catch: java.lang.Exception -> L8d
            r9.getPlatformID(r10)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.impl.FPDIImpl$FPDIPlatformInit$2 r10 = new com.apple.android.music.foothill.impl.FPDIImpl$FPDIPlatformInit$2     // Catch: java.lang.Exception -> L8d
            r10.<init>(r8)     // Catch: java.lang.Exception -> L8d
            r9.getDRMLicenseChallenge(r10)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r8 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a     // Catch: java.lang.Exception -> L8d
            int r8 = r8.FPDIPlatformInit(r9)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r8)     // Catch: java.lang.Exception -> L8d
            goto L90
        L8a:
            r4 = r14
            goto L18c
        L8d:
            r0 = move-exception
            r14 = r0
            goto L8a
        L90:
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r8 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a     // Catch: java.lang.Exception -> L8d
            int r9 = r8.FPDIAttrInit(r15)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r9)     // Catch: java.lang.Exception -> L8d
            S8.d r9 = S8.d.Low     // Catch: java.lang.Exception -> L8d
            java.lang.String r10 = "privacyLevel"
            kotlin.jvm.internal.l.g(r9, r10)     // Catch: java.lang.Exception -> L8d
            int r9 = r9.a()     // Catch: java.lang.Exception -> L8d
            int r9 = r8.FPDIAttrSetPrivacyLevel(r15, r9)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r9)     // Catch: java.lang.Exception -> L8d
            if (r14 != r7) goto Lb0
            S8.b r7 = S8.b.Full     // Catch: java.lang.Exception -> L8d
            goto Lb2
        Lb0:
            S8.b r7 = S8.b.Basic     // Catch: java.lang.Exception -> L8d
        Lb2:
            java.lang.String r9 = "attestationMode"
            kotlin.jvm.internal.l.g(r7, r9)     // Catch: java.lang.Exception -> L8d
            int r7 = r7.a()     // Catch: java.lang.Exception -> L8d
            int r7 = r8.FPDIAttrSetAttestationMode(r15, r7)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r7)     // Catch: java.lang.Exception -> L8d
            ob.b$a r7 = ob.b.a.Basic_Prime     // Catch: java.lang.Exception -> L8d
            if (r14 != r7) goto Ld8
            S8.c r14 = S8.c.Twenty     // Catch: java.lang.Exception -> L8d
            java.lang.String r7 = "primeMode"
            kotlin.jvm.internal.l.g(r14, r7)     // Catch: java.lang.Exception -> L8d
            int r14 = r14.a()     // Catch: java.lang.Exception -> L8d
            int r14 = r8.FPDIAttrSetPrimeMode(r15, r14)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r14)     // Catch: java.lang.Exception -> L8d
        Ld8:
            org.bytedeco.javacpp.BytePointer r14 = new org.bytedeco.javacpp.BytePointer     // Catch: java.lang.Exception -> L8d
            r14.<init>()     // Catch: java.lang.Exception -> L8d
            org.bytedeco.javacpp.IntPointer r7 = new org.bytedeco.javacpp.IntPointer     // Catch: java.lang.Exception -> L8d
            int[] r9 = new int[]{r4}     // Catch: java.lang.Exception -> L8d
            r7.<init>(r9)     // Catch: java.lang.Exception -> L8d
            int r9 = r8.FPDICreate(r2, r15, r14, r7)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r9)     // Catch: java.lang.Exception -> L8d
            int r7 = r7.get()     // Catch: java.lang.Exception -> L8d
            long r9 = (long) r7     // Catch: java.lang.Exception -> L8d
            byte[] r7 = Pb.e.f(r14, r9)     // Catch: java.lang.Exception -> L8d
            r8.FPDIDataDestroy(r14)     // Catch: java.lang.Exception -> L8d
            int r14 = r8.FPDIAttrDestroy(r15)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r14)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r14 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion     // Catch: java.lang.Exception -> L8d
            r0.f67252a = r13     // Catch: java.lang.Exception -> L8d
            r0.f67253b = r2     // Catch: java.lang.Exception -> L8d
            r0.f67256e = r4     // Catch: java.lang.Exception -> L8d
            java.lang.Object r15 = Hb.k.a(r7, r0)     // Catch: java.lang.Exception -> L8d
            if (r15 != r1) goto L10f
            goto L15e
        L10f:
            r8 = r2
        L110:
            com.apple.android.music.storeapi.model.responses.private.FpdiInitStatus r15 = (com.apple.android.music.storeapi.model.responses.p000private.FpdiInitStatus) r15     // Catch: java.lang.Exception -> L8d
            java.lang.String r14 = r15.getData()     // Catch: java.lang.Exception -> L8d
            java.nio.charset.Charset r15 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L8d
            byte[] r14 = r14.getBytes(r15)     // Catch: java.lang.Exception -> L8d
            kotlin.jvm.internal.l.f(r14, r5)     // Catch: java.lang.Exception -> L8d
            byte[] r9 = com.apple.android.music.storeapi.bplist.e.a(r14)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.impl.b r14 = r13.f67245a     // Catch: java.lang.Exception -> L8d
            kotlin.jvm.internal.l.d(r9)     // Catch: java.lang.Exception -> L8d
            kotlin.jvm.internal.l.g(r8, r3)     // Catch: java.lang.Exception -> L8d
            org.bytedeco.javacpp.BytePointer r11 = new org.bytedeco.javacpp.BytePointer     // Catch: java.lang.Exception -> L8d
            r11.<init>()     // Catch: java.lang.Exception -> L8d
            org.bytedeco.javacpp.IntPointer r12 = new org.bytedeco.javacpp.IntPointer     // Catch: java.lang.Exception -> L8d
            r14 = 0
            int[] r14 = new int[]{r14}     // Catch: java.lang.Exception -> L8d
            r12.<init>(r14)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r7 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a     // Catch: java.lang.Exception -> L8d
            int r10 = r9.length     // Catch: java.lang.Exception -> L8d
            int r14 = r7.FPDIInit(r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r14)     // Catch: java.lang.Exception -> L8d
            int r14 = r12.get()     // Catch: java.lang.Exception -> L8d
            long r14 = (long) r14     // Catch: java.lang.Exception -> L8d
            byte[] r14 = Pb.e.f(r11, r14)     // Catch: java.lang.Exception -> L8d
            r7.FPDIDataDestroy(r11)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r15 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion     // Catch: java.lang.Exception -> L8d
            r0.f67252a = r13     // Catch: java.lang.Exception -> L8d
            r0.f67253b = r8     // Catch: java.lang.Exception -> L8d
            r0.f67256e = r6     // Catch: java.lang.Exception -> L8d
            java.lang.Object r15 = Hb.m.a(r14, r0)     // Catch: java.lang.Exception -> L8d
            if (r15 != r1) goto L15f
        L15e:
            return r1
        L15f:
            com.apple.android.music.storeapi.model.responses.private.FpdiSetupStatus r15 = (com.apple.android.music.storeapi.model.responses.p000private.FpdiSetupStatus) r15     // Catch: java.lang.Exception -> L8d
            java.lang.String r14 = r15.getData()     // Catch: java.lang.Exception -> L8d
            java.nio.charset.Charset r15 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L8d
            byte[] r14 = r14.getBytes(r15)     // Catch: java.lang.Exception -> L8d
            kotlin.jvm.internal.l.f(r14, r5)     // Catch: java.lang.Exception -> L8d
            byte[] r14 = com.apple.android.music.storeapi.bplist.e.a(r14)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.impl.b r15 = r13.f67245a     // Catch: java.lang.Exception -> L8d
            kotlin.jvm.internal.l.d(r14)     // Catch: java.lang.Exception -> L8d
            kotlin.jvm.internal.l.g(r8, r3)     // Catch: java.lang.Exception -> L8d
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r15 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a     // Catch: java.lang.Exception -> L8d
            int r0 = r14.length     // Catch: java.lang.Exception -> L8d
            int r14 = r15.FPDISetup(r8, r14, r0)     // Catch: java.lang.Exception -> L8d
            H1.a.n(r14)     // Catch: java.lang.Exception -> L8d
            ob.b$b r14 = p301ob.b.EnumC0789b.Established     // Catch: java.lang.Exception -> L8d
            r13.f67249e = r14     // Catch: java.lang.Exception -> L8d
            r14 = 0
            r13.f67250f = r14     // Catch: java.lang.Exception -> L8d
            goto L1a5
        L18c:
            java.lang.String r14 = r13.f67247c
            r13.f67250f = r4
            com.google.firebase.crashlytics.FirebaseCrashlytics r14 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            R8.b r0 = new R8.b
            R8.a r1 = R8.a.Failed
            java.lang.String r2 = "Failed to establish the FPDI session!"
            r3 = 0
            r5 = 4
            r0.<init>(r1, r2, r3, r4, r5)
            r14.recordException(r0)
            r13.close()
        L1a5:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }

    public final java.io.Serializable b(byte[] r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p301ob.d
            if (r0 == 0) goto L13
            r0 = r8
            ob.d r0 = (p301ob.d) r0
            int r1 = r0.f67262f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67262f = r1
            goto L18
        L13:
            ob.d r0 = new ob.d
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f67260d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67262f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            Zj.a r6 = r0.f67259c
            byte[] r7 = r0.f67258b
            ob.b r0 = r0.f67257a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L31
            goto L76
        L31:
            r7 = move-exception
            goto L9b
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            Zj.a r6 = r0.f67259c
            byte[] r7 = r0.f67258b
            ob.b r2 = r0.f67257a
            p020ai.r.b(r8)
            r8 = r6
            r6 = r2
            goto L5c
        L48:
            p020ai.r.b(r8)
            r0.f67257a = r6
            r0.f67258b = r7
            Zj.c r8 = r6.f67251g
            r0.f67259c = r8
            r0.f67262f = r4
            java.lang.Object r2 = r8.a(r0)
            if (r2 != r1) goto L5c
            goto L73
        L5c:
            ob.b$b r2 = r6.f67249e     // Catch: java.lang.Throwable -> L99
            ob.b$b r4 = p301ob.b.EnumC0789b.Established     // Catch: java.lang.Throwable -> L99
            if (r2 != r4) goto L63
            goto L78
        L63:
            ob.b$a r2 = r6.f67246b     // Catch: java.lang.Throwable -> L97
            r0.f67257a = r6     // Catch: java.lang.Throwable -> L97
            r0.f67258b = r7     // Catch: java.lang.Throwable -> L97
            r0.f67259c = r8     // Catch: java.lang.Throwable -> L97
            r0.f67262f = r3     // Catch: java.lang.Throwable -> L97
            java.lang.Object r0 = r6.a(r2, r0)     // Catch: java.lang.Throwable -> L97
            if (r0 != r1) goto L74
        L73:
            return r1
        L74:
            r0 = r6
            r6 = r8
        L76:
            r8 = r6
            r6 = r0
        L78:
            r6.getClass()     // Catch: java.lang.Throwable -> L93
            int r0 = r7.length     // Catch: java.lang.Throwable -> L93
            ob.b$a r0 = r6.f67246b     // Catch: java.lang.Throwable -> L93
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L93
            com.apple.android.music.foothill.javanative.FPDIInterface$FPDIContextRef r0 = r6.f67248d     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> L93
            if (r0 == 0) goto L8c
            com.apple.android.music.foothill.impl.b r6 = r6.f67245a     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> L93
            byte[] r6 = r6.a(r0, r7)     // Catch: java.lang.Exception -> L8c java.lang.Throwable -> L93
            goto L8d
        L8c:
            r6 = r5
        L8d:
            r8.b(r5)
            return r6
        L91:
            r7 = r6
            goto L95
        L93:
            r6 = move-exception
            goto L91
        L95:
            r6 = r8
            goto L9b
        L97:
            r7 = move-exception
            goto L95
        L99:
            r6 = move-exception
            goto L91
        L9b:
            r6.b(r5)
            throw r7
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r3 = this;
            r0 = 0
            com.apple.android.music.foothill.javanative.FPDIInterface$FPDIContextRef r1 = r3.f67248d     // Catch: java.lang.Throwable -> L15 R8.b -> L17
            if (r1 == 0) goto Le
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r2 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a     // Catch: java.lang.Throwable -> L15 R8.b -> L17
            int r1 = r2.FPDIDestroy(r1)     // Catch: java.lang.Throwable -> L15 R8.b -> L17
            H1.a.n(r1)     // Catch: java.lang.Throwable -> L15 R8.b -> L17
        Le:
            r3.f67248d = r0
            ob.b$b r0 = p301ob.b.EnumC0789b.Invalid
            r3.f67249e = r0
            return
        L15:
            r1 = move-exception
            goto L2e
        L17:
            r1 = move-exception
            r1.getMessage()     // Catch: java.lang.Throwable -> L15
            R8.a r2 = r1.f16958a     // Catch: java.lang.Throwable -> L15
            r2.name()     // Catch: java.lang.Throwable -> L15
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L15
            r2.recordException(r1)     // Catch: java.lang.Throwable -> L15
            r3.f67248d = r0
            ob.b$b r0 = p301ob.b.EnumC0789b.Invalid
            r3.f67249e = r0
            return
        L2e:
            r3.f67248d = r0
            ob.b$b r0 = p301ob.b.EnumC0789b.Invalid
            r3.f67249e = r0
            throw r1
    }
}
