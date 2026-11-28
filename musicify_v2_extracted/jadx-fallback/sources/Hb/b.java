package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r12, java.lang.String r13, int r14, p150gi.c r15) throws p400tb.g {
            boolean r0 = r15 instanceof Hb.a
            if (r0 == 0) goto L13
            r0 = r15
            Hb.a r0 = (Hb.a) r0
            int r1 = r0.f6193c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6193c = r1
            goto L18
        L13:
            Hb.a r0 = new Hb.a
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f6192b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6193c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$Companion r12 = r0.f6191a
            p020ai.r.b(r15)
            goto L112
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L32:
            p020ai.r.b(r15)
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$Companion r15 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.lang.String r4 = "authenticateAccount"
            r2.f76189a = r4
            java.lang.String r4 = "Content-Type"
            java.lang.String r5 = "application/x-apple-plist"
            r2.c(r4, r5)
            java.lang.String r4 = "Accept"
            java.lang.String r5 = "*/*"
            r2.c(r4, r5)
            java.lang.String r14 = java.lang.String.valueOf(r14)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "attempt"
            r4.<init>(r5, r14)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r14 = "password"
            r5.<init>(r14, r13)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r13 = "appleId"
            r6.<init>(r13, r12)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r12 = "rmp"
            java.lang.String r13 = "0"
            r7.<init>(r12, r13)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r12 = "createSession"
            java.lang.String r13 = "true"
            r8.<init>(r12, r13)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r12 = "why"
            java.lang.String r13 = "signIn"
            r9.<init>(r12, r13)
            P8.a r12 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r12 = r12.a()
            java.lang.String r12 = r12.a()
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r13 = "guid"
            r10.<init>(r13, r12)
            kotlin.Pair[] r12 = new kotlin.Pair[]{r4, r5, r6, r7, r8, r9, r10}
            java.util.LinkedHashMap r12 = p042bi.H.t(r12)
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        Laf:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto Ldb
            java.lang.Object r14 = r12.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r4 = r14.getValue()
            boolean r5 = r4 instanceof java.lang.String
            if (r5 == 0) goto Lc6
            java.lang.String r4 = (java.lang.String) r4
            goto Lc7
        Lc6:
            r4 = 0
        Lc7:
            if (r4 == 0) goto Laf
            int r4 = r4.length()
            if (r4 <= 0) goto Laf
            java.lang.Object r4 = r14.getKey()
            java.lang.Object r14 = r14.getValue()
            r13.put(r4, r14)
            goto Laf
        Ldb:
            com.apple.android.music.storeapi.bplist.a r12 = new com.apple.android.music.storeapi.bplist.a
            r12.<init>()
            r12.a(r13)
            java.lang.String r12 = com.apple.android.music.storeapi.bplist.i.a(r12)
            java.lang.String r13 = "serialize(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            java.nio.charset.Charset r13 = Gj.C1150b.f5517b
            byte[] r12 = r12.getBytes(r13)
            java.lang.String r13 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            r2.b(r12)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r12 = r2.f76198j
            r13 = 0
            r12.followRedirects(r13)
            tb.b r12 = r2.a()
            r0.f6191a = r15
            r0.f6193c = r3
            java.lang.Object r12 = p400tb.c.a(r12, r0)
            if (r12 != r1) goto L10f
            return r1
        L10f:
            r11 = r15
            r15 = r12
            r12 = r11
        L112:
            tb.f r15 = (p400tb.f) r15
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus r12 = r12.toAuthenticateStatus(r15)
            return r12
    }
}
