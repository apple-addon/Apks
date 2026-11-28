package p195J3;

import p047C3.C0549w;
import p118F9.C1356b;
import p196J4.BinderC2820z1;
import p196J4.C2694e1;
import p413Tf.InterfaceC6463e;
import p458W0.InterfaceC7374i;
import p807p0.C21297B;
import p807p0.C21300D;
import p807p0.C21304H;
import p807p0.C21329d0;
import p807p0.EnumC21348n;
import p807p0.InterfaceC21301E;
import p924w4.C24297c;

/* JADX INFO: renamed from: J3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2509l implements C0549w.a, BinderC2820z1.a, InterfaceC6463e, InterfaceC7374i, InterfaceC21301E {
    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        return Long.valueOf(((C24297c) obj).f82038b);
    }

    @Override // p807p0.InterfaceC21301E
    /* JADX INFO: renamed from: c */
    public C21300D mo3580c(C21329d0 c21329d0) {
        C21297B c21297b = c21329d0.f69269c;
        return C21304H.m28063e(new C21300D(c21297b.m28056a(c21297b.f69171a), c21297b.m28056a(c21297b.f69172b), c21329d0.m28084a() == EnumC21348n.CROSSED), c21329d0);
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        c2694e1.f8600i.m1055f(26, new C1356b(1));
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        return d10;
    }
}
