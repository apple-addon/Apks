package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SearchHint;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002IJB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Bç\u0001\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0004\u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010-H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010,J#\u00106\u001a\u0004\u0018\u0001052\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0016H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b:\u00109R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u00109\"\u0004\b=\u0010\u0005R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010;\u001a\u0004\b>\u00109\"\u0004\b?\u0010\u0005R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010;\u001a\u0004\b@\u00109\"\u0004\bA\u0010\u0005R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010;\u001a\u0004\bB\u00109\"\u0004\bC\u0010\u0005R$\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006K"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Search2Hint;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "term", "<init>", "(Ljava/lang/String;)V", "", "seen0", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "searchTerm", "displayTerm", "source", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Search2Hint;Lek/b;Ldk/e;)V", "write$Self", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "getContentType", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "Ljava/lang/String;", "getTerm", "setTerm", "getSearchTerm", "setSearchTerm", "getDisplayTerm", "setDisplayTerm", "getSource", "setSource", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getContent", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setContent", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Search2Hint extends MediaEntity {
    public static final String SEARCH_HINT_LIST_ITEM_ID = "hint";
    private MediaEntity content;
    private String displayTerm;
    private String searchTerm;
    private String source;
    private String term;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, MediaEntity.INSTANCE.serializer()};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Search2Hint$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Search2Hint;", "serializer", "()Lbk/c;", "", "SEARCH_HINT_LIST_ITEM_ID", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Search2Hint> serializer() {
            return Search2Hint$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Search2Hint(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, String str6, String str7, String str8, String str9, MediaEntity mediaEntity, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.term = null;
        } else {
            this.term = str6;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.searchTerm = "";
        } else {
            this.searchTerm = str7;
        }
        if ((32768 & i10) == 0) {
            this.displayTerm = "";
        } else {
            this.displayTerm = str8;
        }
        if ((65536 & i10) == 0) {
            this.source = null;
        } else {
            this.source = str9;
        }
        if ((i10 & 131072) == 0) {
            this.content = null;
        } else {
            this.content = mediaEntity;
        }
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Search2Hint self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        MediaEntity.write$Self(self, output, serialDesc);
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.term != null) {
            output.mo3434Z(serialDesc, 13, C18566o0.f59891a, self.term);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.searchTerm, "")) {
            output.mo3460w0(serialDesc, 14, self.searchTerm);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.displayTerm, "")) {
            output.mo3460w0(serialDesc, 15, self.displayTerm);
        }
        if (output.mo24452u0(serialDesc) || self.source != null) {
            output.mo3434Z(serialDesc, 16, C18566o0.f59891a, self.source);
        }
        if (!output.mo24452u0(serialDesc) && self.content == null) {
            return;
        }
        output.mo3434Z(serialDesc, 17, interfaceC10091cArr[17], self.content);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        if (other == null || !(other instanceof Search2Hint)) {
            return false;
        }
        Search2Hint search2Hint = (Search2Hint) other;
        MediaEntity mediaEntity = search2Hint.content;
        if (mediaEntity != null) {
            return equals(mediaEntity);
        }
        return TextUtils.equals(TextUtils.isEmpty(this.searchTerm) ? this.displayTerm : this.searchTerm, TextUtils.isEmpty(search2Hint.searchTerm) ? search2Hint.displayTerm : search2Hint.searchTerm);
    }

    public final MediaEntity getContent() {
        return this.content;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 22;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final String getDisplayTerm() {
        return this.displayTerm;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }

    public final String getSource() {
        return this.source;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return null;
    }

    public final String getTerm() {
        return this.term;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
        MediaEntity mediaEntity = this.content;
        if (mediaEntity == null) {
            return Objects.hash(TextUtils.isEmpty(this.searchTerm) ? this.displayTerm : this.searchTerm);
        }
        if (mediaEntity != null) {
            return mediaEntity.hashCode();
        }
        return 0;
    }

    public final void setContent(MediaEntity mediaEntity) {
        this.content = mediaEntity;
    }

    public final void setDisplayTerm(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.displayTerm = str;
    }

    public final void setSearchTerm(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.searchTerm = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTerm(String str) {
        this.term = str;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        SearchHint searchHint = new SearchHint();
        searchHint.setTitle(this.displayTerm);
        searchHint.setSubTitle(this.searchTerm);
        searchHint.setDisplayTerm(this.displayTerm);
        return searchHint;
    }

    public Search2Hint(String term) {
        C19981l.m26525g(term, "term");
        this.searchTerm = "";
        this.term = term;
        this.displayTerm = term;
    }
}
