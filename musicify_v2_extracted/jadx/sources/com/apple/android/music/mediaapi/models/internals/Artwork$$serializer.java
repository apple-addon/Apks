package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.J;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Artwork.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Artwork$$serializer implements C<Artwork> {
    public static final Artwork$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Artwork$$serializer artwork$$serializer = new Artwork$$serializer();
        INSTANCE = artwork$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.internals.Artwork", artwork$$serializer, 15);
        c4958b0.j("width", true);
        c4958b0.j("height", true);
        c4958b0.j("url", true);
        c4958b0.j(ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR, true);
        c4958b0.j("textColor1", true);
        c4958b0.j("textColor2", true);
        c4958b0.j("textColor3", true);
        c4958b0.j("textColor4", true);
        c4958b0.j("imageTraits", true);
        c4958b0.j("textGradient", true);
        c4958b0.j(Display.DECORATION_GRADIENT, true);
        c4958b0.j("darkFlavor", true);
        c4958b0.j("lightFlavor", true);
        c4958b0.j("hasP3", true);
        c4958b0.j("recommendedCropCodes", true);
        descriptor = c4958b0;
    }

    private Artwork$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = Artwork.$childSerializers;
        J j10 = J.f58272a;
        c<?> cVarB = a.b(j10);
        c<?> cVarB2 = a.b(j10);
        o0 o0Var = o0.f58340a;
        c<?> cVarB3 = a.b(o0Var);
        c<?> cVarB4 = a.b(o0Var);
        c<?> cVarB5 = a.b(o0Var);
        c<?> cVarB6 = a.b(o0Var);
        c<?> cVarB7 = a.b(o0Var);
        c<?> cVarB8 = a.b(o0Var);
        c<?> cVarB9 = a.b(cVarArr[8]);
        c<?> cVarB10 = a.b(cVarArr[9]);
        c<?> cVarB11 = a.b(Gradient$$serializer.INSTANCE);
        Artwork$$serializer artwork$$serializer = INSTANCE;
        return new c[]{cVarB, cVarB2, cVarB3, cVarB4, cVarB5, cVarB6, cVarB7, cVarB8, cVarB9, cVarB10, cVarB11, a.b(artwork$$serializer), a.b(artwork$$serializer), a.b(C4965h.f58317a), a.b(cVarArr[14])};
    }

    @Override // p044bk.b
    public final Artwork deserialize(ek.c decoder) {
        Integer num;
        String str;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = Artwork.$childSerializers;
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
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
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
                    num = (Integer) aVarE.z0(eVar, 0, J.f58272a, num2);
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
                    num3 = (Integer) aVarE.z0(eVar, 1, J.f58272a, num3);
                    str2 = str8;
                    str3 = str;
                    bool = bool;
                    break;
                case 2:
                    str = str3;
                    str2 = (String) aVarE.z0(eVar, 2, o0.f58340a, str8);
                    i10 |= 4;
                    str3 = str;
                    bool = bool;
                    break;
                case 3:
                    bool = bool;
                    str3 = (String) aVarE.z0(eVar, 3, o0.f58340a, str3);
                    i10 |= 8;
                    str2 = str8;
                    bool = bool;
                    break;
                case 4:
                    str4 = (String) aVarE.z0(eVar, 4, o0.f58340a, str4);
                    i10 |= 16;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 5:
                    str5 = (String) aVarE.z0(eVar, 5, o0.f58340a, str5);
                    i10 |= 32;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 6:
                    str6 = (String) aVarE.z0(eVar, 6, o0.f58340a, str6);
                    i10 |= 64;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 7:
                    str7 = (String) aVarE.z0(eVar, 7, o0.f58340a, str7);
                    i10 |= 128;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 8:
                    strArr = (String[]) aVarE.z0(eVar, 8, cVarArr[8], strArr);
                    i10 |= 256;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 9:
                    strArr2 = (String[]) aVarE.z0(eVar, 9, cVarArr[9], strArr2);
                    i10 |= 512;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 10:
                    gradient = (Gradient) aVarE.z0(eVar, 10, Gradient$$serializer.INSTANCE, gradient);
                    i10 |= 1024;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 11:
                    artwork2 = (Artwork) aVarE.z0(eVar, 11, INSTANCE, artwork2);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 12:
                    artwork = (Artwork) aVarE.z0(eVar, 12, INSTANCE, artwork);
                    i10 |= 4096;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 13:
                    bool = (Boolean) aVarE.z0(eVar, 13, C4965h.f58317a, bool);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    str2 = str8;
                    str3 = str3;
                    break;
                case 14:
                    strArr3 = (String[]) aVarE.z0(eVar, 14, cVarArr[14], strArr3);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    str2 = str8;
                    str3 = str3;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        Gradient gradient3 = gradient;
        String[] strArr4 = strArr3;
        int i11 = i10;
        Integer num4 = num2;
        Integer num5 = num3;
        aVarE.c(eVar);
        return new Artwork(i11, num4, num5, str2, str3, str4, str5, str6, str7, strArr, strArr2, gradient3, artwork2, artwork, bool, strArr4, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Artwork value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        Artwork.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
