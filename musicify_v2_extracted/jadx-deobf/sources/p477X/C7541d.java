package p477X;

import p048C4.C0558f;
import p234L0.C3408a;
import p234L0.C3428u;
import p803oi.InterfaceC21222a;
import p984z0.C25512C0;

/* JADX INFO: renamed from: X.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7541d extends AbstractC7532U {

    /* JADX INFO: renamed from: K */
    public static final C3428u f25619K = C3408a.m5312q(new C7540c(0), new C7539b(0));

    /* JADX INFO: renamed from: J */
    public final C25512C0 f25620J;

    public C7541d(int i10, float f10, InterfaceC21222a<Integer> interfaceC21222a) {
        super(i10, f10);
        this.f25620J = C0558f.m1093h(interfaceC21222a);
    }

    @Override // p477X.AbstractC7532U
    /* JADX INFO: renamed from: o */
    public final int mo9986o() {
        return ((Number) ((InterfaceC21222a) this.f25620J.getValue()).invoke()).intValue();
    }
}
