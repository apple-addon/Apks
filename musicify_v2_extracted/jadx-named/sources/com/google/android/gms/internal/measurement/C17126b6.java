package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17126b6 extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final boolean f55137c;

    /* JADX INFO: renamed from: d */
    public final boolean f55138d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C17110Z5 f55139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17126b6(C17110Z5 c17110z5, boolean z10, boolean z11) {
        super("log");
        this.f55139e = c17110z5;
        this.f55137c = z10;
        this.f55138d = z11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        EnumC17118a6 enumC17118a6;
        C17294z1.m21764j(1, "log", list);
        int size = list.size();
        C17278x c17278x = InterfaceC17229q.f55292v;
        C17110Z5 c17110z5 = this.f55139e;
        if (size == 1) {
            c17110z5.f55117c.m4755e(EnumC17118a6.zzc, c17204m2.f55261b.m20744a(c17204m2, list.get(0)).mo21456e(), Collections.EMPTY_LIST, this.f55137c, this.f55138d);
            return c17278x;
        }
        int iM21763i = C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, list.get(0)).mo21455d().doubleValue());
        if (iM21763i == 2) {
            enumC17118a6 = EnumC17118a6.zzd;
        } else if (iM21763i == 3) {
            enumC17118a6 = EnumC17118a6.zza;
        } else if (iM21763i != 5) {
            enumC17118a6 = iM21763i != 6 ? EnumC17118a6.zzc : EnumC17118a6.zzb;
        } else {
            enumC17118a6 = EnumC17118a6.zze;
        }
        EnumC17118a6 enumC17118a7 = enumC17118a6;
        String strMo21456e = c17204m2.f55261b.m20744a(c17204m2, list.get(1)).mo21456e();
        if (list.size() == 2) {
            c17110z5.f55117c.m4755e(enumC17118a7, strMo21456e, Collections.EMPTY_LIST, this.f55137c, this.f55138d);
            return c17278x;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 2; i10 < Math.min(list.size(), 5); i10++) {
            arrayList.add(c17204m2.f55261b.m20744a(c17204m2, list.get(i10)).mo21456e());
        }
        c17110z5.f55117c.m4755e(enumC17118a7, strMo21456e, arrayList, this.f55137c, this.f55138d);
        return c17278x;
    }
}
