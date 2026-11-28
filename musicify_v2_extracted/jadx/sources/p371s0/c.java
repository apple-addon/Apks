package p371s0;

import V0.C2558y;
import V0.i0;
import java.util.ArrayList;
import p025b1.d;
import p025b1.e;
import p025b1.g;
import p025b1.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f75168a;

    public static final d a() {
        d dVar = f75168a;
        if (dVar != null) {
            return dVar;
        }
        d.a aVar = new d.a("Filled.LocationOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = l.f34960a;
        i0 i0Var = new i0(C2558y.f23304b);
        e eVar = new e();
        eVar.f(12.0f, 2.0f);
        ArrayList<g> arrayList = eVar.f34852a;
        arrayList.add(new g.c(8.13f, 2.0f, 5.0f, 5.13f, 5.0f, 9.0f));
        eVar.b(0.0f, 5.25f, 7.0f, 13.0f, 7.0f, 13.0f);
        eVar.h(7.0f, -7.75f, 7.0f, -13.0f);
        eVar.b(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        eVar.a();
        eVar.f(12.0f, 11.5f);
        eVar.b(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        eVar.h(1.12f, -2.5f, 2.5f, -2.5f);
        eVar.h(2.5f, 1.12f, 2.5f, 2.5f);
        eVar.h(-1.12f, 2.5f, -2.5f, 2.5f);
        eVar.a();
        d.a.a(aVar, arrayList, i0Var);
        d dVarB = aVar.b();
        f75168a = dVarB;
        return dVarB;
    }
}
