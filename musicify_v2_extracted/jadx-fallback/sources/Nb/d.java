package Nb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final java.lang.Object a(p150gi.c r12) throws java.lang.Exception {
            boolean r0 = r12 instanceof Nb.c
            if (r0 == 0) goto L13
            r0 = r12
            Nb.c r0 = (Nb.c) r0
            int r1 = r0.f13362c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13362c = r1
            goto L18
        L13:
            Nb.c r0 = new Nb.c
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f13361b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13362c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus$Companion r0 = r0.f13360a
            p020ai.r.b(r12)
            goto L13d
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L32:
            p020ai.r.b(r12)
            lb.b r12 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r12 = r12.a()
            com.apple.android.music.storeapi.model.Account r12 = r12.activeAccount()
            if (r12 == 0) goto L144
            long r4 = r12.getDsid()
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus$Companion r12 = com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r6 = "getSubscriptionStatus"
            r2.f76189a = r6
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r6)
            java.lang.String r6 = "Content-Type"
            java.lang.String r7 = "application/json"
            r2.c(r6, r7)
            r6 = 0
            lb.b r7 = D1.v.e()     // Catch: java.lang.Exception -> L75
            lb.b$b r7 = r7.h()     // Catch: java.lang.Exception -> L75
            com.apple.android.music.foothill.impl.a r7 = r7.f64312c     // Catch: java.lang.Exception -> L75
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r8 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a     // Catch: java.lang.Exception -> L75
            r8.getClass()     // Catch: java.lang.Exception -> L75
            long r8 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f     // Catch: java.lang.Exception -> L75
            S8.a r7 = r7.a(r8)     // Catch: java.lang.Exception -> L75
            goto L76
        L75:
            r7 = r6
        L76:
            java.util.Objects.toString(r7)
            if (r7 == 0) goto La3
            byte[] r7 = r7.f19182a
            lb.b r8 = D1.v.e()
            lb.b$b r8 = r8.h()
            com.apple.android.music.foothill.impl.e r8 = r8.f64311b
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r9 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r9.getClass()
            long r9 = com.apple.android.music.foothill.javanative.ADIInterface.f43114b
            int r9 = (int) r9
            byte[] r4 = r8.j(r4, r7, r9)
            byte[] r4 = com.apple.android.music.storeapi.bplist.e.b(r4)
            java.lang.String r4 = Gj.w.w(r4)
            int r5 = r4.length()
            if (r5 != 0) goto La2
            goto La3
        La2:
            r6 = r4
        La3:
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r7 = "guid"
            r5.<init>(r7, r4)
            if (r6 != 0) goto Lba
            java.lang.String r6 = ""
        Lba:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r7 = "sbsync"
            r4.<init>(r7, r6)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "isRequestingSlot"
            r7.<init>(r8, r6)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r5, r4, r7}
            java.util.LinkedHashMap r4 = p042bi.H.t(r4)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ldf:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L107
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getValue()
            boolean r8 = r7 instanceof java.lang.String
            if (r8 == 0) goto Lfb
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r7 = r7.length()
            if (r7 <= 0) goto Ldf
        Lfb:
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            r5.put(r7, r6)
            goto Ldf
        L107:
            com.google.gson.Gson r4 = new com.google.gson.Gson
            r4.<init>()
            java.lang.String r4 = r4.toJson(r5)
            kotlin.jvm.internal.l.d(r4)
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b
            byte[] r4 = r4.getBytes(r5)
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r2.b(r4)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r2.f76198j
            r5 = 4000(0xfa0, float:5.605E-42)
            r4.setConnectTimeout(r5)
            r4.setReadTimeout(r5)
            tb.b r2 = r2.a()
            r0.f13360a = r12
            r0.f13362c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L13a
            return r1
        L13a:
            r11 = r0
            r0 = r12
            r12 = r11
        L13d:
            tb.f r12 = (p400tb.f) r12
            com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus r12 = r0.toFairplaySubscriptionStatus(r12)
            return r12
        L144:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r0 = "Cannot retrieve active account"
            r12.<init>(r0)
            throw r12
    }
}
