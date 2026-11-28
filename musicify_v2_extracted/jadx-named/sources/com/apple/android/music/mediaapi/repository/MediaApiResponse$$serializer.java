package com.apple.android.music.mediaapi.repository;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.RoomAttributes;
import com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.ShareAssetResults;
import com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18529S;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.InterfaceC18827v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/repository/MediaApiResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class MediaApiResponse$$serializer implements InterfaceC18513C<MediaApiResponse> {
    public static final MediaApiResponse$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        MediaApiResponse$$serializer mediaApiResponse$$serializer = new MediaApiResponse$$serializer();
        INSTANCE = mediaApiResponse$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.repository.MediaApiResponse", mediaApiResponse$$serializer, 13);
        c18540b0.m24721j("queryCmdStatus", true);
        c18540b0.m24721j("sources", true);
        c18540b0.m24721j("mergeStrategy", true);
        c18540b0.m24721j("meta", true);
        c18540b0.m24721j("data", true);
        final String[] strArr = {"data", "topTracks", "suggested"};
        c18540b0.m24722k(new InterfaceC18827v(strArr) { // from class: com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0
            private final /* synthetic */ String[] names;

            {
                C19981l.m26525g(strArr, "names");
                this.names = strArr;
            }

            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return InterfaceC18827v.class;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof InterfaceC18827v) && Arrays.equals(names(), ((InterfaceC18827v) obj).names());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return Arrays.hashCode(this.names) ^ 397397176;
            }

            @Override // p660gk.InterfaceC18827v
            public final /* synthetic */ String[] names() {
                return this.names;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                return C1364j.m2297c("@kotlinx.serialization.json.JsonNames(names=", Arrays.toString(this.names), ")");
            }
        });
        c18540b0.m24721j("next", true);
        c18540b0.m24721j("idsToIndex", true);
        c18540b0.m24721j("errors", true);
        c18540b0.m24721j("expiration", true);
        c18540b0.m24721j("httpStatusCode", true);
        c18540b0.m24721j("fromCache", true);
        c18540b0.m24721j("results", true);
        c18540b0.m24721j("attributes", true);
        descriptor = c18540b0;
    }

    private MediaApiResponse$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = MediaApiResponse.$childSerializers;
        C18521J c18521j = C18521J.f59822a;
        return new InterfaceC10091c[]{C10375a.m14870b(c18521j), C10375a.m14870b(interfaceC10091cArr[1]), C10375a.m14870b(interfaceC10091cArr[2]), C10375a.m14870b(Meta$$serializer.INSTANCE), C10375a.m14870b(interfaceC10091cArr[4]), C10375a.m14870b(C18566o0.f59891a), C10375a.m14870b(interfaceC10091cArr[6]), C10375a.m14870b(interfaceC10091cArr[7]), C10375a.m14870b(C18529S.f59830a), C10375a.m14870b(c18521j), C10375a.m14870b(C18551h.f59868a), C10375a.m14870b(ShareAssetResults$$serializer.INSTANCE), C10375a.m14870b(RoomAttributes$$serializer.INSTANCE)};
    }

    @Override // p569bk.InterfaceC10090b
    public final MediaApiResponse deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = MediaApiResponse.$childSerializers;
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
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    num2 = num3;
                    z10 = false;
                    set = set;
                    i11 = i11;
                    i10 = 1;
                    break;
                case 0:
                    num2 = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18521J.f59822a, num3);
                    i11 |= 1;
                    set = set;
                    i10 = 1;
                    break;
                case 1:
                    set = (Set) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, i10, interfaceC10091cArr[i10], set);
                    i11 |= 2;
                    num2 = num3;
                    break;
                case 2:
                    set2 = (Set) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, interfaceC10091cArr[2], set2);
                    i11 |= 4;
                    num2 = num3;
                    set = set;
                    break;
                case 3:
                    meta = (Meta) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, Meta$$serializer.INSTANCE, meta);
                    i11 |= 8;
                    num2 = num3;
                    set = set;
                    break;
                case 4:
                    mediaEntityArr = (MediaEntity[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, interfaceC10091cArr[4], mediaEntityArr);
                    i11 |= 16;
                    num2 = num3;
                    set = set;
                    break;
                case 5:
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18566o0.f59891a, str);
                    i11 |= 32;
                    num2 = num3;
                    set = set;
                    break;
                case 6:
                    map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, interfaceC10091cArr[6], map);
                    i11 |= 64;
                    num2 = num3;
                    set = set;
                    break;
                case 7:
                    errorArr = (Error[]) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, interfaceC10091cArr[7], errorArr);
                    i11 |= 128;
                    num2 = num3;
                    set = set;
                    break;
                case 8:
                    l = (Long) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, C18529S.f59830a, l);
                    i11 |= 256;
                    num2 = num3;
                    set = set;
                    break;
                case 9:
                    num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18521J.f59822a, num);
                    i11 |= 512;
                    num2 = num3;
                    set = set;
                    break;
                case 10:
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, C18551h.f59868a, bool);
                    i11 |= 1024;
                    num2 = num3;
                    set = set;
                    break;
                case 11:
                    shareAssetResults = (ShareAssetResults) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, ShareAssetResults$$serializer.INSTANCE, shareAssetResults);
                    i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    num2 = num3;
                    set = set;
                    break;
                case 12:
                    roomAttributes = (RoomAttributes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, RoomAttributes$$serializer.INSTANCE, roomAttributes);
                    i11 |= 4096;
                    num2 = num3;
                    set = set;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new MediaApiResponse(i11, num2, set, set2, meta, mediaEntityArr, str, map, errorArr, l, num, bool, shareAssetResults, roomAttributes, null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, MediaApiResponse value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        MediaApiResponse.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
