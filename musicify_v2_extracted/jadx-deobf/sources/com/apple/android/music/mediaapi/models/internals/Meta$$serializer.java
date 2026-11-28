package com.apple.android.music.mediaapi.models.internals;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/internals/Meta.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Meta;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Meta$$serializer implements InterfaceC18513C<Meta> {
    public static final Meta$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Meta$$serializer meta$$serializer = new Meta$$serializer();
        INSTANCE = meta$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.internals.Meta", meta$$serializer, 25);
        c18540b0.m24721j("editorialCard", true);
        c18540b0.m24721j("reason", true);
        c18540b0.m24721j("subtitle", true);
        c18540b0.m24721j("metrics", true);
        c18540b0.m24721j("views", true);
        c18540b0.m24721j("inflectionPoints", true);
        c18540b0.m24721j("snippets", true);
        c18540b0.m24721j("formerIds", true);
        c18540b0.m24721j("redeliveryId", true);
        c18540b0.m24721j("account", true);
        c18540b0.m24721j("contributors", true);
        c18540b0.m24721j("results", true);
        c18540b0.m24721j("container", true);
        c18540b0.m24721j("role", true);
        c18540b0.m24721j("associations", true);
        c18540b0.m24721j("hasPendingCollaborators", true);
        c18540b0.m24721j("latestYear", true);
        c18540b0.m24721j("isEndOfYear", true);
        c18540b0.m24721j("highlightReel", true);
        c18540b0.m24721j("title", true);
        c18540b0.m24721j("months", true);
        c18540b0.m24721j("comparisonOrder", true);
        c18540b0.m24721j("catalogIds", true);
        c18540b0.m24721j("containers", true);
        c18540b0.m24721j("count", true);
        descriptor = c18540b0;
    }

    private Meta$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = Meta.$childSerializers;
        C18566o0 c18566o0 = C18566o0.f59891a;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(Reason$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b3 = C10375a.m14870b(Subtitle$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b4 = C10375a.m14870b(Metrics$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b5 = C10375a.m14870b(Views$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b6 = C10375a.m14870b(InflectionPoints$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b7 = C10375a.m14870b(interfaceC10091cArr[6]);
        InterfaceC10091c<?> interfaceC10091cM14870b8 = C10375a.m14870b(interfaceC10091cArr[7]);
        InterfaceC10091c<?> interfaceC10091cM14870b9 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b10 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b11 = C10375a.m14870b(Contributors$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b12 = C10375a.m14870b(Results$$serializer.INSTANCE);
        InterfaceC10091c<?> interfaceC10091cM14870b13 = C10375a.m14870b(interfaceC10091cArr[12]);
        InterfaceC10091c<?> interfaceC10091cM14870b14 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b15 = C10375a.m14870b(interfaceC10091cArr[14]);
        C18551h c18551h = C18551h.f59868a;
        InterfaceC10091c<?> interfaceC10091cM14870b16 = C10375a.m14870b(c18551h);
        C18521J c18521j = C18521J.f59822a;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, interfaceC10091cM14870b3, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, interfaceC10091cM14870b9, interfaceC10091cM14870b10, interfaceC10091cM14870b11, interfaceC10091cM14870b12, interfaceC10091cM14870b13, interfaceC10091cM14870b14, interfaceC10091cM14870b15, interfaceC10091cM14870b16, C10375a.m14870b(c18521j), C10375a.m14870b(c18551h), C10375a.m14870b(HighlightReel$$serializer.INSTANCE), C10375a.m14870b(c18566o0), C10375a.m14870b(interfaceC10091cArr[20]), C10375a.m14870b(interfaceC10091cArr[21]), C10375a.m14870b(interfaceC10091cArr[22]), C10375a.m14870b(Containers$$serializer.INSTANCE), C10375a.m14870b(c18521j)};
    }

    @Override // p569bk.InterfaceC10090b
    public final Meta deserialize(InterfaceC18340c decoder) {
        int i10;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = Meta.$childSerializers;
        String[] strArr = null;
        String str = null;
        MediaEntity mediaEntity = null;
        Containers containers = null;
        Integer num = null;
        Map map = null;
        Boolean bool = null;
        Integer num2 = null;
        Boolean bool2 = null;
        HighlightReel highlightReel = null;
        String str2 = null;
        Integer[] numArr = null;
        Comparison[] comparisonArr = null;
        String str3 = null;
        Reason reason = null;
        Subtitle subtitle = null;
        Metrics metrics = null;
        Views views = null;
        InflectionPoints inflectionPoints = null;
        List list = null;
        String[] strArr2 = null;
        String str4 = null;
        String str5 = null;
        Contributors contributors = null;
        Results results = null;
        int i11 = 0;
        boolean z10 = true;
        while (z10) {
            mediaEntity = mediaEntity;
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    Integer[] numArr2 = numArr;
                    List list2 = list;
                    Boolean bool3 = bool;
                    Reason reason2 = reason;
                    Contributors contributors2 = contributors;
                    map = map;
                    i11 = i11;
                    strArr2 = strArr2;
                    inflectionPoints = inflectionPoints;
                    str2 = str2;
                    strArr = strArr;
                    contributors = contributors2;
                    reason = reason2;
                    bool = bool3;
                    list = list2;
                    numArr = numArr2;
                    z10 = false;
                    mediaEntity = mediaEntity;
                    break;
                case 0:
                    List list3 = list;
                    Boolean bool4 = bool;
                    str = str;
                    InflectionPoints inflectionPoints2 = inflectionPoints;
                    strArr2 = strArr2;
                    i11 |= 1;
                    map = map;
                    strArr = strArr;
                    inflectionPoints = inflectionPoints2;
                    str2 = str2;
                    contributors = contributors;
                    reason = reason;
                    bool = bool4;
                    list = list3;
                    numArr = numArr;
                    z10 = z10;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str3);
                    str = str;
                    break;
                case 1:
                    str = str;
                    List list4 = list;
                    Boolean bool5 = bool;
                    Reason reason3 = (Reason) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, Reason$$serializer.INSTANCE, reason);
                    strArr2 = strArr2;
                    i11 |= 2;
                    bool = bool5;
                    strArr = strArr;
                    list = list4;
                    numArr = numArr;
                    z10 = z10;
                    reason = reason3;
                    str = str;
                    break;
                case 2:
                    subtitle = (Subtitle) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, Subtitle$$serializer.INSTANCE, subtitle);
                    i11 |= 4;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 3:
                    metrics = (Metrics) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, Metrics$$serializer.INSTANCE, metrics);
                    i11 |= 8;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 4:
                    views = (Views) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, Views$$serializer.INSTANCE, views);
                    i11 |= 16;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 5:
                    inflectionPoints = (InflectionPoints) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, InflectionPoints$$serializer.INSTANCE, inflectionPoints);
                    i11 |= 32;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 6:
                    list = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, interfaceC10091cArr[6], list);
                    i11 |= 64;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 7:
                    str = str;
                    strArr = strArr;
                    strArr2 = (String[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, interfaceC10091cArr[7], strArr2);
                    i11 |= 128;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 8:
                    str = str;
                    strArr = strArr;
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, C18566o0.f59891a, str4);
                    i11 |= 256;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 9:
                    str = str;
                    strArr = strArr;
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18566o0.f59891a, str5);
                    i11 |= 512;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 10:
                    str = str;
                    strArr = strArr;
                    contributors = (Contributors) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, Contributors$$serializer.INSTANCE, contributors);
                    i11 |= 1024;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 11:
                    str = str;
                    strArr = strArr;
                    results = (Results) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, Results$$serializer.INSTANCE, results);
                    i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 12:
                    strArr = strArr;
                    str = str;
                    mediaEntity = (MediaEntity) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, interfaceC10091cArr[12], mediaEntity);
                    i11 |= 4096;
                    str = str;
                    strArr = strArr;
                    break;
                case 13:
                    strArr = strArr;
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, C18566o0.f59891a, str);
                    i11 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    mediaEntity = mediaEntity;
                    strArr = strArr;
                    break;
                case 14:
                    str = str;
                    map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, interfaceC10091cArr[14], map);
                    i11 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    str = str;
                    break;
                case 15:
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 15, C18551h.f59868a, bool);
                    i10 = 32768;
                    i11 |= i10;
                    str = str;
                    break;
                case 16:
                    num2 = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 16, C18521J.f59822a, num2);
                    i10 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    str = str;
                    break;
                case 17:
                    bool2 = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 17, C18551h.f59868a, bool2);
                    i10 = 131072;
                    i11 |= i10;
                    str = str;
                    break;
                case 18:
                    highlightReel = (HighlightReel) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 18, HighlightReel$$serializer.INSTANCE, highlightReel);
                    i10 = 262144;
                    i11 |= i10;
                    str = str;
                    break;
                case 19:
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 19, C18566o0.f59891a, str2);
                    i10 = 524288;
                    i11 |= i10;
                    str = str;
                    break;
                case 20:
                    numArr = (Integer[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 20, interfaceC10091cArr[20], numArr);
                    i10 = 1048576;
                    i11 |= i10;
                    str = str;
                    break;
                case 21:
                    comparisonArr = (Comparison[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 21, interfaceC10091cArr[21], comparisonArr);
                    i10 = 2097152;
                    i11 |= i10;
                    str = str;
                    break;
                case 22:
                    strArr = (String[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 22, interfaceC10091cArr[22], strArr);
                    i10 = 4194304;
                    i11 |= i10;
                    str = str;
                    break;
                case 23:
                    containers = (Containers) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 23, Containers$$serializer.INSTANCE, containers);
                    i10 = 8388608;
                    i11 |= i10;
                    str = str;
                    break;
                case 24:
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 24, C18521J.f59822a, num);
                    i10 = 16777216;
                    i11 |= i10;
                    str = str;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        MediaEntity mediaEntity2 = mediaEntity;
        String[] strArr3 = strArr;
        Integer[] numArr3 = numArr;
        List list5 = list;
        String[] strArr4 = strArr2;
        int i12 = i11;
        Boolean bool6 = bool;
        Reason reason4 = reason;
        Subtitle subtitle2 = subtitle;
        Contributors contributors3 = contributors;
        String str6 = str2;
        InflectionPoints inflectionPoints3 = inflectionPoints;
        Map map2 = map;
        String str7 = str3;
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new Meta(i12, str7, reason4, subtitle2, metrics, views, inflectionPoints3, list5, strArr4, str4, str5, contributors3, results, mediaEntity2, str, map2, bool6, num2, bool2, highlightReel, str6, numArr3, comparisonArr, strArr3, containers, num, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Meta value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Meta.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
