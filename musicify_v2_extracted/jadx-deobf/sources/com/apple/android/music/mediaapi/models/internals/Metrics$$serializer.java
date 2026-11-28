package com.apple.android.music.mediaapi.models.internals;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18529S;
import fk.C18540b0;
import fk.C18542c0;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/internals/Metrics.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Metrics;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Metrics$$serializer implements InterfaceC18513C<Metrics> {
    public static final Metrics$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Metrics$$serializer metrics$$serializer = new Metrics$$serializer();
        INSTANCE = metrics$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.internals.Metrics", metrics$$serializer, 27);
        c18540b0.m24721j("reco_additionalData", true);
        c18540b0.m24721j("Platform", true);
        c18540b0.m24721j("reco_eligible", true);
        c18540b0.m24721j("reco_id", true);
        c18540b0.m24721j("reco_algoId", true);
        c18540b0.m24721j("reco_timeStamp", true);
        c18540b0.m24721j("moduleType", true);
        c18540b0.m24721j("dataSetId", true);
        c18540b0.m24721j("targetId", true);
        c18540b0.m24721j("marketing.marketingItemId", true);
        c18540b0.m24721j("marketing.messageId", true);
        c18540b0.m24721j("offerDecisionId", true);
        c18540b0.m24721j("marketing.notificationId", true);
        c18540b0.m24721j("marketing.itemId", true);
        c18540b0.m24721j("eligibilityType", true);
        c18540b0.m24721j("placementType", true);
        c18540b0.m24721j("placement", true);
        c18540b0.m24721j("channelPartner", true);
        c18540b0.m24721j("idType", true);
        c18540b0.m24721j("location.0.id", true);
        c18540b0.m24721j("location.0.name", true);
        c18540b0.m24721j("offerType", true);
        c18540b0.m24721j("location.0.idType", true);
        c18540b0.m24721j("name", true);
        c18540b0.m24721j("offerTrialPeriod", true);
        c18540b0.m24721j("id", true);
        c18540b0.m24721j("adamId", true);
        descriptor = c18540b0;
    }

    private Metrics$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(C18529S.f59830a), C10375a.m14870b(C18521J.f59822a), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
    }

    @Override // p569bk.InterfaceC10090b
    public final Metrics deserialize(InterfaceC18340c decoder) {
        int i10;
        int i11;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        String str17 = null;
        String str18 = null;
        Long l = null;
        Integer num = null;
        String str19 = null;
        String str20 = null;
        String str21 = null;
        String str22 = null;
        String str23 = null;
        String str24 = null;
        String str25 = null;
        int i12 = 0;
        boolean z10 = true;
        while (z10) {
            int i13 = i12;
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    String str26 = str14;
                    String str27 = str16;
                    String str28 = str23;
                    z10 = false;
                    str6 = str6;
                    str5 = str5;
                    num = num;
                    str11 = str11;
                    str23 = str28;
                    str16 = str27;
                    str14 = str26;
                    i12 = i13;
                    str19 = str19;
                    str = str;
                    break;
                case 0:
                    String str29 = str16;
                    String str30 = str23;
                    i11 = i13 | 1;
                    str19 = str19;
                    str6 = str6;
                    str = str;
                    str5 = str5;
                    num = num;
                    str11 = str11;
                    str23 = str30;
                    str16 = str29;
                    str14 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str14);
                    i12 = i11;
                    str2 = str2;
                    break;
                case 1:
                    String str31 = str16;
                    String str32 = str23;
                    String str33 = str11;
                    str15 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str15);
                    i11 = i13 | 2;
                    str19 = str19;
                    str6 = str6;
                    str = str;
                    str5 = str5;
                    num = num;
                    str11 = str33;
                    str23 = str32;
                    str16 = str31;
                    i12 = i11;
                    str2 = str2;
                    break;
                case 2:
                    str16 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str16);
                    i12 = i13 | 4;
                    str19 = str19;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 3:
                    str17 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str17);
                    i12 = i13 | 8;
                    str19 = str19;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 4:
                    str18 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str18);
                    i12 = i13 | 16;
                    str19 = str19;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 5:
                    l = (Long) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18529S.f59830a, l);
                    i12 = i13 | 32;
                    str19 = str19;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 6:
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18521J.f59822a, num);
                    i12 = i13 | 64;
                    str19 = str19;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 7:
                    str2 = str2;
                    str5 = str5;
                    str = str;
                    str19 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, C18566o0.f59891a, str19);
                    i12 = i13 | 128;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 8:
                    str2 = str2;
                    str5 = str5;
                    str = str;
                    str20 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, C18566o0.f59891a, str20);
                    i12 = i13 | 256;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 9:
                    str2 = str2;
                    str5 = str5;
                    str = str;
                    str21 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18566o0.f59891a, str21);
                    i12 = i13 | 512;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 10:
                    str2 = str2;
                    str5 = str5;
                    str = str;
                    str22 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, C18566o0.f59891a, str22);
                    i12 = i13 | 1024;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 11:
                    str2 = str2;
                    str5 = str5;
                    str = str;
                    str23 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, C18566o0.f59891a, str23);
                    i12 = i13 | C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 12:
                    str2 = str2;
                    str5 = str5;
                    str = str;
                    str24 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, C18566o0.f59891a, str24);
                    i12 = i13 | 4096;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 13:
                    str2 = str2;
                    str5 = str5;
                    str = str;
                    str25 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, C18566o0.f59891a, str25);
                    i12 = i13 | C16311C.ROLE_FLAG_EASY_TO_READ;
                    str = str;
                    str5 = str5;
                    str2 = str2;
                    break;
                case 14:
                    str2 = str2;
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, C18566o0.f59891a, str5);
                    i12 = i13 | C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    str2 = str2;
                    break;
                case 15:
                    str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 15, C18566o0.f59891a, str6);
                    i10 = 32768;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 16:
                    str7 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 16, C18566o0.f59891a, str7);
                    i10 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 17:
                    str8 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 17, C18566o0.f59891a, str8);
                    i10 = 131072;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 18:
                    str9 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 18, C18566o0.f59891a, str9);
                    i10 = 262144;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 19:
                    str10 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 19, C18566o0.f59891a, str10);
                    i10 = 524288;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 20:
                    str11 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 20, C18566o0.f59891a, str11);
                    i10 = 1048576;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 21:
                    str12 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 21, C18566o0.f59891a, str12);
                    i10 = 2097152;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 22:
                    str13 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 22, C18566o0.f59891a, str13);
                    i10 = 4194304;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 23:
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 23, C18566o0.f59891a, str);
                    i10 = 8388608;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 24:
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 24, C18566o0.f59891a, str3);
                    i10 = 16777216;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 25:
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 25, C18566o0.f59891a, str4);
                    i10 = 33554432;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                case 26:
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 26, C18566o0.f59891a, str2);
                    i10 = 67108864;
                    i12 = i13 | i10;
                    str5 = str5;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        String str34 = str;
        String str35 = str5;
        String str36 = str19;
        int i14 = i12;
        String str37 = str14;
        String str38 = str16;
        String str39 = str23;
        String str40 = str11;
        Integer num2 = num;
        String str41 = str6;
        String str42 = str15;
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        String str43 = str13;
        return new Metrics(i14, str37, str42, str38, str17, str18, l, num2, str36, str20, str21, str22, str39, str24, str25, str35, str41, str7, str8, str9, str10, str40, str12, str43, str34, str3, str4, str2, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Metrics value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Metrics.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
