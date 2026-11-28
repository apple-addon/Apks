package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 T2\u00020\u0001:\u0002UTB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bq\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0019J'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010#\u0012\u0004\b(\u0010\u0003\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010)\u0012\u0004\b.\u0010\u0003\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010/\u0012\u0004\b4\u0010\u0003\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u00105\u0012\u0004\b:\u0010\u0003\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010;\u0012\u0004\b@\u0010\u0003\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R5\u0010\u0012\u001a\u000f\u0012\t\u0012\u00070\u0011¢\u0006\u0002\bA\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010B\u0012\u0004\bG\u0010\u0003\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010H\u0012\u0004\bM\u0010\u0003\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010N\u0012\u0004\bS\u0010\u0003\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006V"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "results", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "searchSessionCatalogueType", "", "searchTerm", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "recentlySearchedList", "Lz9/f;", "searchSectionType", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lcom/apple/android/music/mediaapi/models/Error;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/lang/String;Ljava/util/List;Lz9/f;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V", "getResults$annotations", "Lcom/apple/android/music/mediaapi/models/Error;", "getError", "()Lcom/apple/android/music/mediaapi/models/Error;", "setError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "getError$annotations", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getSearchSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "setSearchSessionType", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V", "getSearchSessionType$annotations", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "getSearchSessionCatalogueType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "setSearchSessionCatalogueType", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;)V", "getSearchSessionCatalogueType$annotations", "Ljava/lang/String;", "getSearchTerm", "()Ljava/lang/String;", "setSearchTerm", "(Ljava/lang/String;)V", "getSearchTerm$annotations", "Lbk/e;", "Ljava/util/List;", "getRecentlySearchedList", "()Ljava/util/List;", "setRecentlySearchedList", "(Ljava/util/List;)V", "getRecentlySearchedList$annotations", "Lz9/f;", "getSearchSectionType", "()Lz9/f;", "setSearchSectionType", "(Lz9/f;)V", "getSearchSectionType$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class MediaApiSearchResultsResponse {
    private Error error;
    private Meta meta;
    private List<? extends MediaEntity> recentlySearchedList;
    private SearchResultsResponse results;
    private EnumC25768f searchSectionType;
    private MediaApiRepository.CATALOGUE_TYPE searchSessionCatalogueType;
    private MediaApiRepository.SearchSessionType searchSessionType;
    private String searchTerm;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, C3408a.m5306k("com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType", MediaApiRepository.SearchSessionType.values()), MediaApiRepository.CATALOGUE_TYPE.INSTANCE.serializer(), null, new C18545e(MediaEntity.INSTANCE.serializer()), EnumC25768f.Companion.serializer(), null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MediaApiSearchResultsResponse> serializer() {
            return MediaApiSearchResultsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public MediaApiSearchResultsResponse() {
        this.searchSectionType = EnumC25768f.NONE;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MediaApiSearchResultsResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.results != null) {
            output.mo3434Z(serialDesc, 0, SearchResultsResponse$$serializer.INSTANCE, self.results);
        }
        if (output.mo24452u0(serialDesc) || self.error != null) {
            output.mo3434Z(serialDesc, 1, Error$$serializer.INSTANCE, self.error);
        }
        if (output.mo24452u0(serialDesc) || self.searchSessionType != null) {
            output.mo3434Z(serialDesc, 2, interfaceC10091cArr[2], self.searchSessionType);
        }
        if (output.mo24452u0(serialDesc) || self.searchSessionCatalogueType != null) {
            output.mo3434Z(serialDesc, 3, interfaceC10091cArr[3], self.searchSessionCatalogueType);
        }
        if (output.mo24452u0(serialDesc) || self.searchTerm != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.searchTerm);
        }
        if (output.mo24452u0(serialDesc) || self.recentlySearchedList != null) {
            output.mo3434Z(serialDesc, 5, interfaceC10091cArr[5], self.recentlySearchedList);
        }
        if (output.mo24452u0(serialDesc) || self.searchSectionType != EnumC25768f.NONE) {
            output.mo3458v(serialDesc, 6, interfaceC10091cArr[6], self.searchSectionType);
        }
        if (!output.mo24452u0(serialDesc) && self.meta == null) {
            return;
        }
        output.mo3434Z(serialDesc, 7, Meta$$serializer.INSTANCE, self.meta);
    }

    public final Error getError() {
        return this.error;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final List<MediaEntity> getRecentlySearchedList() {
        return this.recentlySearchedList;
    }

    public final SearchResultsResponse getResults() {
        return this.results;
    }

    public final EnumC25768f getSearchSectionType() {
        return this.searchSectionType;
    }

    public final MediaApiRepository.CATALOGUE_TYPE getSearchSessionCatalogueType() {
        return this.searchSessionCatalogueType;
    }

    public final MediaApiRepository.SearchSessionType getSearchSessionType() {
        return this.searchSessionType;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }

    public final void setError(Error error) {
        this.error = error;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public final void setRecentlySearchedList(List<? extends MediaEntity> list) {
        this.recentlySearchedList = list;
    }

    public final void setResults(SearchResultsResponse searchResultsResponse) {
        this.results = searchResultsResponse;
    }

    public final void setSearchSectionType(EnumC25768f enumC25768f) {
        C19981l.m26525g(enumC25768f, "<set-?>");
        this.searchSectionType = enumC25768f;
    }

    public final void setSearchSessionCatalogueType(MediaApiRepository.CATALOGUE_TYPE catalogue_type) {
        this.searchSessionCatalogueType = catalogue_type;
    }

    public final void setSearchSessionType(MediaApiRepository.SearchSessionType searchSessionType) {
        this.searchSessionType = searchSessionType;
    }

    public final void setSearchTerm(String str) {
        this.searchTerm = str;
    }

    public /* synthetic */ MediaApiSearchResultsResponse(int i10, SearchResultsResponse searchResultsResponse, Error error, MediaApiRepository.SearchSessionType searchSessionType, MediaApiRepository.CATALOGUE_TYPE catalogue_type, String str, List list, EnumC25768f enumC25768f, Meta meta, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.results = null;
        } else {
            this.results = searchResultsResponse;
        }
        if ((i10 & 2) == 0) {
            this.error = null;
        } else {
            this.error = error;
        }
        if ((i10 & 4) == 0) {
            this.searchSessionType = null;
        } else {
            this.searchSessionType = searchSessionType;
        }
        if ((i10 & 8) == 0) {
            this.searchSessionCatalogueType = null;
        } else {
            this.searchSessionCatalogueType = catalogue_type;
        }
        if ((i10 & 16) == 0) {
            this.searchTerm = null;
        } else {
            this.searchTerm = str;
        }
        if ((i10 & 32) == 0) {
            this.recentlySearchedList = null;
        } else {
            this.recentlySearchedList = list;
        }
        if ((i10 & 64) == 0) {
            this.searchSectionType = EnumC25768f.NONE;
        } else {
            this.searchSectionType = enumC25768f;
        }
        if ((i10 & 128) == 0) {
            this.meta = null;
        } else {
            this.meta = meta;
        }
    }

    public static /* synthetic */ void getError$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }

    public static /* synthetic */ void getRecentlySearchedList$annotations() {
    }

    public static /* synthetic */ void getResults$annotations() {
    }

    public static /* synthetic */ void getSearchSectionType$annotations() {
    }

    public static /* synthetic */ void getSearchSessionCatalogueType$annotations() {
    }

    public static /* synthetic */ void getSearchSessionType$annotations() {
    }

    public static /* synthetic */ void getSearchTerm$annotations() {
    }
}
