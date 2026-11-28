package U3;

import Uf.AbstractC2495v;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Comparator {
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10;
        n.h hVar = (n.h) obj;
        n.h hVar2 = (n.h) obj2;
        Object objA = (hVar.f22031e && hVar.f22034h) ? n.f21931k : n.f21931k.a();
        String str = hVar.f22017d.f86895Q;
        String str2 = hVar2.f22017d.f86895Q;
        if (Objects.equals(str, str2)) {
            i10 = 0;
        } else if ("PQ".equals(str) || "HLG".equals(str)) {
            i10 = 1;
        } else if ("PQ".equals(str2) || "HLG".equals(str2)) {
            i10 = -1;
        } else {
            i10 = 0;
        }
        AbstractC2495v abstractC2495vF = AbstractC2495v.a.f(i10);
        boolean z10 = hVar.f22032f.f86603F;
        int i11 = hVar.f22036k;
        int i12 = hVar2.f22036k;
        if (z10) {
            abstractC2495vF = abstractC2495vF.b(Integer.valueOf(i11), Integer.valueOf(i12), n.f21931k.a());
        }
        AbstractC2495v abstractC2495vB = abstractC2495vF.c(hVar.f22029a0, hVar2.f22029a0).b(Integer.valueOf(hVar.l), Integer.valueOf(hVar2.l), objA);
        if (hVar.f22025W && hVar.f22027Y) {
            abstractC2495vB = abstractC2495vB.a(hVar.f22028Z, hVar2.f22028Z);
        }
        return abstractC2495vB.c(hVar.f22026X, hVar2.f22026X).b(Integer.valueOf(i11), Integer.valueOf(i12), objA).e();
    }
}
