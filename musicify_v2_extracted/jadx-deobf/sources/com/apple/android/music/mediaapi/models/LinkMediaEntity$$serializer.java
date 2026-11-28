package com.apple.android.music.mediaapi.models;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Attributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/LinkMediaEntity.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/LinkMediaEntity;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/LinkMediaEntity;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/LinkMediaEntity;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class LinkMediaEntity$$serializer implements InterfaceC18513C<LinkMediaEntity> {
    public static final LinkMediaEntity$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        LinkMediaEntity$$serializer linkMediaEntity$$serializer = new LinkMediaEntity$$serializer();
        INSTANCE = linkMediaEntity$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.LinkMediaEntity", linkMediaEntity$$serializer, 14);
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
        c18540b0.m24721j(OfferKt.LINK_OFFER, false);
        descriptor = c18540b0;
    }

    private LinkMediaEntity$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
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
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, interfaceC10091cM14870b3, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, interfaceC10091cM14870b9, C10375a.m14870b(c18551h), C10375a.m14870b(c18551h), C10375a.m14870b(c18566o0), C10375a.m14870b(C18521J.f59822a), Link$$serializer.INSTANCE};
    }

    @Override // p569bk.InterfaceC10090b
    public final LinkMediaEntity deserialize(InterfaceC18340c decoder) {
        String str;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        Boolean bool = null;
        Link link = null;
        Integer num = null;
        Boolean bool2 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Attributes attributes = null;
        Map map = null;
        Map map2 = null;
        Meta meta = null;
        LibraryAttributes libraryAttributes = null;
        String str6 = null;
        int i10 = 0;
        boolean z10 = true;
        while (z10) {
            String str7 = str3;
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    str3 = str7;
                    z10 = false;
                    str4 = str4;
                    link = link;
                    i10 = i10;
                    str2 = str2;
                    break;
                case 0:
                    str = str4;
                    str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str6);
                    i10 |= 1;
                    str3 = str7;
                    str2 = str2;
                    str4 = str;
                    link = link;
                    break;
                case 1:
                    str = str4;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str7);
                    i10 |= 2;
                    str4 = str;
                    link = link;
                    break;
                case 2:
                    link = link;
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str4);
                    i10 |= 4;
                    str3 = str7;
                    link = link;
                    break;
                case 3:
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str5);
                    i10 |= 8;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 4:
                    attributes = (Attributes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, Attributes$$serializer.INSTANCE, attributes);
                    i10 |= 16;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 5:
                    map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, RelationshipMapSerializer.INSTANCE, map);
                    i10 |= 32;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 6:
                    map2 = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, RelationshipMapSerializer.INSTANCE, map2);
                    i10 |= 64;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 7:
                    meta = (Meta) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, Meta$$serializer.INSTANCE, meta);
                    i10 |= 128;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 8:
                    libraryAttributes = (LibraryAttributes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, LibraryAttributes$$serializer.INSTANCE, libraryAttributes);
                    i10 |= 256;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 9:
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18551h.f59868a, bool);
                    i10 |= 512;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 10:
                    bool2 = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, C18551h.f59868a, bool2);
                    i10 |= 1024;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 11:
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, C18566o0.f59891a, str2);
                    i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 12:
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, C18521J.f59822a, num);
                    i10 |= 4096;
                    str3 = str7;
                    str4 = str4;
                    break;
                case 13:
                    link = (Link) interfaceC18338aMo24117e.mo1946i0(interfaceC18177e, 13, Link$$serializer.INSTANCE, link);
                    i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    str3 = str7;
                    str4 = str4;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        String str8 = str2;
        int i11 = i10;
        String str9 = str6;
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new LinkMediaEntity(i11, str9, str3, str4, str5, attributes, map, map2, meta, libraryAttributes, bool, bool2, str8, num, link, null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, LinkMediaEntity value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        LinkMediaEntity.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
