package p734kb;

import com.apple.android.music.model.FollowRecommendationsResponse;
import com.apple.android.music.model.FollowsResponse;
import com.apple.android.music.model.serialization.GsonFactory;
import com.google.gson.Gson;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: kb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19894h {

    /* JADX INFO: renamed from: a */
    public static final C19894h f64348a = new C19894h();

    /* JADX INFO: renamed from: b */
    public static final Gson f64349b = GsonFactory.createGson();

    /* JADX INFO: renamed from: a */
    public static FollowRecommendationsResponse m26351a(com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse followRecommendationsResponse) {
        C19981l.m26525g(followRecommendationsResponse, "<this>");
        Gson gson = f64349b;
        Object objFromJson = gson.fromJson(gson.toJson(followRecommendationsResponse), (Class<Object>) FollowRecommendationsResponse.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (FollowRecommendationsResponse) objFromJson;
    }

    /* JADX INFO: renamed from: b */
    public static FollowsResponse m26352b(com.apple.android.music.storeapi.model.responses.connect.FollowsResponse followsResponse) {
        C19981l.m26525g(followsResponse, "<this>");
        Gson gson = f64349b;
        Object objFromJson = gson.fromJson(gson.toJson(followsResponse), (Class<Object>) FollowsResponse.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (FollowsResponse) objFromJson;
    }
}
