package Hi;

import Ui.InterfaceC2501b;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p503yi.C6951y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6386b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f6385a = i10;
        this.f6386b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.util.Map] */
    @Override // p308oi.a
    public final Object invoke() {
        p190ij.j jVar;
        Fi.p pVar;
        Object obj = this.f6386b;
        switch (this.f6385a) {
            case 0:
                H h3 = (H) obj;
                if (h3.isEmpty()) {
                    return nj.l.b.f66134b;
                }
                List<Ei.I> listF0 = h3.f0();
                ArrayList arrayList = new ArrayList(p042bi.p.A(listF0, 10));
                Iterator<T> it = listF0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Ei.I) it.next()).l());
                }
                N n10 = h3.f6388c;
                p087dj.c cVar = h3.f6389d;
                return nj.b.a.a("package view scope for " + cVar + " in " + n10.getName(), p042bi.v.v0(new Y(n10, cVar), arrayList));
            case 1:
                Object obj2 = Oi.f.f15175a;
                InterfaceC2501b interfaceC2501b = ((Oi.k) obj).f15168d;
                Ui.m mVar = interfaceC2501b instanceof Ui.m ? (Ui.m) interfaceC2501b : null;
                if (mVar == null || (pVar = (Fi.p) Oi.f.f15176b.get(mVar.d().e())) == null) {
                    jVar = null;
                } else {
                    p087dj.c topLevelFqName = Bi.s.a.f1543v;
                    kotlin.jvm.internal.l.g(topLevelFqName, "topLevelFqName");
                    jVar = new p190ij.j(new p087dj.b(topLevelFqName.b(), topLevelFqName.f56897a.f()), p087dj.f.o(pVar.name()));
                }
                Map mapO = jVar != null ? p042bi.G.o(new Pair(Oi.d.f15172c, jVar)) : null;
                return mapO == null ? p042bi.y.f36259a : mapO;
            case 2:
                return ((Ri.L) obj).k();
            case 3:
                Yb.f.dismissModalBottomSheet$default((LibraryComposeContentFragment) obj, null, 1, null);
                return Unit.f62964a;
            default:
                C6951y c6951y = (C6951y) obj;
                if (c6951y.f85799b.isAnonymousClass()) {
                    return null;
                }
                p087dj.b bVarA = c6951y.A();
                if (bVarA.f56895c) {
                    return null;
                }
                return bVarA.a().f56897a.f56900a;
        }
    }
}
