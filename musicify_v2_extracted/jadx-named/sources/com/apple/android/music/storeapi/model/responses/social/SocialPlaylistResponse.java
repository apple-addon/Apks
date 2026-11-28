package com.apple.android.music.storeapi.model.responses.social;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.model.content.ContentItemTypeAdapterFactory;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eBA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;", "", "storePlatformData", "Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;", "playlists", "", "Lcom/apple/android/music/storeapi/model/responses/social/PlaylistReference;", EmojiClass.COLUMN_EMOJI_STATUS, "", "ids", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getStorePlatformData", "()Lcom/apple/android/music/storeapi/model/responses/social/StorePlatformData;", "getPlaylists", "()Ljava/util/List;", "getStatus", "()Ljava/lang/String;", "getIds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialPlaylistResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Gson gson = new GsonBuilder().registerTypeAdapterFactory(new ContentItemTypeAdapterFactory()).create();
    private final List<String> ids;
    private final List<PlaylistReference> playlists;
    private final String status;
    private final StorePlatformData storePlatformData;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;", "toSocialPlaylistResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/social/SocialPlaylistResponse;", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "gson", "Lcom/google/gson/Gson;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SocialPlaylistResponse toSocialPlaylistResponse(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            return (SocialPlaylistResponse) C1939b.m3236a(c23313f.f77956b, SocialPlaylistResponse.gson, SocialPlaylistResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public SocialPlaylistResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SocialPlaylistResponse copy$default(SocialPlaylistResponse socialPlaylistResponse, StorePlatformData storePlatformData, List list, String str, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            storePlatformData = socialPlaylistResponse.storePlatformData;
        }
        if ((i10 & 2) != 0) {
            list = socialPlaylistResponse.playlists;
        }
        if ((i10 & 4) != 0) {
            str = socialPlaylistResponse.status;
        }
        if ((i10 & 8) != 0) {
            list2 = socialPlaylistResponse.ids;
        }
        return socialPlaylistResponse.copy(storePlatformData, list, str, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StorePlatformData getStorePlatformData() {
        return this.storePlatformData;
    }

    public final List<PlaylistReference> component2() {
        return this.playlists;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final List<String> component4() {
        return this.ids;
    }

    public final SocialPlaylistResponse copy(StorePlatformData storePlatformData, List<PlaylistReference> playlists, String status, List<String> ids) {
        C19981l.m26525g(ids, "ids");
        return new SocialPlaylistResponse(storePlatformData, playlists, status, ids);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialPlaylistResponse)) {
            return false;
        }
        SocialPlaylistResponse socialPlaylistResponse = (SocialPlaylistResponse) other;
        return C19981l.m26521c(this.storePlatformData, socialPlaylistResponse.storePlatformData) && C19981l.m26521c(this.playlists, socialPlaylistResponse.playlists) && C19981l.m26521c(this.status, socialPlaylistResponse.status) && C19981l.m26521c(this.ids, socialPlaylistResponse.ids);
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public final List<PlaylistReference> getPlaylists() {
        return this.playlists;
    }

    public final String getStatus() {
        return this.status;
    }

    public final StorePlatformData getStorePlatformData() {
        return this.storePlatformData;
    }

    public int hashCode() {
        StorePlatformData storePlatformData = this.storePlatformData;
        int iHashCode = (storePlatformData == null ? 0 : storePlatformData.hashCode()) * 31;
        List<PlaylistReference> list = this.playlists;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.status;
        return this.ids.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "SocialPlaylistResponse(storePlatformData=" + this.storePlatformData + ", playlists=" + this.playlists + ", status=" + this.status + ", ids=" + this.ids + ")";
    }

    public SocialPlaylistResponse(StorePlatformData storePlatformData, List<PlaylistReference> list, String str, List<String> ids) {
        C19981l.m26525g(ids, "ids");
        this.storePlatformData = storePlatformData;
        this.playlists = list;
        this.status = str;
        this.ids = ids;
    }

    public /* synthetic */ SocialPlaylistResponse(StorePlatformData storePlatformData, List list, String str, List list2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : storePlatformData, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? Collections.EMPTY_LIST : list2);
    }
}
