package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import p104Eg.C1097b;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC17462m {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);

    private static final AbstractC17323G zzp;
    private final int zzr;

    static {
        C17319F c17319f = new C17319F();
        c17319f.f55393a = new Object[8];
        c17319f.f55394b = 0;
        for (EnumC17462m enumC17462m : values()) {
            Integer numValueOf = Integer.valueOf(enumC17462m.zzr);
            int i10 = c17319f.f55394b + 1;
            Object[] objArr = c17319f.f55393a;
            int length = objArr.length;
            int i11 = i10 + i10;
            if (i11 > length) {
                c17319f.f55393a = Arrays.copyOf(objArr, C1097b.m1808h(length, i11));
            }
            Object[] objArr2 = c17319f.f55393a;
            int i12 = c17319f.f55394b;
            int i13 = i12 + i12;
            objArr2[i13] = numValueOf;
            objArr2[i13 + 1] = enumC17462m;
            c17319f.f55394b = i12 + 1;
        }
        C17315E c17315e = c17319f.f55395c;
        if (c17315e != null) {
            throw c17315e.m21808a();
        }
        C17355O c17355oM21870a = C17355O.m21870a(c17319f.f55394b, c17319f.f55393a, c17319f);
        C17315E c17315e2 = c17319f.f55395c;
        if (c17315e2 != null) {
            throw c17315e2.m21808a();
        }
        zzp = c17355oM21870a;
    }

    EnumC17462m(int i10) {
        this.zzr = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC17462m m22115a(int i10) {
        AbstractC17323G abstractC17323G = zzp;
        Integer numValueOf = Integer.valueOf(i10);
        return !abstractC17323G.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC17462m) abstractC17323G.get(numValueOf);
    }
}
