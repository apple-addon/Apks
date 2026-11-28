package com.apple.android.music.data.onboarding;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4976t;
import fk.J;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/data/onboarding/TastePreferenceLabel.$serializer", "Lfk/C;", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class TastePreferenceLabel$$serializer implements C<TastePreferenceLabel> {
    public static final int $stable;
    public static final TastePreferenceLabel$$serializer INSTANCE;
    private static final e descriptor;

    static {
        TastePreferenceLabel$$serializer tastePreferenceLabel$$serializer = new TastePreferenceLabel$$serializer();
        INSTANCE = tastePreferenceLabel$$serializer;
        $stable = 8;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.data.onboarding.TastePreferenceLabel", tastePreferenceLabel$$serializer, 7);
        c4958b0.j("id", true);
        c4958b0.j("name", true);
        c4958b0.j("score", true);
        c4958b0.j("userPreference", true);
        c4958b0.j("x", true);
        c4958b0.j("y", true);
        c4958b0.j("imageUri", true);
        descriptor = c4958b0;
    }

    private TastePreferenceLabel$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        o0 o0Var = o0.f58340a;
        c<?> cVarB = a.b(o0Var);
        c<?> cVarB2 = a.b(o0Var);
        J j10 = J.f58272a;
        C4976t c4976t = C4976t.f58353a;
        return new c[]{j10, cVarB, j10, j10, c4976t, c4976t, cVarB2};
    }

    @Override // p044bk.b
    public final TastePreferenceLabel deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        String str = null;
        int i10 = 0;
        int iC = 0;
        int iC2 = 0;
        int iC3 = 0;
        String str2 = null;
        double dQ = 0.0d;
        double dQ2 = 0.0d;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    iC = aVarE.C(eVar, 0);
                    i10 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                    i10 |= 2;
                    break;
                case 2:
                    iC2 = aVarE.C(eVar, 2);
                    i10 |= 4;
                    break;
                case 3:
                    iC3 = aVarE.C(eVar, 3);
                    i10 |= 8;
                    break;
                case 4:
                    dQ = aVarE.Q(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    dQ2 = aVarE.Q(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    str = (String) aVarE.z0(eVar, 6, o0.f58340a, str);
                    i10 |= 64;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new TastePreferenceLabel(i10, iC, str2, iC2, iC3, dQ, dQ2, str, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, TastePreferenceLabel value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        TastePreferenceLabel.write$Self$app_fuseRelease(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
