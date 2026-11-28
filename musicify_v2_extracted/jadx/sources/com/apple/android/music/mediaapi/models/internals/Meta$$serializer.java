package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.mediaapi.models.MediaEntity;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.J;
import fk.k0;
import fk.o0;
import java.util.List;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Meta.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Meta;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Meta$$serializer implements C<Meta> {
    public static final Meta$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Meta$$serializer meta$$serializer = new Meta$$serializer();
        INSTANCE = meta$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.internals.Meta", meta$$serializer, 25);
        c4958b0.j("editorialCard", true);
        c4958b0.j("reason", true);
        c4958b0.j("subtitle", true);
        c4958b0.j("metrics", true);
        c4958b0.j("views", true);
        c4958b0.j("inflectionPoints", true);
        c4958b0.j("snippets", true);
        c4958b0.j("formerIds", true);
        c4958b0.j("redeliveryId", true);
        c4958b0.j("account", true);
        c4958b0.j("contributors", true);
        c4958b0.j("results", true);
        c4958b0.j("container", true);
        c4958b0.j("role", true);
        c4958b0.j("associations", true);
        c4958b0.j("hasPendingCollaborators", true);
        c4958b0.j("latestYear", true);
        c4958b0.j("isEndOfYear", true);
        c4958b0.j("highlightReel", true);
        c4958b0.j("title", true);
        c4958b0.j("months", true);
        c4958b0.j("comparisonOrder", true);
        c4958b0.j("catalogIds", true);
        c4958b0.j("containers", true);
        c4958b0.j("count", true);
        descriptor = c4958b0;
    }

    private Meta$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = Meta.$childSerializers;
        o0 o0Var = o0.f58340a;
        c<?> cVarB = a.b(o0Var);
        c<?> cVarB2 = a.b(Reason$$serializer.INSTANCE);
        c<?> cVarB3 = a.b(Subtitle$$serializer.INSTANCE);
        c<?> cVarB4 = a.b(Metrics$$serializer.INSTANCE);
        c<?> cVarB5 = a.b(Views$$serializer.INSTANCE);
        c<?> cVarB6 = a.b(InflectionPoints$$serializer.INSTANCE);
        c<?> cVarB7 = a.b(cVarArr[6]);
        c<?> cVarB8 = a.b(cVarArr[7]);
        c<?> cVarB9 = a.b(o0Var);
        c<?> cVarB10 = a.b(o0Var);
        c<?> cVarB11 = a.b(Contributors$$serializer.INSTANCE);
        c<?> cVarB12 = a.b(Results$$serializer.INSTANCE);
        c<?> cVarB13 = a.b(cVarArr[12]);
        c<?> cVarB14 = a.b(o0Var);
        c<?> cVarB15 = a.b(cVarArr[14]);
        C4965h c4965h = C4965h.f58317a;
        c<?> cVarB16 = a.b(c4965h);
        J j10 = J.f58272a;
        return new c[]{cVarB, cVarB2, cVarB3, cVarB4, cVarB5, cVarB6, cVarB7, cVarB8, cVarB9, cVarB10, cVarB11, cVarB12, cVarB13, cVarB14, cVarB15, cVarB16, a.b(j10), a.b(c4965h), a.b(HighlightReel$$serializer.INSTANCE), a.b(o0Var), a.b(cVarArr[20]), a.b(cVarArr[21]), a.b(cVarArr[22]), a.b(Containers$$serializer.INSTANCE), a.b(j10)};
    }

    @Override // p044bk.b
    public final Meta deserialize(ek.c decoder) {
        int i10;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = Meta.$childSerializers;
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
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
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
                    str3 = (String) aVarE.z0(eVar, 0, o0.f58340a, str3);
                    str = str;
                    break;
                case 1:
                    str = str;
                    List list4 = list;
                    Boolean bool5 = bool;
                    Reason reason3 = (Reason) aVarE.z0(eVar, 1, Reason$$serializer.INSTANCE, reason);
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
                    subtitle = (Subtitle) aVarE.z0(eVar, 2, Subtitle$$serializer.INSTANCE, subtitle);
                    i11 |= 4;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 3:
                    metrics = (Metrics) aVarE.z0(eVar, 3, Metrics$$serializer.INSTANCE, metrics);
                    i11 |= 8;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 4:
                    views = (Views) aVarE.z0(eVar, 4, Views$$serializer.INSTANCE, views);
                    i11 |= 16;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 5:
                    inflectionPoints = (InflectionPoints) aVarE.z0(eVar, 5, InflectionPoints$$serializer.INSTANCE, inflectionPoints);
                    i11 |= 32;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 6:
                    list = (List) aVarE.z0(eVar, 6, cVarArr[6], list);
                    i11 |= 64;
                    strArr2 = strArr2;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 7:
                    str = str;
                    strArr = strArr;
                    strArr2 = (String[]) aVarE.z0(eVar, 7, cVarArr[7], strArr2);
                    i11 |= 128;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 8:
                    str = str;
                    strArr = strArr;
                    str4 = (String) aVarE.z0(eVar, 8, o0.f58340a, str4);
                    i11 |= 256;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 9:
                    str = str;
                    strArr = strArr;
                    str5 = (String) aVarE.z0(eVar, 9, o0.f58340a, str5);
                    i11 |= 512;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 10:
                    str = str;
                    strArr = strArr;
                    contributors = (Contributors) aVarE.z0(eVar, 10, Contributors$$serializer.INSTANCE, contributors);
                    i11 |= 1024;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 11:
                    str = str;
                    strArr = strArr;
                    results = (Results) aVarE.z0(eVar, 11, Results$$serializer.INSTANCE, results);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    mediaEntity = mediaEntity;
                    str = str;
                    strArr = strArr;
                    break;
                case 12:
                    strArr = strArr;
                    str = str;
                    mediaEntity = (MediaEntity) aVarE.z0(eVar, 12, cVarArr[12], mediaEntity);
                    i11 |= 4096;
                    str = str;
                    strArr = strArr;
                    break;
                case 13:
                    strArr = strArr;
                    str = (String) aVarE.z0(eVar, 13, o0.f58340a, str);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    mediaEntity = mediaEntity;
                    strArr = strArr;
                    break;
                case 14:
                    str = str;
                    map = (Map) aVarE.z0(eVar, 14, cVarArr[14], map);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    str = str;
                    break;
                case 15:
                    bool = (Boolean) aVarE.z0(eVar, 15, C4965h.f58317a, bool);
                    i10 = 32768;
                    i11 |= i10;
                    str = str;
                    break;
                case 16:
                    num2 = (Integer) aVarE.z0(eVar, 16, J.f58272a, num2);
                    i10 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i11 |= i10;
                    str = str;
                    break;
                case 17:
                    bool2 = (Boolean) aVarE.z0(eVar, 17, C4965h.f58317a, bool2);
                    i10 = 131072;
                    i11 |= i10;
                    str = str;
                    break;
                case 18:
                    highlightReel = (HighlightReel) aVarE.z0(eVar, 18, HighlightReel$$serializer.INSTANCE, highlightReel);
                    i10 = 262144;
                    i11 |= i10;
                    str = str;
                    break;
                case 19:
                    str2 = (String) aVarE.z0(eVar, 19, o0.f58340a, str2);
                    i10 = 524288;
                    i11 |= i10;
                    str = str;
                    break;
                case 20:
                    numArr = (Integer[]) aVarE.z0(eVar, 20, cVarArr[20], numArr);
                    i10 = 1048576;
                    i11 |= i10;
                    str = str;
                    break;
                case 21:
                    comparisonArr = (Comparison[]) aVarE.z0(eVar, 21, cVarArr[21], comparisonArr);
                    i10 = 2097152;
                    i11 |= i10;
                    str = str;
                    break;
                case 22:
                    strArr = (String[]) aVarE.z0(eVar, 22, cVarArr[22], strArr);
                    i10 = 4194304;
                    i11 |= i10;
                    str = str;
                    break;
                case 23:
                    containers = (Containers) aVarE.z0(eVar, 23, Containers$$serializer.INSTANCE, containers);
                    i10 = 8388608;
                    i11 |= i10;
                    str = str;
                    break;
                case 24:
                    num = (Integer) aVarE.z0(eVar, 24, J.f58272a, num);
                    i10 = 16777216;
                    i11 |= i10;
                    str = str;
                    break;
                default:
                    throw new k(iV0);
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
        aVarE.c(eVar);
        return new Meta(i12, str7, reason4, subtitle2, metrics, views, inflectionPoints3, list5, strArr4, str4, str5, contributors3, results, mediaEntity2, str, map2, bool6, num2, bool2, highlightReel, str6, numArr3, comparisonArr, strArr3, containers, num, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Meta value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        Meta.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
