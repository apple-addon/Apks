package p301ob;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Zj.c f67263d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.foothill.impl.e f67264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ob.e.b f67265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f67266c;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<ob.e.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ ob.e.a[] $VALUES = null;
        public static final ob.e.a AccountCreation = null;
        private final int value;

        static {
                ob.e$a r0 = new ob.e$a
                r0.<init>()
                ob.e.a.AccountCreation = r0
                ob.e$a[] r0 = new ob.e.a[]{r0}
                ob.e.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                ob.e.a.$ENTRIES = r0
                return
        }

        public a() {
                r2 = this;
                java.lang.String r0 = "AccountCreation"
                r1 = 0
                r2.<init>(r0, r1)
                r0 = 100
                r2.value = r0
                return
        }

        public static ob.e.a valueOf(java.lang.String r1) {
                java.lang.Class<ob.e$a> r0 = ob.e.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ob.e$a r1 = (ob.e.a) r1
                return r1
        }

        public static ob.e.a[] values() {
                ob.e$a[] r0 = ob.e.a.$VALUES
                java.lang.Object r0 = r0.clone()
                ob.e$a[] r0 = (ob.e.a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<ob.e.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ ob.e.b[] $VALUES = null;
        public static final ob.e.b Default = null;
        public static final ob.e.b TimeLimited = null;

        static {
                ob.e$b r0 = new ob.e$b
                java.lang.String r1 = "Default"
                r2 = 0
                r0.<init>(r1, r2)
                ob.e.b.Default = r0
                ob.e$b r1 = new ob.e$b
                java.lang.String r2 = "TimeLimited"
                r3 = 1
                r1.<init>(r2, r3)
                ob.e.b.TimeLimited = r1
                ob.e$b[] r0 = new ob.e.b[]{r0, r1}
                ob.e.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                ob.e.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static ob.e.b valueOf(java.lang.String r1) {
                java.lang.Class<ob.e$b> r0 = ob.e.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ob.e$b r1 = (ob.e.b) r1
                return r1
        }

        public static ob.e.b[] values() {
                ob.e$b[] r0 = ob.e.b.$VALUES
                java.lang.Object r0 = r0.clone()
                ob.e$b[] r0 = (ob.e.b[]) r0
                return r0
        }
    }

    static {
            Zj.c r0 = Zj.d.a()
            p301ob.e.f67263d = r0
            return
    }

    public /* synthetic */ e(com.apple.android.music.foothill.impl.e r2) {
            r1 = this;
            ob.e$b r0 = ob.e.b.Default
            r1.<init>(r2, r0)
            return
    }

    public e(com.apple.android.music.foothill.impl.e r2, ob.e.b r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f67264a = r2
            r1.f67265b = r3
            java.lang.Class<ob.e> r2 = p301ob.e.class
            java.lang.String r2 = r2.getSimpleName()
            r1.f67266c = r2
            return
    }

    public static java.lang.String h(java.lang.String[] r9, java.lang.String[] r10, com.apple.android.music.storeapi.modelprivate.Headers r11, java.util.Map r12) {
            java.lang.String r0 = "bagHeadersArray"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "bagParamsArray"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.g(r12, r0)
            int r0 = r9.length
            java.lang.String r1 = ""
            r2 = 0
            r3 = r2
        L19:
            r4 = 1
            if (r3 >= r0) goto L65
            r5 = r9[r3]
            java.util.Iterator r6 = r11.iterator()
        L22:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L62
            java.lang.Object r7 = r6.next()
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r8 = r7.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.CharSequence r8 = Gj.A.k0(r8)
            java.lang.String r8 = r8.toString()
            boolean r8 = Gj.w.y(r5, r8, r4)
            if (r8 == 0) goto L22
            java.lang.Object r7 = r7.getSecond()
            java.lang.String r7 = r7.toString()
            java.lang.CharSequence r7 = Gj.A.k0(r7)
            java.lang.String r7 = r7.toString()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            r8.append(r7)
            java.lang.String r1 = r8.toString()
            goto L22
        L62:
            int r3 = r3 + 1
            goto L19
        L65:
            int r9 = r10.length
        L66:
            if (r2 >= r9) goto Lb3
            r11 = r10[r2]
            java.util.Set r0 = r12.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L72:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lb0
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r5 = r3.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.CharSequence r5 = Gj.A.k0(r5)
            java.lang.String r5 = r5.toString()
            boolean r5 = Gj.w.y(r11, r5, r4)
            if (r5 == 0) goto L72
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.CharSequence r3 = Gj.A.k0(r3)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            r5.append(r3)
            java.lang.String r1 = r5.toString()
            goto L72
        Lb0:
            int r2 = r2 + 1
            goto L66
        Lb3:
            return r1
    }

    public static boolean i(android.net.Uri r9, java.util.Map r10) {
            java.lang.String r0 = r9.getLastPathSegment()
            r1 = 0
            if (r0 == 0) goto Lf
            int r2 = r0.length()
            if (r2 != 0) goto Lf
            goto Lc0
        Lf:
            java.lang.String r2 = r9.getPath()
            if (r2 == 0) goto L1d
            int r2 = r2.length()
            if (r2 != 0) goto L1d
            goto Lc0
        L1d:
            java.lang.String r2 = "MZDaap"
            java.lang.Object r2 = r10.get(r2)
            boolean r3 = kotlin.jvm.internal.J.f(r2)
            r4 = 0
            if (r3 == 0) goto L2d
            java.util.List r2 = (java.util.List) r2
            goto L2e
        L2d:
            r2 = r4
        L2e:
            if (r2 == 0) goto L69
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
            r5 = r1
        L38:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L69
            java.lang.Object r6 = r3.next()
            int r7 = r5 + 1
            if (r5 < 0) goto L65
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r8 = "cloudArtworkInfo"
            boolean r8 = kotlin.jvm.internal.l.c(r6, r8)
            if (r8 == 0) goto L56
            java.lang.String r6 = "cloud-artwork-info"
            r2.set(r5, r6)
            goto L63
        L56:
            java.lang.String r8 = "cloudLyricsInfo"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            if (r6 == 0) goto L63
            java.lang.String r6 = "cloud-lyrics-info"
            r2.set(r5, r6)
        L63:
            r5 = r7
            goto L38
        L65:
            p042bi.o.z()
            throw r4
        L69:
            java.util.Set r2 = r10.keySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L73:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lc0
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r5 = r9.getPath()
            if (r5 == 0) goto L73
            boolean r5 = Gj.A.F(r5, r3, r1)
            r6 = 1
            if (r5 != r6) goto L73
            java.lang.Object r3 = r10.get(r3)
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 == 0) goto L97
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            goto L98
        L97:
            r3 = r4
        L98:
            if (r3 == 0) goto L73
            java.util.Iterator r3 = r3.iterator()
        L9e:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L73
            java.lang.Object r5 = r3.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r7 = Gj.w.y(r0, r5, r1)
            if (r7 == 0) goto Lb1
            goto Lbf
        Lb1:
            java.lang.String r7 = "([A-Z])"
            java.lang.String r8 = " $1"
            java.lang.String r5 = Gj.w.B(r5, r7, r8)
            boolean r5 = Gj.w.y(r0, r5, r1)
            if (r5 == 0) goto L9e
        Lbf:
            return r6
        Lc0:
            return r1
    }

    public final java.lang.Object a(p150gi.c r9) {
            r8 = this;
            boolean r0 = r9 instanceof p301ob.f
            if (r0 == 0) goto L13
            r0 = r9
            ob.f r0 = (p301ob.f) r0
            int r1 = r0.f67271e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67271e = r1
            goto L18
        L13:
            ob.f r0 = new ob.f
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f67269c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67271e
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L45
            if (r2 == r6) goto L3b
            if (r2 != r5) goto L33
            Zj.a r8 = r0.f67268b
            ob.e r0 = r0.f67267a
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L30
            goto L74
        L30:
            r9 = move-exception
            goto Laa
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            Zj.a r8 = r0.f67268b
            ob.e r2 = r0.f67267a
            p020ai.r.b(r9)
            r9 = r8
            r8 = r2
            goto L5d
        L45:
            p020ai.r.b(r9)
            com.apple.android.music.foothill.impl.e r9 = r8.f67264a
            boolean r9 = r9.f43111d
            if (r9 != 0) goto Le0
            r0.f67267a = r8
            Zj.c r9 = p301ob.e.f67263d
            r0.f67268b = r9
            r0.f67271e = r6
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L5d
            goto L6f
        L5d:
            com.apple.android.music.foothill.impl.e r2 = r8.f67264a     // Catch: java.lang.Throwable -> Ld8
            boolean r2 = r2.f43111d     // Catch: java.lang.Throwable -> Ld8
            if (r2 != 0) goto Ld2
            r0.f67267a = r8     // Catch: java.lang.Throwable -> La8
            r0.f67268b = r9     // Catch: java.lang.Throwable -> La8
            r0.f67271e = r5     // Catch: java.lang.Throwable -> La8
            java.lang.Object r0 = r8.b(r0)     // Catch: java.lang.Throwable -> La8
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r7 = r0
            r0 = r8
            r8 = r9
            r9 = r7
        L74:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L30
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L30
            if (r9 != 0) goto La1
            r0.getClass()     // Catch: java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.impl.e r9 = r0.f67264a     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.javanative.FPSAPContextRef r0 = r9.f43109b     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            if (r0 == 0) goto L8a
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r1 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            r1.FairPlaySAPTeardown(r0)     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
        L8a:
            r9.f43111d = r3     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.javanative.FairPlayHWInfo r0 = r9.f43110c     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            if (r0 == 0) goto L93
            r0.deallocate()     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
        L93:
            r9.f43110c = r4     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.javanative.FPSAPContextRef r0 = r9.f43109b     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            if (r0 == 0) goto L9c
            r0.deallocate()     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
        L9c:
            r9.f43109b = r4     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
            r9.f()     // Catch: R8.b -> La1 java.lang.Throwable -> Ld0
        La1:
            r9 = r8
            goto Ld2
        La3:
            r7 = r0
            r0 = r8
            r8 = r9
            r9 = r7
            goto Laa
        La8:
            r0 = move-exception
            goto La3
        Laa:
            r0.getClass()     // Catch: java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.impl.e r0 = r0.f67264a     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.javanative.FPSAPContextRef r1 = r0.f43109b     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            if (r1 == 0) goto Lb8
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r2 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            r2.FairPlaySAPTeardown(r1)     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
        Lb8:
            r0.f43111d = r3     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.javanative.FairPlayHWInfo r1 = r0.f43110c     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            if (r1 == 0) goto Lc1
            r1.deallocate()     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
        Lc1:
            r0.f43110c = r4     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            com.apple.android.music.foothill.javanative.FPSAPContextRef r1 = r0.f43109b     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            if (r1 == 0) goto Lca
            r1.deallocate()     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
        Lca:
            r0.f43109b = r4     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
            r0.f()     // Catch: R8.b -> Lcf java.lang.Throwable -> Ld0
        Lcf:
            throw r9     // Catch: java.lang.Throwable -> Ld0
        Ld0:
            r9 = move-exception
            goto Ldc
        Ld2:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Ld8
            r9.b(r4)
            goto Le0
        Ld8:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        Ldc:
            r8.b(r4)
            throw r9
        Le0:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public final java.lang.Object b(p150gi.c r24) {
            r23 = this;
            r0 = r23
            r1 = r24
            boolean r2 = r1 instanceof p301ob.g
            if (r2 == 0) goto L17
            r2 = r1
            ob.g r2 = (p301ob.g) r2
            int r3 = r2.f67279h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f67279h = r3
            goto L1c
        L17:
            ob.g r2 = new ob.g
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f67277f
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f67279h
            r5 = 3
            r6 = 1
            r7 = 0
            r8 = 2
            r9 = 0
            if (r4 == 0) goto L58
            if (r4 == r6) goto L52
            if (r4 == r8) goto L48
            if (r4 != r5) goto L40
            int r0 = r2.f67276e
            int r4 = r2.f67275d
            java.lang.String r8 = r2.f67274c
            java.lang.Object r10 = r2.f67273b
            byte[] r10 = (byte[]) r10
            ob.e r11 = r2.f67272a
            p020ai.r.b(r1)
            goto L11a
        L40:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L48:
            java.lang.Object r0 = r2.f67273b
            com.apple.android.music.storeapi.model.Bag r0 = (com.apple.android.music.storeapi.model.Bag) r0
            ob.e r4 = r2.f67272a
            p020ai.r.b(r1)
            goto L89
        L52:
            ob.e r0 = r2.f67272a
            p020ai.r.b(r1)
            goto L6b
        L58:
            p020ai.r.b(r1)
            lb.b r1 = D1.v.e()
            r2.f67272a = r0
            r2.f67279h = r6
            java.lang.Object r1 = p243lb.b.b(r1, r7, r2, r5)
            if (r1 != r3) goto L6b
            goto L119
        L6b:
            com.apple.android.music.storeapi.model.Bag r1 = (com.apple.android.music.storeapi.model.Bag) r1
            java.lang.String r4 = "sign-sap-setup-cert"
            java.lang.Object r4 = r1.valueFromPath(r7, r4)
            java.lang.String r4 = (java.lang.String) r4
            r2.f67272a = r0
            r2.f67273b = r1
            r2.f67279h = r8
            java.io.Serializable r4 = r0.c(r4, r2)
            if (r4 != r3) goto L83
            goto L119
        L83:
            r22 = r4
            r4 = r0
            r0 = r1
            r1 = r22
        L89:
            r14 = r1
            byte[] r14 = (byte[]) r14
            if (r14 == 0) goto L1c7
            java.lang.String r1 = r4.f67266c
            ob.e$b r1 = r4.f67265b
            ob.e$b r8 = ob.e.b.TimeLimited
            if (r1 != r8) goto L98
            r1 = r6
            goto L99
        L98:
            r1 = r9
        L99:
            com.apple.android.music.foothill.impl.e r8 = r4.f67264a
            r8.getClass()
            org.bytedeco.javacpp.BytePointer r16 = new org.bytedeco.javacpp.BytePointer
            r16.<init>()
            org.bytedeco.javacpp.IntPointer r10 = new org.bytedeco.javacpp.IntPointer
            int[] r11 = new int[]{r6}
            r10.<init>(r11)
            org.bytedeco.javacpp.IntPointer r11 = new org.bytedeco.javacpp.IntPointer
            int[] r12 = new int[]{r6}
            r11.<init>(r12)
            r17 = r10
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r10 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            r10.getClass()
            if (r1 == 0) goto Lc3
            int r12 = com.apple.android.music.foothill.javanative.FootHillPublic.access$getKFPSAP_STORE_PRIME$cp()
            goto Lc7
        Lc3:
            int r12 = com.apple.android.music.foothill.javanative.FootHillPublic.access$getKFPSAP_STORE$cp()
        Lc7:
            com.apple.android.music.foothill.javanative.FairPlayHWInfo r13 = r8.f43110c
            com.apple.android.music.foothill.javanative.FPSAPContextRef r8 = r8.f43109b
            int r15 = r14.length
            r18 = r11
            r11 = r12
            r12 = r13
            r13 = r8
            int r8 = r10.FairPlaySAPExchange(r11, r12, r13, r14, r15, r16, r17, r18)
            r11 = r10
            r10 = r16
            H1.a.n(r8)
            int r8 = r18.get()
            int r12 = com.apple.android.music.foothill.javanative.FootHillPublic.access$getKFPSAPMSGNegotiating$cp()
            if (r8 != r12) goto L1ad
            int r8 = r17.get()
            long r12 = (long) r8
            byte[] r8 = Pb.e.f(r10, r12)
            r11.FairPlayDisposeStorage(r10)
            java.lang.String r10 = "sign-sap-setup"
            java.lang.Object r0 = r0.valueFromPath(r7, r10)
            java.lang.String r0 = (java.lang.String) r0
            r11 = r4
            r10 = r8
            r8 = r0
            r4 = r1
            r0 = r9
        Lfe:
            com.apple.android.music.foothill.impl.e r1 = r11.f67264a
            boolean r1 = r1.f43111d
            if (r1 != 0) goto L1a1
            if (r8 == 0) goto L1a1
            int r1 = r10.length
            r2.f67272a = r11
            r2.f67273b = r10
            r2.f67274c = r8
            r2.f67275d = r4
            r2.f67276e = r0
            r2.f67279h = r5
            java.io.Serializable r1 = r11.d(r2, r8, r10)
            if (r1 != r3) goto L11a
        L119:
            return r3
        L11a:
            byte[] r1 = (byte[]) r1
            if (r1 == 0) goto L192
            com.apple.android.music.foothill.impl.e r12 = r11.f67264a
            if (r4 == 0) goto L124
            r13 = r6
            goto L125
        L124:
            r13 = r9
        L125:
            r12.getClass()
            org.bytedeco.javacpp.BytePointer r18 = new org.bytedeco.javacpp.BytePointer
            r18.<init>()
            org.bytedeco.javacpp.IntPointer r14 = new org.bytedeco.javacpp.IntPointer
            int[] r15 = new int[]{r6}
            r14.<init>(r15)
            org.bytedeco.javacpp.IntPointer r15 = new org.bytedeco.javacpp.IntPointer
            int[] r5 = new int[]{r6}
            r15.<init>(r5)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r5 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            r5.getClass()
            if (r13 == 0) goto L14d
            int r13 = com.apple.android.music.foothill.javanative.FootHillPublic.access$getKFPSAP_STORE_PRIME$cp()
        L14a:
            r19 = r14
            goto L152
        L14d:
            int r13 = com.apple.android.music.foothill.javanative.FootHillPublic.access$getKFPSAP_STORE$cp()
            goto L14a
        L152:
            com.apple.android.music.foothill.javanative.FairPlayHWInfo r14 = r12.f43110c
            r20 = r15
            com.apple.android.music.foothill.javanative.FPSAPContextRef r15 = r12.f43109b
            r21 = r7
            int r7 = r1.length
            r16 = r1
            r17 = r7
            r1 = r12
            r12 = r5
            int r5 = r12.FairPlaySAPExchange(r13, r14, r15, r16, r17, r18, r19, r20)
            r7 = r18
            H1.a.n(r5)
            int r5 = r20.get()
            int r13 = com.apple.android.music.foothill.javanative.FootHillPublic.access$getKFPSAPComplete$cp()
            if (r5 != r13) goto L17a
            r12.FairPlayDisposeStorage(r7)
            r1.f43111d = r6
            goto L194
        L17a:
            R8.a r0 = R8.a.UnexpectedState
            int r1 = r20.get()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Must be complete, but instead is "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            H1.a.m(r0, r1)
            throw r21
        L192:
            r21 = r7
        L194:
            r1 = 5
            if (r0 <= r1) goto L19a
            java.lang.String r0 = r11.f67266c
            goto L1a1
        L19a:
            int r0 = r0 + 1
            r7 = r21
            r5 = 3
            goto Lfe
        L1a1:
            com.apple.android.music.foothill.impl.e r0 = r11.f67264a
            boolean r0 = r0.f43111d
            if (r0 == 0) goto L1aa
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L1aa:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L1ad:
            r21 = r7
            R8.a r0 = R8.a.UnexpectedState
            int r1 = r18.get()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Must be negotiating, but instead is "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            H1.a.m(r0, r1)
            throw r21
        L1c7:
            java.lang.String r0 = r4.f67266c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
    }

    public final java.io.Serializable c(java.lang.String r6, p150gi.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof p301ob.h
            if (r0 == 0) goto L13
            r0 = r7
            ob.h r0 = (p301ob.h) r0
            int r1 = r0.f67283d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67283d = r1
            goto L18
        L13:
            ob.h r0 = new ob.h
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f67281b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67283d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            ob.e r5 = r0.f67280a
            p020ai.r.b(r7)
            goto L5c
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r7)
            android.net.Uri r6 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L3a:
            r6 = r4
        L3b:
            if (r6 != 0) goto L3e
            return r4
        L3e:
            com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r7.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Builder r6 = r7.setUri(r6)
            com.apple.android.music.storeapi.modelprivate.Request r6 = r6.build()
            sb.d$b r7 = p382sb.d.f75574a
            sb.c r7 = sb.d.a.a()
            r0.f67280a = r5
            r0.f67283d = r3
            java.lang.Object r7 = r7.a(r6, r0)
            if (r7 != r1) goto L5c
            return r1
        L5c:
            com.apple.android.music.storeapi.modelprivate.Response r7 = (com.apple.android.music.storeapi.modelprivate.Response) r7
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            byte[] r7 = r7.getBody()
            r6.<init>(r7)
            com.apple.android.music.storeapi.bplist.a r6 = com.apple.android.music.storeapi.bplist.h.a(r6)
            java.util.ArrayList r7 = r6.f50556a
            int r7 = r7.size()
            if (r7 <= 0) goto La3
            java.util.ArrayList r6 = r6.f50556a
            r7 = 0
            java.lang.Object r0 = r6.get(r7)
            boolean r0 = r0 instanceof java.util.Map
            if (r0 == 0) goto La3
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r6 instanceof java.util.Map
            if (r7 == 0) goto L89
            java.util.Map r6 = (java.util.Map) r6
            goto L8a
        L89:
            r6 = r4
        L8a:
            if (r6 == 0) goto La3
            java.lang.String r7 = "sign-sap-setup-cert"
            boolean r0 = r6.containsKey(r7)
            if (r0 == 0) goto La3
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r6 instanceof byte[]
            if (r7 == 0) goto L9f
            byte[] r6 = (byte[]) r6
            goto La0
        L9f:
            r6 = r4
        La0:
            if (r6 == 0) goto La3
            return r6
        La3:
            java.lang.String r5 = r5.f67266c
            return r4
    }

    public final java.io.Serializable d(p150gi.c r6, java.lang.String r7, byte[] r8) {
            r5 = this;
            boolean r0 = r6 instanceof p301ob.i
            if (r0 == 0) goto L13
            r0 = r6
            ob.i r0 = (p301ob.i) r0
            int r1 = r0.f67286c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67286c = r1
            goto L18
        L13:
            ob.i r0 = new ob.i
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.f67284a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f67286c
            java.lang.String r2 = "sign-sap-setup-buffer"
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2a
            p020ai.r.b(r5)
            goto L91
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r5)
            android.net.Uri r5 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L3a:
            r5 = r4
        L3b:
            if (r5 != 0) goto L3f
            goto Lda
        L3f:
            com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r7.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = r7.setMethod(r1)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = r7.setUri(r5)
            java.lang.String r7 = "Content-Type"
            java.lang.String r1 = "application/x-www-form-urlencoded"
            com.apple.android.music.storeapi.modelprivate.Request$Builder r5 = r5.addHeader(r7, r1)
            com.apple.android.music.storeapi.modelprivate.Request r5 = r5.build()
            com.apple.android.music.storeapi.bplist.a r7 = new com.apple.android.music.storeapi.bplist.a
            r7.<init>()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r2, r8)
            java.util.Map r8 = p042bi.G.o(r1)
            r7.a(r8)
            java.lang.String r7 = com.apple.android.music.storeapi.bplist.i.a(r7)
            java.lang.String r8 = "serialize(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            byte[] r7 = r7.getBytes(r8)
            java.lang.String r8 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            r5.setBody(r7)
            sb.d$b r7 = p382sb.d.f75574a
            sb.c r7 = sb.d.a.a()
            r0.f67286c = r3
            java.lang.Object r5 = r7.a(r5, r0)
            if (r5 != r6) goto L91
            return r6
        L91:
            com.apple.android.music.storeapi.modelprivate.Response r5 = (com.apple.android.music.storeapi.modelprivate.Response) r5
            byte[] r6 = r5.getBody()
            int r6 = r6.length
            if (r6 != 0) goto L9b
            goto Lda
        L9b:
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            byte[] r5 = r5.getBody()
            r6.<init>(r5)
            com.apple.android.music.storeapi.bplist.a r5 = com.apple.android.music.storeapi.bplist.h.a(r6)
            java.util.ArrayList r6 = r5.f50556a
            int r6 = r6.size()
            if (r6 <= 0) goto Lda
            java.util.ArrayList r5 = r5.f50556a
            r6 = 0
            java.lang.Object r7 = r5.get(r6)
            boolean r7 = r7 instanceof java.util.Map
            if (r7 == 0) goto Lda
            java.lang.Object r5 = r5.get(r6)
            boolean r6 = r5 instanceof java.util.Map
            if (r6 == 0) goto Lc6
            java.util.Map r5 = (java.util.Map) r5
            goto Lc7
        Lc6:
            r5 = r4
        Lc7:
            if (r5 == 0) goto Lda
            boolean r6 = r5.containsKey(r2)
            if (r6 == 0) goto Lda
            java.lang.Object r5 = r5.get(r2)
            boolean r6 = r5 instanceof byte[]
            if (r6 == 0) goto Lda
            r4 = r5
            byte[] r4 = (byte[]) r4
        Lda:
            return r4
    }

    public final java.io.Serializable e(ob.e.a r13, byte[] r14, p150gi.c r15) {
            r12 = this;
            boolean r0 = r15 instanceof p301ob.j
            if (r0 == 0) goto L13
            r0 = r15
            ob.j r0 = (p301ob.j) r0
            int r1 = r0.f67292f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67292f = r1
            goto L18
        L13:
            ob.j r0 = new ob.j
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.f67290d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67292f
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L43
            if (r2 == r3) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r12 = r0.f67287a
            byte[] r12 = (byte[]) r12
            p020ai.r.b(r15)
            return r12
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            byte[] r14 = r0.f67289c
            ob.e$a r13 = r0.f67288b
            java.lang.Object r12 = r0.f67287a
            ob.e r12 = (p301ob.e) r12
            p020ai.r.b(r15)
        L41:
            r8 = r14
            goto L55
        L43:
            p020ai.r.b(r15)
            r0.f67287a = r12
            r0.f67288b = r13
            r0.f67289c = r14
            r0.f67292f = r3
            java.lang.Object r15 = r12.a(r0)
            if (r15 != r1) goto L41
            goto L98
        L55:
            com.apple.android.music.foothill.impl.e r14 = r12.f67264a
            int r7 = r13.a()
            r14.getClass()
            java.lang.String r13 = "data"
            kotlin.jvm.internal.l.g(r8, r13)
            org.bytedeco.javacpp.BytePointer r10 = new org.bytedeco.javacpp.BytePointer
            r10.<init>()
            org.bytedeco.javacpp.IntPointer r11 = new org.bytedeco.javacpp.IntPointer
            int[] r13 = new int[]{r3}
            r11.<init>(r13)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r5 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            com.apple.android.music.foothill.javanative.FPSAPContextRef r6 = r14.f43109b
            int r9 = r8.length
            int r13 = r5.FairPlaySAPPrimeForAction(r6, r7, r8, r9, r10, r11)
            H1.a.n(r13)
            int r13 = r11.get()
            long r13 = (long) r13
            byte[] r13 = Pb.e.f(r10, r13)
            int r14 = r13.length
            if (r14 != 0) goto L99
            r0.f67287a = r13
            r14 = 0
            r0.f67288b = r14
            r0.f67289c = r14
            r0.f67292f = r4
            java.lang.Object r12 = r12.f(r0)
            if (r12 != r1) goto L99
        L98:
            return r1
        L99:
            return r13
    }

    public final java.lang.Object f(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p301ob.k
            if (r0 == 0) goto L13
            r0 = r5
            ob.k r0 = (p301ob.k) r0
            int r1 = r0.f67297e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67297e = r1
            goto L18
        L13:
            ob.k r0 = new ob.k
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f67295c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67297e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            Zj.c r4 = r0.f67294b
            ob.e r0 = r0.f67293a
            p020ai.r.b(r5)
            r5 = r4
            r4 = r0
            goto L47
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r5)
            r0.f67293a = r4
            Zj.c r5 = p301ob.e.f67263d
            r0.f67294b = r5
            r0.f67297e = r3
            java.lang.Object r0 = r5.a(r0)
            if (r0 != r1) goto L47
            return r1
        L47:
            r0 = 0
            r4.getClass()     // Catch: java.lang.Throwable -> L76
            com.apple.android.music.foothill.impl.e r4 = r4.f67264a     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            com.apple.android.music.foothill.javanative.FPSAPContextRef r1 = r4.f43109b     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            if (r1 == 0) goto L56
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r2 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            r2.FairPlaySAPTeardown(r1)     // Catch: R8.b -> L6e java.lang.Throwable -> L76
        L56:
            r1 = 0
            r4.f43111d = r1     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            com.apple.android.music.foothill.javanative.FairPlayHWInfo r1 = r4.f43110c     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            if (r1 == 0) goto L60
            r1.deallocate()     // Catch: R8.b -> L6e java.lang.Throwable -> L76
        L60:
            r4.f43110c = r0     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            com.apple.android.music.foothill.javanative.FPSAPContextRef r1 = r4.f43109b     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            if (r1 == 0) goto L69
            r1.deallocate()     // Catch: R8.b -> L6e java.lang.Throwable -> L76
        L69:
            r4.f43109b = r0     // Catch: R8.b -> L6e java.lang.Throwable -> L76
            r4.f()     // Catch: R8.b -> L6e java.lang.Throwable -> L76
        L6e:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L76
            r5.b(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L76:
            r4 = move-exception
            r5.b(r0)
            throw r4
    }

    public final java.io.Serializable g(byte[] r6, p150gi.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof p301ob.l
            if (r0 == 0) goto L13
            r0 = r7
            ob.l r0 = (p301ob.l) r0
            int r1 = r0.f67302e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67302e = r1
            goto L18
        L13:
            ob.l r0 = new ob.l
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f67300c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67302e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.f67298a
            byte[] r5 = (byte[]) r5
            p020ai.r.b(r7)
            return r5
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            byte[] r6 = r0.f67299b
            java.lang.Object r5 = r0.f67298a
            ob.e r5 = (p301ob.e) r5
            p020ai.r.b(r7)
            goto L50
        L40:
            p020ai.r.b(r7)
            r0.f67298a = r5
            r0.f67299b = r6
            r0.f67302e = r4
            java.lang.Object r7 = r5.a(r0)
            if (r7 != r1) goto L50
            goto L66
        L50:
            com.apple.android.music.foothill.impl.e r7 = r5.f67264a
            byte[] r6 = r7.i(r6)
            int r7 = r6.length
            if (r7 != 0) goto L67
            r0.f67298a = r6
            r7 = 0
            r0.f67299b = r7
            r0.f67302e = r3
            java.lang.Object r5 = r5.f(r0)
            if (r5 != r1) goto L67
        L66:
            return r1
        L67:
            return r6
    }
}
