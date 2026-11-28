package p400tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f76183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f76185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<? extends xb.d.b> f76186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p400tb.g f76187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.Set<java.lang.String> f76188f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f76189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f76190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f76191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f76192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f76193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f76194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p400tb.g f76195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p308oi.q<? super com.apple.android.music.storeapi.modelprivate.Request, ? super com.apple.android.music.storeapi.modelprivate.Response, ? super java.util.List<? extends p476xb.d>, java.lang.Boolean> f76196h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.util.Set<java.lang.String> f76197i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final com.apple.android.music.storeapi.modelprivate.Request.Builder f76198j;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f76190b = r0
                r1.f76191c = r0
                r1.f76192d = r0
                bi.z r0 = p042bi.z.f36260a
                r1.f76197i = r0
                com.apple.android.music.storeapi.modelprivate.Request$Builder r0 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
                r0.<init>()
                r1.f76198j = r0
                return
        }

        public final p400tb.b a() {
                r4 = this;
                tb.b r0 = new tb.b
                r0.<init>(r4)
                boolean r1 = r4.f76190b
                java.util.ArrayList r2 = r0.f76185c
                if (r1 == 0) goto L13
                ub.e r1 = new ub.e
                r1.<init>()
                r2.add(r1)
            L13:
                boolean r1 = r4.f76191c
                if (r1 == 0) goto L1f
                ub.a r1 = new ub.a
                r1.<init>()
                r2.add(r1)
            L1f:
                boolean r1 = r4.f76192d
                if (r1 == 0) goto L2b
                ub.c r1 = new ub.c
                r1.<init>()
                r2.add(r1)
            L2b:
                boolean r1 = r4.f76193e
                java.lang.String r2 = "<this>"
                if (r1 == 0) goto L46
                java.util.List<? extends xb.d$b> r1 = r0.f76186d
                wb.v$a r3 = new wb.v$a
                r3.<init>()
                kotlin.jvm.internal.l.g(r1, r2)
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.ArrayList r1 = p042bi.v.O0(r1)
                r1.add(r3)
                r0.f76186d = r1
            L46:
                boolean r1 = r4.f76194f
                if (r1 == 0) goto L5f
                java.util.List<? extends xb.d$b> r1 = r0.f76186d
                wb.v$a r3 = new wb.v$a
                r3.<init>()
                kotlin.jvm.internal.l.g(r1, r2)
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.ArrayList r1 = p042bi.v.O0(r1)
                r1.add(r3)
                r0.f76186d = r1
            L5f:
                tb.g r1 = r4.f76195g
                if (r1 == 0) goto L65
                r0.f76187e = r1
            L65:
                java.util.Set<java.lang.String> r4 = r4.f76197i
                r0.f76188f = r4
                return r0
        }

        public final void b(byte[] r2) {
                r1 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r1.f76198j
                r1.setBody(r2)
                return
        }

        public final void c(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r1.f76198j
                r1.addHeader(r2, r3)
                return
        }

        public final void d(java.util.Map r4) {
                r3 = this;
                if (r4 == 0) goto L28
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            La:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L28
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                com.apple.android.music.storeapi.modelprivate.Request$Builder r2 = r3.f76198j
                r2.addHeader(r1, r0)
                goto La
            L28:
                return
        }

        public final void e(com.apple.android.music.storeapi.modelprivate.Request.Method r2) {
                r1 = this;
                java.lang.String r0 = "method"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r1.f76198j
                r1.setMethod(r2)
                return
        }

        public final void f(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r1.f76198j
                android.net.Uri r2 = android.net.Uri.parse(r2)
                r1.setUri(r2)
                return
        }

        public final void g(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r1.f76198j
                r1.setParam(r2, r3)
                return
        }

        public final void h(java.util.HashMap r4) {
                r3 = this;
                if (r4 == 0) goto L28
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            La:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L28
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                com.apple.android.music.storeapi.modelprivate.Request$Builder r2 = r3.f76198j
                r2.setParam(r1, r0)
                goto La
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.operations.AMOperation", f = "AMOperation.kt", l = {173, 200, 204, 229}, m = "execute$suspendImpl")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p400tb.c f76199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f76200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Object f76201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public kotlin.jvm.internal.B f76202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.ArrayList f76203e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f76204f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f76205g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p400tb.c f76206h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f76207j;

        public b(p400tb.c r1, kotlin.coroutines.Continuation<? super tb.c.b> r2) {
                r0 = this;
                r0.f76206h = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f76205g = r2
                int r2 = r1.f76207j
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f76207j = r2
                tb.c r2 = r1.f76206h
                java.lang.Object r1 = p400tb.c.a(r2, r1)
                return r1
        }
    }

    public c() {
            r3 = this;
            r3.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<tb.c> r1 = p400tb.c.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            r3.f76183a = r0
            r0 = 5
            r3.f76184b = r0
            ub.b r0 = new ub.b
            r0.<init>()
            r1 = 1
            ub.f[] r1 = new p420ub.f[r1]
            r2 = 0
            r1[r2] = r0
            java.util.ArrayList r0 = p042bi.o.v(r1)
            r3.f76185c = r0
            java.util.List<xb.d$b> r0 = p476xb.h.f83749a
            r3.f76186d = r0
            bi.z r0 = p042bi.z.f36260a
            r3.f76188f = r0
            return
    }

    public static java.lang.Object a(p400tb.c r26, kotlin.coroutines.Continuation<? super p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response>> r27) throws java.io.IOException {
            r0 = r26
            r1 = r27
            boolean r2 = r1 instanceof tb.c.b
            if (r2 == 0) goto L17
            r2 = r1
            tb.c$b r2 = (tb.c.b) r2
            int r3 = r2.f76207j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f76207j = r3
            goto L1c
        L17:
            tb.c$b r2 = new tb.c$b
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f76205g
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f76207j
            r5 = 0
            r6 = 0
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            if (r4 == 0) goto L86
            if (r4 == r12) goto L7a
            if (r4 == r11) goto L66
            if (r4 == r10) goto L55
            if (r4 != r9) goto L4d
            int r0 = r2.f76204f
            java.util.ArrayList r4 = r2.f76203e
            kotlin.jvm.internal.B r13 = r2.f76202d
            java.lang.Object r14 = r2.f76201c
            com.apple.android.music.storeapi.modelprivate.Response r14 = (com.apple.android.music.storeapi.modelprivate.Response) r14
            java.lang.Object r15 = r2.f76200b
            com.apple.android.music.storeapi.modelprivate.Request r15 = (com.apple.android.music.storeapi.modelprivate.Request) r15
            r16 = 0
            tb.c r7 = r2.f76199a
            p020ai.r.b(r1)
            r6 = r4
            r25 = r12
        L4a:
            r4 = r7
            goto L3b9
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            r16 = 0
            int r0 = r2.f76204f
            java.lang.Object r4 = r2.f76200b
            com.apple.android.music.storeapi.modelprivate.Request r4 = (com.apple.android.music.storeapi.modelprivate.Request) r4
            tb.c r7 = r2.f76199a
            p020ai.r.b(r1)
        L62:
            r21 = r0
            goto L23c
        L66:
            r16 = 0
            int r0 = r2.f76204f
            java.lang.Object r4 = r2.f76201c
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r7 = r2.f76200b
            com.apple.android.music.storeapi.modelprivate.Request r7 = (com.apple.android.music.storeapi.modelprivate.Request) r7
            tb.c r8 = r2.f76199a
            p020ai.r.b(r1)
            r1 = r7
            goto L1f8
        L7a:
            r16 = 0
            java.lang.Object r0 = r2.f76200b
            com.apple.android.music.storeapi.modelprivate.Request$Builder r0 = (com.apple.android.music.storeapi.modelprivate.Request.Builder) r0
            tb.c r4 = r2.f76199a
            p020ai.r.b(r1)
            goto La2
        L86:
            r16 = 0
            p020ai.r.b(r1)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r1.<init>()
            r2.f76199a = r0
            r2.f76200b = r1
            r2.f76207j = r12
            r4 = r0
            tb.b r4 = (p400tb.b) r4
            java.lang.Object r0 = r4.d(r1, r2)
            if (r0 != r3) goto La1
            goto L3b3
        La1:
            r0 = r1
        La2:
            com.apple.android.music.storeapi.modelprivate.Request r0 = r0.build()
            java.lang.String r1 = r4.f76183a
            android.net.Uri r1 = r0.getUri()
            if (r1 == 0) goto Lb1
            r1.toString()
        Lb1:
            r1 = r6
        Lb2:
            com.apple.android.music.storeapi.modelprivate.Headers r7 = r0.getHeaders()
            Oc.c.h()
            java.lang.String r8 = p243lb.a.j()
            java.lang.String r13 = "User-Agent"
            r7.set(r13, r8)
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
            long r7 = r7.dsid()
            java.lang.Long r13 = java.lang.Long.valueOf(r7)
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 == 0) goto Ld7
            goto Ld8
        Ld7:
            r13 = r5
        Ld8:
            if (r13 == 0) goto Leb
            long r7 = r13.longValue()
            com.apple.android.music.storeapi.modelprivate.Headers r13 = r0.getHeaders()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.String r8 = "X-Dsid"
            r13.set(r8, r7)
        Leb:
            com.apple.android.music.storeapi.modelprivate.Headers r7 = r0.getHeaders()
            java.lang.String r8 = "Accept"
            java.lang.String r13 = "*/*"
            r7.set(r8, r13)
            com.apple.android.music.storeapi.modelprivate.Headers r7 = r0.getHeaders()
            lb.a r8 = Oc.c.h()
            java.lang.String r8 = r8.g()
            java.lang.String r13 = "_"
            boolean r14 = Gj.A.F(r8, r13, r6)
            if (r14 == 0) goto L12d
            java.lang.String r14 = "-"
            java.lang.String r8 = Gj.w.B(r8, r13, r14)
            java.lang.String r13 = "zh-CN"
            boolean r13 = r8.equalsIgnoreCase(r13)
            if (r13 == 0) goto L11b
            java.lang.String r8 = "zh-Hans"
            goto L12d
        L11b:
            java.lang.String r13 = "zh-TW"
            boolean r13 = r8.equalsIgnoreCase(r13)
            if (r13 != 0) goto L12b
            java.lang.String r13 = "zh-HK"
            boolean r13 = r8.equalsIgnoreCase(r13)
            if (r13 == 0) goto L12d
        L12b:
            java.lang.String r8 = "zh-Hant"
        L12d:
            java.lang.String r13 = "Accept-Language"
            r7.set(r13, r8)
            lb.b r7 = D1.v.e()
            java.lang.String r7 = r7.k()
            int r7 = r7.length()
            if (r7 <= 0) goto L151
            com.apple.android.music.storeapi.modelprivate.Headers r7 = r0.getHeaders()
            lb.b r8 = D1.v.e()
            java.lang.String r8 = r8.k()
            java.lang.String r13 = "X-Apple-Store-Front"
            r7.set(r13, r8)
        L151:
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r18 = r7.e()
            android.net.Uri r7 = r0.getUri()
            java.lang.String r19 = java.lang.String.valueOf(r7)
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
            long r20 = r7.dsid()
            r22 = 0
            r23 = 4
            r24 = 0
            java.lang.String r7 = com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(r18, r19, r20, r22, r23, r24)
            int r8 = r7.length()
            if (r8 <= 0) goto L17e
            goto L17f
        L17e:
            r7 = r5
        L17f:
            java.lang.String r8 = "Cookie"
            if (r7 == 0) goto L18a
            com.apple.android.music.storeapi.modelprivate.Headers r13 = r0.getHeaders()
            r13.set(r8, r7)
        L18a:
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
            com.apple.android.music.storeapi.model.Account r7 = r7.activeAccount()
            if (r7 == 0) goto L1a6
            lb.b r13 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r13 = r13.f()
            java.lang.String r7 = r7.getxToken(r13)
            if (r7 != 0) goto L1a8
        L1a6:
            java.lang.String r7 = ""
        L1a8:
            int r13 = r7.length()
            if (r13 <= 0) goto L1b7
            com.apple.android.music.storeapi.modelprivate.Headers r13 = r0.getHeaders()
            java.lang.String r14 = "X-Token"
            r13.set(r14, r7)
        L1b7:
            com.apple.android.music.storeapi.modelprivate.Headers r7 = r0.getHeaders()
            r7.get(r8)
            java.util.Set<java.lang.String> r7 = r4.f76188f
            r18 = r7
            java.lang.Iterable r18 = (java.lang.Iterable) r18
            r21 = 0
            r22 = 0
            java.lang.String r19 = ", "
            r20 = 0
            r23 = 62
            p042bi.v.j0(r18, r19, r20, r21, r22, r23)
            java.util.Set<java.lang.String> r7 = r4.f76188f
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L1d9:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L1ed
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            com.apple.android.music.storeapi.modelprivate.Headers r13 = r0.getHeaders()
            r13.remove(r8)
            goto L1d9
        L1ed:
            java.util.ArrayList r7 = r4.f76185c
            java.util.Iterator r7 = r7.iterator()
            r8 = r1
            r1 = r0
            r0 = r8
            r8 = r4
            r4 = r7
        L1f8:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L21a
            java.lang.Object r7 = r4.next()
            ub.f r7 = (p420ub.f) r7
            r2.f76199a = r8
            r2.f76200b = r1
            r2.f76201c = r4
            r2.f76202d = r5
            r2.f76203e = r5
            r2.f76204f = r0
            r2.f76207j = r11
            java.lang.Object r7 = r7.a(r1, r2)
            if (r7 != r3) goto L1f8
            goto L3b3
        L21a:
            sb.d$b r4 = p382sb.d.f75574a
            sb.c r4 = sb.d.a.a()
            r2.f76199a = r8
            r2.f76200b = r1
            r2.f76201c = r5
            r2.f76202d = r5
            r2.f76203e = r5
            r2.f76204f = r0
            r2.f76207j = r10
            java.lang.Object r4 = r4.a(r1, r2)
            if (r4 != r3) goto L236
            goto L3b3
        L236:
            r7 = r4
            r4 = r1
            r1 = r7
            r7 = r8
            goto L62
        L23c:
            com.apple.android.music.storeapi.modelprivate.Response r1 = (com.apple.android.music.storeapi.modelprivate.Response) r1
            kotlin.jvm.internal.B r13 = new kotlin.jvm.internal.B
            r13.<init>()
            int r0 = r1.getStatusCode()
            r8 = 302(0x12e, float:4.23E-43)
            if (r0 == r8) goto L256
            int r0 = r1.getStatusCode()
            r8 = 307(0x133, float:4.3E-43)
            if (r0 != r8) goto L254
            goto L256
        L254:
            r0 = r6
            goto L257
        L256:
            r0 = r12
        L257:
            r13.f62965a = r0
            if (r0 == 0) goto L291
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r1.getHeaders()
            java.lang.String r8 = "location"
            java.lang.String r0 = r0.get(r8)
            if (r0 == 0) goto L28d
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L26c
            goto L26d
        L26c:
            r0 = r5
        L26d:
            if (r0 == 0) goto L288
            java.lang.String r8 = r7.f76183a
            android.net.Uri r8 = r4.getUri()
            java.util.Objects.toString(r8)
            r0.toString()
            r4.setUri(r0)
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r4.getHeaders()
            java.lang.String r8 = "host"
            r0.remove(r8)
            goto L291
        L288:
            java.lang.String r0 = r7.f76183a
            r13.f62965a = r6
            goto L291
        L28d:
            java.lang.String r0 = r7.f76183a
            r13.f62965a = r6
        L291:
            java.util.List<xb.d$b> r0 = p476xb.h.f83749a
            java.util.List<? extends xb.d$b> r0 = r7.f76186d
            java.util.ArrayList r0 = p476xb.h.a(r0, r1)
            xb.d$c r8 = xb.d.c.DeviceLinkCreateAccount
            xb.d r8 = p476xb.i.a(r0, r8)
            wb.j r8 = (p457wb.j) r8
            if (r8 == 0) goto L2a6
            long r14 = r8.f82262a
            goto L2d0
        L2a6:
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r8 = r8.a()
            com.apple.android.music.storeapi.model.Account r8 = r8.activeAccount()
            if (r8 == 0) goto L2b9
            long r14 = r8.getDsid()
            goto L2d0
        L2b9:
            xb.d$c r8 = xb.d.c.CreateAccount
            xb.d r8 = p476xb.i.a(r0, r8)
            wb.a r8 = (p457wb.C6708a) r8
            if (r8 == 0) goto L2c6
            java.lang.Long r8 = r8.f82224c
            goto L2c7
        L2c6:
            r8 = r5
        L2c7:
            if (r8 == 0) goto L2ce
            long r14 = r8.longValue()
            goto L2d0
        L2ce:
            r14 = r16
        L2d0:
            com.apple.android.music.storeapi.modelprivate.Headers r8 = r1.getHeaders()
            java.util.List r8 = r8.getHeaders$StoreApi_musicRelease()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r6 = new java.util.ArrayList
            r10 = 10
            int r10 = p042bi.p.A(r8, r10)
            r6.<init>(r10)
            java.util.Iterator r8 = r8.iterator()
        L2e9:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L30b
            java.lang.Object r10 = r8.next()
            kotlin.Pair r10 = (kotlin.Pair) r10
            kotlin.Pair r11 = new kotlin.Pair
            r25 = r12
            java.lang.Object r12 = r10.getFirst()
            java.lang.Object r10 = r10.getSecond()
            r11.<init>(r12, r10)
            r6.add(r11)
            r12 = r25
            r11 = 2
            goto L2e9
        L30b:
            r25 = r12
            android.net.Uri r8 = r4.getUri()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            jk.t$a r10 = new jk.t$a
            r10.<init>()
            java.util.Iterator r6 = r6.iterator()
        L31e:
            boolean r11 = r6.hasNext()
            if (r11 == 0) goto L33c
            java.lang.Object r11 = r6.next()
            kotlin.Pair r11 = (kotlin.Pair) r11
            java.lang.Object r12 = r11.getFirst()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r11.getSecond()
            java.lang.String r11 = r11.toString()
            r10.a(r12, r11)
            goto L31e
        L33c:
            jk.t r6 = r10.e()
            jk.u$a r10 = new jk.u$a     // Catch: java.lang.IllegalArgumentException -> L34d
            r10.<init>()     // Catch: java.lang.IllegalArgumentException -> L34d
            r10.d(r5, r8)     // Catch: java.lang.IllegalArgumentException -> L34d
            jk.u r8 = r10.b()     // Catch: java.lang.IllegalArgumentException -> L34d
            goto L34e
        L34d:
            r8 = r5
        L34e:
            java.util.regex.Pattern r10 = jk.l.f61412j
            java.util.List r6 = jk.l.b.c(r8, r6)
            android.net.Uri r8 = r4.getUri()
            java.lang.String.valueOf(r8)
            r6.size()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L364:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L383
            java.lang.Object r8 = r6.next()
            jk.l r8 = (jk.l) r8
            java.util.Objects.toString(r8)
            lb.b r10 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r10 = r10.e()
            java.lang.String r8 = r8.toString()
            r10.setCookieFromHeaderValue(r8, r14)
            goto L364
        L383:
            xb.a r18 = new xb.a
            tb.g r6 = r7.f76187e
            r23 = 0
            r20 = r1
            r19 = r4
            r22 = r6
            r18.<init>(r19, r20, r21, r22, r23)
            r4 = r18
            r15 = r19
            r14 = r20
            r1 = r21
            xb.g r6 = new xb.g
            r6.<init>()
            r2.f76199a = r7
            r2.f76200b = r15
            r2.f76201c = r14
            r2.f76202d = r13
            r2.f76203e = r0
            r2.f76204f = r1
            r2.f76207j = r9
            java.lang.Enum r4 = r6.a(r0, r4, r2)
            if (r4 != r3) goto L3b4
        L3b3:
            return r3
        L3b4:
            r6 = r0
            r0 = r1
            r1 = r4
            goto L4a
        L3b9:
            xb.d$a r1 = (xb.d.a) r1
            int r0 = r0 + 1
            boolean r6 = r4.c(r15, r14, r6)
            boolean r7 = r13.f62965a
            if (r7 != 0) goto L3ce
            xb.d$a r7 = xb.d.a.ReExecute
            if (r1 == r7) goto L3ce
            if (r6 == 0) goto L3cc
            goto L3ce
        L3cc:
            r6 = 0
            goto L3d0
        L3ce:
            r6 = r25
        L3d0:
            java.util.Objects.toString(r1)
            if (r6 == 0) goto L3f6
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r15.getHeaders()
            java.lang.String r7 = "X-APPLE-ANISETTE-RETRY"
            java.lang.String r8 = "true"
            r1.set(r7, r8)
            java.util.ArrayList r1 = r4.f76185c
            java.util.Iterator r1 = r1.iterator()
        L3e6:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L3f6
            java.lang.Object r7 = r1.next()
            ub.f r7 = (p420ub.f) r7
            r7.b(r15)
            goto L3e6
        L3f6:
            if (r6 == 0) goto L406
            int r1 = r4.f76184b
            if (r0 < r1) goto L3fd
            goto L406
        L3fd:
            r1 = r0
            r0 = r15
            r12 = r25
            r6 = 0
            r10 = 3
            r11 = 2
            goto Lb2
        L406:
            tb.f r0 = new tb.f
            r0.<init>(r15, r14)
            return r0
    }

    public final p400tb.f b(Nj.T0 r3) {
            r2 = this;
            java.lang.String r0 = "dispatcher"
            kotlin.jvm.internal.l.g(r3, r0)
            tb.d r0 = new tb.d
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = Nj.C1699g.d(r3, r0)
            tb.f r2 = (p400tb.f) r2
            return r2
    }

    public boolean c(com.apple.android.music.storeapi.modelprivate.Request r1, com.apple.android.music.storeapi.modelprivate.Response r2, java.util.List<? extends p476xb.d> r3) {
            r0 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "protocolActions"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            return r0
    }
}
