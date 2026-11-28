package com.apple.android.music.model;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/model/ArtworkVariants.$serializer", "Lfk/C;", "Lcom/apple/android/music/model/ArtworkVariants;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/model/ArtworkVariants;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/ArtworkVariants;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class ArtworkVariants$$serializer implements C<ArtworkVariants> {
    public static final ArtworkVariants$$serializer INSTANCE;
    private static final e descriptor;

    static {
        ArtworkVariants$$serializer artworkVariants$$serializer = new ArtworkVariants$$serializer();
        INSTANCE = artworkVariants$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.model.ArtworkVariants", artworkVariants$$serializer, 4);
        c4958b0.j("motion-square", true);
        c4958b0.j("static-square", true);
        c4958b0.j("static-3x4", true);
        c4958b0.j("motion-3x4", true);
        descriptor = c4958b0;
    }

    private ArtworkVariants$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        ArtworkVariant$$serializer artworkVariant$$serializer = ArtworkVariant$$serializer.INSTANCE;
        return new c[]{a.b(artworkVariant$$serializer), a.b(artworkVariant$$serializer), a.b(artworkVariant$$serializer), a.b(artworkVariant$$serializer)};
    }

    @Override // p044bk.b
    public final ArtworkVariants deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        int i10 = 0;
        ArtworkVariant artworkVariant = null;
        ArtworkVariant artworkVariant2 = null;
        ArtworkVariant artworkVariant3 = null;
        ArtworkVariant artworkVariant4 = null;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            if (iV0 == -1) {
                z10 = false;
            } else if (iV0 == 0) {
                artworkVariant = (ArtworkVariant) aVarE.z0(eVar, 0, ArtworkVariant$$serializer.INSTANCE, artworkVariant);
                i10 |= 1;
            } else if (iV0 == 1) {
                artworkVariant2 = (ArtworkVariant) aVarE.z0(eVar, 1, ArtworkVariant$$serializer.INSTANCE, artworkVariant2);
                i10 |= 2;
            } else if (iV0 == 2) {
                artworkVariant3 = (ArtworkVariant) aVarE.z0(eVar, 2, ArtworkVariant$$serializer.INSTANCE, artworkVariant3);
                i10 |= 4;
            } else {
                if (iV0 != 3) {
                    throw new k(iV0);
                }
                artworkVariant4 = (ArtworkVariant) aVarE.z0(eVar, 3, ArtworkVariant$$serializer.INSTANCE, artworkVariant4);
                i10 |= 8;
            }
        }
        aVarE.c(eVar);
        return new ArtworkVariants(i10, artworkVariant, artworkVariant2, artworkVariant3, artworkVariant4, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, ArtworkVariants value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        ArtworkVariants.write$Self$SV_DataModel_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
