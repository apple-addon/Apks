package p371s0;

import V0.C2558y;
import V0.i0;
import java.util.ArrayList;
import p025b1.d;
import p025b1.g;
import p025b1.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f75166a;

    public static final d a() {
        d dVar = f75166a;
        if (dVar != null) {
            return dVar;
        }
        d.a aVar = new d.a("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = l.f34960a;
        i0 i0Var = new i0(C2558y.f23304b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new g.f(9.0f, 16.17f));
        arrayList.add(new g.e(4.83f, 12.0f));
        arrayList.add(new g.m(-1.42f, 1.41f));
        arrayList.add(new g.e(9.0f, 19.0f));
        arrayList.add(new g.e(21.0f, 7.0f));
        arrayList.add(new g.m(-1.41f, -1.41f));
        arrayList.add(g.b.f34882c);
        d.a.a(aVar, arrayList, i0Var);
        d dVarB = aVar.b();
        f75166a = dVarB;
        return dVarB;
    }
}
