package com.apple.android.music.mediaapi.models.internals;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.List;
import java.util.Map;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/internals/SearchResultsResponse.SearchSectionResultResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class SearchResultsResponse$SearchSectionResultResponse$$serializer implements InterfaceC18513C<SearchResultsResponse.SearchSectionResultResponse> {
    public static final SearchResultsResponse$SearchSectionResultResponse$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        SearchResultsResponse$SearchSectionResultResponse$$serializer searchResultsResponse$SearchSectionResultResponse$$serializer = new SearchResultsResponse$SearchSectionResultResponse$$serializer();
        INSTANCE = searchResultsResponse$SearchSectionResultResponse$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse", searchResultsResponse$SearchSectionResultResponse$$serializer, 6);
        c18540b0.m24721j("href", true);
        c18540b0.m24721j("next", true);
        c18540b0.m24721j("name", true);
        c18540b0.m24721j("groupId", true);
        c18540b0.m24721j("data", true);
        c18540b0.m24721j("idsToIndex", true);
        descriptor = c18540b0;
    }

    private SearchResultsResponse$SearchSectionResultResponse$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = SearchResultsResponse.SearchSectionResultResponse.$childSerializers;
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(interfaceC10091cArr[4]), C10375a.m14870b(interfaceC10091cArr[5])};
    }

    @Override // p569bk.InterfaceC10090b
    public final SearchResultsResponse.SearchSectionResultResponse deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = SearchResultsResponse.SearchSectionResultResponse.$childSerializers;
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        List list = null;
        Map map = null;
        boolean z10 = true;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                    i10 |= 1;
                    break;
                case 1:
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str2);
                    i10 |= 2;
                    break;
                case 2:
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str3);
                    i10 |= 4;
                    break;
                case 3:
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str4);
                    i10 |= 8;
                    break;
                case 4:
                    list = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, interfaceC10091cArr[4], list);
                    i10 |= 16;
                    break;
                case 5:
                    map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, interfaceC10091cArr[5], map);
                    i10 |= 32;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new SearchResultsResponse.SearchSectionResultResponse(i10, str, str2, str3, str4, list, map, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, SearchResultsResponse.SearchSectionResultResponse value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        SearchResultsResponse.SearchSectionResultResponse.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
