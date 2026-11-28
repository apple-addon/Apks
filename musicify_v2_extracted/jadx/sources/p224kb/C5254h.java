package p224kb;

import com.apple.android.music.model.FollowRecommendationsResponse;
import com.apple.android.music.model.FollowsResponse;
import com.apple.android.music.model.serialization.GsonFactory;
import com.google.gson.Gson;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: kb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5254h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5254h f62733a = new C5254h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Gson f62734b = GsonFactory.createGson();

    public static FollowRecommendationsResponse a(com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse followRecommendationsResponse) {
        l.g(followRecommendationsResponse, "<this>");
        Gson gson = f62734b;
        Object objFromJson = gson.fromJson(gson.toJson(followRecommendationsResponse), (Class<Object>) FollowRecommendationsResponse.class);
        l.f(objFromJson, "fromJson(...)");
        return (FollowRecommendationsResponse) objFromJson;
    }

    public static FollowsResponse b(com.apple.android.music.storeapi.model.responses.connect.FollowsResponse followsResponse) {
        l.g(followsResponse, "<this>");
        Gson gson = f62734b;
        Object objFromJson = gson.fromJson(gson.toJson(followsResponse), (Class<Object>) FollowsResponse.class);
        l.f(objFromJson, "fromJson(...)");
        return (FollowsResponse) objFromJson;
    }
}
