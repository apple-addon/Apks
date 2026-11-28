package com.google.android.gms.internal.cast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S2 extends K6 implements j7 {
    private static final S2 zzh;
    private int zzb;
    private Z2 zzd;
    private C4445l4 zze;
    private P6 zzf = p7.f53245e;
    private N6 zzg = L6.f52948e;

    static {
        S2 s10 = new S2();
        zzh = s10;
        K6.j(S2.class, s10);
    }

    public static R2 p() {
        return (R2) zzh.f();
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final Object l(int i10, K6 k10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zzb", "zzd", "zze", "zzf", C4397f4.class, "zzg", M2.f52952a});
        }
        if (i11 == 3) {
            return new S2();
        }
        if (i11 == 4) {
            return new R2(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    public final /* synthetic */ void q(Z2 z10) {
        this.zzd = z10;
        this.zzb |= 1;
    }

    public final void r(ArrayList arrayList) {
        List list = this.zzg;
        if (!((AbstractC4447l6) list).f53189a) {
            int size = list.size();
            this.zzg = ((L6) list).m(size + size);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            N2 n10 = (N2) it.next();
            ((L6) this.zzg).g(n10.a());
        }
    }
}
