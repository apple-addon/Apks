package P;

import Gj.p;
import I.C1250l0;
import I.InterfaceC1274y;
import K.C1522a;
import Nj.C1699g;
import O.R0;
import O.i1;
import O.v1;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f15220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1274y<Float> f15221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1250l0 f15222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final R0.a f15223d = R0.f13848c;

    public i(c cVar, InterfaceC1274y interfaceC1274y, C1250l0 c1250l0) {
        this.f15220a = cVar;
        this.f15221b = interfaceC1274y;
        this.f15222c = c1250l0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object c(i iVar, i1.a aVar, float f10, float f11, C1522a c1522a, p150gi.c cVar) {
        h hVar;
        iVar.getClass();
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f15219c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f15219c = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(iVar, cVar);
            }
        } else {
            hVar = new h(iVar, cVar);
        }
        h hVar2 = hVar;
        Object objA = hVar2.f15217a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar2.f15219c;
        if (i11 == 0) {
            r.b(objA);
            if (Math.abs(f10) == 0.0f || Math.abs(f11) == 0.0f) {
                return p.b(f10, f11, 28);
            }
            hVar2.f15219c = 1;
            InterfaceC1274y<Float> interfaceC1274y = iVar.f15221b;
            b dVar = Math.abs(R6.b.e(interfaceC1274y, 0.0f, f11)) >= Math.abs(f10) ? new Ji.d(interfaceC1274y) : new O6.a(iVar.f15222c);
            float f12 = n.f15243a;
            objA = dVar.a(aVar, new Float(f10), new Float(f11), c1522a, hVar2);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        return ((a) objA).f15197b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // O.v1
    public final Object b(i1.a aVar, float f10, p308oi.l lVar, p150gi.c cVar) throws Throwable {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f15216c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f15216c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objD = gVar.f15214a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f15216c;
        if (i11 == 0) {
            r.b(objD);
            gVar.f15216c = 1;
            objD = d(aVar, f10, lVar, gVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objD);
        }
        a aVar2 = (a) objD;
        return new Float(aVar2.f15196a.floatValue() != 0.0f ? ((Number) aVar2.f15197b.d()).floatValue() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(i1.a aVar, float f10, p308oi.l lVar, p150gi.c cVar) throws Throwable {
        d dVar;
        p308oi.l lVar2;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f15204d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f15204d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objF = dVar.f15202b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f15204d;
        if (i11 == 0) {
            r.b(objF);
            R0.a aVar3 = this.f15223d;
            f fVar = new f(this, f10, lVar, aVar, null);
            dVar.f15201a = lVar;
            dVar.f15204d = 1;
            objF = C1699g.f(aVar3, fVar, dVar);
            if (objF == aVar2) {
                return aVar2;
            }
            lVar2 = lVar;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar2 = dVar.f15201a;
            r.b(objF);
        }
        a aVar4 = (a) objF;
        lVar2.invoke(new Float(0.0f));
        return aVar4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.f15222c.equals(this.f15222c) && kotlin.jvm.internal.l.c(iVar.f15221b, this.f15221b) && iVar.f15220a.equals(this.f15220a);
    }

    public final int hashCode() {
        return this.f15220a.hashCode() + ((this.f15221b.hashCode() + (this.f15222c.hashCode() * 31)) * 31);
    }
}
