package com.apple.android.music.mediaapi.models.internals;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18511B;
import fk.C18529S;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/internals/Offer.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Offer;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Offer$$serializer implements InterfaceC18513C<Offer> {
    public static final Offer$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Offer$$serializer offer$$serializer = new Offer$$serializer();
        INSTANCE = offer$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.internals.Offer", offer$$serializer, 23);
        c18540b0.m24721j("id", true);
        c18540b0.m24721j("buyParams", true);
        c18540b0.m24721j("type", true);
        c18540b0.m24721j("title", true);
        c18540b0.m24721j("kind", true);
        c18540b0.m24721j("price", true);
        c18540b0.m24721j("priceFormatted", true);
        c18540b0.m24721j("callToActionLabel", true);
        c18540b0.m24721j("url", true);
        c18540b0.m24721j("period", true);
        c18540b0.m24721j("isFamily", true);
        c18540b0.m24721j("isStudent", true);
        c18540b0.m24721j("serviceTypes", true);
        c18540b0.m24721j("durationInMilliseconds", true);
        c18540b0.m24721j("productCode", true);
        c18540b0.m24721j("metrics", true);
        c18540b0.m24721j("isYearly", true);
        c18540b0.m24721j("introOfferPrice", true);
        c18540b0.m24721j("priceForDisplay", true);
        c18540b0.m24721j("freeTrialPeriod", true);
        c18540b0.m24721j("introOfferPriceForDisplay", true);
        c18540b0.m24721j("introOfferPeriod", true);
        c18540b0.m24721j("renewalPeriod", true);
        descriptor = c18540b0;
    }

    private Offer$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = Offer.$childSerializers;
        C18566o0 c18566o0 = C18566o0.f59891a;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b3 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b4 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b5 = C10375a.m14870b(c18566o0);
        C18511B c18511b = C18511B.f59810a;
        InterfaceC10091c<?> interfaceC10091cM14870b6 = C10375a.m14870b(c18511b);
        InterfaceC10091c<?> interfaceC10091cM14870b7 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b8 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b9 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b10 = C10375a.m14870b(c18566o0);
        C18551h c18551h = C18551h.f59868a;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, interfaceC10091cM14870b3, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, interfaceC10091cM14870b9, interfaceC10091cM14870b10, C10375a.m14870b(c18551h), C10375a.m14870b(c18551h), C10375a.m14870b(interfaceC10091cArr[12]), C10375a.m14870b(C18529S.f59830a), C10375a.m14870b(c18566o0), C10375a.m14870b(Metrics$$serializer.INSTANCE), C10375a.m14870b(c18551h), C10375a.m14870b(c18511b), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
    }

    @Override // p569bk.InterfaceC10090b
    public final Offer deserialize(InterfaceC18340c decoder) {
        int i10;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = Offer.$childSerializers;
        String str = null;
        Long l = null;
        String[] strArr = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str2 = null;
        Metrics metrics = null;
        Boolean bool3 = null;
        Float f10 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        Float f11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        int i11 = 0;
        boolean z10 = true;
        while (z10) {
            Boolean bool4 = bool2;
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    Float f12 = f11;
                    String str16 = str2;
                    str7 = str7;
                    str2 = str16;
                    f11 = f12;
                    str4 = str4;
                    str15 = str15;
                    z10 = false;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    str8 = str8;
                    metrics = metrics;
                    str12 = str12;
                    str5 = str5;
                    break;
                case 0:
                    bool = bool;
                    Float f13 = f11;
                    String str17 = str2;
                    String str18 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str7);
                    i11 |= 1;
                    bool2 = bool4;
                    str2 = str17;
                    l = l;
                    str8 = str8;
                    f11 = f13;
                    metrics = metrics;
                    str4 = str4;
                    str12 = str12;
                    str15 = str15;
                    str5 = str5;
                    str7 = str18;
                    bool = bool;
                    break;
                case 1:
                    bool = bool;
                    i11 |= 2;
                    bool2 = bool4;
                    metrics = metrics;
                    l = l;
                    str8 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str8);
                    str12 = str12;
                    str5 = str5;
                    bool = bool;
                    break;
                case 2:
                    str9 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str9);
                    i11 |= 4;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 3:
                    str10 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str10);
                    i11 |= 8;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 4:
                    str11 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str11);
                    i11 |= 16;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 5:
                    f11 = (Float) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18511B.f59810a, f11);
                    i11 |= 32;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 6:
                    str12 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18566o0.f59891a, str12);
                    i11 |= 64;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 7:
                    str13 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, C18566o0.f59891a, str13);
                    i11 |= 128;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 8:
                    str14 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, C18566o0.f59891a, str14);
                    i11 |= 256;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 9:
                    str15 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18566o0.f59891a, str15);
                    i11 |= 512;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 10:
                    l = l;
                    bool = bool;
                    bool2 = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, C18551h.f59868a, bool4);
                    i11 |= 1024;
                    bool = bool;
                    l = l;
                    break;
                case 11:
                    l = l;
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, C18551h.f59868a, bool);
                    i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    bool2 = bool4;
                    l = l;
                    break;
                case 12:
                    bool = bool;
                    strArr = (String[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, interfaceC10091cArr[12], strArr);
                    i11 |= 4096;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 13:
                    bool = bool;
                    l = (Long) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, C18529S.f59830a, l);
                    i11 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 14:
                    bool = bool;
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, C18566o0.f59891a, str2);
                    i11 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 15:
                    metrics = (Metrics) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 15, Metrics$$serializer.INSTANCE, metrics);
                    i10 = 32768;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 16:
                    bool3 = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 16, C18551h.f59868a, bool3);
                    i10 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 17:
                    f10 = (Float) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 17, C18511B.f59810a, f10);
                    i10 = 131072;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 18:
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 18, C18566o0.f59891a, str3);
                    i10 = 262144;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 19:
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 19, C18566o0.f59891a, str4);
                    i10 = 524288;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 20:
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 20, C18566o0.f59891a, str5);
                    i10 = 1048576;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 21:
                    str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 21, C18566o0.f59891a, str6);
                    i10 = 2097152;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 22:
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 22, C18566o0.f59891a, str);
                    i10 = 4194304;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        Float f14 = f11;
        String str19 = str2;
        Long l10 = l;
        Boolean bool5 = bool;
        String str20 = str5;
        String str21 = str9;
        String str22 = str12;
        Metrics metrics2 = metrics;
        String str23 = str8;
        Boolean bool6 = bool2;
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new Offer(i11, str7, str23, str21, str10, str11, f14, str22, str13, str14, str15, bool6, bool5, strArr, l10, str19, metrics2, bool3, f10, str3, str4, str20, str6, str, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Offer value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Offer.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
