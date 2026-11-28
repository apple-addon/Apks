package X6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X6.e f25863a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f25864b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Qj.y0 f25865c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Qj.y0 f25866d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Qj.y0 f25867e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Qj.y0 f25868f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Zj.c f25869g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Nj.r<java.lang.Boolean> f25870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qj.y0 f25871i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Qj.o0 f25872j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Qj.k0 f25873k = null;

    static {
            X6.e r0 = new X6.e
            r0.<init>()
            X6.e.f25863a = r0
            java.lang.Class<X6.e> r0 = X6.e.class
            java.lang.String r0 = r0.getSimpleName()
            X6.e.f25864b = r0
            r0 = 0
            Qj.y0 r1 = Qj.z0.a(r0)
            X6.e.f25865c = r1
            X6.e.f25866d = r1
            Qj.y0 r1 = Qj.z0.a(r0)
            X6.e.f25867e = r1
            X6.e.f25868f = r1
            Zj.c r1 = Zj.d.a()
            X6.e.f25869g = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            Qj.y0 r1 = Qj.z0.a(r1)
            X6.e.f25871i = r1
            r1 = 5
            r2 = 0
            r3 = 1
            Qj.o0 r0 = Qj.q0.b(r2, r3, r0, r1)
            X6.e.f25872j = r0
            Qj.k0 r0 = com.apple.android.music.library3.Q0.e(r0)
            X6.e.f25873k = r0
            return
    }

    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ java.lang.Object c(X6.e r0, g7.b.a r1, p150gi.c r2, int r3) {
            r3 = r3 & 1
            if (r3 == 0) goto L6
            g7.b$a r1 = g7.b.a.ORGANIC
        L6:
            r3 = 0
            java.lang.Object r0 = r0.b(r1, r3, r2)
            return r0
    }

    public final java.lang.Object a(g7.b.a r8, android.os.Bundle r9, p150gi.c r10) {
            r7 = this;
            boolean r0 = r10 instanceof X6.a
            if (r0 == 0) goto L13
            r0 = r10
            X6.a r0 = (X6.a) r0
            int r1 = r0.f25847e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25847e = r1
            goto L18
        L13:
            X6.a r0 = new X6.a
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r7 = r0.f25845c
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f25847e
            r2 = 0
            Qj.y0 r3 = X6.e.f25865c
            r4 = 1
            r5 = 2
            if (r1 == 0) goto L3e
            if (r1 == r4) goto L3a
            if (r1 != r5) goto L32
            java.lang.String r8 = r0.f25844b
            java.lang.String r9 = r0.f25843a
            p020ai.r.b(r7)
            goto Lee
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L94
            goto L8e
        L3e:
            p020ai.r.b(r7)
            r3.setValue(r2)
            Qj.y0 r7 = X6.e.f25867e
            r7.setValue(r2)
            yb.a r7 = new yb.a
            r7.<init>()
            lb.a r1 = Oc.c.h()
            nb.a r1 = r1.e()
            java.lang.String r8 = r8.name()
            java.lang.String r6 = "dialogContext"
            java.util.Map r8 = F9.d.a(r6, r8)
            g7.b r1 = (p139g7.b) r1
            r1.f58655b = r8
            lb.a r8 = Oc.c.h()
            nb.a r8 = r8.e()
            g7.b r8 = (p139g7.b) r8
            java.util.Map<java.lang.String, ? extends java.lang.Object> r8 = r8.f58655b
            if (r8 == 0) goto L74
            r7.f85198h = r8
        L74:
            yb.c$b r8 = yb.c.b.Authentication
            java.lang.String r1 = "kind"
            kotlin.jvm.internal.l.g(r8, r1)
            r7.f85191a = r8
            lb.a r8 = Oc.c.h()     // Catch: java.lang.Exception -> L94
            nb.a r8 = r8.e()     // Catch: java.lang.Exception -> L94
            r0.f25847e = r4     // Catch: java.lang.Exception -> L94
            java.lang.Object r7 = r8.f(r7, r9, r0)     // Catch: java.lang.Exception -> L94
            if (r7 != r10) goto L8e
            goto Lec
        L8e:
            yb.d r7 = (p496yb.d) r7     // Catch: java.lang.Exception -> L94
            java.util.Objects.toString(r7)     // Catch: java.lang.Exception -> L94
            goto L9b
        L94:
            yb.d r7 = new yb.d
            r7.<init>()
            r7.f85202c = r4
        L9b:
            Qj.y0 r7 = X6.e.f25866d
            java.lang.Object r8 = r7.getValue()
            java.util.Objects.toString(r8)
            ei.e r8 = r0.getContext()
            boolean r8 = Nj.C1727u0.m(r8)
            if (r8 == 0) goto L141
            java.lang.Object r8 = r7.getValue()
            com.apple.android.music.storeapi.model.Error r9 = com.apple.android.music.storeapi.model.Error.Success
            if (r8 != r9) goto L10f
            P9.a r7 = new P9.a
            com.apple.android.music.viewmodel.e r8 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
            r7.<init>(r8, r2)
            P9.f.a(r7)
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
            com.apple.android.music.storeapi.model.Account r7 = r7.activeAccount()
            if (r7 == 0) goto Ld4
            java.lang.String r7 = r7.getStoreFront()
            r8 = r7
            goto Ld5
        Ld4:
            r8 = r2
        Ld5:
            ja.c r7 = p202ja.C5107c.f60731a
            r0.f25843a = r8
            r0.f25844b = r8
            r0.f25847e = r5
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r9 = p202ja.C5107c.f60755r
            java.lang.Object r7 = r7.f(r9, r0)
            if (r7 != r10) goto Led
        Lec:
            return r10
        Led:
            r9 = r8
        Lee:
            boolean r7 = kotlin.jvm.internal.l.c(r8, r7)
            if (r7 != 0) goto L10c
            P9.a r7 = new P9.a
            com.apple.android.music.viewmodel.e r8 = com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE
            r7.<init>(r8, r2)
            P9.f.a(r7)
            ja.c r7 = p202ja.C5107c.f60731a
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r8 = p202ja.C5107c.f60755r
            r7.h(r8, r9)
        L10c:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        L10f:
            java.lang.Object r8 = r3.getValue()
            com.apple.android.music.storeapi.model.Error r9 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            if (r8 != r9) goto L13a
            boolean r7 = A.b.g()
            if (r7 == 0) goto L134
            P9.a r7 = new P9.a
            com.apple.android.music.viewmodel.e r8 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
            r7.<init>(r8, r2)
            P9.f.a(r7)
            Qj.y0 r7 = X6.e.f25871i
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L135
        L134:
            r7 = 0
        L135:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L13a:
            java.lang.Object r7 = r7.getValue()
            java.util.Objects.toString(r7)
        L141:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
    }

    public final java.lang.Object b(g7.b.a r10, android.os.Bundle r11, p150gi.c r12) {
            r9 = this;
            boolean r0 = r12 instanceof X6.b
            if (r0 == 0) goto L13
            r0 = r12
            X6.b r0 = (X6.b) r0
            int r1 = r0.f25857k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25857k = r1
            goto L18
        L13:
            X6.b r0 = new X6.b
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f25855h
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f25857k
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            switch(r2) {
                case 0: goto L8f;
                case 1: goto L7d;
                case 2: goto L79;
                case 3: goto L6b;
                case 4: goto L5a;
                case 5: goto L4b;
                case 6: goto L3c;
                case 7: goto L2d;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2d:
            int r9 = r0.f25853f
            java.io.Serializable r10 = r0.f25849b
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            java.lang.Object r11 = r0.f25848a
            Nj.r r11 = (Nj.r) r11
            p020ai.r.b(r12)
            goto L1af
        L3c:
            int r9 = r0.f25853f
            java.io.Serializable r10 = r0.f25849b
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            java.lang.Object r11 = r0.f25848a
            Nj.r r11 = (Nj.r) r11
            p020ai.r.b(r12)
            goto L186
        L4b:
            boolean r9 = r0.f25854g
            java.io.Serializable r10 = r0.f25849b
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            java.lang.Object r11 = r0.f25848a
            Nj.r r11 = (Nj.r) r11
            p020ai.r.b(r12)
            goto L14f
        L5a:
            boolean r9 = r0.f25854g
            java.lang.Object r10 = r0.f25848a
            Nj.r r10 = (Nj.r) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            goto L122
        L65:
            r11 = move-exception
            r8 = r11
            r11 = r10
            r10 = r8
            goto L192
        L6b:
            int r9 = r0.f25853f
            java.lang.Object r10 = r0.f25848a
            Nj.r r10 = (Nj.r) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L76
            goto Lee
        L76:
            r11 = r10
            goto L160
        L79:
            p020ai.r.b(r12)
            return r12
        L7d:
            Zj.c r9 = r0.f25852e
            Nj.s r10 = r0.f25851d
            android.os.Bundle r11 = r0.f25850c
            java.io.Serializable r2 = r0.f25849b
            g7.b$a r2 = (g7.b.a) r2
            java.lang.Object r7 = r0.f25848a
            X6.e r7 = (X6.e) r7
            p020ai.r.b(r12)
            goto Lb1
        L8f:
            p020ai.r.b(r12)
            Nj.s r12 = new Nj.s
            r12.<init>()
            r0.f25848a = r9
            r0.f25849b = r10
            r0.f25850c = r11
            r0.f25851d = r12
            Zj.c r2 = X6.e.f25869g
            r0.f25852e = r2
            r0.f25857k = r5
            java.lang.Object r7 = r2.a(r0)
            if (r7 != r1) goto Lad
            goto L1ae
        Lad:
            r7 = r9
            r9 = r2
            r2 = r10
            r10 = r12
        Lb1:
            Nj.r<java.lang.Boolean> r12 = X6.e.f25870h     // Catch: java.lang.Throwable -> Lb9
            if (r12 != 0) goto Lbc
            X6.e.f25870h = r10     // Catch: java.lang.Throwable -> Lb9
            r12 = r10
            goto Lbc
        Lb9:
            r10 = move-exception
            goto L1ba
        Lbc:
            r9.b(r6)
            if (r12 == r10) goto Ld6
            r0.f25848a = r6
            r0.f25849b = r6
            r0.f25850c = r6
            r0.f25851d = r6
            r0.f25852e = r6
            r0.f25857k = r4
            java.lang.Object r9 = r12.l(r0)
            if (r9 != r1) goto Ld5
            goto L1ae
        Ld5:
            return r9
        Ld6:
            r0.f25848a = r10     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            r0.f25849b = r6     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            r0.f25850c = r6     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            r0.f25851d = r6     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            r0.f25852e = r6     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            r0.f25853f = r3     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            r9 = 3
            r0.f25857k = r9     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            java.lang.Object r12 = r7.a(r2, r11, r0)     // Catch: java.io.IOException -> L15b java.lang.Throwable -> L15e
            if (r12 != r1) goto Led
            goto L1ae
        Led:
            r9 = r3
        Lee:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L76
            boolean r9 = r12.booleanValue()     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L76
            if (r9 == 0) goto L133
            lb.b r11 = D1.v.e()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            boolean r11 = r11.isLoggedIn()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            if (r11 == 0) goto L131
            D1.v.e()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            lb.b r11 = D1.v.e()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            long r11 = r11.dsid()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            r0.f25848a = r10     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            r0.f25854g = r9     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            r2 = 4
            r0.f25857k = r2     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            java.lang.Object r12 = p516zb.q.a(r11, r0)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            if (r12 != r1) goto L122
            goto L1ae
        L122:
            com.apple.android.music.storeapi.model.UserProfile r12 = (com.apple.android.music.storeapi.model.UserProfile) r12     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            if (r12 == 0) goto L131
            lb.b r11 = D1.v.e()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r11 = r11.i()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
            r11.addProfile(r12)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
        L131:
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L133
        L133:
            r11 = r10
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r9)     // Catch: java.io.IOException -> L160 java.lang.Throwable -> L191
            Nj.C0 r12 = Nj.C0.f13560a
            X6.c r2 = new X6.c
            r2.<init>(r4, r6)
            r0.f25848a = r11
            r0.f25849b = r10
            r0.f25854g = r9
            r3 = 5
            r0.f25857k = r3
            java.lang.Object r12 = Nj.C1699g.f(r12, r2, r0)
            if (r12 != r1) goto L14f
            goto L1ae
        L14f:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r11.u(r9)
            return r10
        L157:
            r11 = r10
            r10 = r9
            r9 = r3
            goto L192
        L15b:
            r11 = r10
            r9 = r3
            goto L160
        L15e:
            r9 = move-exception
            goto L157
        L160:
            Qj.y0 r10 = X6.e.f25865c     // Catch: java.lang.Throwable -> L191
            com.apple.android.music.storeapi.model.Error r12 = com.apple.android.music.storeapi.model.Error.HttpRequestFailed     // Catch: java.lang.Throwable -> L191
            r10.setValue(r12)     // Catch: java.lang.Throwable -> L191
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L191
            Nj.C0 r12 = Nj.C0.f13560a
            X6.c r2 = new X6.c
            r2.<init>(r4, r6)
            r0.f25848a = r11
            r0.f25849b = r10
            r0.f25850c = r6
            r0.f25851d = r6
            r0.f25852e = r6
            r0.f25853f = r9
            r4 = 6
            r0.f25857k = r4
            java.lang.Object r12 = Nj.C1699g.f(r12, r2, r0)
            if (r12 != r1) goto L186
            goto L1ae
        L186:
            if (r9 == 0) goto L189
            r3 = r5
        L189:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)
            r11.u(r9)
            return r10
        L191:
            r10 = move-exception
        L192:
            Nj.C0 r12 = Nj.C0.f13560a
            X6.c r2 = new X6.c
            r2.<init>(r4, r6)
            r0.f25848a = r11
            r0.f25849b = r10
            r0.f25850c = r6
            r0.f25851d = r6
            r0.f25852e = r6
            r0.f25853f = r9
            r4 = 7
            r0.f25857k = r4
            java.lang.Object r12 = Nj.C1699g.f(r12, r2, r0)
            if (r12 != r1) goto L1af
        L1ae:
            return r1
        L1af:
            if (r9 == 0) goto L1b2
            r3 = r5
        L1b2:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)
            r11.u(r9)
            throw r10
        L1ba:
            r9.b(r6)
            throw r10
    }

    public final java.lang.Object d(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof X6.d
            if (r0 == 0) goto L13
            r0 = r6
            X6.d r0 = (X6.d) r0
            int r1 = r0.f25862c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25862c = r1
            goto L18
        L13:
            X6.d r0 = new X6.d
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.f25860a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f25862c
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L39
            if (r1 == r3) goto L33
            if (r1 != r4) goto L2b
            p020ai.r.b(r5)
            goto L75
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L37
            goto L59
        L37:
            r5 = move-exception
            goto L4e
        L39:
            p020ai.r.b(r5)
            com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
            r5.getClass()
            com.apple.mediaservices.amsfacade.AmsApi r5 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()     // Catch: java.lang.Exception -> L37
            r0.f25862c = r3     // Catch: java.lang.Exception -> L37
            java.lang.Object r5 = r5.signOut(r0)     // Catch: java.lang.Exception -> L37
            if (r5 != r6) goto L59
            goto L74
        L4e:
            java.lang.String r1 = X6.e.f25864b
            java.lang.String r3 = "AMS sign out failed"
            int r5 = android.util.Log.e(r1, r3, r5)
            Nj.K.c(r5)
        L59:
            Qj.y0 r5 = X6.e.f25865c
            r5.setValue(r2)
            Qj.y0 r5 = X6.e.f25867e
            r5.setValue(r2)
            lb.b r5 = D1.v.e()
            r0.f25862c = r4
            lb.g r1 = new lb.g
            r1.<init>(r5, r2)
            java.lang.Object r5 = Pb.e.a(r1, r0)
            if (r5 != r6) goto L75
        L74:
            return r6
        L75:
            com.apple.android.music.storeapi.model.ErrorCode r5 = (com.apple.android.music.storeapi.model.ErrorCode) r5
            com.apple.android.music.storeapi.model.Error r5 = r5.getValue()
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.Success
            if (r5 == r6) goto L82
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L82:
            P9.a r5 = new P9.a
            com.apple.android.music.viewmodel.e r6 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
            r5.<init>(r6, r2)
            P9.f.a(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
