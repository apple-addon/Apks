package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p224kb.E f62677a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.Gson f62678b = null;

    static {
            kb.E r0 = new kb.E
            r0.<init>()
            p224kb.E.f62677a = r0
            com.google.gson.Gson r0 = com.apple.android.music.model.serialization.GsonFactory.createGson()
            p224kb.E.f62678b = r0
            return
    }

    public E() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.model.BaseResponse a(com.apple.android.music.storeapi.model.responses.connect.BaseResponse r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.gson.Gson r0 = p224kb.E.f62678b
            java.lang.String r2 = r0.toJson(r2)
            java.lang.Class<com.apple.android.music.model.BaseResponse> r1 = com.apple.android.music.model.BaseResponse.class
            java.lang.Object r2 = r0.fromJson(r2, r1)
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.model.BaseResponse r2 = (com.apple.android.music.model.BaseResponse) r2
            return r2
    }

    public static com.apple.android.music.model.RecommendedFriendsResponse b(com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.gson.Gson r0 = p224kb.E.f62678b
            java.lang.String r2 = r0.toJson(r2)
            java.lang.Class<com.apple.android.music.model.RecommendedFriendsResponse> r1 = com.apple.android.music.model.RecommendedFriendsResponse.class
            java.lang.Object r2 = r0.fromJson(r2, r1)
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.model.RecommendedFriendsResponse r2 = (com.apple.android.music.model.RecommendedFriendsResponse) r2
            return r2
    }

    public static com.apple.android.music.model.SocialProfileAdditionalSettingsResponse c(com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.gson.Gson r0 = p224kb.E.f62678b
            java.lang.String r2 = r0.toJson(r2)
            java.lang.Class<com.apple.android.music.model.SocialProfileAdditionalSettingsResponse> r1 = com.apple.android.music.model.SocialProfileAdditionalSettingsResponse.class
            java.lang.Object r2 = r0.fromJson(r2, r1)
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.model.SocialProfileAdditionalSettingsResponse r2 = (com.apple.android.music.model.SocialProfileAdditionalSettingsResponse) r2
            return r2
    }

    public static com.apple.android.music.model.SocialProfileFollowRequestsResponse d(com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.gson.Gson r0 = p224kb.E.f62678b
            java.lang.String r2 = r0.toJson(r2)
            java.lang.Class<com.apple.android.music.model.SocialProfileFollowRequestsResponse> r1 = com.apple.android.music.model.SocialProfileFollowRequestsResponse.class
            java.lang.Object r2 = r0.fromJson(r2, r1)
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.model.SocialProfileFollowRequestsResponse r2 = (com.apple.android.music.model.SocialProfileFollowRequestsResponse) r2
            return r2
    }

    public static com.apple.android.music.model.social.SocialBadgeResponse e(com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.gson.Gson r0 = p224kb.E.f62678b
            java.lang.String r2 = r0.toJson(r2)
            java.lang.Class<com.apple.android.music.model.social.SocialBadgeResponse> r1 = com.apple.android.music.model.social.SocialBadgeResponse.class
            java.lang.Object r2 = r0.fromJson(r2, r1)
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.model.social.SocialBadgeResponse r2 = (com.apple.android.music.model.social.SocialBadgeResponse) r2
            return r2
    }

    public static final java.util.Map<java.lang.String, java.lang.Object> f(java.lang.String r3, java.lang.String r4) {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "contactId"
            r0.<init>(r1, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r1 = "payload"
            r3.<init>(r1, r4)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "isHashedContact"
            r1.<init>(r2, r4)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r0, r3, r1}
            java.util.Map r3 = p042bi.H.s(r3)
            return r3
    }
}
