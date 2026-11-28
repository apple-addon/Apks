package p420ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements p420ub.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f76525a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.operations.decorators.MescalRequestDecorator", f = "MescalRequestDecorator.kt", l = {28, 57, 60, 72, 84, 100}, m = "apply")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f76526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f76527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public kotlin.jvm.internal.F f76528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.apple.android.music.storeapi.model.Bag f76529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Object f76530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p301ob.e f76531f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.Iterator f76532g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public kotlin.jvm.internal.F f76533h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f76534j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ p420ub.e f76535k;
        public int l;

        public a(p420ub.e r1, p150gi.c r2) {
                r0 = this;
                r0.f76535k = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f76534j = r2
                int r2 = r1.l
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.l = r2
                ub.e r2 = r1.f76535k
                r0 = 0
                java.lang.Object r1 = r2.a(r0, r1)
                return r1
        }
    }

    public e() {
            r1 = this;
            r1.<init>()
            java.lang.Class<ub.e> r0 = p420ub.e.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f76525a = r0
            return
    }

    @Override // p420ub.f
    public final java.lang.Object a(com.apple.android.music.storeapi.modelprivate.Request r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
            r23 = this;
            r0 = r23
            r1 = r25
            boolean r2 = r1 instanceof ub.e.a
            if (r2 == 0) goto L17
            r2 = r1
            ub.e$a r2 = (ub.e.a) r2
            int r3 = r2.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.l = r3
            goto L1e
        L17:
            ub.e$a r2 = new ub.e$a
            gi.c r1 = (p150gi.c) r1
            r2.<init>(r0, r1)
        L1e:
            java.lang.Object r1 = r2.f76534j
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.l
            r5 = 3
            r6 = 1
            java.lang.String r7 = "getBytes(...)"
            r8 = 0
            java.lang.String r10 = "fields"
            java.lang.String r11 = "headers"
            switch(r4) {
                case 0: goto Lb7;
                case 1: goto La3;
                case 2: goto L8e;
                case 3: goto L79;
                case 4: goto L64;
                case 5: goto L47;
                case 6: goto L38;
                default: goto L30;
            }
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L38:
            kotlin.jvm.internal.F r0 = r2.f76528c
            java.lang.Object r3 = r2.f76527b
            kotlin.jvm.internal.F r3 = (kotlin.jvm.internal.F) r3
            java.lang.Object r2 = r2.f76526a
            com.apple.android.music.storeapi.modelprivate.Request r2 = (com.apple.android.music.storeapi.modelprivate.Request) r2
            p020ai.r.b(r1)
            goto L4f9
        L47:
            kotlin.jvm.internal.F r0 = r2.f76533h
            java.util.Iterator r4 = r2.f76532g
            ob.e r5 = r2.f76531f
            java.lang.Object r12 = r2.f76530e
            android.net.Uri r12 = (android.net.Uri) r12
            com.apple.android.music.storeapi.model.Bag r13 = r2.f76529d
            kotlin.jvm.internal.F r14 = r2.f76528c
            java.lang.Object r15 = r2.f76527b
            com.apple.android.music.storeapi.modelprivate.Request r15 = (com.apple.android.music.storeapi.modelprivate.Request) r15
            java.lang.Object r9 = r2.f76526a
            ub.e r9 = (p420ub.e) r9
            p020ai.r.b(r1)
            r6 = r12
            r12 = r10
            goto L44c
        L64:
            java.lang.Object r0 = r2.f76530e
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            com.apple.android.music.storeapi.model.Bag r4 = r2.f76529d
            kotlin.jvm.internal.F r5 = r2.f76528c
            java.lang.Object r6 = r2.f76527b
            com.apple.android.music.storeapi.modelprivate.Request r6 = (com.apple.android.music.storeapi.modelprivate.Request) r6
            java.lang.Object r7 = r2.f76526a
            ub.e r7 = (p420ub.e) r7
            p020ai.r.b(r1)
            goto L358
        L79:
            java.lang.Object r0 = r2.f76530e
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            com.apple.android.music.storeapi.model.Bag r4 = r2.f76529d
            kotlin.jvm.internal.F r5 = r2.f76528c
            java.lang.Object r6 = r2.f76527b
            com.apple.android.music.storeapi.modelprivate.Request r6 = (com.apple.android.music.storeapi.modelprivate.Request) r6
            java.lang.Object r7 = r2.f76526a
            ub.e r7 = (p420ub.e) r7
            p020ai.r.b(r1)
            goto L47c
        L8e:
            java.lang.Object r0 = r2.f76530e
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            com.apple.android.music.storeapi.model.Bag r4 = r2.f76529d
            kotlin.jvm.internal.F r5 = r2.f76528c
            java.lang.Object r6 = r2.f76527b
            com.apple.android.music.storeapi.modelprivate.Request r6 = (com.apple.android.music.storeapi.modelprivate.Request) r6
            java.lang.Object r7 = r2.f76526a
            ub.e r7 = (p420ub.e) r7
            p020ai.r.b(r1)
            goto L212
        La3:
            kotlin.jvm.internal.F r0 = r2.f76528c
            java.lang.Object r4 = r2.f76527b
            com.apple.android.music.storeapi.modelprivate.Request r4 = (com.apple.android.music.storeapi.modelprivate.Request) r4
            java.lang.Object r9 = r2.f76526a
            ub.e r9 = (p420ub.e) r9
            p020ai.r.b(r1)
            r22 = r1
            r1 = r0
            r0 = r9
            r9 = r22
            goto Ld6
        Lb7:
            kotlin.jvm.internal.F r1 = J3.C1367y.a(r1)
            lb.b r4 = D1.v.e()
            r2.f76526a = r0
            r9 = r24
            r2.f76527b = r9
            r2.f76528c = r1
            r2.l = r6
            java.lang.Object r4 = p243lb.b.b(r4, r8, r2, r5)
            if (r4 != r3) goto Ld1
            goto L4f7
        Ld1:
            r22 = r9
            r9 = r4
            r4 = r22
        Ld6:
            com.apple.android.music.storeapi.model.Bag r9 = (com.apple.android.music.storeapi.model.Bag) r9
            java.lang.String r12 = "sign-sap-request"
            java.lang.Object r12 = r9.valueFromPath(r8, r12)
            java.util.Map r12 = (java.util.Map) r12
            java.lang.String r13 = "musicCommon"
            java.lang.String r14 = "musicMescal"
            java.lang.String r15 = "actions"
            java.lang.String[] r15 = new java.lang.String[]{r13, r14, r15}
            java.lang.Object r15 = r9.valueFromPath(r8, r15)
            java.util.ArrayList r15 = (java.util.ArrayList) r15
            java.lang.String r5 = "signed-actions"
            java.lang.String r6 = "apiToken"
            java.lang.String[] r6 = new java.lang.String[]{r5, r6}
            java.lang.Object r6 = r9.valueFromPath(r8, r6)
            java.util.Map r6 = (java.util.Map) r6
            r23 = r5
            java.lang.String[] r5 = new java.lang.String[]{r13, r14, r11}
            java.lang.Object r5 = r9.valueFromPath(r8, r5)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.String[] r13 = new java.lang.String[]{r13, r14, r10}
            java.lang.Object r13 = r9.valueFromPath(r8, r13)
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            java.lang.String[] r14 = new java.lang.String[]{r23}
            java.lang.Object r14 = r9.valueFromPath(r8, r14)
            java.util.Map r14 = (java.util.Map) r14
            android.net.Uri r17 = r4.getUri()
            java.lang.String r17 = java.lang.String.valueOf(r17)
            android.net.Uri r17 = android.net.Uri.parse(r17)     // Catch: java.lang.Exception -> L12c
            r8 = r17
        L12c:
            if (r8 != 0) goto L13a
            java.lang.String r0 = r0.f76525a
            android.net.Uri r0 = r4.getUri()
            java.util.Objects.toString(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L13a:
            if (r12 == 0) goto L142
            if (r15 == 0) goto L142
            if (r6 == 0) goto L142
            if (r14 != 0) goto L146
        L142:
            r23 = r14
            goto L529
        L146:
            r23 = r14
            ob.e r14 = new ob.e
            lb.b r18 = D1.v.e()
            r19 = r10
            lb.b$b r10 = r18.h()
            com.apple.android.music.foothill.impl.e r10 = r10.f64311b
            r14.<init>(r10)
            boolean r10 = p301ob.e.i(r8, r12)
            r24 = r8
            r12 = 0
            java.lang.String[] r8 = new java.lang.String[r12]
            java.lang.Object[] r8 = r15.toArray(r8)
            java.lang.String[] r8 = (java.lang.String[]) r8
            java.lang.String r12 = "actionsArray"
            kotlin.jvm.internal.l.g(r8, r12)
            java.lang.String r12 = r24.getLastPathSegment()
            if (r12 == 0) goto L17a
            int r15 = r12.length()
            if (r15 != 0) goto L17a
            goto L186
        L17a:
            java.lang.String r15 = r24.getPath()
            if (r15 == 0) goto L18a
            int r15 = r15.length()
            if (r15 != 0) goto L18a
        L186:
            r21 = r10
            r8 = 0
            goto L1a4
        L18a:
            int r15 = r8.length
            r18 = r8
            r8 = 0
        L18e:
            if (r8 >= r15) goto L186
            r20 = r8
            r8 = r18[r20]
            r21 = r10
            r10 = 0
            boolean r8 = Gj.w.y(r12, r8, r10)
            if (r8 == 0) goto L19f
            r8 = 1
            goto L1a4
        L19f:
            int r8 = r20 + 1
            r10 = r21
            goto L18e
        L1a4:
            java.lang.String r10 = r24.getLastPathSegment()
            if (r10 == 0) goto L1b1
            int r12 = r10.length()
            if (r12 != 0) goto L1b1
            goto L1bd
        L1b1:
            java.lang.String r12 = r24.getPath()
            if (r12 == 0) goto L1bf
            int r12 = r12.length()
            if (r12 != 0) goto L1bf
        L1bd:
            r10 = 0
            goto L1c3
        L1bf:
            boolean r10 = r6.containsKey(r10)
        L1c3:
            com.apple.android.music.storeapi.modelprivate.Request$Method r12 = r4.getMethod()
            com.apple.android.music.storeapi.modelprivate.Request$Method r15 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            if (r12 != r15) goto L21a
            if (r8 == 0) goto L21a
            if (r5 == 0) goto L25f
            if (r13 == 0) goto L25f
            r10 = 0
            java.lang.String[] r6 = new java.lang.String[r10]
            java.lang.Object[] r5 = r5.toArray(r6)
            java.lang.String[] r5 = (java.lang.String[]) r5
            java.lang.String[] r6 = new java.lang.String[r10]
            java.lang.Object[] r6 = r13.toArray(r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            com.apple.android.music.storeapi.modelprivate.Headers r8 = r4.getHeaders()
            java.util.Map r10 = r4.getParams()
            java.lang.String r5 = p301ob.e.h(r5, r6, r8, r10)
            r2.f76526a = r0
            r2.f76527b = r4
            r2.f76528c = r1
            r2.f76529d = r9
            r2.f76530e = r1
            r6 = 2
            r2.l = r6
            java.nio.charset.Charset r6 = Gj.C1150b.f5517b
            byte[] r5 = r5.getBytes(r6)
            kotlin.jvm.internal.l.f(r5, r7)
            java.io.Serializable r5 = r14.g(r5, r2)
            if (r5 != r3) goto L20c
            goto L4f7
        L20c:
            r7 = r0
            r0 = r1
            r6 = r4
            r4 = r9
            r1 = r5
            r5 = r0
        L212:
            r0.f62969a = r1
        L214:
            r1 = r2
            r9 = r4
            r0 = r5
            r2 = r6
            goto L480
        L21a:
            if (r21 != 0) goto L45d
            if (r8 == 0) goto L220
            goto L45d
        L220:
            if (r10 == 0) goto L35c
            com.apple.android.music.storeapi.modelprivate.Headers r5 = r4.getHeaders()
            java.text.SimpleDateFormat r8 = new java.text.SimpleDateFormat
            java.lang.String r10 = "yyyy-MM-dd HH:mm:ss ZZZ"
            java.util.Locale r12 = java.util.Locale.US
            r8.<init>(r10, r12)
            java.util.Date r10 = new java.util.Date
            r10.<init>()
            java.lang.String r8 = r8.format(r10)
            java.lang.String r10 = "format(...)"
            kotlin.jvm.internal.l.f(r8, r10)
            java.lang.String r10 = "X-Request-TimeStamp"
            r5.set(r10, r8)
            java.lang.String r5 = r24.getLastPathSegment()
            java.lang.Object r5 = r6.get(r5)
            boolean r6 = r5 instanceof java.util.Map
            if (r6 == 0) goto L251
            java.util.Map r5 = (java.util.Map) r5
            goto L252
        L251:
            r5 = 0
        L252:
            if (r5 != 0) goto L265
            java.lang.String r5 = r0.f76525a
            java.lang.String r6 = "Failed to get the apiSpecific Map."
            int r5 = android.util.Log.e(r5, r6)
            Nj.K.c(r5)
        L25f:
            r7 = r0
            r0 = r1
            r1 = r2
            r2 = r4
            goto L480
        L265:
            com.apple.android.music.storeapi.modelprivate.Headers r6 = r4.getHeaders()
            java.util.Map r8 = r4.getParams()
            kotlin.jvm.internal.l.g(r6, r11)
            java.lang.String r10 = "params"
            kotlin.jvm.internal.l.g(r8, r10)
            java.lang.Object r10 = r5.get(r11)
            boolean r11 = r10 instanceof java.util.ArrayList
            if (r11 == 0) goto L282
            java.util.ArrayList r10 = (java.util.ArrayList) r10
        L27f:
            r12 = r19
            goto L284
        L282:
            r10 = 0
            goto L27f
        L284:
            java.lang.Object r5 = r5.get(r12)
            boolean r11 = r5 instanceof java.util.ArrayList
            if (r11 == 0) goto L28f
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            goto L290
        L28f:
            r5 = 0
        L290:
            java.lang.String r11 = ""
            if (r10 == 0) goto L2ec
            java.util.Iterator r10 = r10.iterator()
        L298:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L2ec
            java.lang.Object r12 = r10.next()
            java.lang.String r12 = (java.lang.String) r12
            java.util.Iterator r13 = r6.iterator()
        L2a8:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L298
            java.lang.Object r15 = r13.next()
            kotlin.Pair r15 = (kotlin.Pair) r15
            java.lang.Object r16 = r15.getFirst()
            r23 = r5
            r5 = r16
            java.lang.String r5 = (java.lang.String) r5
            int r5 = Gj.w.t(r12, r5)
            if (r5 != 0) goto L2e9
            java.lang.Object r5 = r15.getSecond()
            boolean r15 = r5 instanceof java.lang.String
            if (r15 == 0) goto L2cf
            java.lang.String r5 = (java.lang.String) r5
            goto L2d0
        L2cf:
            r5 = 0
        L2d0:
            if (r5 == 0) goto L2e9
            java.lang.CharSequence r5 = Gj.A.k0(r5)
            java.lang.String r5 = r5.toString()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r11)
            r15.append(r5)
            java.lang.String r11 = r15.toString()
        L2e9:
            r5 = r23
            goto L2a8
        L2ec:
            r23 = r5
            if (r23 == 0) goto L334
            java.util.Iterator r5 = r23.iterator()
        L2f4:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L334
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            java.util.Set r10 = r8.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L308:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L2f4
            java.lang.Object r12 = r10.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getKey()
            java.lang.String r13 = (java.lang.String) r13
            int r13 = Gj.w.t(r6, r13)
            if (r13 != 0) goto L308
            java.lang.Object r12 = r12.getValue()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r11)
            r13.append(r12)
            java.lang.String r11 = r13.toString()
            goto L308
        L334:
            r2.f76526a = r0
            r2.f76527b = r4
            r2.f76528c = r1
            r2.f76529d = r9
            r2.f76530e = r1
            r5 = 4
            r2.l = r5
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b
            byte[] r5 = r11.getBytes(r5)
            kotlin.jvm.internal.l.f(r5, r7)
            java.io.Serializable r5 = r14.g(r5, r2)
            if (r5 != r3) goto L352
            goto L4f7
        L352:
            r7 = r0
            r0 = r1
            r6 = r4
            r4 = r9
            r1 = r5
            r5 = r0
        L358:
            r0.f62969a = r1
            goto L214
        L35c:
            r12 = r19
            java.util.Set r5 = r23.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r15 = r4
            r4 = r5
            r13 = r9
            r5 = r14
            r9 = r0
            r0 = r1
            r1 = r24
        L36e:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L458
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.String r8 = r1.getPath()
            if (r8 == 0) goto L36e
            java.lang.Object r10 = r6.getKey()
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            r14 = 0
            boolean r8 = Gj.A.F(r8, r10, r14)
            r10 = 1
            if (r8 != r10) goto L36e
            java.lang.Object r6 = r6.getValue()
            boolean r8 = r6 instanceof java.util.Map
            if (r8 == 0) goto L399
            java.util.Map r6 = (java.util.Map) r6
            goto L39a
        L399:
            r6 = 0
        L39a:
            if (r6 == 0) goto L36e
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L3a4:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L36e
            java.lang.Object r8 = r6.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.String r10 = r1.getPath()
            if (r10 == 0) goto L452
            java.lang.Object r14 = r8.getKey()
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            r23 = r6
            r6 = 0
            boolean r10 = Gj.A.F(r10, r14, r6)
            r6 = 1
            if (r10 != r6) goto L454
            java.lang.Object r8 = r8.getValue()
            boolean r10 = r8 instanceof java.util.Map
            if (r10 == 0) goto L3d1
            java.util.Map r8 = (java.util.Map) r8
            goto L3d2
        L3d1:
            r8 = 0
        L3d2:
            if (r8 == 0) goto L3d9
            java.lang.Object r10 = r8.get(r11)
            goto L3da
        L3d9:
            r10 = 0
        L3da:
            boolean r14 = r10 instanceof java.util.List
            if (r14 == 0) goto L3e1
            java.util.List r10 = (java.util.List) r10
            goto L3e2
        L3e1:
            r10 = 0
        L3e2:
            if (r8 == 0) goto L3e9
            java.lang.Object r8 = r8.get(r12)
            goto L3ea
        L3e9:
            r8 = 0
        L3ea:
            boolean r14 = r8 instanceof java.util.List
            if (r14 == 0) goto L3f1
            java.util.List r8 = (java.util.List) r8
            goto L3f2
        L3f1:
            r8 = 0
        L3f2:
            if (r10 == 0) goto L402
            java.util.Collection r10 = (java.util.Collection) r10
            r14 = 0
            java.lang.String[] r6 = new java.lang.String[r14]
            java.lang.Object[] r6 = r10.toArray(r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            if (r6 != 0) goto L405
            goto L403
        L402:
            r14 = 0
        L403:
            java.lang.String[] r6 = new java.lang.String[r14]
        L405:
            if (r8 == 0) goto L413
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r10 = new java.lang.String[r14]
            java.lang.Object[] r8 = r8.toArray(r10)
            java.lang.String[] r8 = (java.lang.String[]) r8
            if (r8 != 0) goto L415
        L413:
            java.lang.String[] r8 = new java.lang.String[r14]
        L415:
            com.apple.android.music.storeapi.modelprivate.Headers r10 = r15.getHeaders()
            java.util.Map r14 = r15.getParams()
            r5.getClass()
            java.lang.String r6 = p301ob.e.h(r6, r8, r10, r14)
            r2.f76526a = r9
            r2.f76527b = r15
            r2.f76528c = r0
            r2.f76529d = r13
            r2.f76530e = r1
            r2.f76531f = r5
            r2.f76532g = r4
            r2.f76533h = r0
            r8 = 5
            r2.l = r8
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r8)
            kotlin.jvm.internal.l.f(r6, r7)
            java.io.Serializable r6 = r5.g(r6, r2)
            if (r6 != r3) goto L448
            goto L4f7
        L448:
            r14 = r6
            r6 = r1
            r1 = r14
            r14 = r0
        L44c:
            r0.f62969a = r1
            r1 = r6
            r0 = r14
            goto L36e
        L452:
            r23 = r6
        L454:
            r6 = r23
            goto L3a4
        L458:
            r1 = r2
            r7 = r9
            r9 = r13
            r2 = r15
            goto L480
        L45d:
            byte[] r5 = r4.getBody()
            r2.f76526a = r0
            r2.f76527b = r4
            r2.f76528c = r1
            r2.f76529d = r9
            r2.f76530e = r1
            r6 = 3
            r2.l = r6
            java.io.Serializable r5 = r14.g(r5, r2)
            if (r5 != r3) goto L476
            goto L4f7
        L476:
            r7 = r0
            r0 = r1
            r6 = r4
            r4 = r9
            r1 = r5
            r5 = r0
        L47c:
            r0.f62969a = r1
            goto L214
        L480:
            T r4 = r0.f62969a
            if (r4 != 0) goto L4fd
            java.lang.String r4 = "account-flow-url-patterns"
            r5 = 0
            java.lang.Object r4 = r9.valueFromPath(r5, r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L4be
            Gj.q r5 = Gj.q.IGNORE_CASE
            java.lang.String r6 = "option"
            kotlin.jvm.internal.l.g(r5, r6)
            int r5 = r5.a()
            r6 = r5 & 2
            if (r6 == 0) goto L4a0
            r5 = r5 | 64
        L4a0:
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4, r5)
            java.lang.String r5 = "compile(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            android.net.Uri r5 = r2.getUri()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.util.regex.Matcher r4 = r4.matcher(r5)
            boolean r4 = r4.matches()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            goto L4bf
        L4be:
            r5 = 0
        L4bf:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 == 0) goto L508
            r14 = 0
            byte[] r4 = new byte[r14]
            ob.e r5 = new ob.e
            P8.a r6 = p242la.C5335f0.z()
            java.lang.String r7 = "timeLimited"
            com.apple.android.music.foothill.impl.e r6 = r6.b(r7)
            ob.e$b r7 = ob.e.b.TimeLimited
            r5.<init>(r6, r7)
            ob.e$a r6 = ob.e.a.AccountCreation
            r1.f76526a = r2
            r1.f76527b = r0
            r1.f76528c = r0
            r7 = 0
            r1.f76529d = r7
            r1.f76530e = r7
            r1.f76531f = r7
            r1.f76532g = r7
            r1.f76533h = r7
            r7 = 6
            r1.l = r7
            java.io.Serializable r1 = r5.e(r6, r4, r1)
            if (r1 != r3) goto L4f8
        L4f7:
            return r3
        L4f8:
            r3 = r0
        L4f9:
            r0.f62969a = r1
            r0 = r3
            goto L508
        L4fd:
            java.lang.String r1 = r7.f76525a
            java.lang.String r3 = "Sig not needed"
            int r1 = android.util.Log.i(r1, r3)
            Nj.K.c(r1)
        L508:
            T r1 = r0.f62969a
            byte[] r1 = (byte[]) r1
            if (r1 == 0) goto L526
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
            T r0 = r0.f62969a
            byte[] r0 = (byte[]) r0
            byte[] r0 = com.apple.android.music.storeapi.bplist.e.b(r0)
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = Gj.C1150b.f5517b
            r2.<init>(r0, r3)
            java.lang.String r0 = "X-Apple-ActionSignature"
            r1.set(r0, r2)
        L526:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L529:
            java.lang.String r0 = r0.f76525a
            java.util.Objects.toString(r12)
            java.util.Objects.toString(r15)
            java.util.Objects.toString(r6)
            java.util.Objects.toString(r23)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // p420ub.f
    public final void b(com.apple.android.music.storeapi.modelprivate.Request r1) {
            r0 = this;
            return
    }
}
