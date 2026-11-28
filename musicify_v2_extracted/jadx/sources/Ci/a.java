package Ci;

import Bi.h;
import Ei.I;
import Ei.InterfaceC1072e;
import Gj.A;
import Gj.w;
import Hi.N;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Gi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.c f2173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f2174b;

    public a(p408tj.c cVar, N module) {
        l.g(module, "module");
        this.f2173a = cVar;
        this.f2174b = module;
    }

    @Override // Gi.b
    public final boolean a(p087dj.c packageFqName, p087dj.f name) {
        l.g(packageFqName, "packageFqName");
        l.g(name, "name");
        String strE = name.e();
        l.f(strE, "asString(...)");
        return (w.E(strE, "Function", false) || w.E(strE, "KFunction", false) || w.E(strE, "SuspendFunction", false) || w.E(strE, "KSuspendFunction", false)) && g.f2190c.a(packageFqName, strE) != null;
    }

    @Override // Gi.b
    public final Collection<InterfaceC1072e> b(p087dj.c packageFqName) {
        l.g(packageFqName, "packageFqName");
        return z.f36260a;
    }

    @Override // Gi.b
    public final InterfaceC1072e c(p087dj.b classId) {
        l.g(classId, "classId");
        if (classId.f56895c || classId.g()) {
            return null;
        }
        String str = classId.f56894b.f56897a.f56900a;
        if (!A.F(str, "Function", false)) {
            return null;
        }
        g gVar = g.f2190c;
        p087dj.c cVar = classId.f56893a;
        g.a aVarA = gVar.a(cVar, str);
        if (aVarA == null) {
            return null;
        }
        List<I> listF0 = this.f2174b.o0(cVar).f0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF0) {
            if (obj instanceof Bi.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof h) {
                arrayList2.add(obj2);
            }
        }
        Bi.c cVar2 = (h) v.d0(arrayList2);
        if (cVar2 == null) {
            cVar2 = (Bi.c) v.b0(arrayList);
        }
        return new b(this.f2173a, cVar2, aVarA.f2193a, aVarA.f2194b);
    }
}
