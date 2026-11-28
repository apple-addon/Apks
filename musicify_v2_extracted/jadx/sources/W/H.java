package W;

import F7.C1127f;
import K.C1525b0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0.f f24402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1127f f24403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.K<Object, a> f24404c = F.W.b();

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f24405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f24406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public H0.h f24408d;

        public a(int i10, Object obj, Object obj2) {
            this.f24405a = obj;
            this.f24406b = obj2;
            this.f24407c = i10;
        }
    }

    public H(L0.f fVar, C1127f c1127f) {
        this.f24402a = fVar;
        this.f24403b = c1127f;
    }

    public final p308oi.p a(Object obj, int i10, Object obj2) {
        F.K<Object, a> k10 = this.f24404c;
        final a aVarD = k10.d(obj);
        if (aVarD != null && aVarD.f24407c == i10 && kotlin.jvm.internal.l.c(aVarD.f24406b, obj2)) {
            H0.h hVar = aVarD.f24408d;
            if (hVar != null) {
                return hVar;
            }
            final H h3 = H.this;
            H0.h hVar2 = new H0.h(818252804, new p308oi.p() { // from class: W.F
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        H h10 = this.f24398a;
                        L l = (L) h10.f24403b.invoke();
                        H.a aVar = aVarD;
                        int iB = aVar.f24407c;
                        int itemCount = l.getItemCount();
                        Object obj5 = aVar.f24405a;
                        if ((iB >= itemCount || !l.f(iB).equals(obj5)) && (iB = l.b(obj5)) != -1) {
                            aVar.f24407c = iB;
                        }
                        if (iB != -1) {
                            interfaceC6988n.P(-1664741271);
                            K.b(l, h10.f24402a, iB, aVar.f24405a, interfaceC6988n, 0);
                        } else {
                            interfaceC6988n.P(-1668376610);
                        }
                        interfaceC6988n.J();
                        boolean zC = interfaceC6988n.C(aVar);
                        Object objA = interfaceC6988n.A();
                        if (zC || objA == InterfaceC6988n.a.f86081a) {
                            objA = new C1525b0(aVar, 3);
                            interfaceC6988n.t(objA);
                        }
                        p506z0.V.c(obj5, (p308oi.l) objA, interfaceC6988n);
                    } else {
                        interfaceC6988n.I();
                    }
                    return Unit.f62964a;
                }
            }, true);
            aVarD.f24408d = hVar2;
            return hVar2;
        }
        final a aVar = new a(i10, obj, obj2);
        k10.m(obj, aVar);
        H0.h hVar3 = aVar.f24408d;
        if (hVar3 != null) {
            return hVar3;
        }
        H0.h hVar4 = new H0.h(818252804, new p308oi.p() { // from class: W.F
            @Override // p308oi.p
            public final Object invoke(Object obj3, Object obj4) {
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    H h10 = this.f24398a;
                    L l = (L) h10.f24403b.invoke();
                    H.a aVar2 = aVar;
                    int iB = aVar2.f24407c;
                    int itemCount = l.getItemCount();
                    Object obj5 = aVar2.f24405a;
                    if ((iB >= itemCount || !l.f(iB).equals(obj5)) && (iB = l.b(obj5)) != -1) {
                        aVar2.f24407c = iB;
                    }
                    if (iB != -1) {
                        interfaceC6988n.P(-1664741271);
                        K.b(l, h10.f24402a, iB, aVar2.f24405a, interfaceC6988n, 0);
                    } else {
                        interfaceC6988n.P(-1668376610);
                    }
                    interfaceC6988n.J();
                    boolean zC = interfaceC6988n.C(aVar2);
                    Object objA = interfaceC6988n.A();
                    if (zC || objA == InterfaceC6988n.a.f86081a) {
                        objA = new C1525b0(aVar2, 3);
                        interfaceC6988n.t(objA);
                    }
                    p506z0.V.c(obj5, (p308oi.l) objA, interfaceC6988n);
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            }
        }, true);
        aVar.f24408d = hVar4;
        return hVar4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        a aVarD = this.f24404c.d(obj);
        if (aVarD != null) {
            return aVarD.f24406b;
        }
        L l = (L) this.f24403b.invoke();
        int iB = l.b(obj);
        if (iB != -1) {
            return l.d(iB);
        }
        return null;
    }
}
