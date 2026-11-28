package Ib;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final java.lang.Object a(p243lb.b r16, java.lang.String r17, boolean r18, int r19, boolean r20, boolean r21, boolean r22, java.lang.String r23, p150gi.c r24) throws java.lang.Exception {
            r0 = r17
            r1 = r23
            r2 = r24
            boolean r3 = r2 instanceof Ib.c
            if (r3 == 0) goto L19
            r3 = r2
            Ib.c r3 = (Ib.c) r3
            int r4 = r3.f7582c
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f7582c = r4
            goto L1e
        L19:
            Ib.c r3 = new Ib.c
            r3.<init>(r2)
        L1e:
            java.lang.Object r2 = r3.f7581b
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f7582c
            r6 = 1
            if (r5 == 0) goto L38
            if (r5 != r6) goto L30
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse$Companion r0 = r3.f7580a
            p020ai.r.b(r2)
            goto L1a5
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L38:
            p020ai.r.b(r2)
            r2 = r21 ^ 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r7 = "clean"
            r5.<init>(r7, r2)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r5}
            java.util.LinkedHashMap r2 = p042bi.H.t(r2)
            r5 = 2
            if (r18 == 0) goto L77
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "id"
            r7.<init>(r8, r0)
            java.util.Map r0 = p042bi.G.o(r7)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "store"
            r7.<init>(r8, r0)
            java.util.Map r0 = p042bi.G.o(r7)
            java.lang.String r7 = "match"
            r2.put(r7, r0)
            goto L90
        L77:
            int r7 = r0.length()
            if (r7 <= r5) goto L8b
            char r7 = r0.charAt(r5)
            r8 = 46
            if (r7 != r8) goto L8b
            java.lang.String r7 = "radio-station-id"
            r2.put(r7, r0)
            goto L90
        L8b:
            java.lang.String r7 = "station-hash"
            r2.put(r7, r0)
        L90:
            r0 = 0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "global-version"
            r8.<init>(r9, r7)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "include-asset-info"
            r9.<init>(r10, r7)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "include-metadata"
            r10.<init>(r11, r7)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "include-station-dict"
            r11.<init>(r12, r7)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r13 = "is-async"
            r12.<init>(r13, r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r19)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "reason-type"
            r13.<init>(r14, r7)
            java.util.List r2 = Bd.c.l(r2)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r7 = "station-requests"
            r14.<init>(r7, r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r20)
            kotlin.Pair r15 = new kotlin.Pair
            java.lang.String r7 = "will-continue-playback"
            r15.<init>(r7, r2)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r8, r9, r10, r11, r12, r13, r14, r15}
            java.util.LinkedHashMap r2 = p042bi.H.t(r2)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r16.a()     // Catch: java.lang.Exception -> L112
            long r7 = r7.dsid()     // Catch: java.lang.Exception -> L112
            r9 = 0
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 <= 0) goto L112
            lb.b$b r9 = r16.h()     // Catch: java.lang.Exception -> L112
            com.apple.android.music.foothill.impl.e r9 = r9.f64311b     // Catch: java.lang.Exception -> L112
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r10 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a     // Catch: java.lang.Exception -> L112
            r10.getClass()     // Catch: java.lang.Exception -> L112
            long r10 = com.apple.android.music.foothill.javanative.ADIInterface.f43121i     // Catch: java.lang.Exception -> L112
            int r10 = (int) r10     // Catch: java.lang.Exception -> L112
            byte[] r7 = r9.g(r10, r7)     // Catch: java.lang.Exception -> L112
            java.lang.String r5 = android.util.Base64.encodeToString(r7, r5)     // Catch: java.lang.Exception -> L112
            java.lang.String r7 = "kbsyncs"
            java.util.List r5 = Bd.c.l(r5)     // Catch: java.lang.Exception -> L112
            r2.put(r7, r5)     // Catch: java.lang.Exception -> L112
        L112:
            r5 = 7
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "version"
            r7.<init>(r8, r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r8 = "content"
            r5.<init>(r8, r2)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r7, r5}
            java.util.Map r2 = p042bi.H.s(r2)
            java.util.logging.Logger r5 = com.apple.android.music.storeapi.bplist.c.f50563a
            com.apple.android.music.storeapi.bplist.a r5 = new com.apple.android.music.storeapi.bplist.a
            r5.<init>(r0)
            r5.a(r2)
            byte[] r0 = com.apple.android.music.storeapi.bplist.c.h(r5)
            kotlin.jvm.internal.l.d(r0)
            com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r16.d()
            com.apple.android.music.storeapi.model.BagConfig r2 = r2.lastBagConfig()
            if (r2 == 0) goto L1af
            java.lang.String r2 = r2.getRadioBaseUrl()
            if (r2 == 0) goto L1af
            java.lang.String r5 = "/getTracks"
            java.lang.String r2 = r2.concat(r5)
            tb.c$a r5 = new tb.c$a
            r5.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r5.e(r7)
            r5.f(r2)
            P8.a r2 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r2 = r2.a()
            java.lang.String r2 = r2.a()
            java.lang.String r7 = "X-Guid"
            r5.c(r7, r2)
            java.lang.String r2 = "Content-Type"
            java.lang.String r7 = "application/x-apple-plist"
            r5.c(r2, r7)
            java.lang.String r2 = java.lang.String.valueOf(r22)
            java.lang.String r7 = "X-Apple-Private-Listening"
            r5.c(r7, r2)
            r5.b(r0)
            r5.f76194f = r6
            if (r1 == 0) goto L194
            int r0 = r1.length()
            if (r0 <= 0) goto L194
            java.lang.String r0 = "X-Apple-Device-Forwarded"
            r5.c(r0, r1)
        L194:
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse$Companion r0 = com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse.Companion
            tb.b r1 = r5.a()
            r3.f7580a = r0
            r3.f7582c = r6
            java.lang.Object r2 = p400tb.c.a(r1, r3)
            if (r2 != r4) goto L1a5
            return r4
        L1a5:
            tb.f r2 = (p400tb.f) r2
            H1.n.i(r2)
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r0 = r0.toRadioGetTracksResponse(r2)
            return r0
        L1af:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Radio base URL not available in bag config"
            r0.<init>(r1)
            throw r0
    }
}
