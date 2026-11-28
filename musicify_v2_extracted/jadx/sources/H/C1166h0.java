package H;

import Hi.AbstractC1205d;
import Hi.C1202a;
import p426uj.AbstractC6333z;
import p503yi.C6951y;

/* JADX INFO: renamed from: H.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1166h0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5804b;

    public /* synthetic */ C1166h0(Object obj, int i10) {
        this.f5803a = i10;
        this.f5804b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f5804b;
        switch (this.f5803a) {
            case 0:
                return ((I.C0) obj).f6561d.getValue();
            case 1:
                AbstractC1205d abstractC1205d = (AbstractC1205d) obj;
                p288nj.l lVarW = abstractC1205d.W();
                C1202a c1202a = new C1202a(this, 0);
                wj.i iVar = p426uj.m0.f77065a;
                return wj.l.f(abstractC1205d) ? wj.l.c(wj.k.UNABLE_TO_SUBSTITUTE_TYPE, abstractC1205d.toString()) : p426uj.m0.l(abstractC1205d.i(), lVarW, c1202a);
            case 2:
                AbstractC6333z type = ((p426uj.d0) obj).getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                return type;
            default:
                C6951y c6951y = (C6951y) obj;
                return c6951y.r(c6951y.getDescriptor().m().l(), yi.E.c.DECLARED);
        }
    }
}
