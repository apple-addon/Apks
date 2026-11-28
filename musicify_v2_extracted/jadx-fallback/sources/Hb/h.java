package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final java.lang.Object a(lb.b.a r7, p150gi.c r8) throws p400tb.g {
            boolean r0 = r8 instanceof Hb.f
            if (r0 == 0) goto L13
            r0 = r8
            Hb.f r0 = (Hb.f) r0
            int r1 = r0.f6198b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6198b = r1
            goto L18
        L13:
            Hb.f r0 = new Hb.f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f6197a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6198b
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r8)
            goto L113
        L28:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L30:
            tb.c$a r8 = G4.C1138f.b(r8)
            lb.b r2 = D1.v.e()
            java.lang.String r2 = r2.k()
            int r2 = r2.length()
            if (r2 != 0) goto L45
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head
            goto L47
        L45:
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
        L47:
            r8.e(r2)
            java.lang.String r2 = "https://bag.itunes.apple.com/bag.xml"
            r8.f(r2)
            java.lang.String r2 = "Accept"
            java.lang.String r4 = "application/json"
            r8.c(r2, r4)
            lb.a r2 = Oc.c.h()
            boolean r2 = r2.m()
            java.lang.String r4 = "Android"
            if (r2 == 0) goto L65
            java.lang.String r2 = "Automotive"
            goto L66
        L65:
            r2 = r4
        L66:
            java.lang.String r5 = "deviceClass"
            r8.g(r5, r2)
            java.lang.String r2 = "format"
            java.lang.String r5 = "json"
            r8.g(r2, r5)
            java.lang.String r2 = "os"
            r8.g(r2, r4)
            lb.a r2 = Oc.c.h()
            r2.k()
            java.lang.String r2 = "1626"
            java.lang.String r4 = "osVersion"
            r8.g(r4, r2)
            lb.a r2 = Oc.c.h()
            r2.b()
            java.lang.String r2 = "Music"
            java.lang.String r4 = "product"
            r8.g(r4, r2)
            lb.a r2 = Oc.c.h()
            Ck.b0 r2 = r2.f64289a
            java.lang.String r4 = "applicationConnector"
            r5 = 0
            if (r2 == 0) goto L125
            java.lang.String r2 = "productVersion"
            java.lang.String r6 = "7.0.3"
            r8.g(r2, r6)
            lb.a r2 = Oc.c.h()
            Ck.b0 r2 = r2.f64289a
            if (r2 == 0) goto L121
            java.lang.String r2 = "AndroidMusic"
            java.lang.String r6 = "profile"
            r8.g(r6, r2)
            java.lang.String r2 = "ix"
            java.lang.String r6 = "6"
            r8.g(r2, r6)
            lb.a r2 = Oc.c.h()
            Ck.b0 r2 = r2.f64289a
            if (r2 == 0) goto L11d
            java.lang.String r2 = "1"
            java.lang.String r4 = "profileVersion"
            r8.g(r4, r2)
            lb.b r2 = D1.v.e()
            java.lang.String r2 = r2.k()
            java.lang.String r4 = "storefront"
            p400tb.e.a(r8, r4, r2)
            r2 = 0
            r8.f76190b = r2
            r8.f76191c = r2
            r8.f76192d = r2
            Hb.g r2 = Hb.g.f6199a
            java.lang.String r4 = "callback"
            kotlin.jvm.internal.l.g(r2, r4)
            r8.f76196h = r2
            com.apple.android.music.storeapi.modelprivate.Request$Builder r2 = r8.f76198j
            r2.enableCache(r3)
            lb.b$a r2 = lb.b.a.IgnoresCache
            if (r7 != r2) goto Lf3
            java.lang.String r7 = "no-cache"
            goto Lf4
        Lf3:
            r7 = r5
        Lf4:
            if (r7 == 0) goto L106
            int r2 = r7.length()
            if (r2 <= 0) goto Lfd
            r5 = r7
        Lfd:
            if (r5 == 0) goto L106
            java.lang.String r7 = "Cache-Control"
            r8.c(r7, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
        L106:
            tb.b r7 = r8.a()
            r0.f6198b = r3
            java.lang.Object r8 = p400tb.c.a(r7, r0)
            if (r8 != r1) goto L113
            return r1
        L113:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.storeapi.model.Bag r7 = Hb.e.a(r8)
            return r7
        L11d:
            kotlin.jvm.internal.l.m(r4)
            throw r5
        L121:
            kotlin.jvm.internal.l.m(r4)
            throw r5
        L125:
            kotlin.jvm.internal.l.m(r4)
            throw r5
    }
}
