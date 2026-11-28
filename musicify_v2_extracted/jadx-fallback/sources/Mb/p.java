package Mb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final java.lang.Object a(java.lang.String r7, p150gi.c r8) throws java.lang.Exception {
            boolean r0 = r8 instanceof Mb.c
            if (r0 == 0) goto L13
            r0 = r8
            Mb.c r0 = (Mb.c) r0
            int r1 = r0.f12378c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12378c = r1
            goto L18
        L13:
            Mb.c r0 = new Mb.c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f12377b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12378c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse$Companion r7 = r0.f12376a
            p020ai.r.b(r8)
            goto L64
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r8)
            com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse$Companion r8 = com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/recommendedFriends"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r4)
            java.lang.String r4 = "v"
            java.lang.String r5 = "1"
            r2.g(r4, r5)
            java.lang.String r4 = "id"
            r2.g(r4, r7)
            r2.f76194f = r3
            tb.b r7 = r2.a()
            r0.f12376a = r8
            r0.f12378c = r3
            java.lang.Object r7 = p400tb.c.a(r7, r0)
            if (r7 != r1) goto L61
            return r1
        L61:
            r6 = r8
            r8 = r7
            r7 = r6
        L64:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse r7 = r7.toRecommendedFriendsResponse(r8)
            return r7
    }

    public static final java.lang.Object b(boolean r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Mb.d
            if (r0 == 0) goto L13
            r0 = r7
            Mb.d r0 = (Mb.d) r0
            int r1 = r0.f12381c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12381c = r1
            goto L18
        L13:
            Mb.d r0 = new Mb.d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12380b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12381c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse$Companion r6 = r0.f12379a
            p020ai.r.b(r7)
            goto L73
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            tb.c$a r7 = G4.C1138f.b(r7)
            java.lang.String r2 = "musicFriends/socialBadging"
            r7.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r7.e(r2)
            java.lang.String r2 = "v"
            java.lang.String r4 = "1"
            r7.g(r2, r4)
            java.lang.String r2 = "isSocialEnabled"
            java.lang.String r4 = "true"
            r7.g(r2, r4)
            r7.f76194f = r3
            com.apple.android.music.storeapi.modelprivate.Request$Builder r2 = r7.f76198j
            r2.enableCache(r3)
            if (r6 == 0) goto L62
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = java.lang.String.valueOf(r4)
            java.lang.String r2 = "time"
            r7.g(r2, r6)
        L62:
            com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse.Companion
            tb.b r7 = r7.a()
            r0.f12379a = r6
            r0.f12381c = r3
            java.lang.Object r7 = p400tb.c.a(r7, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse r6 = r6.toSocialBadgeResponse(r7)
            return r6
    }

    public static final java.lang.Object c(java.lang.String r5, boolean r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Mb.e
            if (r0 == 0) goto L13
            r0 = r7
            Mb.e r0 = (Mb.e) r0
            int r1 = r0.f12384c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12384c = r1
            goto L18
        L13:
            Mb.e r0 = new Mb.e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12383b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12384c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse$Companion r5 = r0.f12382a
            p020ai.r.b(r7)
            goto L68
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            tb.c$a r7 = G4.C1138f.b(r7)
            java.lang.String r2 = "musicFriends/socialProfile"
            r7.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r7.e(r2)
            java.lang.String r2 = "v"
            java.lang.String r4 = "1"
            r7.g(r2, r4)
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r2 = "includeHiddenEngagement"
            r7.g(r2, r6)
            r7.f76194f = r3
            if (r5 == 0) goto L57
            java.lang.String r6 = "handle"
            r7.g(r6, r5)
        L57:
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse$Companion r5 = com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse.Companion
            tb.b r6 = r7.a()
            r0.f12382a = r5
            r0.f12384c = r3
            java.lang.Object r7 = p400tb.c.a(r6, r0)
            if (r7 != r1) goto L68
            return r1
        L68:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse r5 = r5.toSocialProfileResponse(r7)
            return r5
    }

    public static final java.lang.Object d(p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Mb.f
            if (r0 == 0) goto L13
            r0 = r6
            Mb.f r0 = (Mb.f) r0
            int r1 = r0.f12387c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12387c = r1
            goto L18
        L13:
            Mb.f r0 = new Mb.f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f12386b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12387c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse$Companion r0 = r0.f12385a
            p020ai.r.b(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/getListeningToSettings"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r4)
            r2.f76194f = r3
            tb.b r2 = r2.a()
            r0.f12385a = r6
            r0.f12387c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L55
            return r1
        L55:
            r5 = r0
            r0 = r6
            r6 = r5
        L58:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse r6 = r0.toSocialProfileAdditionalSettingsResponse(r6)
            return r6
    }

    public static final java.lang.Object e(java.lang.String r4, p150gi.c r5) throws java.lang.Exception {
            boolean r0 = r5 instanceof Mb.g
            if (r0 == 0) goto L13
            r0 = r5
            Mb.g r0 = (Mb.g) r0
            int r1 = r0.f12390c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12390c = r1
            goto L18
        L13:
            Mb.g r0 = new Mb.g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f12389b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12390c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse$Companion r4 = r0.f12388a
            p020ai.r.b(r5)
            goto L58
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            tb.c$a r5 = G4.C1138f.b(r5)
            java.lang.String r2 = "musicFriends/followRequests"
            r5.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.e(r2)
            r5.f76194f = r3
            if (r4 == 0) goto L47
            java.lang.String r2 = "offsetId"
            r5.g(r2, r4)
        L47:
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse$Companion r4 = com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse.Companion
            tb.b r5 = r5.a()
            r0.f12388a = r4
            r0.f12390c = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L58
            return r1
        L58:
            tb.f r5 = (p400tb.f) r5
            H1.n.i(r5)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse r4 = r4.toSocialProfileFollowRequestsResponse(r5)
            return r4
    }

    public static final java.lang.Object f(java.lang.String r7, java.lang.String r8, p150gi.c r9) throws java.lang.Exception {
            boolean r0 = r9 instanceof Mb.h
            if (r0 == 0) goto L13
            r0 = r9
            Mb.h r0 = (Mb.h) r0
            int r1 = r0.f12393c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12393c = r1
            goto L18
        L13:
            Mb.h r0 = new Mb.h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f12392b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12393c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse$Companion r7 = r0.f12391a
            p020ai.r.b(r9)
            goto L7e
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r9)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse$Companion r9 = com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "musicFriends/"
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            java.lang.String r4 = "keyName"
            kotlin.jvm.internal.l.g(r7, r4)
            r2.f76189a = r7
            com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r7)
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b
            byte[] r7 = r8.getBytes(r7)
            java.lang.String r8 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            r2.b(r7)
            java.lang.String r7 = "Content-Type"
            java.lang.String r8 = "application/json; charset=UTF-8"
            r2.c(r7, r8)
            r2.f76194f = r3
            tb.b r7 = r2.a()
            r0.f12391a = r9
            r0.f12393c = r3
            java.lang.Object r7 = p400tb.c.a(r7, r0)
            if (r7 != r1) goto L7b
            return r1
        L7b:
            r6 = r9
            r9 = r7
            r7 = r6
        L7e:
            tb.f r9 = (p400tb.f) r9
            H1.n.i(r9)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse r7 = r7.toSocialProfileFollowResponse(r9)
            return r7
    }

    public static final java.lang.Object g(java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Mb.i
            if (r0 == 0) goto L13
            r0 = r7
            Mb.i r0 = (Mb.i) r0
            int r1 = r0.f12396c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12396c = r1
            goto L18
        L13:
            Mb.i r0 = new Mb.i
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12395b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12396c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r6 = r0.f12394a
            p020ai.r.b(r7)
            goto L6d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.connect.BaseResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/setListeningToSettings"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r4)
            r2.b(r6)
            java.lang.String r6 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r2.c(r6, r4)
            r2.f76194f = r3
            tb.b r6 = r2.a()
            r0.f12394a = r7
            r0.f12396c = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L6a
            return r1
        L6a:
            r5 = r7
            r7 = r6
            r6 = r5
        L6d:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r6 = r6.toBaseResponse(r7)
            return r6
    }

    public static final java.lang.Object h(java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Mb.j
            if (r0 == 0) goto L13
            r0 = r7
            Mb.j r0 = (Mb.j) r0
            int r1 = r0.f12399c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12399c = r1
            goto L18
        L13:
            Mb.j r0 = new Mb.j
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12398b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12399c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r6 = r0.f12397a
            p020ai.r.b(r7)
            goto L6d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.connect.BaseResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/updateListeningToPreferences"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r4)
            r2.b(r6)
            java.lang.String r6 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r2.c(r6, r4)
            r2.f76194f = r3
            tb.b r6 = r2.a()
            r0.f12397a = r7
            r0.f12399c = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L6a
            return r1
        L6a:
            r5 = r7
            r7 = r6
            r6 = r5
        L6d:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r6 = r6.toBaseResponse(r7)
            return r6
    }

    public static final java.lang.Object i(p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Mb.k
            if (r0 == 0) goto L13
            r0 = r6
            Mb.k r0 = (Mb.k) r0
            int r1 = r0.f12402c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12402c = r1
            goto L18
        L13:
            Mb.k r0 = new Mb.k
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f12401b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12402c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r0 = r0.f12400a
            p020ai.r.b(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.connect.BaseResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/offboard"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            r2.f76194f = r3
            tb.b r2 = r2.a()
            r0.f12400a = r6
            r0.f12402c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L55
            return r1
        L55:
            r5 = r0
            r0 = r6
            r6 = r5
        L58:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r6 = r0.toBaseResponse(r6)
            return r6
    }

    public static final java.lang.Object j(p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Mb.l
            if (r0 == 0) goto L13
            r0 = r6
            Mb.l r0 = (Mb.l) r0
            int r1 = r0.f12405c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12405c = r1
            goto L18
        L13:
            Mb.l r0 = new Mb.l
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f12404b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12405c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r0 = r0.f12403a
            p020ai.r.b(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.connect.BaseResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/onboard"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            r2.f76194f = r3
            tb.b r2 = r2.a()
            r0.f12403a = r6
            r0.f12405c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L55
            return r1
        L55:
            r5 = r0
            r0 = r6
            r6 = r5
        L58:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r6 = r0.toBaseResponse(r6)
            return r6
    }

    public static final java.lang.Object k(java.lang.String r5, p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Mb.m
            if (r0 == 0) goto L13
            r0 = r6
            Mb.m r0 = (Mb.m) r0
            int r1 = r0.f12408c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12408c = r1
            goto L18
        L13:
            Mb.m r0 = new Mb.m
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f12407b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12408c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r5 = r0.f12406a
            p020ai.r.b(r6)
            goto L57
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r6)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r6 = com.apple.android.music.storeapi.model.responses.connect.BaseResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r2.f(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r5)
            r2.f76194f = r3
            tb.b r5 = r2.a()
            r0.f12406a = r6
            r0.f12408c = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L54
            return r1
        L54:
            r4 = r6
            r6 = r5
            r5 = r4
        L57:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r5 = r5.toBaseResponse(r6)
            return r5
    }

    public static final java.lang.Object l(java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Mb.n
            if (r0 == 0) goto L13
            r0 = r7
            Mb.n r0 = (Mb.n) r0
            int r1 = r0.f12411c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12411c = r1
            goto L18
        L13:
            Mb.n r0 = new Mb.n
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12410b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12411c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse$Companion r6 = r0.f12409a
            p020ai.r.b(r7)
            goto L6d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "musicFriends/followRequest"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r4)
            r2.b(r6)
            java.lang.String r6 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r2.c(r6, r4)
            r2.f76194f = r3
            tb.b r6 = r2.a()
            r0.f12409a = r7
            r0.f12411c = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L6a
            return r1
        L6a:
            r5 = r7
            r7 = r6
            r6 = r5
        L6d:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse r6 = r6.toSocialProfileFollowResponse(r7)
            return r6
    }

    public static final java.lang.Object m(p150gi.c r7, java.lang.String r8, byte[] r9) throws java.lang.Exception {
            boolean r0 = r7 instanceof Mb.o
            if (r0 == 0) goto L13
            r0 = r7
            Mb.o r0 = (Mb.o) r0
            int r1 = r0.f12414c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12414c = r1
            goto L18
        L13:
            Mb.o r0 = new Mb.o
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f12413b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12414c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse$Companion r8 = r0.f12412a
            p020ai.r.b(r7)
            goto L71
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "directUploaderRichPostImage"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            r2.b(r9)
            java.lang.String r4 = "Content-Type"
            java.lang.String r5 = "image/png"
            r2.c(r4, r5)
            int r9 = r9.length
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r4 = "Content-Length"
            r2.c(r4, r9)
            java.lang.String r9 = "X-Original-Filename"
            r2.c(r9, r8)
            r2.f76194f = r3
            tb.b r8 = r2.a()
            r0.f12412a = r7
            r0.f12414c = r3
            java.lang.Object r8 = p400tb.c.a(r8, r0)
            if (r8 != r1) goto L6e
            return r1
        L6e:
            r6 = r8
            r8 = r7
            r7 = r6
        L71:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r7 = r8.toProfileImageUpdateResponse(r7)
            return r7
    }
}
