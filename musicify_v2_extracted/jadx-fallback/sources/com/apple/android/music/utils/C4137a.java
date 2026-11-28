package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4137a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.apple.android.music.utils.C4137a f51215c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List<java.lang.String> f51216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f51217b;

    /* JADX INFO: renamed from: com.apple.android.music.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0614a {
        public static com.apple.android.music.utils.C4137a a() {
                java.lang.Class<com.apple.android.music.utils.a> r0 = com.apple.android.music.utils.C4137a.class
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.d r0 = r1.b(r0)
                monitor-enter(r0)
                com.apple.android.music.utils.a r1 = com.apple.android.music.utils.C4137a.f51215c     // Catch: java.lang.Throwable -> L15
                if (r1 != 0) goto L17
                com.apple.android.music.utils.a r1 = new com.apple.android.music.utils.a     // Catch: java.lang.Throwable -> L15
                r1.<init>()     // Catch: java.lang.Throwable -> L15
                com.apple.android.music.utils.C4137a.f51215c = r1     // Catch: java.lang.Throwable -> L15
                goto L17
            L15:
                r1 = move-exception
                goto L26
            L17:
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
                monitor-exit(r0)
                com.apple.android.music.utils.a r0 = com.apple.android.music.utils.C4137a.f51215c
                if (r0 == 0) goto L1f
                return r0
            L1f:
                java.lang.String r0 = "INSTANCE"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
            L26:
                monitor-exit(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.AffiliateProcessor", f = "AffiliateProcessor.kt", l = {42, 59}, m = "populateRedirectParams")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f51218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f51219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4137a f51221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51222e;

        public b(com.apple.android.music.utils.C4137a r1, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4137a.b> r2) {
                r0 = this;
                r0.f51221d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51220c = r2
                int r2 = r1.f51222e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51222e = r2
                com.apple.android.music.utils.a r2 = r1.f51221d
                r0 = 0
                java.lang.Object r1 = r2.c(r0, r1)
                return r1
        }
    }

    public C4137a() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object a(java.lang.String r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.utils.C4139b
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.utils.b r0 = (com.apple.android.music.utils.C4139b) r0
            int r1 = r0.f51233c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51233c = r1
            goto L18
        L13:
            com.apple.android.music.utils.b r0 = new com.apple.android.music.utils.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f51231a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51233c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            D1.v.e()
            java.lang.String r4 = r4.f51217b
            kotlin.jvm.internal.l.d(r4)
            r0.f51233c = r3
            java.lang.Object r6 = Ab.b.a(r4, r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse r6 = (com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse) r6
            java.lang.String r4 = r6.getRedirectUrl()
            java.util.List r5 = r6.getSetCookies()
            r5.size()
            return r4
    }

    public final boolean b(java.lang.String r3) {
            r2 = this;
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.List<java.lang.String> r0 = r2.f51216a
            if (r0 == 0) goto L38
            java.util.Set r1 = r3.getQueryParameterNames()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            java.util.Set r3 = r3.getQueryParameterNames()
            java.util.Iterator r3 = r3.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            java.util.List<java.lang.String> r1 = r2.f51216a
            kotlin.jvm.internal.l.d(r1)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L1f
            r2 = 1
            return r2
        L38:
            r2 = 0
            return r2
    }

    public final java.lang.Object c(java.lang.String r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.utils.C4137a.b
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.utils.a$b r0 = (com.apple.android.music.utils.C4137a.b) r0
            int r1 = r0.f51222e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51222e = r1
            goto L18
        L13:
            com.apple.android.music.utils.a$b r0 = new com.apple.android.music.utils.a$b
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f51220c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51222e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.f51218a
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L89
            return r9
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.String r8 = r0.f51219b
            java.lang.Object r7 = r0.f51218a
            com.apple.android.music.utils.a r7 = (com.apple.android.music.utils.C4137a) r7
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L89
            goto L57
        L42:
            p020ai.r.b(r9)
            lb.b r9 = D1.v.e()     // Catch: java.lang.Exception -> L89
            r0.f51218a = r7     // Catch: java.lang.Exception -> L89
            r0.f51219b = r8     // Catch: java.lang.Exception -> L89
            r0.f51222e = r5     // Catch: java.lang.Exception -> L89
            r2 = 3
            java.lang.Object r9 = p243lb.b.b(r9, r3, r0, r2)     // Catch: java.lang.Exception -> L89
            if (r9 != r1) goto L57
            goto L87
        L57:
            com.apple.android.music.storeapi.model.Bag r9 = (com.apple.android.music.storeapi.model.Bag) r9     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = "processRedirectUrl"
            java.lang.String r5 = "endpoint"
            java.lang.String r6 = "whitelistedQueryParams"
            java.util.Map r9 = r9.dictionaryValueForKey(r2)     // Catch: java.lang.Exception -> L89
            if (r9 == 0) goto L75
            java.lang.Object r2 = r9.get(r5)     // Catch: java.lang.Exception -> L89
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L89
            r7.f51217b = r2     // Catch: java.lang.Exception -> L89
            java.lang.Object r9 = r9.get(r6)     // Catch: java.lang.Exception -> L89
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> L89
            r7.f51216a = r9     // Catch: java.lang.Exception -> L89
        L75:
            boolean r9 = r7.b(r8)     // Catch: java.lang.Exception -> L89
            if (r9 == 0) goto L89
            r0.f51218a = r8     // Catch: java.lang.Exception -> L89
            r0.f51219b = r3     // Catch: java.lang.Exception -> L89
            r0.f51222e = r4     // Catch: java.lang.Exception -> L89
            java.lang.Object r7 = r7.a(r8, r0)     // Catch: java.lang.Exception -> L89
            if (r7 != r1) goto L88
        L87:
            return r1
        L88:
            return r7
        L89:
            return r8
    }
}
