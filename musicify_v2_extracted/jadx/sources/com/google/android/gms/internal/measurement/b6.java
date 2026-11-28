package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b6 extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z5 f53695e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(Z5 z10, boolean z11, boolean z12) {
        super("log");
        this.f53695e = z10;
        this.f53693c = z11;
        this.f53694d = z12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        a6 a6Var;
        C4735z1.j(1, "log", list);
        int size = list.size();
        C4719x c4719x = InterfaceC4671q.f53848v;
        Z5 z10 = this.f53695e;
        if (size == 1) {
            z10.f53673c.e(a6.zzc, c4646m2.f53817b.a(c4646m2, list.get(0)).e(), Collections.EMPTY_LIST, this.f53693c, this.f53694d);
            return c4719x;
        }
        int i10 = C4735z1.i(c4646m2.f53817b.a(c4646m2, list.get(0)).d().doubleValue());
        if (i10 == 2) {
            a6Var = a6.zzd;
        } else if (i10 == 3) {
            a6Var = a6.zza;
        } else if (i10 != 5) {
            a6Var = i10 != 6 ? a6.zzc : a6.zzb;
        } else {
            a6Var = a6.zze;
        }
        a6 a6Var2 = a6Var;
        String strE = c4646m2.f53817b.a(c4646m2, list.get(1)).e();
        if (list.size() == 2) {
            z10.f53673c.e(a6Var2, strE, Collections.EMPTY_LIST, this.f53693c, this.f53694d);
            return c4719x;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 2; i11 < Math.min(list.size(), 5); i11++) {
            arrayList.add(c4646m2.f53817b.a(c4646m2, list.get(i11)).e());
        }
        z10.f53673c.e(a6Var2, strE, arrayList, this.f53693c, this.f53694d);
        return c4719x;
    }
}
