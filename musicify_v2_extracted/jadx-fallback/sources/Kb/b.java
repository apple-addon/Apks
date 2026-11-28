package Kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r6, java.lang.String r7, java.util.LinkedHashMap r8, p150gi.c r9) throws java.lang.Exception {
            boolean r0 = r9 instanceof Kb.a
            if (r0 == 0) goto L13
            r0 = r9
            Kb.a r0 = (Kb.a) r0
            int r1 = r0.f10751c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10751c = r1
            goto L18
        L13:
            Kb.a r0 = new Kb.a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f10750b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10751c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse$Companion r6 = r0.f10749a
            p020ai.r.b(r9)
            goto L6d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r9)
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse$Companion r9 = com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r2.f(r6)
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r4 = "Bearer "
            r6.<init>(r4)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "Authorization"
            r2.c(r7, r6)
            r2.h(r8)
            r2.f76194f = r3
            tb.b r6 = r2.a()
            r0.f10749a = r9
            r0.f10751c = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L6a
            return r1
        L6a:
            r5 = r9
            r9 = r6
            r6 = r5
        L6d:
            tb.f r9 = (p400tb.f) r9
            H1.n.i(r9)
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse r6 = r6.toVoiceSearchResponse(r9)
            return r6
    }
}
