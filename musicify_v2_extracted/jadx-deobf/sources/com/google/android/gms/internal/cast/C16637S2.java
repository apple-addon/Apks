package com.google.android.gms.internal.cast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.S2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16637S2 extends AbstractC16578K6 implements InterfaceC16787j7 {
    private static final C16637S2 zzh;
    private int zzb;
    private C16693Z2 zzd;
    private C16802l4 zze;
    private InterfaceC16618P6 zzf = C16841p7.f54684e;
    private InterfaceC16602N6 zzg = C16586L6.f54384e;

    static {
        C16637S2 c16637s2 = new C16637S2();
        zzh = c16637s2;
        AbstractC16578K6.m20415j(C16637S2.class, c16637s2);
    }

    /* JADX INFO: renamed from: p */
    public static C16629R2 m20454p() {
        return (C16629R2) zzh.m20420f();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16578K6
    /* JADX INFO: renamed from: l */
    public final Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C16850q7(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zzb", "zzd", "zze", "zzf", C16748f4.class, "zzg", C16590M2.f54388a});
        }
        if (i11 == 3) {
            return new C16637S2();
        }
        if (i11 == 4) {
            return new C16629R2(zzh);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m20455q(C16693Z2 c16693z2) {
        this.zzd = c16693z2;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: r */
    public final void m20456r(ArrayList arrayList) {
        List list = this.zzg;
        if (!((AbstractC16804l6) list).f54628a) {
            int size = list.size();
            this.zzg = ((C16586L6) list).mo20384m(size + size);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EnumC16598N2 enumC16598N2 = (EnumC16598N2) it.next();
            ((C16586L6) this.zzg).m20435g(enumC16598N2.m20447a());
        }
    }
}
