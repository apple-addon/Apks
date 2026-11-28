package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC4788m {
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

    private static final G zzp;
    private final int zzr;

    static {
        F f10 = new F();
        f10.f53948a = new Object[8];
        f10.f53949b = 0;
        for (EnumC4788m enumC4788m : values()) {
            Integer numValueOf = Integer.valueOf(enumC4788m.zzr);
            int i10 = f10.f53949b + 1;
            Object[] objArr = f10.f53948a;
            int length = objArr.length;
            int i11 = i10 + i10;
            if (i11 > length) {
                f10.f53948a = Arrays.copyOf(objArr, Eg.b.h(length, i11));
            }
            Object[] objArr2 = f10.f53948a;
            int i12 = f10.f53949b;
            int i13 = i12 + i12;
            objArr2[i13] = numValueOf;
            objArr2[i13 + 1] = enumC4788m;
            f10.f53949b = i12 + 1;
        }
        E e10 = f10.f53950c;
        if (e10 != null) {
            throw e10.a();
        }
        O oA = O.a(f10.f53949b, f10.f53948a, f10);
        E e11 = f10.f53950c;
        if (e11 != null) {
            throw e11.a();
        }
        zzp = oA;
    }

    EnumC4788m(int i10) {
        this.zzr = i10;
    }

    public static EnumC4788m a(int i10) {
        G g10 = zzp;
        Integer numValueOf = Integer.valueOf(i10);
        return !g10.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC4788m) g10.get(numValueOf);
    }
}
