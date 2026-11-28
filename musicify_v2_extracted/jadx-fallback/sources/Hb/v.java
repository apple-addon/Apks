package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v {
    public static final byte[] a(java.lang.String r5) {
            java.lang.String r0 = "buyParams"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r1 = "&"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 6
            java.util.List r5 = Gj.A.a0(r5, r1, r2)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L1b:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "="
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r3 = 2
            java.util.List r1 = Gj.A.a0(r1, r2, r3)
            int r2 = r1.size()
            if (r2 != r3) goto L1b
            r2 = 0
            java.lang.Object r2 = r1.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "UTF-8"
            java.lang.String r2 = java.net.URLDecoder.decode(r2, r3)
            r4 = 1
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = java.net.URLDecoder.decode(r1, r3)
            r0.put(r2, r1)
            goto L1b
        L54:
            P8.a r5 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r5 = r5.a()
            java.lang.String r5 = r5.a()
            java.lang.String r1 = "guid"
            r0.put(r1, r5)
            com.apple.android.music.storeapi.bplist.a r5 = new com.apple.android.music.storeapi.bplist.a
            r5.<init>()
            r5.a(r0)
            java.lang.String r5 = com.apple.android.music.storeapi.bplist.i.a(r5)
            java.lang.String r0 = "serialize(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r5 = r5.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }

    public static final java.lang.Object b(long r4, Qb.b r6) throws p400tb.g {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "cancelSubscription"
            java.lang.String r2 = "true"
            r0.<init>(r1, r2)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r1 = "subscriptionId"
            r5.<init>(r1, r4)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "salableAdamId"
            java.lang.String r2 = "000000000"
            r4.<init>(r1, r2)
            P8.a r1 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r1 = r1.a()
            java.lang.String r1 = r1.a()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "guid"
            r2.<init>(r3, r1)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r0, r5, r4, r2}
            java.util.LinkedHashMap r4 = p042bi.H.t(r4)
            com.apple.android.music.storeapi.bplist.a r5 = new com.apple.android.music.storeapi.bplist.a
            r5.<init>()
            r5.a(r4)
            java.lang.String r4 = com.apple.android.music.storeapi.bplist.i.a(r5)
            java.lang.String r5 = "serialize(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b
            byte[] r4 = r4.getBytes(r5)
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.Object r4 = c(r4, r6)
            return r4
    }

    public static final java.lang.Object c(byte[] r7, p150gi.c r8) {
            boolean r0 = r8 instanceof Hb.u
            if (r0 == 0) goto L13
            r0 = r8
            Hb.u r0 = (Hb.u) r0
            int r1 = r0.f6215c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6215c = r1
            goto L18
        L13:
            Hb.u r0 = new Hb.u
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f6214b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6215c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.PurchaseStatus$Companion r7 = r0.f6213a
            p020ai.r.b(r8)
            goto L60
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r8)
            com.apple.android.music.storeapi.model.responses.PurchaseStatus$Companion r8 = com.apple.android.music.storeapi.model.responses.PurchaseStatus.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.lang.String r4 = "buyProduct"
            r2.f76189a = r4
            java.lang.String r4 = "Content-Type"
            java.lang.String r5 = "application/x-apple-plist"
            r2.c(r4, r5)
            r2.b(r7)
            tb.b r7 = r2.a()
            r0.f6213a = r8
            r0.f6215c = r3
            java.lang.Object r7 = p400tb.c.a(r7, r0)
            if (r7 != r1) goto L5d
            return r1
        L5d:
            r6 = r8
            r8 = r7
            r7 = r6
        L60:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.storeapi.model.responses.PurchaseStatus r7 = r7.toPurchaseStatus(r8)
            return r7
    }
}
