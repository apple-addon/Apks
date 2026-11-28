package p734kb;

import bi.C10056H;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.RecommendedFriendsResponse;
import com.apple.android.music.model.SocialProfileAdditionalSettingsResponse;
import com.apple.android.music.model.SocialProfileFollowRequestsResponse;
import com.apple.android.music.model.serialization.GsonFactory;
import com.apple.android.music.model.social.SocialBadgeResponse;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: kb.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19881E {

    /* JADX INFO: renamed from: a */
    public static final C19881E f64292a = new C19881E();

    /* JADX INFO: renamed from: b */
    public static final Gson f64293b = GsonFactory.createGson();

    /* JADX INFO: renamed from: a */
    public static BaseResponse m26344a(com.apple.android.music.storeapi.model.responses.connect.BaseResponse baseResponse) {
        C19981l.m26525g(baseResponse, "<this>");
        Gson gson = f64293b;
        Object objFromJson = gson.fromJson(gson.toJson(baseResponse), (Class<Object>) BaseResponse.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (BaseResponse) objFromJson;
    }

    /* JADX INFO: renamed from: b */
    public static RecommendedFriendsResponse m26345b(com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse recommendedFriendsResponse) {
        C19981l.m26525g(recommendedFriendsResponse, "<this>");
        Gson gson = f64293b;
        Object objFromJson = gson.fromJson(gson.toJson(recommendedFriendsResponse), (Class<Object>) RecommendedFriendsResponse.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (RecommendedFriendsResponse) objFromJson;
    }

    /* JADX INFO: renamed from: c */
    public static SocialProfileAdditionalSettingsResponse m26346c(com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse socialProfileAdditionalSettingsResponse) {
        C19981l.m26525g(socialProfileAdditionalSettingsResponse, "<this>");
        Gson gson = f64293b;
        Object objFromJson = gson.fromJson(gson.toJson(socialProfileAdditionalSettingsResponse), (Class<Object>) SocialProfileAdditionalSettingsResponse.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (SocialProfileAdditionalSettingsResponse) objFromJson;
    }

    /* JADX INFO: renamed from: d */
    public static SocialProfileFollowRequestsResponse m26347d(com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse) {
        C19981l.m26525g(socialProfileFollowRequestsResponse, "<this>");
        Gson gson = f64293b;
        Object objFromJson = gson.fromJson(gson.toJson(socialProfileFollowRequestsResponse), (Class<Object>) SocialProfileFollowRequestsResponse.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (SocialProfileFollowRequestsResponse) objFromJson;
    }

    /* JADX INFO: renamed from: e */
    public static SocialBadgeResponse m26348e(com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse socialBadgeResponse) {
        C19981l.m26525g(socialBadgeResponse, "<this>");
        Gson gson = f64293b;
        Object objFromJson = gson.fromJson(gson.toJson(socialBadgeResponse), (Class<Object>) SocialBadgeResponse.class);
        C19981l.m26524f(objFromJson, "fromJson(...)");
        return (SocialBadgeResponse) objFromJson;
    }

    /* JADX INFO: renamed from: f */
    public static final Map<String, Object> m26349f(String str, String str2) {
        return C10056H.m14324s(new Pair("contactId", str), new Pair("payload", str2), new Pair("isHashedContact", Boolean.TRUE));
    }
}
