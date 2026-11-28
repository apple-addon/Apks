package com.apple.android.music.mediaapi.models;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Attributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink;
import com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
import fk.C18566o0;
import fk.InterfaceC18513C;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/QueryContext.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContext;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContext;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class QueryContext$$serializer implements InterfaceC18513C<QueryContext> {
    public static final QueryContext$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        QueryContext$$serializer queryContext$$serializer = new QueryContext$$serializer();
        INSTANCE = queryContext$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.QueryContext", queryContext$$serializer, 20);
        c18540b0.m24721j("id", true);
        c18540b0.m24721j("type", true);
        c18540b0.m24721j("href", true);
        c18540b0.m24721j("next", true);
        c18540b0.m24721j("attributes", true);
        c18540b0.m24721j("relationships", true);
        c18540b0.m24721j("views", true);
        c18540b0.m24721j("meta", true);
        c18540b0.m24721j("libraryAttributes", true);
        c18540b0.m24721j("continuousPlayback", true);
        c18540b0.m24721j("isFromLibrary", true);
        c18540b0.m24721j("searchPrefix", true);
        c18540b0.m24721j("associatedMonth", true);
        c18540b0.m24721j("answer", true);
        c18540b0.m24721j(MimeTypes.BASE_TYPE_TEXT, true);
        c18540b0.m24721j("citations", true);
        c18540b0.m24721j("links", true);
        c18540b0.m24721j("disclaimer", true);
        c18540b0.m24721j("dataSetId", true);
        c18540b0.m24721j("searchTerm", true);
        descriptor = c18540b0;
    }

    private QueryContext$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = QueryContext.$childSerializers;
        C18566o0 c18566o0 = C18566o0.f59891a;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b3 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b4 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b5 = C10375a.m14870b(Attributes$$serializer.INSTANCE);
        RelationshipMapSerializer relationshipMapSerializer = RelationshipMapSerializer.INSTANCE;
        InterfaceC10091c<?> interfaceC10091cM14870b6 = C10375a.m14870b(relationshipMapSerializer);
        InterfaceC10091c<?> interfaceC10091cM14870b7 = C10375a.m14870b(relationshipMapSerializer);
        InterfaceC10091c<?> interfaceC10091cM14870b8 = C10375a.m14870b(Meta$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b9 = C10375a.m14870b(LibraryAttributes$$serializer.INSTANCE);
        C18551h c18551h = C18551h.f59868a;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, interfaceC10091cM14870b3, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, interfaceC10091cM14870b9, C10375a.m14870b(c18551h), C10375a.m14870b(c18551h), C10375a.m14870b(c18566o0), C10375a.m14870b(C18521J.f59822a), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(interfaceC10091cArr[15]), C10375a.m14870b(interfaceC10091cArr[16]), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
    }

    @Override // p569bk.InterfaceC10090b
    public final QueryContext deserialize(InterfaceC18340c decoder) {
        int i10;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        LibraryAttributes libraryAttributes = null;
        InterfaceC10091c[] interfaceC10091cArr = QueryContext.$childSerializers;
        String str = null;
        Integer num = null;
        String str2 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str3 = null;
        Citation[] citationArr = null;
        QueryContextLink[] queryContextLinkArr = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Meta meta = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Attributes attributes = null;
        Map map = null;
        Map map2 = null;
        int i11 = 0;
        boolean z10 = true;
        while (z10) {
            meta = meta;
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    Map map3 = map;
                    interfaceC10091cArr = interfaceC10091cArr;
                    str = str;
                    citationArr = citationArr;
                    str7 = str7;
                    attributes = attributes;
                    z10 = false;
                    str3 = str3;
                    str5 = str5;
                    map = map3;
                    str6 = str6;
                    break;
                case 0:
                    Map map4 = map;
                    i11 |= 1;
                    str7 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str7);
                    libraryAttributes = libraryAttributes;
                    interfaceC10091cArr = interfaceC10091cArr;
                    str8 = str8;
                    citationArr = citationArr;
                    z10 = z10;
                    str = str;
                    str3 = str3;
                    attributes = attributes;
                    map = map4;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 1:
                    libraryAttributes = libraryAttributes;
                    i11 |= 2;
                    citationArr = citationArr;
                    str = str;
                    z10 = z10;
                    str8 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str8);
                    libraryAttributes = libraryAttributes;
                    break;
                case 2:
                    str9 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str9);
                    i11 |= 4;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 3:
                    str10 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str10);
                    i11 |= 8;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 4:
                    attributes = (Attributes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, Attributes$$serializer.INSTANCE, attributes);
                    i11 |= 16;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 5:
                    map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, RelationshipMapSerializer.INSTANCE, map);
                    i11 |= 32;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 6:
                    map2 = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, RelationshipMapSerializer.INSTANCE, map2);
                    i11 |= 64;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 7:
                    str = str;
                    libraryAttributes = libraryAttributes;
                    meta = (Meta) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, Meta$$serializer.INSTANCE, meta);
                    i11 |= 128;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 8:
                    str = str;
                    libraryAttributes = (LibraryAttributes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, LibraryAttributes$$serializer.INSTANCE, libraryAttributes);
                    i11 |= 256;
                    meta = meta;
                    str = str;
                    break;
                case 9:
                    libraryAttributes = libraryAttributes;
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18551h.f59868a, bool);
                    i11 |= 512;
                    libraryAttributes = libraryAttributes;
                    break;
                case 10:
                    libraryAttributes = libraryAttributes;
                    bool2 = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, C18551h.f59868a, bool2);
                    i11 |= 1024;
                    libraryAttributes = libraryAttributes;
                    break;
                case 11:
                    libraryAttributes = libraryAttributes;
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, C18566o0.f59891a, str2);
                    i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    libraryAttributes = libraryAttributes;
                    break;
                case 12:
                    libraryAttributes = libraryAttributes;
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, C18521J.f59822a, num);
                    i11 |= 4096;
                    libraryAttributes = libraryAttributes;
                    break;
                case 13:
                    libraryAttributes = libraryAttributes;
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, C18566o0.f59891a, str);
                    i11 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    libraryAttributes = libraryAttributes;
                    break;
                case 14:
                    libraryAttributes = libraryAttributes;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, C18566o0.f59891a, str3);
                    i11 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    libraryAttributes = libraryAttributes;
                    break;
                case 15:
                    citationArr = (Citation[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 15, interfaceC10091cArr[15], citationArr);
                    i10 = 32768;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 16:
                    queryContextLinkArr = (QueryContextLink[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 16, interfaceC10091cArr[16], queryContextLinkArr);
                    i10 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 17:
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 17, C18566o0.f59891a, str4);
                    i10 = 131072;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 18:
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 18, C18566o0.f59891a, str5);
                    i10 = 262144;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 19:
                    str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 19, C18566o0.f59891a, str6);
                    i10 = 524288;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        Citation[] citationArr2 = citationArr;
        String str11 = str5;
        String str12 = str6;
        String str13 = str8;
        Attributes attributes2 = attributes;
        Map map5 = map;
        String str14 = str;
        String str15 = str3;
        String str16 = str7;
        String str17 = str9;
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new QueryContext(i11, str16, str13, str17, str10, attributes2, map5, map2, meta, libraryAttributes, bool, bool2, str2, num, str14, str15, citationArr2, queryContextLinkArr, str4, str11, str12, null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, QueryContext value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        QueryContext.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
