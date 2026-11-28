package p224kb;

import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.RecommendedFriendsResponse;
import com.apple.android.music.model.SocialProfileAdditionalSettingsResponse;
import com.apple.android.music.model.SocialProfileFollowRequestsResponse;
import com.apple.android.music.model.serialization.GsonFactory;
import com.apple.android.music.model.social.SocialBadgeResponse;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f62677a = new E();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Gson f62678b = GsonFactory.createGson();

    public static BaseResponse a(com.apple.android.music.storeapi.model.responses.connect.BaseResponse baseResponse) {
        l.g(baseResponse, "<this>");
        Gson gson = f62678b;
        Object objFromJson = gson.fromJson(gson.toJson(baseResponse), (Class<Object>) BaseResponse.class);
        l.f(objFromJson, "fromJson(...)");
        return (BaseResponse) objFromJson;
    }

    public static RecommendedFriendsResponse b(com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse recommendedFriendsResponse) {
        l.g(recommendedFriendsResponse, "<this>");
        Gson gson = f62678b;
        Object objFromJson = gson.fromJson(gson.toJson(recommendedFriendsResponse), (Class<Object>) RecommendedFriendsResponse.class);
        l.f(objFromJson, "fromJson(...)");
        return (RecommendedFriendsResponse) objFromJson;
    }

    public static SocialProfileAdditionalSettingsResponse c(com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse socialProfileAdditionalSettingsResponse) {
        l.g(socialProfileAdditionalSettingsResponse, "<this>");
        Gson gson = f62678b;
        Object objFromJson = gson.fromJson(gson.toJson(socialProfileAdditionalSettingsResponse), (Class<Object>) SocialProfileAdditionalSettingsResponse.class);
        l.f(objFromJson, "fromJson(...)");
        return (SocialProfileAdditionalSettingsResponse) objFromJson;
    }

    public static SocialProfileFollowRequestsResponse d(com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse) {
        l.g(socialProfileFollowRequestsResponse, "<this>");
        Gson gson = f62678b;
        Object objFromJson = gson.fromJson(gson.toJson(socialProfileFollowRequestsResponse), (Class<Object>) SocialProfileFollowRequestsResponse.class);
        l.f(objFromJson, "fromJson(...)");
        return (SocialProfileFollowRequestsResponse) objFromJson;
    }

    public static SocialBadgeResponse e(com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse socialBadgeResponse) {
        l.g(socialBadgeResponse, "<this>");
        Gson gson = f62678b;
        Object objFromJson = gson.fromJson(gson.toJson(socialBadgeResponse), (Class<Object>) SocialBadgeResponse.class);
        l.f(objFromJson, "fromJson(...)");
        return (SocialBadgeResponse) objFromJson;
    }

    public static final Map<String, Object> f(String str, String str2) {
        return H.s(new Pair("contactId", str), new Pair("payload", str2), new Pair("isHashedContact", Boolean.TRUE));
    }
}
