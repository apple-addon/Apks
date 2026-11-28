package p862s0;

import java.util.ArrayList;
import p438V0.C6997i0;
import p438V0.C7017y;
import p559b1.AbstractC9746g;
import p559b1.C9743d;
import p559b1.C9744e;
import p559b1.C9751l;

/* JADX INFO: renamed from: s0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23007c {

    /* JADX INFO: renamed from: a */
    public static C9743d f76894a;

    /* JADX INFO: renamed from: a */
    public static final C9743d m29346a() {
        C9743d c9743d = f76894a;
        if (c9743d != null) {
            return c9743d;
        }
        C9743d.a aVar = new C9743d.a("Filled.LocationOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = C9751l.f35502a;
        C6997i0 c6997i0 = new C6997i0(C7017y.f23605b);
        C9744e c9744e = new C9744e();
        c9744e.m14056f(12.0f, 2.0f);
        ArrayList<AbstractC9746g> arrayList = c9744e.f35392a;
        arrayList.add(new AbstractC9746g.c(8.13f, 2.0f, 5.0f, 5.13f, 5.0f, 9.0f));
        c9744e.m14052b(0.0f, 5.25f, 7.0f, 13.0f, 7.0f, 13.0f);
        c9744e.m14058h(7.0f, -7.75f, 7.0f, -13.0f);
        c9744e.m14052b(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        c9744e.m14051a();
        c9744e.m14056f(12.0f, 11.5f);
        c9744e.m14052b(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        c9744e.m14058h(1.12f, -2.5f, 2.5f, -2.5f);
        c9744e.m14058h(2.5f, 1.12f, 2.5f, 2.5f);
        c9744e.m14058h(-1.12f, 2.5f, -2.5f, 2.5f);
        c9744e.m14051a();
        C9743d.a.m14049a(aVar, arrayList, c6997i0);
        C9743d c9743dM14050b = aVar.m14050b();
        f76894a = c9743dM14050b;
        return c9743dM14050b;
    }
}
