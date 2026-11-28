package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61090a;

    public s() {
            r1 = this;
            r1.<init>()
            java.lang.Class<jb.s> r0 = p203jb.s.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f61090a = r0
            return
    }

    public final java.lang.Object a(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof p203jb.o
            if (r0 == 0) goto L13
            r0 = r7
            jb.o r0 = (p203jb.o) r0
            int r1 = r0.f61077c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61077c = r1
            goto L18
        L13:
            jb.o r0 = new jb.o
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f61075a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61077c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r7)
            goto L59
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            goto L43
        L37:
            p020ai.r.b(r7)
            r0.f61077c = r5
            java.lang.Object r7 = r6.c(r0)
            if (r7 != r1) goto L43
            goto L58
        L43:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L48
            goto L62
        L48:
            D1.v.e()
            r0.f61077c = r4
            zb.r r6 = new zb.r
            r6.<init>(r7, r3)
            java.lang.Object r7 = Pb.e.b(r6, r0)
            if (r7 != r1) goto L59
        L58:
            return r1
        L59:
            com.apple.android.music.storeapi.model.responses.UserToken r7 = (com.apple.android.music.storeapi.model.responses.UserToken) r7
            if (r7 == 0) goto L62
            java.lang.String r6 = r7.getMusic_token()
            return r6
        L62:
            return r3
    }

    public final java.lang.Object b(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p203jb.p
            if (r0 == 0) goto L13
            r0 = r6
            jb.p r0 = (p203jb.p) r0
            int r1 = r0.f61081d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61081d = r1
            goto L18
        L13:
            jb.p r0 = new jb.p
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f61079b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61081d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            jb.s r5 = r0.f61078a
            p020ai.r.b(r6)
            goto L5c
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            jb.s r5 = r0.f61078a
            p020ai.r.b(r6)
            goto L48
        L3a:
            p020ai.r.b(r6)
            r0.f61078a = r5
            r0.f61081d = r4
            java.lang.Object r6 = r5.c(r0)
            if (r6 != r1) goto L48
            goto L5b
        L48:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L4e
            r5 = 0
            return r5
        L4e:
            D1.v.e()
            r0.f61078a = r5
            r0.f61081d = r3
            java.io.Serializable r6 = p516zb.b.a(r6, r0)
            if (r6 != r1) goto L5c
        L5b:
            return r1
        L5c:
            java.lang.String r5 = r5.e()
            return r5
    }

    public final java.lang.Object c(p150gi.c r13) {
            r12 = this;
            boolean r0 = r13 instanceof p203jb.q
            if (r0 == 0) goto L13
            r0 = r13
            jb.q r0 = (p203jb.q) r0
            int r1 = r0.f61086e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61086e = r1
            goto L18
        L13:
            jb.q r0 = new jb.q
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.f61084c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61086e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.String r12 = r0.f61083b
            jb.s r0 = r0.f61082a
            p020ai.r.b(r13)
            goto Le4
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            p020ai.r.b(r13)
            lb.b r13 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r13 = r13.g()
            java.lang.String r2 = "jwt"
            java.lang.String r13 = r13.getKey(r2)
            if (r13 == 0) goto L62
            java.lang.String r5 = "."
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r6 = 6
            java.util.List r13 = Gj.A.a0(r13, r5, r6)
            java.lang.Object r13 = p042bi.v.e0(r3, r13)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 == 0) goto L62
            wk.i r5 = wk.C6719i.f82416d
            wk.i r13 = wk.C6719i.a.a(r13)
            goto L63
        L62:
            r13 = r4
        L63:
            if (r13 == 0) goto L82
            com.google.gson.Gson r5 = new com.google.gson.Gson
            r5.<init>()
            java.lang.String r6 = r13.A()
            java.lang.Class<java.util.Map> r7 = java.util.Map.class
            java.lang.Object r5 = r5.fromJson(r6, r7)
            java.lang.String r6 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.util.Map r5 = (java.util.Map) r5
            java.lang.String r6 = "exp"
            java.lang.Object r5 = r5.get(r6)
            goto L83
        L82:
            r5 = r4
        L83:
            boolean r6 = r5 instanceof java.lang.Double
            if (r6 == 0) goto L8b
            r6 = r5
            java.lang.Double r6 = (java.lang.Double) r6
            goto L8c
        L8b:
            r6 = r4
        L8c:
            if (r6 == 0) goto L94
            double r6 = r6.doubleValue()
            long r6 = (long) r6
            goto L99
        L94:
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L99:
            long r8 = java.lang.System.currentTimeMillis()
            r10 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r10
            long r8 = r8 / r10
            r10 = 10
            long r10 = (long) r10
            long r8 = r8 + r10
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto Lab
            r6 = r3
            goto Lac
        Lab:
            r6 = 0
        Lac:
            java.util.Objects.toString(r13)
            java.util.Objects.toString(r5)
            if (r6 == 0) goto Lbf
            lb.b r13 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r13 = r13.g()
            r13.removeKey(r2)
        Lbf:
            lb.b r13 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r13 = r13.g()
            java.lang.String r13 = r13.getKey(r2)
            if (r13 != 0) goto Lfd
            D1.v.e()
            r0.f61082a = r12
            r0.f61083b = r2
            r0.f61086e = r3
            zb.e r13 = new zb.e
            r13.<init>(r3, r4)
            java.lang.Object r13 = Pb.e.b(r13, r0)
            if (r13 != r1) goto Le2
            return r1
        Le2:
            r0 = r12
            r12 = r2
        Le4:
            com.apple.android.music.storeapi.model.responses.DeveloperToken r13 = (com.apple.android.music.storeapi.model.responses.DeveloperToken) r13
            if (r13 == 0) goto Lfa
            java.lang.String r13 = r13.getToken()
            if (r13 == 0) goto Lfa
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r1 = r1.g()
            r1.setKey(r12, r13)
            r4 = r13
        Lfa:
            java.lang.String r12 = r0.f61090a
            return r4
        Lfd:
            return r13
    }

    public final java.lang.Object d(kotlin.coroutines.Continuation r7) {
            r6 = this;
            java.lang.String r0 = "Music"
            boolean r1 = r7 instanceof p203jb.r
            if (r1 == 0) goto L15
            r1 = r7
            jb.r r1 = (p203jb.r) r1
            int r2 = r1.f61089c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f61089c = r2
            goto L1a
        L15:
            jb.r r1 = new jb.r
            r1.<init>(r6, r7)
        L1a:
            java.lang.Object r7 = r1.f61087a
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f61089c
            r4 = 1
            r5 = 2
            if (r3 == 0) goto L38
            if (r3 == r4) goto L34
            if (r3 != r5) goto L2c
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L77
            goto L74
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L77
            goto L59
        L38:
            p020ai.r.b(r7)
            java.lang.String r7 = r6.e()     // Catch: java.lang.Exception -> L77
            if (r7 != 0) goto L76
            lb.a r7 = Oc.c.h()     // Catch: java.lang.Exception -> L77
            r7.b()     // Catch: java.lang.Exception -> L77
            java.lang.String r7 = "music"
            boolean r7 = Gj.A.F(r0, r7, r4)     // Catch: java.lang.Exception -> L77
            if (r7 == 0) goto L5c
            r1.f61089c = r4     // Catch: java.lang.Exception -> L77
            java.lang.Object r7 = r6.a(r1)     // Catch: java.lang.Exception -> L77
            if (r7 != r2) goto L59
            goto L73
        L59:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L77
            return r7
        L5c:
            lb.a r7 = Oc.c.h()     // Catch: java.lang.Exception -> L77
            r7.b()     // Catch: java.lang.Exception -> L77
            java.lang.String r7 = "tv"
            boolean r7 = Gj.A.F(r0, r7, r4)     // Catch: java.lang.Exception -> L77
            if (r7 == 0) goto L77
            r1.f61089c = r5     // Catch: java.lang.Exception -> L77
            java.lang.Object r7 = r6.b(r1)     // Catch: java.lang.Exception -> L77
            if (r7 != r2) goto L74
        L73:
            return r2
        L74:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L77
        L76:
            return r7
        L77:
            r6 = 0
            return r6
    }

    public final java.lang.String e() {
            r3 = this;
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r3 = r3.e()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            java.lang.String r2 = "media-user-token"
            com.apple.android.music.storeapi.model.Cookie r3 = r3.findCookieByName(r2, r0)
            r0 = 0
            if (r3 == 0) goto L28
            boolean r1 = r3.expired()
            r2 = 1
            if (r1 != r2) goto L28
            r3.getExpiration()
            return r0
        L28:
            if (r3 == 0) goto L2f
            java.lang.String r3 = r3.getValue()
            return r3
        L2f:
            return r0
    }
}
