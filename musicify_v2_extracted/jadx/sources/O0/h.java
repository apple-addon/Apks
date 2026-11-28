package O0;

import kotlin.jvm.internal.J;
import p308oi.p;
import p308oi.q;
import p312p1.G0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<i.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14363a = new a(1);

        @Override // p308oi.l
        public final Boolean invoke(i.b bVar) {
            return Boolean.valueOf(!(bVar instanceof g));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p<i, i.b, i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6988n f14364a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC6988n interfaceC6988n) {
            super(2);
            this.f14364a = interfaceC6988n;
        }

        @Override // p308oi.p
        public final i invoke(i iVar, i.b bVar) {
            i iVar2 = iVar;
            i.b bVarB = bVar;
            if (bVarB instanceof g) {
                q<i, InterfaceC6988n, Integer, i> qVar = ((g) bVarB).f14362b;
                J.d(3, qVar);
                i.a aVar = i.a.f14365a;
                InterfaceC6988n interfaceC6988n = this.f14364a;
                bVarB = h.b(qVar.invoke(aVar, interfaceC6988n, 0), interfaceC6988n);
            }
            return iVar2.d1(bVarB);
        }
    }

    public static final i a(i iVar, G0.a aVar, q qVar) {
        return iVar.d1(new g(aVar, qVar));
    }

    public static final i b(i iVar, InterfaceC6988n interfaceC6988n) {
        if (iVar.l(a.f14363a)) {
            return iVar;
        }
        interfaceC6988n.z(1219399079);
        i iVar2 = (i) iVar.b(i.a.f14365a, new b(interfaceC6988n));
        interfaceC6988n.N();
        return iVar2;
    }

    public static final i c(i iVar, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(439770924);
        i iVarB = b(iVar, interfaceC6988n);
        interfaceC6988n.J();
        return iVarB;
    }
}
