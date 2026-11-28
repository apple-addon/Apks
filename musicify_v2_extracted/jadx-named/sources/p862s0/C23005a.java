package p862s0;

import java.util.ArrayList;
import p438V0.C6997i0;
import p438V0.C7017y;
import p559b1.AbstractC9746g;
import p559b1.C9743d;
import p559b1.C9751l;

/* JADX INFO: renamed from: s0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23005a {

    /* JADX INFO: renamed from: a */
    public static C9743d f76892a;

    /* JADX INFO: renamed from: a */
    public static final C9743d m29345a() {
        C9743d c9743d = f76892a;
        if (c9743d != null) {
            return c9743d;
        }
        C9743d.a aVar = new C9743d.a("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = C9751l.f35502a;
        C6997i0 c6997i0 = new C6997i0(C7017y.f23605b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new AbstractC9746g.f(9.0f, 16.17f));
        arrayList.add(new AbstractC9746g.e(4.83f, 12.0f));
        arrayList.add(new AbstractC9746g.m(-1.42f, 1.41f));
        arrayList.add(new AbstractC9746g.e(9.0f, 19.0f));
        arrayList.add(new AbstractC9746g.e(21.0f, 7.0f));
        arrayList.add(new AbstractC9746g.m(-1.41f, -1.41f));
        arrayList.add(AbstractC9746g.b.f35423c);
        C9743d.a.m14049a(aVar, arrayList, c6997i0);
        C9743d c9743dM14050b = aVar.m14050b();
        f76892a = c9743dM14050b;
        return c9743dM14050b;
    }
}
