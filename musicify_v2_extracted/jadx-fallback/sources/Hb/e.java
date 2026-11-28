package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final com.apple.android.music.storeapi.model.Bag a(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
            B extends com.apple.android.music.storeapi.modelprivate.Response r0 = r2.f76211b
            java.lang.String r1 = r0.bodyAsString()
            boolean r1 = Gj.A.Q(r1)
            if (r1 != 0) goto L19
            com.apple.android.music.storeapi.modelprivate.BagFactory$Companion r1 = com.apple.android.music.storeapi.modelprivate.BagFactory.Companion
            com.apple.android.music.storeapi.modelprivate.Request r2 = r2.f76210a
            com.apple.android.music.storeapi.modelprivate.Headers r2 = r2.getHeaders()
            com.apple.android.music.storeapi.model.Bag r2 = r1.fromResponse(r0, r2)
            return r2
        L19:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Bag response had an empty body"
            r2.<init>(r0)
            throw r2
    }

    public static final java.lang.Object b(p150gi.c r6) {
            boolean r0 = r6 instanceof Hb.c
            if (r0 == 0) goto L13
            r0 = r6
            Hb.c r0 = (Hb.c) r0
            int r1 = r0.f6195b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6195b = r1
            goto L18
        L13:
            Hb.c r0 = new Hb.c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f6194a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6195b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L89
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            p020ai.r.b(r6)
            tb.c$a r6 = new tb.c$a
            r6.<init>()
            java.lang.String r2 = "https://init.itunes.apple.com/bag.xml"
            r6.f(r2)
            java.lang.String r2 = "ix"
            java.lang.String r4 = "6"
            r6.g(r2, r4)
            java.lang.String r2 = "format"
            java.lang.String r4 = "json"
            r6.g(r2, r4)
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            long r4 = r2.dsid()
            java.lang.String r2 = java.lang.String.valueOf(r4)
            java.lang.String r4 = "dsid"
            p400tb.e.a(r6, r4, r2)
            lb.a r2 = Oc.c.h()
            java.lang.String r2 = r2.g()
            java.lang.String r4 = "locale"
            p400tb.e.a(r6, r4, r2)
            r2 = 0
            r6.f76190b = r2
            r6.f76191c = r2
            r6.f76192d = r2
            Hb.d r2 = Hb.d.f6196a
            java.lang.String r4 = "callback"
            kotlin.jvm.internal.l.g(r2, r4)
            r6.f76196h = r2
            tb.b r6 = r6.a()
            r0.f6195b = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L89
            return r1
        L89:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.Bag r6 = a(r6)
            return r6
    }
}
