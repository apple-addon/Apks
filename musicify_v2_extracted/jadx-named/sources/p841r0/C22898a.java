package p841r0;

import java.util.ArrayList;
import p438V0.C6997i0;
import p438V0.C7017y;
import p559b1.AbstractC9746g;
import p559b1.C9743d;
import p559b1.C9744e;
import p559b1.C9751l;

/* JADX INFO: renamed from: r0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22898a {

    /* JADX INFO: renamed from: a */
    public static C9743d f76375a;

    /* JADX INFO: renamed from: a */
    public static final C9743d m29226a() {
        C9743d c9743d = f76375a;
        if (c9743d != null) {
            return c9743d;
        }
        C9743d.a aVar = new C9743d.a("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = C9751l.f35502a;
        C6997i0 c6997i0 = new C6997i0(C7017y.f23605b);
        C9744e c9744e = new C9744e();
        c9744e.m14056f(20.0f, 11.0f);
        ArrayList<AbstractC9746g> arrayList = c9744e.f35392a;
        arrayList.add(new AbstractC9746g.d(7.83f));
        c9744e.m14055e(5.59f, -5.59f);
        c9744e.m14054d(12.0f, 4.0f);
        c9744e.m14055e(-8.0f, 8.0f);
        c9744e.m14055e(8.0f, 8.0f);
        c9744e.m14055e(1.41f, -1.41f);
        c9744e.m14054d(7.83f, 13.0f);
        arrayList.add(new AbstractC9746g.d(20.0f));
        c9744e.m14059i(-2.0f);
        c9744e.m14051a();
        C9743d.a.m14049a(aVar, arrayList, c6997i0);
        C9743d c9743dM14050b = aVar.m14050b();
        f76375a = c9743dM14050b;
        return c9743dM14050b;
    }
}
