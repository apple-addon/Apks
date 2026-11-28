package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.utils.I0 f51136a = null;

    static {
            com.apple.android.music.utils.I0 r0 = new com.apple.android.music.utils.I0
            r0.<init>()
            com.apple.android.music.utils.I0.f51136a = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return
    }

    public static final java.lang.String b(com.apple.android.music.utils.StoreLoc r4, com.apple.android.music.utils.O0.a r5, java.lang.String r6, boolean r7) {
            if (r4 != 0) goto L4
            r4 = 0
            return r4
        L4:
            if (r5 != 0) goto La
            com.apple.android.music.utils.O0$a r5 = com.apple.android.music.utils.O0.b(r6)
        La:
            long r0 = r5.f51157a
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L15
            java.lang.String r5 = "Finance.Duration.Years"
            goto L33
        L15:
            long r0 = r5.f51158b
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L1e
            java.lang.String r5 = "Finance.Duration.Months"
            goto L33
        L1e:
            long r0 = r5.f51159c
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L27
            java.lang.String r5 = "Finance.Duration.Weeks"
            goto L33
        L27:
            long r0 = r5.f51160d
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L30
            java.lang.String r5 = "Finance.Duration.Days"
            goto L33
        L30:
            java.lang.String r5 = "Finance.Duration"
            r0 = r2
        L33:
            if (r7 == 0) goto L3b
            java.lang.String r6 = ".Cap"
            java.lang.String r5 = r5.concat(r6)
        L3b:
            r6 = 1
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 != 0) goto L47
            java.lang.String r6 = ".One"
            java.lang.String r5 = A.c.d(r5, r6)
        L47:
            java.lang.String r6 = java.lang.String.valueOf(r0)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r0 = "num"
            r7.<init>(r0, r6)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r7}
            java.util.HashMap r6 = p042bi.H.r(r6)
            com.apple.android.music.utils.I0 r7 = com.apple.android.music.utils.I0.f51136a
            r7.getClass()
            java.lang.String r4 = d(r4, r5, r6)
            return r4
    }

    public static final java.lang.String c(java.lang.String r2, boolean r3) {
            com.apple.android.music.utils.I0 r0 = com.apple.android.music.utils.I0.f51136a
            r0.getClass()
            com.apple.android.music.utils.StoreLoc r0 = e()
            com.apple.android.music.utils.O0$a r1 = com.apple.android.music.utils.O0.b(r2)
            java.lang.String r2 = b(r0, r1, r2, r3)
            return r2
    }

    public static java.lang.String d(com.apple.android.music.utils.StoreLoc r4, java.lang.String r5, java.util.HashMap r6) {
            com.apple.android.music.utils.StoreLoc$b r0 = com.apple.android.music.utils.StoreLoc.Companion
            r0.getClass()
            boolean r0 = com.apple.android.music.utils.StoreLoc.b.a(r4, r5)
            r1 = 0
            if (r0 == 0) goto L12
            if (r4 == 0) goto L12
            java.lang.String r1 = r4.getValueByKey(r5)
        L12:
            if (r1 == 0) goto L57
            java.util.Set r4 = r6.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L1c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L57
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            r2 = 0
            boolean r2 = Gj.A.F(r1, r0, r2)
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r6.get(r0)
            if (r2 == 0) goto L1c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@@"
            r2.<init>(r3)
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = Gj.w.B(r1, r0, r5)
            goto L1c
        L57:
            return r1
    }

    public static com.apple.android.music.utils.StoreLoc e() {
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r1 = p202ja.C5107c.f60756s
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r1 = r0.length()
            if (r1 != 0) goto L1a
            r0 = 0
        L1a:
            java.lang.String r0 = (java.lang.String) r0
            com.apple.android.music.utils.StoreLoc r0 = com.apple.android.music.utils.B0.p(r0)
            return r0
    }

    public static final java.lang.String f(java.lang.String r1, java.util.HashMap r2) {
            com.apple.android.music.utils.I0 r0 = com.apple.android.music.utils.I0.f51136a
            r0.getClass()
            com.apple.android.music.utils.StoreLoc r0 = e()
            java.lang.String r1 = d(r0, r1, r2)
            return r1
    }

    public static java.lang.String g(com.apple.android.music.utils.StoreLoc r6, java.lang.String r7, com.apple.android.music.mediaapi.models.internals.Offer r8, java.util.HashMap r9, java.lang.String r10) {
            java.util.LinkedHashMap r9 = p042bi.H.B(r9)
            com.apple.android.music.utils.O0$a r10 = com.apple.android.music.utils.O0.b(r10)
            r0 = 0
            r1 = 0
            java.lang.String r1 = b(r6, r10, r0, r1)
            java.lang.String r2 = ""
            if (r1 != 0) goto L13
            r1 = r2
        L13:
            java.lang.String r3 = "intropricingduration"
            r9.put(r3, r1)
            r1 = 1
            java.lang.String r1 = b(r6, r10, r0, r1)
            if (r1 != 0) goto L20
            r1 = r2
        L20:
            java.lang.String r3 = "introPricingDuration"
            r9.put(r3, r1)
            java.lang.String r1 = r8.getIntroOfferPriceForDisplay()
            if (r1 != 0) goto L2c
            goto L2d
        L2c:
            r2 = r1
        L2d:
            java.lang.String r1 = "introPrice"
            r9.put(r1, r2)
            long r1 = r10.f51157a
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L3d
            java.lang.String r10 = ".PXY"
            goto L5b
        L3d:
            long r1 = r10.f51158b
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L46
            java.lang.String r10 = ".PXM"
            goto L5b
        L46:
            long r1 = r10.f51159c
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L4f
            java.lang.String r10 = ".PXW"
            goto L5b
        L4f:
            long r1 = r10.f51160d
            int r10 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r10 == 0) goto L58
            java.lang.String r10 = ".PXD"
            goto L5b
        L58:
            java.lang.String r10 = ".PX"
            r1 = r3
        L5b:
            java.lang.Float r3 = r8.getIntroOfferPrice()
            if (r3 == 0) goto L72
            java.lang.Float r8 = r8.getIntroOfferPrice()
            r3 = 0
            boolean r8 = kotlin.jvm.internal.l.b(r8, r3)
            if (r8 != 0) goto L72
            java.lang.String r8 = "Y"
            java.lang.String r10 = r10.concat(r8)
        L72:
            java.lang.String r7 = A.c.d(r7, r10)
            r3 = 1
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 != 0) goto L8e
            java.lang.String r8 = ".One"
            java.lang.String r8 = A.c.d(r7, r8)
            com.apple.android.music.utils.StoreLoc$b r10 = com.apple.android.music.utils.StoreLoc.Companion
            r10.getClass()
            boolean r10 = com.apple.android.music.utils.StoreLoc.b.a(r6, r8)
            if (r10 == 0) goto L8e
            r7 = r8
        L8e:
            r9.size()
            java.lang.String r7 = d(r6, r7, r9)
            if (r7 != 0) goto La1
            if (r6 == 0) goto La0
            java.lang.String r7 = "FUSE.UpsellBanner.Subscribe.Long"
            java.lang.String r6 = r6.getValueByKey(r7)
            return r6
        La0:
            return r0
        La1:
            return r7
    }

    public static java.lang.String j(android.content.Context r2, java.lang.String r3, com.apple.android.music.mediaapi.models.internals.Offer r4, java.util.HashMap r5) {
            com.apple.android.music.utils.StoreLoc r2 = e()
            java.lang.String r0 = r4.getIntroOfferPeriod()
            if (r0 == 0) goto L18
            java.lang.String r1 = "0"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L13
            goto L18
        L13:
            java.lang.String r2 = g(r2, r3, r4, r5, r0)
            return r2
        L18:
            java.lang.String r0 = r4.getFreeTrialPeriod()
            if (r0 == 0) goto L23
            java.lang.String r2 = g(r2, r3, r4, r5, r0)
            return r2
        L23:
            r2 = 0
            return r2
    }

    public static final java.lang.Object k(java.lang.String r6, boolean r7, p150gi.c r8) {
            boolean r0 = r8 instanceof com.apple.android.music.utils.F0
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.utils.F0 r0 = (com.apple.android.music.utils.F0) r0
            int r1 = r0.f51103d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51103d = r1
            goto L18
        L13:
            com.apple.android.music.utils.F0 r0 = new com.apple.android.music.utils.F0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f51102c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51103d
            r3 = 2
            r4 = 1
            com.apple.android.music.utils.I0 r5 = com.apple.android.music.utils.I0.f51136a
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.String r6 = r0.f51100a
            p020ai.r.b(r8)
            goto L79
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            boolean r7 = r0.f51101b
            java.lang.String r6 = r0.f51100a
            p020ai.r.b(r8)
            goto L59
        L3e:
            p020ai.r.b(r8)
            ja.c r8 = p202ja.C5107c.f60731a
            r0.f51100a = r6
            r0.f51101b = r7
            r0.f51103d = r4
            r8.getClass()
            ja.E0 r8 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60756s
            java.lang.Object r8 = r8.f(r2, r0)
            if (r8 != r1) goto L59
            goto L78
        L59:
            java.lang.String r8 = (java.lang.String) r8
            com.apple.android.music.utils.StoreLoc r8 = com.apple.android.music.utils.B0.p(r8)
            if (r8 == 0) goto L6e
            if (r7 != 0) goto L6e
            r5.getClass()
            java.lang.String r6 = r8.getValueByKey(r6)
            if (r6 != 0) goto L6d
            goto L88
        L6d:
            return r6
        L6e:
            r0.f51100a = r6
            r0.f51103d = r3
            java.io.Serializable r8 = r5.a(r0)
            if (r8 != r1) goto L79
        L78:
            return r1
        L79:
            com.apple.android.music.utils.StoreLoc r8 = (com.apple.android.music.utils.StoreLoc) r8
            if (r8 == 0) goto L88
            r5.getClass()
            java.lang.String r6 = r8.getValueByKey(r6)
            if (r6 != 0) goto L87
            goto L88
        L87:
            return r6
        L88:
            java.lang.String r6 = ""
            return r6
    }

    public static final java.io.Serializable l(kotlin.coroutines.Continuation r7) {
            boolean r0 = r7 instanceof com.apple.android.music.utils.G0
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.utils.G0 r0 = (com.apple.android.music.utils.G0) r0
            int r1 = r0.f51128c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51128c = r1
            goto L18
        L13:
            com.apple.android.music.utils.G0 r0 = new com.apple.android.music.utils.G0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f51127b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51128c
            com.apple.android.music.utils.I0 r3 = com.apple.android.music.utils.I0.f51136a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            com.apple.android.music.utils.StoreLoc r0 = r0.f51126a
            p020ai.r.b(r7)
            goto L83
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L39:
            com.apple.android.music.utils.StoreLoc r2 = r0.f51126a
            p020ai.r.b(r7)
            goto L6d
        L3f:
            p020ai.r.b(r7)
            goto L5a
        L43:
            p020ai.r.b(r7)
            ja.c r7 = p202ja.C5107c.f60731a
            r0.f51128c = r6
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60756s
            java.lang.Object r7 = r7.f(r2, r0)
            if (r7 != r1) goto L5a
            goto L81
        L5a:
            java.lang.String r7 = (java.lang.String) r7
            com.apple.android.music.utils.StoreLoc r2 = com.apple.android.music.utils.B0.p(r7)
            if (r2 == 0) goto L77
            r0.f51126a = r2
            r0.f51128c = r5
            java.lang.Object r7 = r3.m(r0)
            if (r7 != r1) goto L6d
            goto L81
        L6d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L76
            goto L77
        L76:
            return r2
        L77:
            r0.f51126a = r2
            r0.f51128c = r4
            java.io.Serializable r7 = r3.a(r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            r0 = r2
        L83:
            com.apple.android.music.utils.StoreLoc r7 = (com.apple.android.music.utils.StoreLoc) r7
            if (r7 != 0) goto L88
            return r0
        L88:
            return r7
    }

    public static void n(com.apple.android.music.utils.StoreLoc r3) {
            java.lang.String r0 = "FUSE.ForYou.NotSubscribed.FreeTrial.CTA"
            java.lang.String r0 = r3.getValueByKey(r0)
            ja.a1 r1 = p202ja.a1.f60659a
            r1.getClass()
            ja.E0 r1 = p202ja.a1.j()
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60673p
            r1.h(r2, r0)
            java.lang.String r0 = "FUSE.ForYou.NotSubscribed.NonTrial.CTA"
            java.lang.String r0 = r3.getValueByKey(r0)
            ja.E0 r1 = p202ja.a1.j()
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60672o
            r1.h(r2, r0)
            java.lang.String r0 = "FUSE.UpsellBanner.Subscribe.Long"
            java.lang.String r0 = r3.getValueByKey(r0)
            ja.E0 r1 = p202ja.a1.j()
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60674q
            r1.h(r2, r0)
            java.lang.String r0 = "FUSE.UpsellBanner.Subscribe.NonTrial.Short"
            java.lang.String r0 = r3.getValueByKey(r0)
            ja.E0 r1 = p202ja.a1.j()
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60675r
            r1.h(r2, r0)
            java.lang.String r3 = com.apple.android.music.utils.B0.v(r3)
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r1 = p202ja.C5107c.f60756s
            r0.h(r1, r3)
            long r0 = java.lang.System.currentTimeMillis()
            ja.E0 r3 = p202ja.C5107c.f()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            O2.e$a<java.lang.Long> r1 = p202ja.C5107c.f60725U
            r3.h(r1, r0)
            return
    }

    public final java.io.Serializable a(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.utils.C0
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.utils.C0 r0 = (com.apple.android.music.utils.C0) r0
            int r1 = r0.f51067c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51067c = r1
            goto L18
        L13:
            com.apple.android.music.utils.C0 r0 = new com.apple.android.music.utils.C0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f51065a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f51067c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            goto L3e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            D1.v.e()     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            r0.f51067c = r2     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            java.lang.Object r4 = Lb.g.a(r0)     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            if (r4 != r5) goto L3e
            return r5
        L3e:
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            com.apple.android.music.utils.StoreLoc r4 = com.apple.android.music.utils.B0.p(r4)     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            if (r4 == 0) goto L4f
            com.apple.android.music.utils.I0 r5 = com.apple.android.music.utils.I0.f51136a     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            r5.getClass()     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            n(r4)     // Catch: java.lang.Exception -> L4f java.util.concurrent.CancellationException -> L51
            return r4
        L4f:
            r4 = 0
            return r4
        L51:
            r4 = move-exception
            throw r4
    }

    public final java.lang.Object h(java.lang.String r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.utils.D0
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.utils.D0 r0 = (com.apple.android.music.utils.D0) r0
            int r1 = r0.f51074d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51074d = r1
            goto L18
        L13:
            com.apple.android.music.utils.D0 r0 = new com.apple.android.music.utils.D0
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f51072b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f51074d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            java.lang.String r5 = r0.f51071a
            p020ai.r.b(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r4)
            r0.f51071a = r5
            r0.f51074d = r2
            java.io.Serializable r4 = l(r0)
            if (r4 != r6) goto L3f
            return r6
        L3f:
            com.apple.android.music.utils.StoreLoc r4 = (com.apple.android.music.utils.StoreLoc) r4
            if (r4 == 0) goto L48
            java.lang.String r4 = r4.getValueByKey(r5)
            return r4
        L48:
            r4 = 0
            return r4
    }

    public final java.lang.Object i(p150gi.c r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.utils.E0
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.utils.E0 r0 = (com.apple.android.music.utils.E0) r0
            int r1 = r0.f51080e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51080e = r1
            goto L18
        L13:
            com.apple.android.music.utils.E0 r0 = new com.apple.android.music.utils.E0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f51078c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51080e
            bi.y r3 = p042bi.y.f36259a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            p020ai.r.b(r9)
            goto L96
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.String r8 = r0.f51077b
            com.apple.android.music.utils.I0 r2 = r0.f51076a
            p020ai.r.b(r9)
            goto L74
        L40:
            com.apple.android.music.utils.I0 r8 = r0.f51076a
            p020ai.r.b(r9)
            goto L5f
        L46:
            p020ai.r.b(r9)
            ja.c r9 = p202ja.C5107c.f60731a
            r0.f51076a = r8
            r0.f51080e = r6
            r9.getClass()
            ja.E0 r9 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60756s
            java.lang.Object r9 = r9.f(r2, r0)
            if (r9 != r1) goto L5f
            goto L95
        L5f:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L88
            r0.f51076a = r8
            r0.f51077b = r9
            r0.f51080e = r5
            java.lang.Object r2 = r8.m(r0)
            if (r2 != r1) goto L70
            goto L95
        L70:
            r7 = r2
            r2 = r8
            r8 = r9
            r9 = r7
        L74:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L87
            com.apple.android.music.utils.StoreLoc r8 = com.apple.android.music.utils.B0.p(r8)
            if (r8 == 0) goto La0
            java.util.Map<java.lang.String, java.lang.String> r8 = r8.loc
            if (r8 == 0) goto La0
            return r8
        L87:
            r8 = r2
        L88:
            r9 = 0
            r0.f51076a = r9
            r0.f51077b = r9
            r0.f51080e = r4
            java.io.Serializable r9 = r8.a(r0)
            if (r9 != r1) goto L96
        L95:
            return r1
        L96:
            com.apple.android.music.utils.StoreLoc r9 = (com.apple.android.music.utils.StoreLoc) r9
            if (r9 == 0) goto La0
            java.util.Map<java.lang.String, java.lang.String> r8 = r9.loc
            if (r8 != 0) goto L9f
            goto La0
        L9f:
            return r8
        La0:
            return r3
    }

    public final java.lang.Object m(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.utils.H0
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.utils.H0 r0 = (com.apple.android.music.utils.H0) r0
            int r1 = r0.f51132c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51132c = r1
            goto L18
        L13:
            com.apple.android.music.utils.H0 r0 = new com.apple.android.music.utils.H0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r6 = r0.f51130a
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f51132c
            r2 = 0
            r4 = 1
            if (r1 == 0) goto L31
            if (r1 != r4) goto L29
            p020ai.r.b(r6)
            goto L4d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r6)
            ja.c r6 = p202ja.C5107c.f60731a
            r0.f51132c = r4
            r6.getClass()
            ja.E0 r6 = p202ja.C5107c.f()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r2)
            O2.e$a<java.lang.Long> r5 = p202ja.C5107c.f60725U
            java.lang.Object r6 = r6.e(r5, r1, r0)
            if (r6 != r7) goto L4d
            return r7
        L4d:
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L65
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r6
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 <= 0) goto L64
            goto L65
        L64:
            r4 = 0
        L65:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            return r6
    }
}
