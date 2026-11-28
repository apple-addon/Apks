package com.apple.android.music.storeapi.model.responses.social;

import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B/\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÆ\u0003J1\u0010\u000f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse;", "", "friends", "", "", "", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/util/List;Ljava/lang/Object;)V", "getFriends", "()Ljava/util/List;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialDiscoverFriendsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("friends")
    private final List<Map<String, Object>> friends;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse;", "toSocialDiscoverFriendsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialDiscoverFriendsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialDiscoverFriendsResponse toSocialDiscoverFriendsResponse(C23313f<? extends Response> c23313f) {
            return (SocialDiscoverFriendsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialDiscoverFriendsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialDiscoverFriendsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialDiscoverFriendsResponse copy$default(SocialDiscoverFriendsResponse socialDiscoverFriendsResponse, List list, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            list = socialDiscoverFriendsResponse.friends;
        }
        if ((i10 & 2) != 0) {
            obj = socialDiscoverFriendsResponse.status;
        }
        return socialDiscoverFriendsResponse.copy(list, obj);
    }

    public final List<Map<String, Object>> component1() {
        return this.friends;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialDiscoverFriendsResponse copy(List<? extends Map<String, ? extends Object>> friends, Object status) {
        C19981l.m26525g(friends, "friends");
        return new SocialDiscoverFriendsResponse(friends, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialDiscoverFriendsResponse)) {
            return false;
        }
        SocialDiscoverFriendsResponse socialDiscoverFriendsResponse = (SocialDiscoverFriendsResponse) other;
        return C19981l.m26521c(this.friends, socialDiscoverFriendsResponse.friends) && C19981l.m26521c(this.status, socialDiscoverFriendsResponse.status);
    }

    public final List<Map<String, Object>> getFriends() {
        return this.friends;
    }

    public final Object getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.friends.hashCode() * 31;
        Object obj = this.status;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "SocialDiscoverFriendsResponse(friends=" + this.friends + ", status=" + this.status + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialDiscoverFriendsResponse(List<? extends Map<String, ? extends Object>> friends, Object obj) {
        C19981l.m26525g(friends, "friends");
        this.friends = friends;
        this.status = obj;
    }

    public /* synthetic */ SocialDiscoverFriendsResponse(List list, Object obj, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? C10085x.f36819a : list, (i10 & 2) != 0 ? null : obj);
    }
}
