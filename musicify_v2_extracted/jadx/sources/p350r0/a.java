package p350r0;

import V0.C2558y;
import V0.i0;
import java.util.ArrayList;
import p025b1.d;
import p025b1.e;
import p025b1.g;
import p025b1.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f74657a;

    public static final d a() {
        d dVar = f74657a;
        if (dVar != null) {
            return dVar;
        }
        d.a aVar = new d.a("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = l.f34960a;
        i0 i0Var = new i0(C2558y.f23304b);
        e eVar = new e();
        eVar.f(20.0f, 11.0f);
        ArrayList<g> arrayList = eVar.f34852a;
        arrayList.add(new g.d(7.83f));
        eVar.e(5.59f, -5.59f);
        eVar.d(12.0f, 4.0f);
        eVar.e(-8.0f, 8.0f);
        eVar.e(8.0f, 8.0f);
        eVar.e(1.41f, -1.41f);
        eVar.d(7.83f, 13.0f);
        arrayList.add(new g.d(20.0f));
        eVar.i(-2.0f);
        eVar.a();
        d.a.a(aVar, arrayList, i0Var);
        d dVarB = aVar.b();
        f74657a = dVarB;
        return dVarB;
    }
}
