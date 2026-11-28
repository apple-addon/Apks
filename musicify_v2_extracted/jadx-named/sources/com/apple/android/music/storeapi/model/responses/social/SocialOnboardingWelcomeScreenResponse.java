package com.apple.android.music.storeapi.model.responses.social;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B+\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0001HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialOnboardingWelcomeScreenResponse;", "", "welcomeScreen", "", "", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/util/Map;Ljava/lang/Object;)V", "getWelcomeScreen", "()Ljava/util/Map;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialOnboardingWelcomeScreenResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    @SerializedName("welcomeScreen")
    private final Map<String, Object> welcomeScreen;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialOnboardingWelcomeScreenResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialOnboardingWelcomeScreenResponse;", "toSocialOnboardingWelcomeScreenResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialOnboardingWelcomeScreenResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialOnboardingWelcomeScreenResponse toSocialOnboardingWelcomeScreenResponse(C23313f<? extends Response> c23313f) {
            return (SocialOnboardingWelcomeScreenResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialOnboardingWelcomeScreenResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialOnboardingWelcomeScreenResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialOnboardingWelcomeScreenResponse copy$default(SocialOnboardingWelcomeScreenResponse socialOnboardingWelcomeScreenResponse, Map map, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            map = socialOnboardingWelcomeScreenResponse.welcomeScreen;
        }
        if ((i10 & 2) != 0) {
            obj = socialOnboardingWelcomeScreenResponse.status;
        }
        return socialOnboardingWelcomeScreenResponse.copy(map, obj);
    }

    public final Map<String, Object> component1() {
        return this.welcomeScreen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialOnboardingWelcomeScreenResponse copy(Map<String, ? extends Object> welcomeScreen, Object status) {
        return new SocialOnboardingWelcomeScreenResponse(welcomeScreen, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialOnboardingWelcomeScreenResponse)) {
            return false;
        }
        SocialOnboardingWelcomeScreenResponse socialOnboardingWelcomeScreenResponse = (SocialOnboardingWelcomeScreenResponse) other;
        return C19981l.m26521c(this.welcomeScreen, socialOnboardingWelcomeScreenResponse.welcomeScreen) && C19981l.m26521c(this.status, socialOnboardingWelcomeScreenResponse.status);
    }

    public final Object getStatus() {
        return this.status;
    }

    public final Map<String, Object> getWelcomeScreen() {
        return this.welcomeScreen;
    }

    public int hashCode() {
        Map<String, Object> map = this.welcomeScreen;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Object obj = this.status;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "SocialOnboardingWelcomeScreenResponse(welcomeScreen=" + this.welcomeScreen + ", status=" + this.status + ")";
    }

    public SocialOnboardingWelcomeScreenResponse(Map<String, ? extends Object> map, Object obj) {
        this.welcomeScreen = map;
        this.status = obj;
    }

    public /* synthetic */ SocialOnboardingWelcomeScreenResponse(Map map, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : obj);
    }
}
