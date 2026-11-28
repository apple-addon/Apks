package p348qj;

import Fi.b;
import Yi.m;
import kotlin.jvm.internal.l;
import p190ij.g;
import p308oi.a;
import p388sj.u;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f74380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f74381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f74382c;

    public C(E e10, m mVar, u uVar) {
        this.f74380a = e10;
        this.f74381b = mVar;
        this.f74382c = uVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        E e10 = this.f74380a;
        H hA = e10.a(e10.f74386a.f74463c);
        l.d(hA);
        InterfaceC6241d<b, g<?>> interfaceC6241d = e10.f74386a.f74461a.f74445e;
        AbstractC6333z returnType = this.f74382c.getReturnType();
        l.f(returnType, "getReturnType(...)");
        return interfaceC6241d.g(hA, this.f74381b, returnType);
    }
}
