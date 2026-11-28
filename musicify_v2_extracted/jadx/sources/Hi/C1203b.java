package Hi;

import Ri.C2042v;
import p503yi.C6951y;

/* JADX INFO: renamed from: Hi.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1203b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6473b;

    public /* synthetic */ C1203b(Object obj, int i10) {
        this.f6472a = i10;
        this.f6473b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f6472a) {
            case 0:
                return new p288nj.h(((AbstractC1205d) this.f6473b).W());
            case 1:
                C2042v c2042v = (C2042v) this.f6473b;
                return p042bi.L.u(c2042v.a(), c2042v.c());
            default:
                C6951y c6951y = (C6951y) this.f6473b;
                p288nj.l lVarJ0 = c6951y.getDescriptor().j0();
                kotlin.jvm.internal.l.f(lVarJ0, "getStaticScope(...)");
                return c6951y.r(lVarJ0, yi.E.c.DECLARED);
        }
    }
}
