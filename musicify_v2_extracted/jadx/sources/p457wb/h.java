package p457wb;

import p020ai.r;
import p476xb.a;
import p476xb.d;
import p496yb.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f82258a;

    public h(c cVar) {
        this.f82258a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p476xb.d
    public final Object a(a aVar, p150gi.c cVar) {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f82257c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f82257c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objE = gVar.f82255a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f82257c;
        if (i11 == 0) {
            r.b(objE);
            p280nb.a aVarE = Oc.c.h().e();
            gVar.f82257c = 1;
            objE = aVarE.e(gVar);
            if (objE == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
        }
        if (!((Boolean) objE).booleanValue()) {
            return d.a.Failure;
        }
        Oc.c.h().e().b(p280nb.a.EnumC0778a.Completed);
        return d.a.ReExecute;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.Authenticate;
    }
}
