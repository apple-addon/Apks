package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4976t;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class BPM$$serializer implements C<BPM> {
    public static final BPM$$serializer INSTANCE;
    private static final e descriptor;

    static {
        BPM$$serializer bPM$$serializer = new BPM$$serializer();
        INSTANCE = bPM$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM", bPM$$serializer, 4);
        c4958b0.j("main", true);
        c4958b0.j("beginning", true);
        c4958b0.j("ending", true);
        c4958b0.j("percentDeviation", true);
        descriptor = c4958b0;
    }

    private BPM$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        C4976t c4976t = C4976t.f58353a;
        return new c[]{a.b(c4976t), a.b(c4976t), a.b(c4976t), a.b(c4976t)};
    }

    @Override // p044bk.b
    public final BPM deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        int i10 = 0;
        Double d10 = null;
        Double d11 = null;
        Double d12 = null;
        Double d13 = null;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            if (iV0 == -1) {
                z10 = false;
            } else if (iV0 == 0) {
                d10 = (Double) aVarE.z0(eVar, 0, C4976t.f58353a, d10);
                i10 |= 1;
            } else if (iV0 == 1) {
                d11 = (Double) aVarE.z0(eVar, 1, C4976t.f58353a, d11);
                i10 |= 2;
            } else if (iV0 == 2) {
                d12 = (Double) aVarE.z0(eVar, 2, C4976t.f58353a, d12);
                i10 |= 4;
            } else {
                if (iV0 != 3) {
                    throw new k(iV0);
                }
                d13 = (Double) aVarE.z0(eVar, 3, C4976t.f58353a, d13);
                i10 |= 8;
            }
        }
        aVarE.c(eVar);
        return new BPM(i10, d10, d11, d12, d13, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, BPM value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        BPM.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
