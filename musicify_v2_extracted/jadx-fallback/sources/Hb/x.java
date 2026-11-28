package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x {
    public static final java.lang.Object a(long r10, p150gi.c r12) throws p400tb.g {
            boolean r0 = r12 instanceof Hb.w
            if (r0 == 0) goto L13
            r0 = r12
            Hb.w r0 = (Hb.w) r0
            int r1 = r0.f6218c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6218c = r1
            goto L18
        L13:
            Hb.w r0 = new Hb.w
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f6217b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6218c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.storeapi.model.responses.SignOutStatus$Companion r10 = r0.f6216a
            p020ai.r.b(r12)
            goto L111
        L2a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L32:
            p020ai.r.b(r12)
            com.apple.android.music.storeapi.model.responses.SignOutStatus$Companion r12 = com.apple.android.music.storeapi.model.responses.SignOutStatus.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.lang.String r4 = "logout"
            r2.f76189a = r4
            java.lang.String r4 = "Content-Type"
            java.lang.String r5 = "application/json"
            r2.c(r4, r5)
            r4 = 0
            lb.b r5 = D1.v.e()     // Catch: java.lang.Exception -> L63
            lb.b$b r5 = r5.h()     // Catch: java.lang.Exception -> L63
            com.apple.android.music.foothill.impl.a r5 = r5.f64312c     // Catch: java.lang.Exception -> L63
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r6 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a     // Catch: java.lang.Exception -> L63
            r6.getClass()     // Catch: java.lang.Exception -> L63
            long r6 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f     // Catch: java.lang.Exception -> L63
            S8.a r5 = r5.a(r6)     // Catch: java.lang.Exception -> L63
            goto L64
        L63:
            r5 = r4
        L64:
            java.util.Objects.toString(r5)
            if (r5 == 0) goto L8f
            byte[] r5 = r5.f19182a
            lb.b r6 = D1.v.e()
            lb.b$b r6 = r6.h()
            com.apple.android.music.foothill.impl.e r6 = r6.f64311b
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r7 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r7.getClass()
            long r7 = com.apple.android.music.foothill.javanative.ADIInterface.f43120h
            int r7 = (int) r7
            byte[] r10 = r6.j(r10, r5, r7)
            byte[] r10 = com.apple.android.music.storeapi.bplist.e.b(r10)
            java.lang.String r10 = Gj.w.w(r10)
            int r11 = r10.length()
            if (r11 != 0) goto L90
        L8f:
            r10 = r4
        L90:
            P8.a r11 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r11 = r11.a()
            java.lang.String r11 = r11.a()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "guid"
            r5.<init>(r6, r11)
            if (r10 != 0) goto La7
            java.lang.String r10 = ""
        La7:
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r6 = "sbsync"
            r11.<init>(r6, r10)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r5, r11}
            java.util.LinkedHashMap r10 = p042bi.H.t(r10)
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        Lc3:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto Lef
            java.lang.Object r5 = r10.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getValue()
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto Lda
            java.lang.String r6 = (java.lang.String) r6
            goto Ldb
        Lda:
            r6 = r4
        Ldb:
            if (r6 == 0) goto Lc3
            int r6 = r6.length()
            if (r6 <= 0) goto Lc3
            java.lang.Object r6 = r5.getKey()
            java.lang.Object r5 = r5.getValue()
            r11.put(r6, r5)
            goto Lc3
        Lef:
            com.google.gson.Gson r10 = new com.google.gson.Gson
            r10.<init>()
            java.lang.String r10 = r10.toJson(r11)
            kotlin.jvm.internal.l.d(r10)
            java.nio.charset.Charset r11 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r10 = G4.C1135c.d(r10, r11, r4, r2)
            r0.f6216a = r12
            r0.f6218c = r3
            java.lang.Object r10 = p400tb.c.a(r10, r0)
            if (r10 != r1) goto L10e
            return r1
        L10e:
            r9 = r12
            r12 = r10
            r10 = r9
        L111:
            tb.f r12 = (p400tb.f) r12
            H1.n.i(r12)
            com.apple.android.music.storeapi.model.responses.SignOutStatus r10 = r10.toSignOutStatus(r12)
            return r10
    }
}
