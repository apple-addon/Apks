package Ri;

import Ei.k0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: Ri.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2025d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18375b;

    public /* synthetic */ C2025d(Object obj, int i10) {
        this.f18374a = i10;
        this.f18375b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18374a) {
            case 0:
                C2026e c2026e = (C2026e) this.f18375b;
                z zVar = c2026e.f18378c;
                zVar.getClass();
                Collection<Wi.u> collectionValues = ((Map) D1.v.f(zVar.f18451k, z.f18447H[0])).values();
                ArrayList arrayList = new ArrayList();
                for (Wi.u uVar : collectionValues) {
                    Qi.c cVar = c2026e.f18377b.f15907a;
                    p388sj.t tVarA = cVar.f15877d.a(c2026e.f18378c, uVar);
                    if (tVarA != null) {
                        arrayList.add(tVarA);
                    }
                }
                return (p288nj.l[]) Cj.a.b(arrayList).toArray(new p288nj.l[0]);
            default:
                return k0.g((p388sj.j) this.f18375b);
        }
    }
}
