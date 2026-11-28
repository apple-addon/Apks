package p838qj;

import kotlin.jvm.internal.C19981l;
import p127Fi.InterfaceC1436b;
import p515Yi.C8008m;
import p699ij.AbstractC19227g;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import sj.C23230u;

/* JADX INFO: renamed from: qj.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22833D implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C22834E f76097a;

    /* JADX INFO: renamed from: b */
    public final C8008m f76098b;

    /* JADX INFO: renamed from: c */
    public final C23230u f76099c;

    public C22833D(C22834E c22834e, C8008m c8008m, C23230u c23230u) {
        this.f76097a = c22834e;
        this.f76098b = c8008m;
        this.f76099c = c23230u;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C22834E c22834e = this.f76097a;
        AbstractC22837H abstractC22837HM29136a = c22834e.m29136a(c22834e.f76100a.f76178c);
        C19981l.m26522d(abstractC22837HM29136a);
        InterfaceC22848d<InterfaceC1436b, AbstractC19227g<?>> interfaceC22848d = c22834e.f76100a.f76176a.f76159e;
        AbstractC23607z returnType = this.f76099c.getReturnType();
        C19981l.m26524f(returnType, "getReturnType(...)");
        return interfaceC22848d.mo9912e(abstractC22837HM29136a, this.f76098b, returnType);
    }
}
