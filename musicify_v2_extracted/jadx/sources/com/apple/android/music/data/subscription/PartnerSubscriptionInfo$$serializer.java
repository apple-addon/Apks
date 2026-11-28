package com.apple.android.music.data.subscription;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.S;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/data/subscription/PartnerSubscriptionInfo.$serializer", "Lfk/C;", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class PartnerSubscriptionInfo$$serializer implements C<PartnerSubscriptionInfo> {
    public static final PartnerSubscriptionInfo$$serializer INSTANCE;
    private static final e descriptor;

    static {
        PartnerSubscriptionInfo$$serializer partnerSubscriptionInfo$$serializer = new PartnerSubscriptionInfo$$serializer();
        INSTANCE = partnerSubscriptionInfo$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.data.subscription.PartnerSubscriptionInfo", partnerSubscriptionInfo$$serializer, 6);
        c4958b0.j("currentSkuId", true);
        c4958b0.j("renewingSkuId", true);
        c4958b0.j("isAutoRenewing", true);
        c4958b0.j("isActive", true);
        c4958b0.j("isOnFreeTrial", true);
        c4958b0.j("expireDateMillis", true);
        descriptor = c4958b0;
    }

    private PartnerSubscriptionInfo$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        o0 o0Var = o0.f58340a;
        c<?> cVarB = a.b(o0Var);
        c<?> cVarB2 = a.b(o0Var);
        C4965h c4965h = C4965h.f58317a;
        return new c[]{cVarB, cVarB2, c4965h, c4965h, c4965h, S.f58280a};
    }

    @Override // p044bk.b
    public final PartnerSubscriptionInfo deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        int i10 = 0;
        boolean zK = false;
        boolean zK2 = false;
        boolean zK3 = false;
        String str = null;
        String str2 = null;
        long jC0 = 0;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                    i10 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                    i10 |= 2;
                    break;
                case 2:
                    zK = aVarE.K(eVar, 2);
                    i10 |= 4;
                    break;
                case 3:
                    zK2 = aVarE.K(eVar, 3);
                    i10 |= 8;
                    break;
                case 4:
                    zK3 = aVarE.K(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    jC0 = aVarE.C0(eVar, 5);
                    i10 |= 32;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new PartnerSubscriptionInfo(i10, str, str2, zK, zK2, zK3, jC0, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, PartnerSubscriptionInfo value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        PartnerSubscriptionInfo.write$Self$SV_DataModel_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
