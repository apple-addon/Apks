package com.apple.android.music.mediaapi.models.internals;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.QueryContext;
import com.apple.android.music.mediaapi.models.QueryContext$$serializer;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18542c0;
import fk.InterfaceC18513C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/internals/SearchResultsResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class SearchResultsResponse$$serializer implements InterfaceC18513C<SearchResultsResponse> {
    public static final SearchResultsResponse$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        SearchResultsResponse$$serializer searchResultsResponse$$serializer = new SearchResultsResponse$$serializer();
        INSTANCE = searchResultsResponse$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.internals.SearchResultsResponse", searchResultsResponse$$serializer, 26);
        c18540b0.m24721j("queryContext", true);
        c18540b0.m24721j("top", true);
        c18540b0.m24721j("artist", true);
        c18540b0.m24721j(Relationship.ALBUM_RELATIONSHIP_KEY, true);
        c18540b0.m24721j(Relationship.SONG_RELATIONSHIP_KEY, true);
        c18540b0.m24721j(Relationship.PLAYLIST_RELATIONSHIP_KEY, true);
        c18540b0.m24721j("radio_show", true);
        c18540b0.m24721j("radio_episode", true);
        c18540b0.m24721j(Relationship.STATION_RELATIONSHIP_KEY, true);
        c18540b0.m24721j("music_video", true);
        c18540b0.m24721j("category", true);
        c18540b0.m24721j("curator", true);
        c18540b0.m24721j("video_extra", true);
        c18540b0.m24721j("record_label", true);
        c18540b0.m24721j("profile", true);
        c18540b0.m24721j("shared_playlist", true);
        c18540b0.m24721j("shared_top", true);
        c18540b0.m24721j("composer", true);
        c18540b0.m24721j("genre", true);
        c18540b0.m24721j("episode", true);
        c18540b0.m24721j("seasons", true);
        c18540b0.m24721j("tv_movies", true);
        c18540b0.m24721j("library-playlists", true);
        c18540b0.m24721j("library-albums", true);
        c18540b0.m24721j("library-songs", true);
        c18540b0.m24721j("library-artists", true);
        descriptor = c18540b0;
    }

    private SearchResultsResponse$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(QueryContext$$serializer.INSTANCE);
        SearchResultsResponse$SearchSectionResultResponse$$serializer searchResultsResponse$SearchSectionResultResponse$$serializer = SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer), C10375a.m14870b(searchResultsResponse$SearchSectionResultResponse$$serializer)};
    }

    @Override // p569bk.InterfaceC10090b
    public final SearchResultsResponse deserialize(InterfaceC18340c decoder) {
        int i10;
        int i11;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse2 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse3 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse4 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse5 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse6 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse7 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse8 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse9 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse10 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse11 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse12 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse13 = null;
        QueryContext queryContext = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse14 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse15 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse16 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse17 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse18 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse19 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse20 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse21 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse22 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse23 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse24 = null;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse25 = null;
        int i12 = 0;
        boolean z10 = true;
        while (true) {
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse26 = searchSectionResultResponse2;
            if (!z10) {
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse27 = searchSectionResultResponse3;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse28 = searchSectionResultResponse20;
                int i13 = i12;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse29 = searchSectionResultResponse15;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse30 = searchSectionResultResponse24;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse31 = searchSectionResultResponse11;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse32 = searchSectionResultResponse19;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse33 = searchSectionResultResponse6;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse34 = searchSectionResultResponse14;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse35 = searchSectionResultResponse23;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse36 = searchSectionResultResponse10;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse37 = searchSectionResultResponse18;
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse38 = searchSectionResultResponse5;
                QueryContext queryContext2 = queryContext;
                interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
                return new SearchResultsResponse(i13, queryContext2, searchSectionResultResponse34, searchSectionResultResponse29, searchSectionResultResponse16, searchSectionResultResponse17, searchSectionResultResponse37, searchSectionResultResponse32, searchSectionResultResponse28, searchSectionResultResponse21, searchSectionResultResponse22, searchSectionResultResponse35, searchSectionResultResponse30, searchSectionResultResponse25, searchSectionResultResponse26, searchSectionResultResponse38, searchSectionResultResponse33, searchSectionResultResponse7, searchSectionResultResponse8, searchSectionResultResponse9, searchSectionResultResponse36, searchSectionResultResponse31, searchSectionResultResponse12, searchSectionResultResponse13, searchSectionResultResponse, searchSectionResultResponse27, searchSectionResultResponse4, null);
            }
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse39 = searchSectionResultResponse20;
                    int i14 = i12;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse40 = searchSectionResultResponse15;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse41 = searchSectionResultResponse24;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse42 = searchSectionResultResponse11;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse43 = searchSectionResultResponse19;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse44 = searchSectionResultResponse6;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse45 = searchSectionResultResponse14;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse46 = searchSectionResultResponse23;
                    z10 = false;
                    searchSectionResultResponse5 = searchSectionResultResponse5;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse18 = searchSectionResultResponse18;
                    searchSectionResultResponse10 = searchSectionResultResponse10;
                    searchSectionResultResponse23 = searchSectionResultResponse46;
                    searchSectionResultResponse14 = searchSectionResultResponse45;
                    searchSectionResultResponse6 = searchSectionResultResponse44;
                    searchSectionResultResponse19 = searchSectionResultResponse43;
                    searchSectionResultResponse11 = searchSectionResultResponse42;
                    searchSectionResultResponse24 = searchSectionResultResponse41;
                    searchSectionResultResponse15 = searchSectionResultResponse40;
                    i12 = i14;
                    searchSectionResultResponse20 = searchSectionResultResponse39;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 0:
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse47 = searchSectionResultResponse6;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse48 = searchSectionResultResponse14;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse49 = searchSectionResultResponse23;
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse50 = searchSectionResultResponse10;
                    queryContext = (QueryContext) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, QueryContext$$serializer.INSTANCE, queryContext);
                    i10 = i12 | 1;
                    searchSectionResultResponse20 = searchSectionResultResponse20;
                    searchSectionResultResponse5 = searchSectionResultResponse5;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse18 = searchSectionResultResponse18;
                    searchSectionResultResponse10 = searchSectionResultResponse50;
                    searchSectionResultResponse23 = searchSectionResultResponse49;
                    searchSectionResultResponse14 = searchSectionResultResponse48;
                    searchSectionResultResponse6 = searchSectionResultResponse47;
                    searchSectionResultResponse19 = searchSectionResultResponse19;
                    searchSectionResultResponse11 = searchSectionResultResponse11;
                    searchSectionResultResponse24 = searchSectionResultResponse24;
                    searchSectionResultResponse15 = searchSectionResultResponse15;
                    i12 = i10;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 1:
                    searchSectionResultResponse14 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse14);
                    i10 = i12 | 2;
                    searchSectionResultResponse20 = searchSectionResultResponse20;
                    searchSectionResultResponse6 = searchSectionResultResponse6;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse19 = searchSectionResultResponse19;
                    searchSectionResultResponse11 = searchSectionResultResponse11;
                    searchSectionResultResponse24 = searchSectionResultResponse24;
                    searchSectionResultResponse15 = searchSectionResultResponse15;
                    i12 = i10;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 2:
                    searchSectionResultResponse15 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse15);
                    i12 |= 4;
                    searchSectionResultResponse20 = searchSectionResultResponse20;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 3:
                    searchSectionResultResponse16 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse16);
                    i12 |= 8;
                    searchSectionResultResponse20 = searchSectionResultResponse20;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 4:
                    searchSectionResultResponse17 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse17);
                    i12 |= 16;
                    searchSectionResultResponse20 = searchSectionResultResponse20;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 5:
                    searchSectionResultResponse18 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse18);
                    i12 |= 32;
                    searchSectionResultResponse20 = searchSectionResultResponse20;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 6:
                    searchSectionResultResponse19 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse19);
                    i12 |= 64;
                    searchSectionResultResponse20 = searchSectionResultResponse20;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 7:
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse20 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse20);
                    i12 |= 128;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 8:
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse21 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse21);
                    i12 |= 256;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 9:
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse22 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse22);
                    i12 |= 512;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 10:
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse23 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse23);
                    i12 |= 1024;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 11:
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse24 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse24);
                    i12 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 12:
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse25 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse25);
                    i12 |= 4096;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 13:
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    searchSectionResultResponse2 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse26);
                    i12 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    searchSectionResultResponse = searchSectionResultResponse;
                    searchSectionResultResponse3 = searchSectionResultResponse3;
                    break;
                case 14:
                    searchSectionResultResponse5 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse5);
                    i12 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 15:
                    searchSectionResultResponse6 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 15, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse6);
                    i11 = 32768;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 16:
                    searchSectionResultResponse7 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 16, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse7);
                    i11 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 17:
                    searchSectionResultResponse8 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 17, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse8);
                    i11 = 131072;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 18:
                    searchSectionResultResponse9 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 18, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse9);
                    i11 = 262144;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 19:
                    searchSectionResultResponse10 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 19, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse10);
                    i11 = 524288;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 20:
                    searchSectionResultResponse11 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 20, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse11);
                    i11 = 1048576;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 21:
                    searchSectionResultResponse12 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 21, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse12);
                    i11 = 2097152;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 22:
                    searchSectionResultResponse13 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 22, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse13);
                    i11 = 4194304;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 23:
                    searchSectionResultResponse = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 23, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse);
                    i11 = 8388608;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 24:
                    searchSectionResultResponse3 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 24, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse3);
                    i11 = 16777216;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                case 25:
                    searchSectionResultResponse4 = (SearchResultsResponse.SearchSectionResultResponse) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 25, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, searchSectionResultResponse4);
                    i11 = 33554432;
                    i12 |= i11;
                    searchSectionResultResponse2 = searchSectionResultResponse26;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, SearchResultsResponse value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        SearchResultsResponse.write$Self(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
