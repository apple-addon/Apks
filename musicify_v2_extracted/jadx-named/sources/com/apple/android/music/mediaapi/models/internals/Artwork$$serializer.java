package com.apple.android.music.mediaapi.models.internals;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/internals/Artwork.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Artwork$$serializer implements InterfaceC18513C<Artwork> {
    public static final Artwork$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Artwork$$serializer artwork$$serializer = new Artwork$$serializer();
        INSTANCE = artwork$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.internals.Artwork", artwork$$serializer, 15);
        c18540b0.m24721j("width", true);
        c18540b0.m24721j("height", true);
        c18540b0.m24721j("url", true);
        c18540b0.m24721j(ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR, true);
        c18540b0.m24721j("textColor1", true);
        c18540b0.m24721j("textColor2", true);
        c18540b0.m24721j("textColor3", true);
        c18540b0.m24721j("textColor4", true);
        c18540b0.m24721j("imageTraits", true);
        c18540b0.m24721j("textGradient", true);
        c18540b0.m24721j(Display.DECORATION_GRADIENT, true);
        c18540b0.m24721j("darkFlavor", true);
        c18540b0.m24721j("lightFlavor", true);
        c18540b0.m24721j("hasP3", true);
        c18540b0.m24721j("recommendedCropCodes", true);
        descriptor = c18540b0;
    }

    private Artwork$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = Artwork.$childSerializers;
        C18521J c18521j = C18521J.f59822a;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(c18521j);
        InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(c18521j);
        C18566o0 c18566o0 = C18566o0.f59891a;
        InterfaceC10091c<?> interfaceC10091cM14870b3 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b4 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b5 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b6 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b7 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b8 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b9 = C10375a.m14870b(interfaceC10091cArr[8]);
        InterfaceC10091c<?> interfaceC10091cM14870b10 = C10375a.m14870b(interfaceC10091cArr[9]);
        InterfaceC10091c<?> interfaceC10091cM14870b11 = C10375a.m14870b(Gradient$$serializer.INSTANCE);
        Artwork$$serializer artwork$$serializer = INSTANCE;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, interfaceC10091cM14870b3, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, interfaceC10091cM14870b9, interfaceC10091cM14870b10, interfaceC10091cM14870b11, C10375a.m14870b(artwork$$serializer), C10375a.m14870b(artwork$$serializer), C10375a.m14870b(C18551h.f59868a), C10375a.m14870b(interfaceC10091cArr[14])};
    }

    @Override // p569bk.InterfaceC10090b
    public final Artwork deserialize(InterfaceC18340c decoder) {
        Integer num;
        String str;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = Artwork.$childSerializers;
        String[] strArr = null;
        Boolean bool = null;
        Artwork artwork = null;
        Artwork artwork2 = null;
        String[] strArr2 = null;
        Gradient gradient = null;
        String[] strArr3 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Integer num2 = null;
        Integer num3 = null;
        int i10 = 0;
        boolean z10 = true;
        while (z10) {
            String str8 = str2;
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    num = num2;
                    str2 = str8;
                    bool = bool;
                    i10 = i10;
                    gradient = gradient;
                    z10 = false;
                    str3 = str3;
                    num2 = num;
                    strArr3 = strArr3;
                    break;
                case 0:
                    boolean z11 = z10;
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18521J.f59822a, num2);
                    i10 |= 1;
                    gradient = gradient;
                    z10 = z11;
                    num3 = num3;
                    str2 = str8;
                    str3 = str3;
                    bool = bool;
                    num2 = num;
                    strArr3 = strArr3;
                    break;
                case 1:
                    str = str3;
                    boolean z12 = z10;
                    Gradient gradient2 = gradient;
                    i10 |= 2;
                    gradient = gradient2;
                    z10 = z12;
                    num3 = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18521J.f59822a, num3);
                    str2 = str8;
                    str3 = str;
                    bool = bool;
                    break;
                case 2:
                    str = str3;
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str8);
                    i10 |= 4;
                    str3 = str;
                    bool = bool;
                    break;
                case 3:
                    bool = bool;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str3);
                    i10 |= 8;
                    str2 = str8;
                    bool = bool;
                    break;
                case 4:
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str4);
                    i10 |= 16;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 5:
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18566o0.f59891a, str5);
                    i10 |= 32;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 6:
                    str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18566o0.f59891a, str6);
                    i10 |= 64;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 7:
                    str7 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, C18566o0.f59891a, str7);
                    i10 |= 128;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 8:
                    strArr = (String[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, interfaceC10091cArr[8], strArr);
                    i10 |= 256;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 9:
                    strArr2 = (String[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, interfaceC10091cArr[9], strArr2);
                    i10 |= 512;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 10:
                    gradient = (Gradient) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, Gradient$$serializer.INSTANCE, gradient);
                    i10 |= 1024;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 11:
                    artwork2 = (Artwork) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, INSTANCE, artwork2);
                    i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 12:
                    artwork = (Artwork) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, INSTANCE, artwork);
                    i10 |= 4096;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 13:
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, C18551h.f59868a, bool);
                    i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 14:
                    strArr3 = (String[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, interfaceC10091cArr[14], strArr3);
                    i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    str2 = str8;
                    str3 = str3;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        Gradient gradient3 = gradient;
        String[] strArr4 = strArr3;
        int i11 = i10;
        Integer num4 = num2;
        Integer num5 = num3;
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new Artwork(i11, num4, num5, str2, str3, str4, str5, str6, str7, strArr, strArr2, gradient3, artwork2, artwork, bool, strArr4, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Artwork value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Artwork.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
