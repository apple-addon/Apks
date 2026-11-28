package Hd;

import Ei.N;
import Ei.S;
import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f6279a;

    public final n a() {
        Context context = this.f6279a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        n nVar = new n();
        nVar.f6280a = Jd.a.a(q.a.f6288a);
        Jd.c cVar = new Jd.c(context);
        nVar.f6281b = cVar;
        nVar.f6282c = Jd.a.a(new Id.l(cVar, new Id.j(cVar)));
        Jd.c cVar2 = nVar.f6281b;
        nVar.f6283d = new p381sa.d(cVar2);
        Zh.a<Od.m> aVarA = Jd.a.a(new Od.n(nVar.f6283d, Jd.a.a(new B5.c(cVar2, 2))));
        nVar.f6284e = aVarA;
        N n10 = new N();
        Jd.c cVar3 = nVar.f6281b;
        S s10 = new S(cVar3, aVarA, n10, 1);
        Zh.a<Executor> aVar = nVar.f6280a;
        Zh.a aVar2 = nVar.f6282c;
        nVar.f6285f = Jd.a.a(new z(new Md.d(aVar, aVar2, s10, aVarA, aVarA), new Nd.m(cVar3, aVar2, aVarA, s10, aVar, aVarA, aVarA), new Nd.p(aVar, aVarA, s10, aVarA)));
        return nVar;
    }
}
