package com.apple.android.music.data.subscription;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18529S;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/data/subscription/PartnerSubscriptionInfo.$serializer", "Lfk/C;", "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class PartnerSubscriptionInfo$$serializer implements InterfaceC18513C<PartnerSubscriptionInfo> {
    public static final PartnerSubscriptionInfo$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        PartnerSubscriptionInfo$$serializer partnerSubscriptionInfo$$serializer = new PartnerSubscriptionInfo$$serializer();
        INSTANCE = partnerSubscriptionInfo$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.data.subscription.PartnerSubscriptionInfo", partnerSubscriptionInfo$$serializer, 6);
        c18540b0.m24721j("currentSkuId", true);
        c18540b0.m24721j("renewingSkuId", true);
        c18540b0.m24721j("isAutoRenewing", true);
        c18540b0.m24721j("isActive", true);
        c18540b0.m24721j("isOnFreeTrial", true);
        c18540b0.m24721j("expireDateMillis", true);
        descriptor = c18540b0;
    }

    private PartnerSubscriptionInfo$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        C18566o0 c18566o0 = C18566o0.f59891a;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(c18566o0);
        C18551h c18551h = C18551h.f59868a;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, c18551h, c18551h, c18551h, C18529S.f59830a};
    }

    @Override // p569bk.InterfaceC10090b
    public final PartnerSubscriptionInfo deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        int i10 = 0;
        boolean zMo1930K = false;
        boolean zMo1930K2 = false;
        boolean zMo1930K3 = false;
        String str = null;
        String str2 = null;
        long jMo1928C0 = 0;
        boolean z10 = true;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                    i10 |= 1;
                    break;
                case 1:
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str2);
                    i10 |= 2;
                    break;
                case 2:
                    zMo1930K = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 2);
                    i10 |= 4;
                    break;
                case 3:
                    zMo1930K2 = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 3);
                    i10 |= 8;
                    break;
                case 4:
                    zMo1930K3 = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 4);
                    i10 |= 16;
                    break;
                case 5:
                    jMo1928C0 = interfaceC18338aMo24117e.mo1928C0(interfaceC18177e, 5);
                    i10 |= 32;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new PartnerSubscriptionInfo(i10, str, str2, zMo1930K, zMo1930K2, zMo1930K3, jMo1928C0, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, PartnerSubscriptionInfo value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        PartnerSubscriptionInfo.write$Self$SV_DataModel_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
