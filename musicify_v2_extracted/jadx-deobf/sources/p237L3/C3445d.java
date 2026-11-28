package p237L3;

import java.util.ArrayList;
import p512Yf.C7992b;
import p924w4.C24299e;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: L3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3445d {

    /* JADX INFO: renamed from: d */
    public static final int[] f11517d = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: a */
    public C24299e f11518a;

    /* JADX INFO: renamed from: b */
    public boolean f11519b;

    /* JADX INFO: renamed from: c */
    public int f11520c;

    /* JADX INFO: renamed from: a */
    public static void m5336a(int i10, ArrayList arrayList) {
        if (C7992b.m10452l1(i10, f11517d, 0, 7) == -1 || arrayList.contains(Integer.valueOf(i10))) {
            return;
        }
        arrayList.add(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public final C25739r m5337b(C25739r c25739r) {
        if (!this.f11519b || !this.f11518a.mo30516a(c25739r)) {
            return c25739r;
        }
        C25739r.a aVarM32155a = c25739r.m32155a();
        aVarM32155a.f88893n = C25700A.m32069n("application/x-media3-cues");
        aVarM32155a.f88870L = this.f11518a.mo30517b(c25739r);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c25739r.f88847o);
        String str = c25739r.f88843k;
        sb2.append(str != null ? " ".concat(str) : "");
        aVarM32155a.f88889j = sb2.toString();
        aVarM32155a.f88898s = Long.MAX_VALUE;
        return new C25739r(aVarM32155a);
    }
}
