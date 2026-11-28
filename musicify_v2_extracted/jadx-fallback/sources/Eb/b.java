package Eb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r4, java.lang.String r5, java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Eb.a
            if (r0 == 0) goto L13
            r0 = r7
            Eb.a r0 = (Eb.a) r0
            int r1 = r0.f3358c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3358c = r1
            goto L18
        L13:
            Eb.a r0 = new Eb.a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f3357b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f3358c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.connect.FollowsResponse$Companion r4 = r0.f3356a
            p020ai.r.b(r7)
            goto L62
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            tb.c$a r7 = G4.C1138f.b(r7)
            java.lang.String r2 = "musicConnect/follows"
            r7.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r7.e(r2)
            java.lang.String r2 = "user"
            r7.g(r2, r4)
            java.lang.String r4 = "limit"
            r7.g(r4, r5)
            r7.f76194f = r3
            if (r6 == 0) goto L51
            java.lang.String r4 = "offsetId"
            r7.g(r4, r6)
        L51:
            com.apple.android.music.storeapi.model.responses.connect.FollowsResponse$Companion r4 = com.apple.android.music.storeapi.model.responses.connect.FollowsResponse.Companion
            tb.b r5 = r7.a()
            r0.f3356a = r4
            r0.f3358c = r3
            java.lang.Object r7 = p400tb.c.a(r5, r0)
            if (r7 != r1) goto L62
            return r1
        L62:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.connect.FollowsResponse r4 = r4.toFollowsResponse(r7)
            return r4
    }
}
