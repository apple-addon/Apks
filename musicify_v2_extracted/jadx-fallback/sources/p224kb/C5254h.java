package p224kb;

/* JADX INFO: renamed from: kb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5254h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p224kb.C5254h f62733a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.Gson f62734b = null;

    static {
            kb.h r0 = new kb.h
            r0.<init>()
            p224kb.C5254h.f62733a = r0
            com.google.gson.Gson r0 = com.apple.android.music.model.serialization.GsonFactory.createGson()
            p224kb.C5254h.f62734b = r0
            return
    }

    public static com.apple.android.music.model.FollowRecommendationsResponse a(com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.gson.Gson r0 = p224kb.C5254h.f62734b
            java.lang.String r2 = r0.toJson(r2)
            java.lang.Class<com.apple.android.music.model.FollowRecommendationsResponse> r1 = com.apple.android.music.model.FollowRecommendationsResponse.class
            java.lang.Object r2 = r0.fromJson(r2, r1)
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.model.FollowRecommendationsResponse r2 = (com.apple.android.music.model.FollowRecommendationsResponse) r2
            return r2
    }

    public static com.apple.android.music.model.FollowsResponse b(com.apple.android.music.storeapi.model.responses.connect.FollowsResponse r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.gson.Gson r0 = p224kb.C5254h.f62734b
            java.lang.String r2 = r0.toJson(r2)
            java.lang.Class<com.apple.android.music.model.FollowsResponse> r1 = com.apple.android.music.model.FollowsResponse.class
            java.lang.Object r2 = r0.fromJson(r2, r1)
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.model.FollowsResponse r2 = (com.apple.android.music.model.FollowsResponse) r2
            return r2
    }
}
