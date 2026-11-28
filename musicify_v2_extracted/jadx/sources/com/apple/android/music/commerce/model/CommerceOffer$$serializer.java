package com.apple.android.music.commerce.model;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/commerce/model/CommerceOffer.$serializer", "Lfk/C;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/commerce/model/CommerceOffer;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/commerce/model/CommerceOffer;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class CommerceOffer$$serializer implements C<CommerceOffer> {
    public static final CommerceOffer$$serializer INSTANCE;
    private static final e descriptor;

    static {
        CommerceOffer$$serializer commerceOffer$$serializer = new CommerceOffer$$serializer();
        INSTANCE = commerceOffer$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.commerce.model.CommerceOffer", commerceOffer$$serializer, 12);
        c4958b0.j("title", true);
        c4958b0.j("skuId", true);
        c4958b0.j("priceForDisplay", true);
        c4958b0.j("isFamily", true);
        c4958b0.j("isStudent", true);
        c4958b0.j("prorationMode", true);
        c4958b0.j("localizedIntroOfferPeriod", true);
        c4958b0.j("priceForDisplayTemplate", true);
        c4958b0.j("id", true);
        c4958b0.j("buyParams", true);
        c4958b0.j("offerType", true);
        c4958b0.j("replacementMode", true);
        descriptor = c4958b0;
    }

    private CommerceOffer$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        o0 o0Var = o0.f58340a;
        c<?> cVarB = a.b(o0Var);
        c<?> cVarB2 = a.b(o0Var);
        c<?> cVarB3 = a.b(o0Var);
        c<?> cVarB4 = a.b(o0Var);
        c<?> cVarB5 = a.b(o0Var);
        c<?> cVarB6 = a.b(o0Var);
        c<?> cVarB7 = a.b(o0Var);
        C4965h c4965h = C4965h.f58317a;
        J j10 = J.f58272a;
        return new c[]{cVarB, cVarB2, cVarB3, c4965h, c4965h, j10, cVarB4, cVarB5, cVarB6, cVarB7, j10, j10};
    }

    @Override // p044bk.b
    public final CommerceOffer deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        boolean z10 = true;
        int i10 = 0;
        boolean zK = false;
        boolean zK2 = false;
        int iC = 0;
        int iC2 = 0;
        int iC3 = 0;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    str2 = (String) aVarE.z0(eVar, 0, o0.f58340a, str2);
                    i10 |= 1;
                    break;
                case 1:
                    str3 = (String) aVarE.z0(eVar, 1, o0.f58340a, str3);
                    i10 |= 2;
                    break;
                case 2:
                    str4 = (String) aVarE.z0(eVar, 2, o0.f58340a, str4);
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
                    iC = aVarE.C(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    str5 = (String) aVarE.z0(eVar, 6, o0.f58340a, str5);
                    i10 |= 64;
                    break;
                case 7:
                    str6 = (String) aVarE.z0(eVar, 7, o0.f58340a, str6);
                    i10 |= 128;
                    break;
                case 8:
                    str7 = (String) aVarE.z0(eVar, 8, o0.f58340a, str7);
                    i10 |= 256;
                    break;
                case 9:
                    str = (String) aVarE.z0(eVar, 9, o0.f58340a, str);
                    i10 |= 512;
                    break;
                case 10:
                    iC2 = aVarE.C(eVar, 10);
                    i10 |= 1024;
                    break;
                case 11:
                    iC3 = aVarE.C(eVar, 11);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new CommerceOffer(i10, str2, str3, str4, zK, zK2, iC, str5, str6, str7, str, iC2, iC3, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, CommerceOffer value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        CommerceOffer.write$Self(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
