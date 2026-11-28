package Bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final java.lang.Object a(p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Bb.a
            if (r0 == 0) goto L13
            r0 = r6
            Bb.a r0 = (Bb.a) r0
            int r1 = r0.f1219c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1219c = r1
            goto L18
        L13:
            Bb.a r0 = new Bb.a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f1218b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1219c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse$Companion r0 = r0.f1217a
            p020ai.r.b(r6)
            goto L56
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "android-app-versions"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r4)
            tb.b r2 = r2.a()
            r0.f1217a = r6
            r0.f1219c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r5 = r0
            r0 = r6
            r6 = r5
        L56:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse r6 = r0.toSoftwareUpdatesResponse(r6)
            return r6
    }

    public static final java.lang.Object b(p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Bb.b
            if (r0 == 0) goto L13
            r0 = r6
            Bb.b r0 = (Bb.b) r0
            int r1 = r0.f1222c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1222c = r1
            goto L18
        L13:
            Bb.b r0 = new Bb.b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f1221b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1222c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse$Companion r0 = r0.f1220a
            p020ai.r.b(r6)
            goto L56
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicConnect/recommendedEntities"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r4)
            tb.b r2 = r2.a()
            r0.f1220a = r6
            r0.f1222c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r5 = r0
            r0 = r6
            r6 = r5
        L56:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse r6 = r0.toFollowRecommendationsResponse(r6)
            return r6
    }

    public static final java.lang.Object c(java.lang.String r4, java.util.HashMap r5, java.util.Map r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Bb.c
            if (r0 == 0) goto L13
            r0 = r7
            Bb.c r0 = (Bb.c) r0
            int r1 = r0.f1224b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1224b = r1
            goto L18
        L13:
            Bb.c r0 = new Bb.c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f1223a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1224b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L52
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r7)
            tb.c$a r7 = new tb.c$a
            r7.<init>()
            r7.f(r4)
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r7.e(r4)
            r7.h(r5)
            r7.d(r6)
            tb.b r4 = r7.a()
            r0.f1224b = r3
            java.lang.Object r7 = p400tb.c.a(r4, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r7.f76211b
            java.lang.String r4 = r4.bodyAsString()
            if (r4 != 0) goto L61
            java.lang.String r4 = ""
        L61:
            return r4
    }

    public static final java.lang.Object d(p150gi.c r4) throws java.lang.Exception {
            boolean r0 = r4 instanceof Bb.d
            if (r0 == 0) goto L13
            r0 = r4
            Bb.d r0 = (Bb.d) r0
            int r1 = r0.f1227c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1227c = r1
            goto L18
        L13:
            Bb.d r0 = new Bb.d
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f1226b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1227c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse$Companion r0 = r0.f1225a
            p020ai.r.b(r4)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L31:
            tb.c$a r4 = G4.C1138f.b(r4)
            java.lang.String r2 = "musicSubscription/profile-suggested-handle"
            r4.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r4.e(r2)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse$Companion r2 = com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse.Companion
            tb.b r4 = r4.a()
            r0.f1225a = r2
            r0.f1227c = r3
            java.lang.Object r4 = p400tb.c.a(r4, r0)
            if (r4 != r1) goto L4f
            return r1
        L4f:
            r0 = r2
        L50:
            tb.f r4 = (p400tb.f) r4
            H1.n.i(r4)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse r4 = r0.toSocialProfileSuggestedHandlesResponse(r4)
            return r4
    }

    public static final java.lang.Object e(p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Bb.e
            if (r0 == 0) goto L13
            r0 = r6
            Bb.e r0 = (Bb.e) r0
            int r1 = r0.f1230c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1230c = r1
            goto L18
        L13:
            Bb.e r0 = new Bb.e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f1229b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1230c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse$Companion r0 = r0.f1228a
            p020ai.r.b(r6)
            goto L56
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/getPrivateSocialPlaylists"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r4)
            tb.b r2 = r2.a()
            r0.f1228a = r6
            r0.f1230c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r5 = r0
            r0 = r6
            r6 = r5
        L56:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r6 = r0.toSocialPlaylistResponse(r6)
            return r6
    }

    public static final java.lang.Object f(p150gi.c r4, java.lang.String r5, java.lang.String r6, java.util.Map r7) throws java.lang.Exception {
            boolean r0 = r4 instanceof Bb.f
            if (r0 == 0) goto L13
            r0 = r4
            Bb.f r0 = (Bb.f) r0
            int r1 = r0.f1232b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1232b = r1
            goto L18
        L13:
            Bb.f r0 = new Bb.f
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f1231a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1232b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r4)
            goto L63
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            tb.c$a r4 = new tb.c$a
            r4.<init>()
            r4.f(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r4.e(r5)
            r4.d(r7)
            if (r6 == 0) goto L50
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b
            byte[] r5 = r6.getBytes(r5)
            java.lang.String r6 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            goto L53
        L50:
            r5 = 0
            byte[] r5 = new byte[r5]
        L53:
            r4.b(r5)
            tb.b r4 = r4.a()
            r0.f1232b = r3
            java.lang.Object r4 = p400tb.c.a(r4, r0)
            if (r4 != r1) goto L63
            return r1
        L63:
            tb.f r4 = (p400tb.f) r4
            H1.n.i(r4)
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r4.f76211b
            java.lang.String r4 = r4.bodyAsString()
            if (r4 != 0) goto L72
            java.lang.String r4 = ""
        L72:
            return r4
    }
}
