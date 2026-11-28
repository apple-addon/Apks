package p420ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements p420ub.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f76514a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.operations.decorators.FpdiRequestDecorator", f = "FpdiRequestDecorator.kt", l = {138, 157, 158}, m = "apply")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f76515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.storeapi.modelprivate.Request f76516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f76517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p420ub.c f76518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f76519e;

        public a(p420ub.c r1, p150gi.c r2) {
                r0 = this;
                r0.f76518d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f76517c = r2
                int r2 = r1.f76519e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f76519e = r2
                ub.c r2 = r1.f76518d
                r0 = 0
                java.lang.Object r1 = r2.a(r0, r1)
                return r1
        }
    }

    public c() {
            r1 = this;
            r1.<init>()
            java.lang.Class<ub.c> r0 = p420ub.c.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f76514a = r0
            return
    }

    @Override // p420ub.f
    public final java.lang.Object a(com.apple.android.music.storeapi.modelprivate.Request r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            boolean r3 = r2 instanceof ub.c.a
            if (r3 == 0) goto L19
            r3 = r2
            ub.c$a r3 = (ub.c.a) r3
            int r4 = r3.f76519e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f76519e = r4
            goto L20
        L19:
            ub.c$a r3 = new ub.c$a
            gi.c r2 = (p150gi.c) r2
            r3.<init>(r0, r2)
        L20:
            java.lang.Object r2 = r3.f76517c
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f76519e
            r6 = 1
            r7 = 3
            r8 = 2
            if (r5 == 0) goto L5a
            if (r5 == r6) goto L4b
            if (r5 == r8) goto L42
            if (r5 != r7) goto L3a
            java.lang.Object r0 = r3.f76515a
            com.apple.android.music.storeapi.modelprivate.Request r0 = (com.apple.android.music.storeapi.modelprivate.Request) r0
            p020ai.r.b(r2)
            goto L2a0
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            java.lang.Object r0 = r3.f76515a
            com.apple.android.music.storeapi.modelprivate.Request r0 = (com.apple.android.music.storeapi.modelprivate.Request) r0
            p020ai.r.b(r2)
            goto L27c
        L4b:
            com.apple.android.music.storeapi.modelprivate.Request r0 = r3.f76516b
            java.lang.Object r1 = r3.f76515a
            ub.c r1 = (p420ub.c) r1
            p020ai.r.b(r2)
            r23 = r1
            r1 = r0
            r0 = r23
            goto L6b
        L5a:
            p020ai.r.b(r2)
            r3.f76515a = r0
            r3.f76516b = r1
            r3.f76519e = r6
            java.lang.Object r2 = r0.c(r1, r3)
            if (r2 != r4) goto L6b
            goto L29e
        L6b:
            com.apple.android.music.storeapi.modelprivate.FpdiSignParams r2 = (com.apple.android.music.storeapi.modelprivate.FpdiSignParams) r2
            if (r2 == 0) goto L2d5
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r5 = r2.getFpdiConfig()
            com.apple.android.music.storeapi.modelprivate.SignedAction r9 = r2.getSignedAction()
            com.apple.android.music.storeapi.modelprivate.Actions r9 = r9.getActions()
            kotlin.jvm.internal.l.d(r9)
            r0.getClass()
            r0 = 0
            byte[] r10 = new byte[r0]
            java.lang.String[] r5 = r5.getOrder()
            int r11 = r5.length
            r12 = r0
        L8a:
            r13 = 0
            if (r12 >= r11) goto L1f8
            r14 = r5[r12]
            int r15 = r14.hashCode()
            java.lang.String r16 = ""
            switch(r15) {
                case -995427962: goto L180;
                case 3029410: goto L159;
                case 3433509: goto L129;
                case 795307910: goto La6;
                case 952189583: goto L9a;
                default: goto L98;
            }
        L98:
            goto L1ec
        L9a:
            java.lang.String r13 = "cookies"
            boolean r13 = r14.equals(r13)
            if (r13 == 0) goto L1ec
        La2:
            r7 = r16
            goto L1cd
        La6:
            java.lang.String r15 = "headers"
            boolean r15 = r14.equals(r15)
            if (r15 == 0) goto L1ec
            java.util.List r14 = r9.getHeaders()
            if (r14 == 0) goto La2
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r14 = r14.iterator()
        Lbf:
            boolean r17 = r14.hasNext()
            if (r17 == 0) goto L115
            java.lang.Object r17 = r14.next()
            r7 = r17
            java.lang.String r7 = (java.lang.String) r7
            com.apple.android.music.storeapi.modelprivate.Headers r17 = r1.getHeaders()
            java.util.List r17 = r17.getHeaders$StoreApi_musicRelease()
            java.lang.Iterable r17 = (java.lang.Iterable) r17
            java.util.Iterator r17 = r17.iterator()
        Ldb:
            boolean r18 = r17.hasNext()
            if (r18 == 0) goto Lfa
            java.lang.Object r18 = r17.next()
            r19 = r18
            kotlin.Pair r19 = (kotlin.Pair) r19
            java.lang.Object r19 = r19.getFirst()
            r8 = r19
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = Gj.w.y(r8, r7, r6)
            if (r8 == 0) goto Lf8
            goto Lfc
        Lf8:
            r8 = 2
            goto Ldb
        Lfa:
            r18 = r13
        Lfc:
            kotlin.Pair r18 = (kotlin.Pair) r18
            if (r18 == 0) goto L10c
            java.lang.Object r7 = r18.getFirst()
            java.util.Objects.toString(r7)
            java.lang.Object r7 = r18.getSecond()
            goto L10d
        L10c:
            r7 = r13
        L10d:
            if (r7 == 0) goto L112
            r15.add(r7)
        L112:
            r7 = 3
            r8 = 2
            goto Lbf
        L115:
            r20 = 0
            r22 = 62
            java.lang.String r18 = ""
            r19 = 0
            r21 = 0
            r17 = r15
            java.lang.String r7 = p042bi.v.j0(r17, r18, r19, r20, r21, r22)
            if (r7 != 0) goto L1cd
            goto La2
        L129:
            java.lang.String r7 = "path"
            boolean r7 = r14.equals(r7)
            if (r7 == 0) goto L1ec
            android.net.Uri r7 = r1.getUri()
            if (r7 == 0) goto L13b
            java.lang.String r13 = r7.getPath()
        L13b:
            if (r13 == 0) goto La2
            int r7 = r13.length()
            if (r7 != 0) goto L145
            goto La2
        L145:
            java.lang.String r7 = r9.getPath()
            if (r7 == 0) goto La2
            int r7 = r7.length()
            if (r7 != 0) goto L153
            goto La2
        L153:
            java.lang.String r16 = r9.getPath()
            goto La2
        L159:
            java.lang.String r7 = "body"
            boolean r7 = r14.equals(r7)
            if (r7 == 0) goto L1ec
            byte[] r7 = r1.getBody()
            int r7 = r7.length
            if (r7 != 0) goto L16a
            goto La2
        L16a:
            java.lang.Boolean r7 = r9.getBody()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto La2
            byte[] r7 = r1.getBody()
            java.lang.String r16 = Gj.w.w(r7)
            goto La2
        L180:
            java.lang.String r7 = "params"
            boolean r7 = r14.equals(r7)
            if (r7 == 0) goto L1ec
            java.util.List r7 = r9.getParams()
            if (r7 == 0) goto La2
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L199:
            boolean r14 = r7.hasNext()
            if (r14 == 0) goto L1b9
            java.lang.Object r14 = r7.next()
            java.lang.String r14 = (java.lang.String) r14
            java.util.Map r15 = r1.getParams()
            java.lang.Object r14 = r15.get(r14)
            java.lang.String r14 = (java.lang.String) r14
            if (r14 == 0) goto L1b2
            goto L1b3
        L1b2:
            r14 = r13
        L1b3:
            if (r14 == 0) goto L199
            r8.add(r14)
            goto L199
        L1b9:
            r20 = 0
            r22 = 62
            java.lang.String r18 = ""
            r19 = 0
            r21 = 0
            r17 = r8
            java.lang.String r7 = p042bi.v.j0(r17, r18, r19, r20, r21, r22)
            if (r7 != 0) goto L1cd
            goto La2
        L1cd:
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            byte[] r7 = r7.getBytes(r8)
            java.lang.String r8 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            int r8 = r10.length
            int r13 = r7.length
            int r14 = r8 + r13
            byte[] r10 = java.util.Arrays.copyOf(r10, r14)
            java.lang.System.arraycopy(r7, r0, r10, r8, r13)
            kotlin.jvm.internal.l.d(r10)
            int r12 = r12 + 1
            r7 = 3
            r8 = 2
            goto L8a
        L1ec:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Unsupported order "
            java.lang.String r1 = r1.concat(r14)
            r0.<init>(r1)
            throw r0
        L1f8:
            Gj.w.w(r10)
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r0 = r2.getFpdiConfig()
            java.lang.String r0 = r0.getHashAlgo()
            java.lang.String r5 = "toLowerCase(...)"
            if (r0 == 0) goto L211
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r6)
            kotlin.jvm.internal.l.f(r0, r5)
            goto L212
        L211:
            r0 = r13
        L212:
            java.lang.String r6 = "sha-256"
            boolean r6 = kotlin.jvm.internal.l.c(r0, r6)
            java.lang.String r7 = "digest(...)"
            if (r6 == 0) goto L22a
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
            byte[] r0 = r0.digest(r10)
            kotlin.jvm.internal.l.f(r0, r7)
            goto L23f
        L22a:
            java.lang.String r6 = "sha-512"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r6)
            if (r0 == 0) goto L2c1
            java.lang.String r0 = "SHA-512"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
            byte[] r0 = r0.digest(r10)
            kotlin.jvm.internal.l.f(r0, r7)
        L23f:
            byte[] r6 = com.apple.android.music.storeapi.bplist.e.b(r0)
            Gj.w.w(r6)
            com.apple.android.music.storeapi.modelprivate.SignedAction r2 = r2.getSignedAction()
            java.lang.String r2 = r2.getMode()
            if (r2 == 0) goto L25a
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r6)
            kotlin.jvm.internal.l.f(r2, r5)
            goto L25b
        L25a:
            r2 = r13
        L25b:
            java.lang.String r5 = "full"
            boolean r5 = kotlin.jvm.internal.l.c(r2, r5)
            if (r5 == 0) goto L27f
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            ob.b r2 = r2.f64314e
            r3.f76515a = r1
            r3.f76516b = r13
            r5 = 2
            r3.f76519e = r5
            java.io.Serializable r2 = r2.b(r0, r3)
            if (r2 != r4) goto L27b
            goto L29e
        L27b:
            r0 = r1
        L27c:
            byte[] r2 = (byte[]) r2
            goto L2a2
        L27f:
            java.lang.String r5 = "basic"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            if (r2 == 0) goto L2b9
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            ob.b r2 = r2.f64313d
            r3.f76515a = r1
            r3.f76516b = r13
            r5 = 3
            r3.f76519e = r5
            java.io.Serializable r2 = r2.b(r0, r3)
            if (r2 != r4) goto L29f
        L29e:
            return r4
        L29f:
            r0 = r1
        L2a0:
            byte[] r2 = (byte[]) r2
        L2a2:
            if (r2 == 0) goto L2d5
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.getHeaders()
            byte[] r1 = com.apple.android.music.storeapi.bplist.e.b(r2)
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = Gj.C1150b.f5517b
            r2.<init>(r1, r3)
            java.lang.String r1 = "X-Apple-FPDISignature"
            r0.set(r1, r2)
            goto L2d5
        L2b9:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Unsupported FPDI mode"
            r0.<init>(r1)
            throw r0
        L2c1:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r1 = r2.getFpdiConfig()
            java.lang.String r1 = r1.getHashAlgo()
            java.lang.String r2 = "Unsupported hashing algo "
            java.lang.String r1 = A.b.e(r2, r1)
            r0.<init>(r1)
            throw r0
        L2d5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // p420ub.f
    public final void b(com.apple.android.music.storeapi.modelprivate.Request r1) {
            r0 = this;
            return
    }

    public final java.lang.Object c(com.apple.android.music.storeapi.modelprivate.Request r13, p150gi.c r14) {
            r12 = this;
            boolean r0 = r14 instanceof p420ub.d
            if (r0 == 0) goto L13
            r0 = r14
            ub.d r0 = (p420ub.d) r0
            int r1 = r0.f76524e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76524e = r1
            goto L18
        L13:
            ub.d r0 = new ub.d
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f76522c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f76524e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            com.apple.android.music.storeapi.modelprivate.Request r13 = r0.f76521b
            ub.c r12 = r0.f76520a
            p020ai.r.b(r14)
            goto L49
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L34:
            p020ai.r.b(r14)
            lb.b r14 = D1.v.e()
            r0.f76520a = r12
            r0.f76521b = r13
            r0.f76524e = r4
            r2 = 3
            java.lang.Object r14 = p243lb.b.b(r14, r3, r0, r2)
            if (r14 != r1) goto L49
            return r1
        L49:
            com.apple.android.music.storeapi.model.Bag r14 = (com.apple.android.music.storeapi.model.Bag) r14
            java.lang.String r0 = "fpdi-config"
            java.lang.Object r14 = r14.valueFromPath(r3, r0)
            java.util.Map r14 = (java.util.Map) r14
            if (r14 != 0) goto L57
            goto L227
        L57:
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.String r1 = r1.toJson(r14)
            java.lang.Class<com.apple.android.music.storeapi.modelprivate.FpdiConfig> r2 = com.apple.android.music.storeapi.modelprivate.FpdiConfig.class
            java.lang.Object r0 = r0.fromJson(r1, r2)
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r0 = (com.apple.android.music.storeapi.modelprivate.FpdiConfig) r0
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r1 = r0.getSignedActions()
            if (r1 == 0) goto L228
            int r1 = r1.length
            if (r1 != 0) goto L78
            goto L228
        L78:
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r14 = r0.getSignedActions()
            int r1 = r14.length
            r2 = 0
            r5 = r2
        L7f:
            if (r5 >= r1) goto L227
            r6 = r14[r5]
            java.lang.String r7 = r12.f76514a
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            if (r7 == 0) goto L90
            java.lang.String r7 = r7.getHost()
            goto L91
        L90:
            r7 = r3
        L91:
            if (r7 == 0) goto L99
            int r7 = r7.length()
            if (r7 != 0) goto Lb3
        L99:
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            if (r7 == 0) goto La4
            java.lang.String r7 = r7.getUrlRegex()
            goto La5
        La4:
            r7 = r3
        La5:
            if (r7 == 0) goto Lad
            int r7 = r7.length()
            if (r7 != 0) goto Lb3
        Lad:
            com.apple.android.music.storeapi.modelprivate.Actions r7 = r6.getActions()
            if (r7 == 0) goto L220
        Lb3:
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            if (r7 == 0) goto Le4
            java.lang.String r7 = r7.getHost()
            if (r7 == 0) goto Le4
            int r7 = r7.length()
            if (r7 <= 0) goto Le4
            android.net.Uri r7 = r13.getUri()
            if (r7 == 0) goto Le4
            java.lang.String r7 = r7.getHost()
            if (r7 == 0) goto Le4
            com.apple.android.music.storeapi.modelprivate.Criteria r8 = r6.getCriteria()
            java.lang.String r8 = r8.getHost()
            boolean r7 = Gj.w.x(r7, r8, r2)
            if (r7 != r4) goto Le4
            r6.toString()
            goto L223
        Le4:
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            if (r7 == 0) goto L129
            java.lang.String r7 = r7.getUrlRegex()
            if (r7 == 0) goto L129
            int r7 = r7.length()
            if (r7 <= 0) goto L129
            android.net.Uri r7 = r13.getUri()
            if (r7 == 0) goto L129
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            java.lang.String r7 = r7.getUrlRegex()
            java.lang.String r8 = "pattern"
            kotlin.jvm.internal.l.g(r7, r8)
            java.util.regex.Pattern r7 = java.util.regex.Pattern.compile(r7)
            java.lang.String r8 = "compile(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            android.net.Uri r8 = r13.getUri()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.util.regex.Matcher r7 = r7.matcher(r8)
            boolean r7 = r7.matches()
            if (r7 != 0) goto L129
            r6.toString()
            goto L223
        L129:
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            if (r7 == 0) goto L185
            java.lang.String r7 = r7.getPath()
            if (r7 == 0) goto L185
            int r7 = r7.length()
            if (r7 <= 0) goto L185
            android.net.Uri r7 = r13.getUri()
            if (r7 == 0) goto L185
            android.net.Uri r7 = r13.getUri()
            kotlin.jvm.internal.l.d(r7)
            java.util.List r7 = r7.getPathSegments()
            java.lang.String r8 = "getPathSegments(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r8 = r7 instanceof java.util.Collection
            if (r8 == 0) goto L161
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L161
            goto L180
        L161:
            java.util.Iterator r7 = r7.iterator()
        L165:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L180
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            com.apple.android.music.storeapi.modelprivate.Criteria r9 = r6.getCriteria()
            java.lang.String r9 = r9.getPath()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L165
            goto L185
        L180:
            r6.toString()
            goto L223
        L185:
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            if (r7 == 0) goto L190
            java.util.Map r7 = r7.getAction()
            goto L191
        L190:
            r7 = r3
        L191:
            if (r7 == 0) goto L210
            android.net.Uri r7 = r13.getUri()
            if (r7 == 0) goto L210
            android.net.Uri r7 = r13.getUri()
            kotlin.jvm.internal.l.d(r7)
            java.lang.String r7 = r7.getPath()
            if (r7 == 0) goto L1cd
            com.apple.android.music.storeapi.modelprivate.Criteria r8 = r6.getCriteria()
            java.util.Map r8 = r8.getAction()
            java.util.Set r8 = r8.keySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.lang.Object r8 = p042bi.v.c0(r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "/"
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            boolean r7 = Gj.w.E(r7, r8, r2)
            if (r7 != 0) goto L1cd
            goto L20c
        L1cd:
            com.apple.android.music.storeapi.modelprivate.Criteria r7 = r6.getCriteria()
            java.util.Map r7 = r7.getAction()
            com.apple.android.music.storeapi.modelprivate.Criteria r8 = r6.getCriteria()
            java.util.Map r8 = r8.getAction()
            java.util.Set r8 = r8.keySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.lang.Object r8 = p042bi.v.c0(r8)
            java.lang.Object r7 = r7.get(r8)
            java.lang.String[] r7 = (java.lang.String[]) r7
            if (r7 == 0) goto L210
            int r8 = r7.length
            r9 = r2
        L1f1:
            if (r9 >= r8) goto L20c
            r10 = r7[r9]
            android.net.Uri r11 = r13.getUri()
            kotlin.jvm.internal.l.d(r11)
            java.lang.String r11 = r11.getPath()
            if (r11 == 0) goto L209
            boolean r10 = Gj.A.F(r11, r10, r2)
            if (r10 != r4) goto L209
            goto L210
        L209:
            int r9 = r9 + 1
            goto L1f1
        L20c:
            r6.toString()
            goto L223
        L210:
            android.net.Uri r12 = r13.getUri()
            r6.toString()
            java.util.Objects.toString(r12)
            com.apple.android.music.storeapi.modelprivate.FpdiSignParams r12 = new com.apple.android.music.storeapi.modelprivate.FpdiSignParams
            r12.<init>(r6, r0)
            return r12
        L220:
            r6.toString()
        L223:
            int r5 = r5 + 1
            goto L7f
        L227:
            return r3
        L228:
            java.lang.String r12 = r12.f76514a
            r14.toString()
            return r3
    }
}
