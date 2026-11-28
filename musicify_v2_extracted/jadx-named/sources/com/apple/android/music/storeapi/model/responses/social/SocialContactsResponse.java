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
import p118F9.C1363i;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019BK\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÆ\u0003J\u001b\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003JM\u0010\u0012\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00032\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR(\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialContactsResponse;", "", "contactsToFollow", "", "", "", "contactsToInvite", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Object;)V", "getContactsToFollow", "()Ljava/util/List;", "getContactsToInvite", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialContactsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("contactsToFollow")
    private final List<Map<String, Object>> contactsToFollow;

    @SerializedName("contactsToInvite")
    private final List<Map<String, Object>> contactsToInvite;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private final Object status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialContactsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialContactsResponse;", "toSocialContactsResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialContactsResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialContactsResponse toSocialContactsResponse(C23313f<? extends Response> c23313f) {
            return (SocialContactsResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SocialContactsResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public SocialContactsResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialContactsResponse copy$default(SocialContactsResponse socialContactsResponse, List list, List list2, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            list = socialContactsResponse.contactsToFollow;
        }
        if ((i10 & 2) != 0) {
            list2 = socialContactsResponse.contactsToInvite;
        }
        if ((i10 & 4) != 0) {
            obj = socialContactsResponse.status;
        }
        return socialContactsResponse.copy(list, list2, obj);
    }

    public final List<Map<String, Object>> component1() {
        return this.contactsToFollow;
    }

    public final List<Map<String, Object>> component2() {
        return this.contactsToInvite;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getStatus() {
        return this.status;
    }

    public final SocialContactsResponse copy(List<? extends Map<String, ? extends Object>> contactsToFollow, List<? extends Map<String, ? extends Object>> contactsToInvite, Object status) {
        C19981l.m26525g(contactsToFollow, "contactsToFollow");
        C19981l.m26525g(contactsToInvite, "contactsToInvite");
        return new SocialContactsResponse(contactsToFollow, contactsToInvite, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialContactsResponse)) {
            return false;
        }
        SocialContactsResponse socialContactsResponse = (SocialContactsResponse) other;
        return C19981l.m26521c(this.contactsToFollow, socialContactsResponse.contactsToFollow) && C19981l.m26521c(this.contactsToInvite, socialContactsResponse.contactsToInvite) && C19981l.m26521c(this.status, socialContactsResponse.status);
    }

    public final List<Map<String, Object>> getContactsToFollow() {
        return this.contactsToFollow;
    }

    public final List<Map<String, Object>> getContactsToInvite() {
        return this.contactsToInvite;
    }

    public final Object getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iM2293d = C1363i.m2293d(this.contactsToFollow.hashCode() * 31, 31, this.contactsToInvite);
        Object obj = this.status;
        return iM2293d + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "SocialContactsResponse(contactsToFollow=" + this.contactsToFollow + ", contactsToInvite=" + this.contactsToInvite + ", status=" + this.status + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SocialContactsResponse(List<? extends Map<String, ? extends Object>> contactsToFollow, List<? extends Map<String, ? extends Object>> contactsToInvite, Object obj) {
        C19981l.m26525g(contactsToFollow, "contactsToFollow");
        C19981l.m26525g(contactsToInvite, "contactsToInvite");
        this.contactsToFollow = contactsToFollow;
        this.contactsToInvite = contactsToInvite;
        this.status = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SocialContactsResponse(List list, List list2, Object obj, int i10, C19976g c19976g) {
        int i11 = i10 & 1;
        C10085x c10085x = C10085x.f36819a;
        this(i11 != 0 ? c10085x : list, (i10 & 2) != 0 ? c10085x : list2, (i10 & 4) != 0 ? null : obj);
    }
}
