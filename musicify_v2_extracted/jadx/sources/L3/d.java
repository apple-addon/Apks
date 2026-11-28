package L3;

import java.util.ArrayList;
import p509z3.A;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f11391d = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p450w4.e f11392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11394c;

    public static void a(int i10, ArrayList arrayList) {
        if (Yf.b.l1(i10, f11391d, 0, 7) == -1 || arrayList.contains(Integer.valueOf(i10))) {
            return;
        }
        arrayList.add(Integer.valueOf(i10));
    }

    public final r b(r rVar) {
        if (!this.f11393b || !this.f11392a.a(rVar)) {
            return rVar;
        }
        r.a aVarA = rVar.a();
        aVarA.f86959n = A.n("application/x-media3-cues");
        aVarA.f86937L = this.f11392a.b(rVar);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(rVar.f86915o);
        String str = rVar.f86912k;
        sb2.append(str != null ? " ".concat(str) : "");
        aVarA.f86956j = sb2.toString();
        aVarA.f86964s = Long.MAX_VALUE;
        return new r(aVarA);
    }
}
