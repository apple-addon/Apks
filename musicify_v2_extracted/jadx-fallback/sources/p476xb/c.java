package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final java.util.Map<java.lang.String, java.lang.String> a(p243lb.b r5) {
            lb.a r0 = Oc.c.h()
            java.lang.String r0 = r0.g()
            java.lang.String r1 = "_"
            r2 = 0
            boolean r2 = Gj.A.F(r0, r1, r2)
            if (r2 == 0) goto L34
            java.lang.String r2 = "-"
            java.lang.String r0 = Gj.w.B(r0, r1, r2)
            java.lang.String r1 = "zh-CN"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto L22
            java.lang.String r0 = "zh-Hans"
            goto L34
        L22:
            java.lang.String r1 = "zh-TW"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 != 0) goto L32
            java.lang.String r1 = "zh-HK"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto L34
        L32:
            java.lang.String r0 = "zh-Hant"
        L34:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "Accept-Language"
            r1.<init>(r2, r0)
            java.lang.String r0 = r5.k()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "X-Apple-Store-Front"
            r2.<init>(r3, r0)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r3 = r0.dsid()
            java.lang.String r0 = java.lang.String.valueOf(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "X-Dsid"
            r3.<init>(r4, r0)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r5 = r5.a()
            com.apple.android.music.storeapi.model.Account r5 = r5.activeAccount()
            if (r5 == 0) goto L75
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r0 = r0.f()
            java.lang.String r5 = r5.getxToken(r0)
            if (r5 != 0) goto L77
        L75:
            java.lang.String r5 = ""
        L77:
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r4 = "X-Token"
            r0.<init>(r4, r5)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r1, r2, r3, r0}
            java.util.Map r5 = p042bi.H.s(r5)
            return r5
    }

    public static final Nj.InterfaceC1721r0 b(p243lb.b r2, java.util.Map r3, java.lang.String r4, com.apple.android.music.commerce.fragments.J r5) {
            java.lang.String r2 = "xmlBody"
            kotlin.jvm.internal.l.g(r4, r2)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Uj.d r2 = Nj.H.a(r2)
            xb.b r0 = new xb.b
            r1 = 0
            r0.<init>(r3, r4, r5, r1)
            r3 = 3
            Nj.J0 r2 = Nj.C1699g.c(r2, r1, r1, r0, r3)
            return r2
    }
}
