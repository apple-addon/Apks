package com.apple.android.music.storeapi.model.responses;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p170I.C2084W;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0017\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bHÆ\u0003J\u001d\u0010'\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000eHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010 J~\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00102\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR%\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 ¨\u00060"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "", "music", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", EmojiClass.COLUMN_EMOJI_STATUS, "", "account", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;", "family", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;", "match", "", "", "terms", "", "acceptSilentAuth", "", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)V", "getMusic", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "getStatus", "()I", "getAccount", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;", "getFamily", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;", "getMatch", "()Ljava/util/Map;", "getTerms", "()Ljava/util/List;", "getAcceptSilentAuth", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SubscriptionStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean acceptSilentAuth;
    private final SubscriptionStatusAccount account;
    private final SubscriptionStatusFamily family;
    private final Map<String, Object> match;
    private final SubscriptionStatusMusic music;
    private final int status;
    private final List<Map<String, Object>> terms;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "toSubscriptionStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getDefaultDisabledSubscription", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SubscriptionStatus getDefaultDisabledSubscription() {
            return new SubscriptionStatus(SubscriptionStatusMusic.INSTANCE.getDisabledSubscription(), 0, null, null, null, null, null, 124, null);
        }

        public final SubscriptionStatus toSubscriptionStatus(C23313f<? extends Response> c23313f) {
            return (SubscriptionStatus) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SubscriptionStatus.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscriptionStatus(SubscriptionStatusMusic subscriptionStatusMusic, int i10, SubscriptionStatusAccount subscriptionStatusAccount, SubscriptionStatusFamily subscriptionStatusFamily, Map<String, ? extends Object> map, List<? extends Map<String, ? extends Object>> list, Boolean bool) {
        this.music = subscriptionStatusMusic;
        this.status = i10;
        this.account = subscriptionStatusAccount;
        this.family = subscriptionStatusFamily;
        this.match = map;
        this.terms = list;
        this.acceptSilentAuth = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionStatus copy$default(SubscriptionStatus subscriptionStatus, SubscriptionStatusMusic subscriptionStatusMusic, int i10, SubscriptionStatusAccount subscriptionStatusAccount, SubscriptionStatusFamily subscriptionStatusFamily, Map map, List list, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            subscriptionStatusMusic = subscriptionStatus.music;
        }
        if ((i11 & 2) != 0) {
            i10 = subscriptionStatus.status;
        }
        if ((i11 & 4) != 0) {
            subscriptionStatusAccount = subscriptionStatus.account;
        }
        if ((i11 & 8) != 0) {
            subscriptionStatusFamily = subscriptionStatus.family;
        }
        if ((i11 & 16) != 0) {
            map = subscriptionStatus.match;
        }
        if ((i11 & 32) != 0) {
            list = subscriptionStatus.terms;
        }
        if ((i11 & 64) != 0) {
            bool = subscriptionStatus.acceptSilentAuth;
        }
        List list2 = list;
        Boolean bool2 = bool;
        Map map2 = map;
        SubscriptionStatusAccount subscriptionStatusAccount2 = subscriptionStatusAccount;
        return subscriptionStatus.copy(subscriptionStatusMusic, i10, subscriptionStatusAccount2, subscriptionStatusFamily, map2, list2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SubscriptionStatusMusic getMusic() {
        return this.music;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SubscriptionStatusAccount getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubscriptionStatusFamily getFamily() {
        return this.family;
    }

    public final Map<String, Object> component5() {
        return this.match;
    }

    public final List<Map<String, Object>> component6() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getAcceptSilentAuth() {
        return this.acceptSilentAuth;
    }

    public final SubscriptionStatus copy(SubscriptionStatusMusic music, int status, SubscriptionStatusAccount account, SubscriptionStatusFamily family, Map<String, ? extends Object> match, List<? extends Map<String, ? extends Object>> terms, Boolean acceptSilentAuth) {
        return new SubscriptionStatus(music, status, account, family, match, terms, acceptSilentAuth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionStatus)) {
            return false;
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) other;
        return C19981l.m26521c(this.music, subscriptionStatus.music) && this.status == subscriptionStatus.status && C19981l.m26521c(this.account, subscriptionStatus.account) && C19981l.m26521c(this.family, subscriptionStatus.family) && C19981l.m26521c(this.match, subscriptionStatus.match) && C19981l.m26521c(this.terms, subscriptionStatus.terms) && C19981l.m26521c(this.acceptSilentAuth, subscriptionStatus.acceptSilentAuth);
    }

    public final Boolean getAcceptSilentAuth() {
        return this.acceptSilentAuth;
    }

    public final SubscriptionStatusAccount getAccount() {
        return this.account;
    }

    public final SubscriptionStatusFamily getFamily() {
        return this.family;
    }

    public final Map<String, Object> getMatch() {
        return this.match;
    }

    public final SubscriptionStatusMusic getMusic() {
        return this.music;
    }

    public final int getStatus() {
        return this.status;
    }

    public final List<Map<String, Object>> getTerms() {
        return this.terms;
    }

    public int hashCode() {
        SubscriptionStatusMusic subscriptionStatusMusic = this.music;
        int iM3470a = C2084W.m3470a(this.status, (subscriptionStatusMusic == null ? 0 : subscriptionStatusMusic.hashCode()) * 31, 31);
        SubscriptionStatusAccount subscriptionStatusAccount = this.account;
        int iHashCode = (iM3470a + (subscriptionStatusAccount == null ? 0 : subscriptionStatusAccount.hashCode())) * 31;
        SubscriptionStatusFamily subscriptionStatusFamily = this.family;
        int iHashCode2 = (iHashCode + (subscriptionStatusFamily == null ? 0 : subscriptionStatusFamily.hashCode())) * 31;
        Map<String, Object> map = this.match;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List<Map<String, Object>> list = this.terms;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.acceptSilentAuth;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SubscriptionStatus(music=" + this.music + ", status=" + this.status + ", account=" + this.account + ", family=" + this.family + ", match=" + this.match + ", terms=" + this.terms + ", acceptSilentAuth=" + this.acceptSilentAuth + ")";
    }

    public /* synthetic */ SubscriptionStatus(SubscriptionStatusMusic subscriptionStatusMusic, int i10, SubscriptionStatusAccount subscriptionStatusAccount, SubscriptionStatusFamily subscriptionStatusFamily, Map map, List list, Boolean bool, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? null : subscriptionStatusMusic, i10, (i11 & 4) != 0 ? null : subscriptionStatusAccount, (i11 & 8) != 0 ? null : subscriptionStatusFamily, (i11 & 16) != 0 ? null : map, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? null : bool);
    }
}
