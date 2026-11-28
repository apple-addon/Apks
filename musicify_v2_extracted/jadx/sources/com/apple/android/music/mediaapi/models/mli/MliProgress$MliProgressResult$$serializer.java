package com.apple.android.music.mediaapi.models.mli;

import ek.b;
import ek.d;
import fk.B;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/mli/MliProgress.MliProgressResult.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class MliProgress$MliProgressResult$$serializer implements C<MliProgress.MliProgressResult> {
    public static final MliProgress$MliProgressResult$$serializer INSTANCE;
    private static final e descriptor;

    static {
        MliProgress$MliProgressResult$$serializer mliProgress$MliProgressResult$$serializer = new MliProgress$MliProgressResult$$serializer();
        INSTANCE = mliProgress$MliProgressResult$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult", mliProgress$MliProgressResult$$serializer, 9);
        c4958b0.j("progress", true);
        c4958b0.j("nextRefreshInSeconds", true);
        c4958b0.j("title", true);
        c4958b0.j("subtitle", true);
        c4958b0.j("actionString", true);
        c4958b0.j("action", true);
        c4958b0.j("itemsToReview", true);
        c4958b0.j("dismissTitle", true);
        c4958b0.j("dismissSubtitle", true);
        descriptor = c4958b0;
    }

    private MliProgress$MliProgressResult$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = MliProgress.MliProgressResult.$childSerializers;
        c<?> cVarB = a.b(J.f58272a);
        o0 o0Var = o0.f58340a;
        return new c[]{B.f58260a, cVarB, o0Var, o0Var, o0Var, a.b(cVarArr[5]), a.b(MliProgress$ReviewItems$$serializer.INSTANCE), a.b(o0Var), a.b(o0Var)};
    }

    @Override // p044bk.b
    public final MliProgress.MliProgressResult deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = MliProgress.MliProgressResult.$childSerializers;
        String str = null;
        Integer num = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        ProgressAction progressAction = null;
        MliProgress.ReviewItems reviewItems = null;
        float fR0 = 0.0f;
        boolean z10 = true;
        int i10 = 0;
        String str2 = null;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    fR0 = aVarE.r0(eVar, 0);
                    i10 |= 1;
                    break;
                case 1:
                    num = (Integer) aVarE.z0(eVar, 1, J.f58272a, num);
                    i10 |= 2;
                    break;
                case 2:
                    strM = aVarE.M(eVar, 2);
                    i10 |= 4;
                    break;
                case 3:
                    strM2 = aVarE.M(eVar, 3);
                    i10 |= 8;
                    break;
                case 4:
                    strM3 = aVarE.M(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    progressAction = (ProgressAction) aVarE.z0(eVar, 5, cVarArr[5], progressAction);
                    i10 |= 32;
                    break;
                case 6:
                    reviewItems = (MliProgress.ReviewItems) aVarE.z0(eVar, 6, MliProgress$ReviewItems$$serializer.INSTANCE, reviewItems);
                    i10 |= 64;
                    break;
                case 7:
                    str = (String) aVarE.z0(eVar, 7, o0.f58340a, str);
                    i10 |= 128;
                    break;
                case 8:
                    str2 = (String) aVarE.z0(eVar, 8, o0.f58340a, str2);
                    i10 |= 256;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new MliProgress.MliProgressResult(i10, fR0, num, strM, strM2, strM3, progressAction, reviewItems, str, str2, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, MliProgress.MliProgressResult value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        MliProgress.MliProgressResult.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
