package com.apple.android.music.mediaapi.repository;

import F9.j;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.RoomAttributes;
import com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.ShareAssetResults;
import com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.J;
import fk.S;
import fk.o0;
import gk.v;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/repository/MediaApiResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class MediaApiResponse$$serializer implements C<MediaApiResponse> {
    public static final MediaApiResponse$$serializer INSTANCE;
    private static final e descriptor;

    static {
        MediaApiResponse$$serializer mediaApiResponse$$serializer = new MediaApiResponse$$serializer();
        INSTANCE = mediaApiResponse$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.repository.MediaApiResponse", mediaApiResponse$$serializer, 13);
        c4958b0.j("queryCmdStatus", true);
        c4958b0.j("sources", true);
        c4958b0.j("mergeStrategy", true);
        c4958b0.j("meta", true);
        c4958b0.j("data", true);
        final String[] strArr = {"data", "topTracks", "suggested"};
        c4958b0.k(new v(strArr) { // from class: com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0
            private final /* synthetic */ String[] names;

            {
                l.g(strArr, "names");
                this.names = strArr;
            }

            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return v.class;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof v) && Arrays.equals(names(), ((v) obj).names());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return Arrays.hashCode(this.names) ^ 397397176;
            }

            @Override // gk.v
            public final /* synthetic */ String[] names() {
                return this.names;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                return j.c("@kotlinx.serialization.json.JsonNames(names=", Arrays.toString(this.names), ")");
            }
        });
        c4958b0.j("next", true);
        c4958b0.j("idsToIndex", true);
        c4958b0.j("errors", true);
        c4958b0.j("expiration", true);
        c4958b0.j("httpStatusCode", true);
        c4958b0.j("fromCache", true);
        c4958b0.j("results", true);
        c4958b0.j("attributes", true);
        descriptor = c4958b0;
    }

    private MediaApiResponse$$serializer() {
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
        p044bk.c[] cVarArr = MediaApiResponse.$childSerializers;
        J j10 = J.f58272a;
        return new p044bk.c[]{p066ck.a.b(j10), p066ck.a.b(cVarArr[1]), p066ck.a.b(cVarArr[2]), p066ck.a.b(Meta$$serializer.INSTANCE), p066ck.a.b(cVarArr[4]), p066ck.a.b(o0.f58340a), p066ck.a.b(cVarArr[6]), p066ck.a.b(cVarArr[7]), p066ck.a.b(S.f58280a), p066ck.a.b(j10), p066ck.a.b(C4965h.f58317a), p066ck.a.b(ShareAssetResults$$serializer.INSTANCE), p066ck.a.b(RoomAttributes$$serializer.INSTANCE)};
    }

    @Override // p044bk.b
    public final MediaApiResponse deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        p044bk.c[] cVarArr = MediaApiResponse.$childSerializers;
        Long l = null;
        RoomAttributes roomAttributes = null;
        ShareAssetResults shareAssetResults = null;
        Integer num = null;
        Boolean bool = null;
        Integer num2 = null;
        Set set = null;
        Set set2 = null;
        Meta meta = null;
        MediaEntity[] mediaEntityArr = null;
        String str = null;
        Map map = null;
        Error[] errorArr = null;
        int i10 = 1;
        int i11 = 0;
        boolean z10 = true;
        while (z10) {
            Integer num3 = num2;
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    num2 = num3;
                    z10 = false;
                    set = set;
                    i11 = i11;
                    i10 = 1;
                    break;
                case 0:
                    num2 = (Integer) aVarE.z0(eVar, 0, J.f58272a, num3);
                    i11 |= 1;
                    set = set;
                    i10 = 1;
                    break;
                case 1:
                    set = (Set) aVarE.z0(eVar, i10, cVarArr[i10], set);
                    i11 |= 2;
                    num2 = num3;
                    break;
                case 2:
                    set2 = (Set) aVarE.z0(eVar, 2, cVarArr[2], set2);
                    i11 |= 4;
                    num2 = num3;
                    set = set;
                    break;
                case 3:
                    meta = (Meta) aVarE.z0(eVar, 3, Meta$$serializer.INSTANCE, meta);
                    i11 |= 8;
                    num2 = num3;
                    set = set;
                    break;
                case 4:
                    mediaEntityArr = (MediaEntity[]) aVarE.z0(eVar, 4, cVarArr[4], mediaEntityArr);
                    i11 |= 16;
                    num2 = num3;
                    set = set;
                    break;
                case 5:
                    str = (String) aVarE.z0(eVar, 5, o0.f58340a, str);
                    i11 |= 32;
                    num2 = num3;
                    set = set;
                    break;
                case 6:
                    map = (Map) aVarE.z0(eVar, 6, cVarArr[6], map);
                    i11 |= 64;
                    num2 = num3;
                    set = set;
                    break;
                case 7:
                    errorArr = (Error[]) aVarE.z0(eVar, 7, cVarArr[7], errorArr);
                    i11 |= 128;
                    num2 = num3;
                    set = set;
                    break;
                case 8:
                    l = (Long) aVarE.z0(eVar, 8, S.f58280a, l);
                    i11 |= 256;
                    num2 = num3;
                    set = set;
                    break;
                case 9:
                    num = (Integer) aVarE.z0(eVar, 9, J.f58272a, num);
                    i11 |= 512;
                    num2 = num3;
                    set = set;
                    break;
                case 10:
                    bool = (Boolean) aVarE.z0(eVar, 10, C4965h.f58317a, bool);
                    i11 |= 1024;
                    num2 = num3;
                    set = set;
                    break;
                case 11:
                    shareAssetResults = (ShareAssetResults) aVarE.z0(eVar, 11, ShareAssetResults$$serializer.INSTANCE, shareAssetResults);
                    i11 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    num2 = num3;
                    set = set;
                    break;
                case 12:
                    roomAttributes = (RoomAttributes) aVarE.z0(eVar, 12, RoomAttributes$$serializer.INSTANCE, roomAttributes);
                    i11 |= 4096;
                    num2 = num3;
                    set = set;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new MediaApiResponse(i11, num2, set, set2, meta, mediaEntityArr, str, map, errorArr, l, num, bool, shareAssetResults, roomAttributes, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, MediaApiResponse value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        ek.b bVarMo562e = encoder.mo562e(eVar);
        MediaApiResponse.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
