package com.apple.android.music.mediaapi.models.internals;

import ek.b;
import ek.d;
import fk.B;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.S;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Offer.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Offer;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Offer$$serializer implements C<Offer> {
    public static final Offer$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Offer$$serializer offer$$serializer = new Offer$$serializer();
        INSTANCE = offer$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.internals.Offer", offer$$serializer, 23);
        c4958b0.j("id", true);
        c4958b0.j("buyParams", true);
        c4958b0.j("type", true);
        c4958b0.j("title", true);
        c4958b0.j("kind", true);
        c4958b0.j("price", true);
        c4958b0.j("priceFormatted", true);
        c4958b0.j("callToActionLabel", true);
        c4958b0.j("url", true);
        c4958b0.j("period", true);
        c4958b0.j("isFamily", true);
        c4958b0.j("isStudent", true);
        c4958b0.j("serviceTypes", true);
        c4958b0.j("durationInMilliseconds", true);
        c4958b0.j("productCode", true);
        c4958b0.j("metrics", true);
        c4958b0.j("isYearly", true);
        c4958b0.j("introOfferPrice", true);
        c4958b0.j("priceForDisplay", true);
        c4958b0.j("freeTrialPeriod", true);
        c4958b0.j("introOfferPriceForDisplay", true);
        c4958b0.j("introOfferPeriod", true);
        c4958b0.j("renewalPeriod", true);
        descriptor = c4958b0;
    }

    private Offer$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = Offer.$childSerializers;
        o0 o0Var = o0.f58340a;
        c<?> cVarB = a.b(o0Var);
        c<?> cVarB2 = a.b(o0Var);
        c<?> cVarB3 = a.b(o0Var);
        c<?> cVarB4 = a.b(o0Var);
        c<?> cVarB5 = a.b(o0Var);
        B b10 = B.f58260a;
        c<?> cVarB6 = a.b(b10);
        c<?> cVarB7 = a.b(o0Var);
        c<?> cVarB8 = a.b(o0Var);
        c<?> cVarB9 = a.b(o0Var);
        c<?> cVarB10 = a.b(o0Var);
        C4965h c4965h = C4965h.f58317a;
        return new c[]{cVarB, cVarB2, cVarB3, cVarB4, cVarB5, cVarB6, cVarB7, cVarB8, cVarB9, cVarB10, a.b(c4965h), a.b(c4965h), a.b(cVarArr[12]), a.b(S.f58280a), a.b(o0Var), a.b(Metrics$$serializer.INSTANCE), a.b(c4965h), a.b(b10), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var)};
    }

    @Override // p044bk.b
    public final Offer deserialize(ek.c decoder) {
        int i10;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = Offer.$childSerializers;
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
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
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
                    String str18 = (String) aVarE.z0(eVar, 0, o0.f58340a, str7);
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
                    str8 = (String) aVarE.z0(eVar, 1, o0.f58340a, str8);
                    str12 = str12;
                    str5 = str5;
                    bool = bool;
                    break;
                case 2:
                    str9 = (String) aVarE.z0(eVar, 2, o0.f58340a, str9);
                    i11 |= 4;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 3:
                    str10 = (String) aVarE.z0(eVar, 3, o0.f58340a, str10);
                    i11 |= 8;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 4:
                    str11 = (String) aVarE.z0(eVar, 4, o0.f58340a, str11);
                    i11 |= 16;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 5:
                    f11 = (Float) aVarE.z0(eVar, 5, B.f58260a, f11);
                    i11 |= 32;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 6:
                    str12 = (String) aVarE.z0(eVar, 6, o0.f58340a, str12);
                    i11 |= 64;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 7:
                    str13 = (String) aVarE.z0(eVar, 7, o0.f58340a, str13);
                    i11 |= 128;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 8:
                    str14 = (String) aVarE.z0(eVar, 8, o0.f58340a, str14);
                    i11 |= 256;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 9:
                    str15 = (String) aVarE.z0(eVar, 9, o0.f58340a, str15);
                    i11 |= 512;
                    bool2 = bool4;
                    bool = bool;
                    l = l;
                    break;
                case 10:
                    l = l;
                    bool = bool;
                    bool2 = (Boolean) aVarE.z0(eVar, 10, C4965h.f58317a, bool4);
                    i11 |= 1024;
                    bool = bool;
                    l = l;
                    break;
                case 11:
                    l = l;
                    bool = (Boolean) aVarE.z0(eVar, 11, C4965h.f58317a, bool);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    bool2 = bool4;
                    l = l;
                    break;
                case 12:
                    bool = bool;
                    strArr = (String[]) aVarE.z0(eVar, 12, cVarArr[12], strArr);
                    i11 |= 4096;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 13:
                    bool = bool;
                    l = (Long) aVarE.z0(eVar, 13, S.f58280a, l);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 14:
                    bool = bool;
                    str2 = (String) aVarE.z0(eVar, 14, o0.f58340a, str2);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 15:
                    metrics = (Metrics) aVarE.z0(eVar, 15, Metrics$$serializer.INSTANCE, metrics);
                    i10 = 32768;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 16:
                    bool3 = (Boolean) aVarE.z0(eVar, 16, C4965h.f58317a, bool3);
                    i10 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 17:
                    f10 = (Float) aVarE.z0(eVar, 17, B.f58260a, f10);
                    i10 = 131072;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 18:
                    str3 = (String) aVarE.z0(eVar, 18, o0.f58340a, str3);
                    i10 = 262144;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 19:
                    str4 = (String) aVarE.z0(eVar, 19, o0.f58340a, str4);
                    i10 = 524288;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 20:
                    str5 = (String) aVarE.z0(eVar, 20, o0.f58340a, str5);
                    i10 = 1048576;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 21:
                    str6 = (String) aVarE.z0(eVar, 21, o0.f58340a, str6);
                    i10 = 2097152;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                case 22:
                    str = (String) aVarE.z0(eVar, 22, o0.f58340a, str);
                    i10 = 4194304;
                    i11 |= i10;
                    bool2 = bool4;
                    bool = bool;
                    break;
                default:
                    throw new k(iV0);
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
        aVarE.c(eVar);
        return new Offer(i11, str7, str23, str21, str10, str11, f14, str22, str13, str14, str15, bool6, bool5, strArr, l10, str19, metrics2, bool3, f10, str3, str4, str20, str6, str, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Offer value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        Offer.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
