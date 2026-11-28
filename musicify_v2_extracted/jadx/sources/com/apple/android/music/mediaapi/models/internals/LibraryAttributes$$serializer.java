package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.ArtworkVariantsInfo$$serializer;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.C4976t;
import fk.J;
import fk.S;
import fk.k0;
import fk.o0;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/LibraryAttributes.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class LibraryAttributes$$serializer implements C<LibraryAttributes> {
    public static final LibraryAttributes$$serializer INSTANCE;
    private static final e descriptor;

    static {
        LibraryAttributes$$serializer libraryAttributes$$serializer = new LibraryAttributes$$serializer();
        INSTANCE = libraryAttributes$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.internals.LibraryAttributes", libraryAttributes$$serializer, 15);
        c4958b0.j("persistentId", false);
        c4958b0.j("cloudId", true);
        c4958b0.j("universalCloudId", true);
        c4958b0.j("inMyLibrary", true);
        c4958b0.j("isDownloaded", true);
        c4958b0.j("fileSize", true);
        c4958b0.j("likeState", true);
        c4958b0.j("pinAction", true);
        c4958b0.j("fetchableArtworkToken", true);
        c4958b0.j("allArtworkTokens", true);
        c4958b0.j("artworkVariants", true);
        c4958b0.j("isPublic", true);
        c4958b0.j("isSubscribed", true);
        c4958b0.j("actionButtonState", true);
        c4958b0.j("relevanceScore", true);
        descriptor = c4958b0;
    }

    private LibraryAttributes$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c<?>[] cVarArr = LibraryAttributes.$childSerializers;
        o0 o0Var = o0.f58340a;
        c<?> cVarB = a.b(o0Var);
        c<?> cVarB2 = a.b(o0Var);
        c<?> cVarB3 = a.b(o0Var);
        c<?> cVar = cVarArr[9];
        c<?> cVarB4 = a.b(ArtworkVariantsInfo$$serializer.INSTANCE);
        S s10 = S.f58280a;
        C4965h c4965h = C4965h.f58317a;
        J j10 = J.f58272a;
        return new c[]{s10, cVarB, cVarB2, c4965h, c4965h, s10, j10, j10, cVarB3, cVar, cVarB4, c4965h, c4965h, j10, C4976t.f58353a};
    }

    @Override // p044bk.b
    public final LibraryAttributes deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = LibraryAttributes.$childSerializers;
        String str = null;
        int i10 = 0;
        boolean zK = false;
        boolean zK2 = false;
        int iC = 0;
        int iC2 = 0;
        boolean zK3 = false;
        boolean zK4 = false;
        int iC3 = 0;
        String str2 = null;
        String str3 = null;
        long jC0 = 0;
        long jC1 = 0;
        double dQ = 0.0d;
        boolean z10 = true;
        Map map = null;
        ArtworkVariantsInfo artworkVariantsInfo = null;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    jC0 = aVarE.C0(eVar, 0);
                    i10 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                    i10 |= 2;
                    break;
                case 2:
                    str3 = (String) aVarE.z0(eVar, 2, o0.f58340a, str3);
                    i10 |= 4;
                    break;
                case 3:
                    zK = aVarE.K(eVar, 3);
                    i10 |= 8;
                    break;
                case 4:
                    zK2 = aVarE.K(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    jC1 = aVarE.C0(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    iC = aVarE.C(eVar, 6);
                    i10 |= 64;
                    break;
                case 7:
                    iC2 = aVarE.C(eVar, 7);
                    i10 |= 128;
                    break;
                case 8:
                    str = (String) aVarE.z0(eVar, 8, o0.f58340a, str);
                    i10 |= 256;
                    break;
                case 9:
                    map = (Map) aVarE.i0(eVar, 9, cVarArr[9], map);
                    i10 |= 512;
                    break;
                case 10:
                    artworkVariantsInfo = (ArtworkVariantsInfo) aVarE.z0(eVar, 10, ArtworkVariantsInfo$$serializer.INSTANCE, artworkVariantsInfo);
                    i10 |= 1024;
                    break;
                case 11:
                    zK3 = aVarE.K(eVar, 11);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    break;
                case 12:
                    zK4 = aVarE.K(eVar, 12);
                    i10 |= 4096;
                    break;
                case 13:
                    iC3 = aVarE.C(eVar, 13);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    break;
                case 14:
                    dQ = aVarE.Q(eVar, 14);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new LibraryAttributes(i10, jC0, str2, str3, zK, zK2, jC1, iC, iC2, str, map, artworkVariantsInfo, zK3, zK4, iC3, dQ, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, LibraryAttributes value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        LibraryAttributes.write$Self(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
