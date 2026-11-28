package p503yi;

import Ei.g0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.p;
import p308oi.a;

/* JADX INFO: renamed from: yi.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6950x implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6951y.a f85796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6951y f85797b;

    public C6950x(C6951y.a aVar, C6951y c6951y) {
        this.f85796a = aVar;
        this.f85797b = c6951y;
    }

    @Override // p308oi.a
    public final Object invoke() {
        List<g0> listN = this.f85796a.b().n();
        l.f(listN, "getDeclaredTypeParameters(...)");
        List<g0> list = listN;
        ArrayList arrayList = new ArrayList(p.A(list, 10));
        for (g0 g0Var : list) {
            l.d(g0Var);
            arrayList.add(new f0(this.f85797b, g0Var));
        }
        return arrayList;
    }
}
