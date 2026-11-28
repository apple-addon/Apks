package com.apple.android.music.mediaapi.models;

import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Attributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink;
import com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer;
import com.google.android.exoplayer2.util.MimeTypes;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.J;
import fk.o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/QueryContext.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContext;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContext;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class QueryContext$$serializer implements C<QueryContext> {
    public static final QueryContext$$serializer INSTANCE;
    private static final e descriptor;

    static {
        QueryContext$$serializer queryContext$$serializer = new QueryContext$$serializer();
        INSTANCE = queryContext$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.QueryContext", queryContext$$serializer, 20);
        c4958b0.j("id", true);
        c4958b0.j("type", true);
        c4958b0.j("href", true);
        c4958b0.j("next", true);
        c4958b0.j("attributes", true);
        c4958b0.j("relationships", true);
        c4958b0.j("views", true);
        c4958b0.j("meta", true);
        c4958b0.j("libraryAttributes", true);
        c4958b0.j("continuousPlayback", true);
        c4958b0.j("isFromLibrary", true);
        c4958b0.j("searchPrefix", true);
        c4958b0.j("associatedMonth", true);
        c4958b0.j("answer", true);
        c4958b0.j(MimeTypes.BASE_TYPE_TEXT, true);
        c4958b0.j("citations", true);
        c4958b0.j("links", true);
        c4958b0.j("disclaimer", true);
        c4958b0.j("dataSetId", true);
        c4958b0.j("searchTerm", true);
        descriptor = c4958b0;
    }

    private QueryContext$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = QueryContext.$childSerializers;
        o0 o0Var = o0.f58340a;
        c<?> cVarB = a.b(o0Var);
        c<?> cVarB2 = a.b(o0Var);
        c<?> cVarB3 = a.b(o0Var);
        c<?> cVarB4 = a.b(o0Var);
        c<?> cVarB5 = a.b(Attributes$$serializer.INSTANCE);
        RelationshipMapSerializer relationshipMapSerializer = RelationshipMapSerializer.INSTANCE;
        c<?> cVarB6 = a.b(relationshipMapSerializer);
        c<?> cVarB7 = a.b(relationshipMapSerializer);
        c<?> cVarB8 = a.b(Meta$$serializer.INSTANCE);
        c<?> cVarB9 = a.b(LibraryAttributes$$serializer.INSTANCE);
        C4965h c4965h = C4965h.f58317a;
        return new c[]{cVarB, cVarB2, cVarB3, cVarB4, cVarB5, cVarB6, cVarB7, cVarB8, cVarB9, a.b(c4965h), a.b(c4965h), a.b(o0Var), a.b(J.f58272a), a.b(o0Var), a.b(o0Var), a.b(cVarArr[15]), a.b(cVarArr[16]), a.b(o0Var), a.b(o0Var), a.b(o0Var)};
    }

    @Override // p044bk.b
    public final QueryContext deserialize(ek.c decoder) {
        int i10;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        LibraryAttributes libraryAttributes = null;
        c[] cVarArr = QueryContext.$childSerializers;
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
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    Map map3 = map;
                    cVarArr = cVarArr;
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
                    str7 = (String) aVarE.z0(eVar, 0, o0.f58340a, str7);
                    libraryAttributes = libraryAttributes;
                    cVarArr = cVarArr;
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
                    str8 = (String) aVarE.z0(eVar, 1, o0.f58340a, str8);
                    libraryAttributes = libraryAttributes;
                    break;
                case 2:
                    str9 = (String) aVarE.z0(eVar, 2, o0.f58340a, str9);
                    i11 |= 4;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 3:
                    str10 = (String) aVarE.z0(eVar, 3, o0.f58340a, str10);
                    i11 |= 8;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 4:
                    attributes = (Attributes) aVarE.z0(eVar, 4, Attributes$$serializer.INSTANCE, attributes);
                    i11 |= 16;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 5:
                    map = (Map) aVarE.z0(eVar, 5, RelationshipMapSerializer.INSTANCE, map);
                    i11 |= 32;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 6:
                    map2 = (Map) aVarE.z0(eVar, 6, RelationshipMapSerializer.INSTANCE, map2);
                    i11 |= 64;
                    meta = meta;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 7:
                    str = str;
                    libraryAttributes = libraryAttributes;
                    meta = (Meta) aVarE.z0(eVar, 7, Meta$$serializer.INSTANCE, meta);
                    i11 |= 128;
                    libraryAttributes = libraryAttributes;
                    str = str;
                    break;
                case 8:
                    str = str;
                    libraryAttributes = (LibraryAttributes) aVarE.z0(eVar, 8, LibraryAttributes$$serializer.INSTANCE, libraryAttributes);
                    i11 |= 256;
                    meta = meta;
                    str = str;
                    break;
                case 9:
                    libraryAttributes = libraryAttributes;
                    bool = (Boolean) aVarE.z0(eVar, 9, C4965h.f58317a, bool);
                    i11 |= 512;
                    libraryAttributes = libraryAttributes;
                    break;
                case 10:
                    libraryAttributes = libraryAttributes;
                    bool2 = (Boolean) aVarE.z0(eVar, 10, C4965h.f58317a, bool2);
                    i11 |= 1024;
                    libraryAttributes = libraryAttributes;
                    break;
                case 11:
                    libraryAttributes = libraryAttributes;
                    str2 = (String) aVarE.z0(eVar, 11, o0.f58340a, str2);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    libraryAttributes = libraryAttributes;
                    break;
                case 12:
                    libraryAttributes = libraryAttributes;
                    num = (Integer) aVarE.z0(eVar, 12, J.f58272a, num);
                    i11 |= 4096;
                    libraryAttributes = libraryAttributes;
                    break;
                case 13:
                    libraryAttributes = libraryAttributes;
                    str = (String) aVarE.z0(eVar, 13, o0.f58340a, str);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    libraryAttributes = libraryAttributes;
                    break;
                case 14:
                    libraryAttributes = libraryAttributes;
                    str3 = (String) aVarE.z0(eVar, 14, o0.f58340a, str3);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    libraryAttributes = libraryAttributes;
                    break;
                case 15:
                    citationArr = (Citation[]) aVarE.z0(eVar, 15, cVarArr[15], citationArr);
                    i10 = 32768;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 16:
                    queryContextLinkArr = (QueryContextLink[]) aVarE.z0(eVar, 16, cVarArr[16], queryContextLinkArr);
                    i10 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 17:
                    str4 = (String) aVarE.z0(eVar, 17, o0.f58340a, str4);
                    i10 = 131072;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 18:
                    str5 = (String) aVarE.z0(eVar, 18, o0.f58340a, str5);
                    i10 = 262144;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                case 19:
                    str6 = (String) aVarE.z0(eVar, 19, o0.f58340a, str6);
                    i10 = 524288;
                    i11 |= i10;
                    libraryAttributes = libraryAttributes;
                    break;
                default:
                    throw new k(iV0);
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
        aVarE.c(eVar);
        return new QueryContext(i11, str16, str13, str17, str10, attributes2, map5, map2, meta, libraryAttributes, bool, bool2, str2, num, str14, str15, citationArr2, queryContextLinkArr, str4, str11, str12, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, QueryContext value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        QueryContext.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
