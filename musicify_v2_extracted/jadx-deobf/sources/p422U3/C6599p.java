package p422U3;

import java.util.Comparator;
import java.util.Objects;
import p434Uf.AbstractC6828v;

/* JADX INFO: renamed from: U3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6599p implements Comparator {
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10;
        C6597n.h hVar = (C6597n.h) obj;
        C6597n.h hVar2 = (C6597n.h) obj2;
        Object objMo9188a = (hVar.f22313e && hVar.f22316h) ? C6597n.f22211k : C6597n.f22211k.mo9188a();
        String str = hVar.f22299d.f88826Q;
        String str2 = hVar2.f22299d.f88826Q;
        if (Objects.equals(str, str2)) {
            i10 = 0;
        } else if ("PQ".equals(str) || "HLG".equals(str)) {
            i10 = 1;
        } else if ("PQ".equals(str2) || "HLG".equals(str2)) {
            i10 = -1;
        } else {
            i10 = 0;
        }
        AbstractC6828v abstractC6828vM9231f = AbstractC6828v.a.m9231f(i10);
        boolean z10 = hVar.f22314f.f88525F;
        int i11 = hVar.f22318k;
        int i12 = hVar2.f22318k;
        if (z10) {
            abstractC6828vM9231f = abstractC6828vM9231f.mo9227b(Integer.valueOf(i11), Integer.valueOf(i12), C6597n.f22211k.mo9188a());
        }
        AbstractC6828v abstractC6828vMo9227b = abstractC6828vM9231f.mo9228c(hVar.f22311a0, hVar2.f22311a0).mo9227b(Integer.valueOf(hVar.f22319l), Integer.valueOf(hVar2.f22319l), objMo9188a);
        if (hVar.f22307W && hVar.f22309Y) {
            abstractC6828vMo9227b = abstractC6828vMo9227b.mo9226a(hVar.f22310Z, hVar2.f22310Z);
        }
        return abstractC6828vMo9227b.mo9228c(hVar.f22308X, hVar2.f22308X).mo9227b(Integer.valueOf(i11), Integer.valueOf(i12), objMo9188a).mo9230e();
    }
}
