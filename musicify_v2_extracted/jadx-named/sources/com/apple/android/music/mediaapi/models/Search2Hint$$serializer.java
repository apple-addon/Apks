package com.apple.android.music.mediaapi.models;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Attributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/Search2Hint.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/Search2Hint;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/Search2Hint;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/Search2Hint;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Search2Hint$$serializer implements InterfaceC18513C<Search2Hint> {
    public static final Search2Hint$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Search2Hint$$serializer search2Hint$$serializer = new Search2Hint$$serializer();
        INSTANCE = search2Hint$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.Search2Hint", search2Hint$$serializer, 18);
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
        c18540b0.m24721j("term", true);
        c18540b0.m24721j("searchTerm", true);
        c18540b0.m24721j("displayTerm", true);
        c18540b0.m24721j("source", true);
        c18540b0.m24721j(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, true);
        descriptor = c18540b0;
    }

    private Search2Hint$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = Search2Hint.$childSerializers;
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
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, interfaceC10091cM14870b3, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, interfaceC10091cM14870b9, C10375a.m14870b(c18551h), C10375a.m14870b(c18551h), C10375a.m14870b(c18566o0), C10375a.m14870b(C18521J.f59822a), C10375a.m14870b(c18566o0), c18566o0, c18566o0, C10375a.m14870b(c18566o0), C10375a.m14870b(interfaceC10091cArr[17])};
    }

    @Override // p569bk.InterfaceC10090b
    public final Search2Hint deserialize(InterfaceC18340c decoder) {
        int i10;
        String str;
        Attributes attributes;
        Attributes attributes2;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = Search2Hint.$childSerializers;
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
        String strMo1931M = null;
        String strMo1931M2 = null;
        int i11 = 0;
        boolean z10 = true;
        while (z10) {
            String str9 = str5;
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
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
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str10);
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
                    str7 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str7);
                    mediaEntity = mediaEntity;
                    break;
                case 2:
                    attributes2 = attributes3;
                    str8 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str8);
                    i11 |= 4;
                    str5 = str9;
                    attributes3 = attributes2;
                    str2 = str2;
                    break;
                case 3:
                    attributes2 = attributes3;
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str9);
                    i11 |= 8;
                    attributes3 = attributes2;
                    str2 = str2;
                    break;
                case 4:
                    str2 = str2;
                    attributes3 = (Attributes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, Attributes$$serializer.INSTANCE, attributes3);
                    i11 |= 16;
                    str5 = str9;
                    str2 = str2;
                    break;
                case 5:
                    attributes3 = attributes3;
                    map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, RelationshipMapSerializer.INSTANCE, map);
                    i11 |= 32;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 6:
                    attributes3 = attributes3;
                    map2 = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, RelationshipMapSerializer.INSTANCE, map2);
                    i11 |= 64;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 7:
                    attributes3 = attributes3;
                    meta = (Meta) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, Meta$$serializer.INSTANCE, meta);
                    i11 |= 128;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 8:
                    attributes3 = attributes3;
                    libraryAttributes = (LibraryAttributes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, LibraryAttributes$$serializer.INSTANCE, libraryAttributes);
                    i11 |= 256;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 9:
                    attributes3 = attributes3;
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18551h.f59868a, bool);
                    i11 |= 512;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 10:
                    attributes3 = attributes3;
                    bool2 = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, C18551h.f59868a, bool2);
                    i11 |= 1024;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 11:
                    attributes3 = attributes3;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, C18566o0.f59891a, str3);
                    i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 12:
                    attributes3 = attributes3;
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, C18521J.f59822a, num);
                    i11 |= 4096;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 13:
                    attributes3 = attributes3;
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, C18566o0.f59891a, str2);
                    i11 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 14:
                    strMo1931M = interfaceC18338aMo24117e.mo1931M(interfaceC18177e, 14);
                    i11 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    str5 = str9;
                    break;
                case 15:
                    strMo1931M2 = interfaceC18338aMo24117e.mo1931M(interfaceC18177e, 15);
                    i11 |= 32768;
                    str5 = str9;
                    break;
                case 16:
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 16, C18566o0.f59891a, str4);
                    i10 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                case 17:
                    mediaEntity = (MediaEntity) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 17, interfaceC10091cArr[17], mediaEntity);
                    i10 = 131072;
                    i11 |= i10;
                    str5 = str9;
                    attributes3 = attributes3;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        String str11 = str2;
        String str12 = str4;
        MediaEntity mediaEntity2 = mediaEntity;
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new Search2Hint(i11, str6, str7, str8, str5, attributes3, map, map2, meta, libraryAttributes, bool, bool2, str3, num, str11, strMo1931M, strMo1931M2, str12, mediaEntity2, null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Search2Hint value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Search2Hint.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
