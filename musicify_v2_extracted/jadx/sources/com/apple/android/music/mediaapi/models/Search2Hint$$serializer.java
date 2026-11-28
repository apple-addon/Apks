package com.apple.android.music.mediaapi.models;

import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Attributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/Search2Hint.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/Search2Hint;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/Search2Hint;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/Search2Hint;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Search2Hint$$serializer implements C<Search2Hint> {
    public static final Search2Hint$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Search2Hint$$serializer search2Hint$$serializer = new Search2Hint$$serializer();
        INSTANCE = search2Hint$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.Search2Hint", search2Hint$$serializer, 18);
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
        c4958b0.j("term", true);
        c4958b0.j("searchTerm", true);
        c4958b0.j("displayTerm", true);
        c4958b0.j("source", true);
        c4958b0.j(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, true);
        descriptor = c4958b0;
    }

    private Search2Hint$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = Search2Hint.$childSerializers;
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
        return new c[]{cVarB, cVarB2, cVarB3, cVarB4, cVarB5, cVarB6, cVarB7, cVarB8, cVarB9, a.b(c4965h), a.b(c4965h), a.b(o0Var), a.b(J.f58272a), a.b(o0Var), o0Var, o0Var, a.b(o0Var), a.b(cVarArr[17])};
    }

    @Override // p044bk.b
    public final Search2Hint deserialize(ek.c decoder) {
        int i10;
        String str;
        Attributes attributes;
        Attributes attributes2;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = Search2Hint.$childSerializers;
        LibraryAttributes libraryAttributes = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str4 = null;
        MediaEntity mediaEntity = null;
        String str5 = null;
        Attributes attributes3 = null;
        Map map = null;
        Map map2 = null;
        Meta meta = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String strM = null;
        String strM2 = null;
        int i11 = 0;
        boolean z10 = true;
        while (z10) {
            String str9 = str5;
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    str = str6;
                    attributes = attributes3;
                    z10 = false;
                    attributes3 = attributes;
                    str5 = str9;
                    str2 = str2;
                    str6 = str;
                    str7 = str7;
                    str4 = str4;
                    mediaEntity = mediaEntity;
                    break;
                case 0:
                    String str10 = str6;
                    attributes = attributes3;
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str10);
                    i11 |= 1;
                    attributes3 = attributes;
                    str5 = str9;
                    str2 = str2;
                    str6 = str;
                    str7 = str7;
                    str4 = str4;
                    mediaEntity = mediaEntity;
                    break;
                case 1:
                    mediaEntity = mediaEntity;
                    i11 |= 2;
                    str5 = str9;
                    str2 = str2;
                    attributes3 = attributes3;
                    str7 = (String) aVarE.z0(eVar, 1, o0.f58340a, str7);
                    mediaEntity = mediaEntity;
                    break;
                case 2:
                    attributes2 = attributes3;
                    str8 = (String) aVarE.z0(eVar, 2, o0.f58340a, str8);
                    i11 |= 4;
                    str5 = str9;
                    attributes3 = attributes2;
                    str2 = str2;
                    break;
                case 3:
                    attributes2 = attributes3;
                    str5 = (String) aVarE.z0(eVar, 3, o0.f58340a, str9);
                    i11 |= 8;
                    attributes3 = attributes2;
                    str2 = str2;
                    break;
                case 4:
                    str2 = str2;
                    attributes3 = (Attributes) aVarE.z0(eVar, 4, Attributes$$serializer.INSTANCE, attributes3);
                    i11 |= 16;
                    str5 = str9;
                    str2 = str2;
                    break;
                case 5:
                    attributes3 = attributes3;
                    map = (Map) aVarE.z0(eVar, 5, RelationshipMapSerializer.INSTANCE, map);
                    i11 |= 32;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 6:
                    attributes3 = attributes3;
                    map2 = (Map) aVarE.z0(eVar, 6, RelationshipMapSerializer.INSTANCE, map2);
                    i11 |= 64;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 7:
                    attributes3 = attributes3;
                    meta = (Meta) aVarE.z0(eVar, 7, Meta$$serializer.INSTANCE, meta);
                    i11 |= 128;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 8:
                    attributes3 = attributes3;
                    libraryAttributes = (LibraryAttributes) aVarE.z0(eVar, 8, LibraryAttributes$$serializer.INSTANCE, libraryAttributes);
                    i11 |= 256;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 9:
                    attributes3 = attributes3;
                    bool = (Boolean) aVarE.z0(eVar, 9, C4965h.f58317a, bool);
                    i11 |= 512;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 10:
                    attributes3 = attributes3;
                    bool2 = (Boolean) aVarE.z0(eVar, 10, C4965h.f58317a, bool2);
                    i11 |= 1024;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 11:
                    attributes3 = attributes3;
                    str3 = (String) aVarE.z0(eVar, 11, o0.f58340a, str3);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 12:
                    attributes3 = attributes3;
                    num = (Integer) aVarE.z0(eVar, 12, J.f58272a, num);
                    i11 |= 4096;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 13:
                    attributes3 = attributes3;
                    str2 = (String) aVarE.z0(eVar, 13, o0.f58340a, str2);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 14:
                    strM = aVarE.M(eVar, 14);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    str5 = str9;
                    break;
                case 15:
                    strM2 = aVarE.M(eVar, 15);
                    i11 |= 32768;
                    str5 = str9;
                    break;
                case 16:
                    str4 = (String) aVarE.z0(eVar, 16, o0.f58340a, str4);
                    i10 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 17:
                    mediaEntity = (MediaEntity) aVarE.z0(eVar, 17, cVarArr[17], mediaEntity);
                    i10 = 131072;
                    i11 |= i10;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        String str11 = str2;
        String str12 = str4;
        MediaEntity mediaEntity2 = mediaEntity;
        aVarE.c(eVar);
        return new Search2Hint(i11, str6, str7, str8, str5, attributes3, map, map2, meta, libraryAttributes, bool, bool2, str3, num, str11, strM, strM2, str12, mediaEntity2, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Search2Hint value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        Search2Hint.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
