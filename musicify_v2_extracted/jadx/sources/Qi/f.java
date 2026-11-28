package Qi;

import Bi.s;
import Fj.q;
import Fj.t;
import Fj.x;
import Ui.InterfaceC2500a;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Fi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f15899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ui.d f15900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.h<InterfaceC2500a, Fi.b> f15902d;

    public f(i c10, Ui.d annotationOwner, boolean z10) {
        l.g(c10, "c");
        l.g(annotationOwner, "annotationOwner");
        this.f15899a = c10;
        this.f15900b = annotationOwner;
        this.f15901c = z10;
        this.f15902d = c10.f15907a.f15874a.f(new e(this, 0));
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c cVar) {
        return Fi.g.b.b(this, cVar);
    }

    @Override // Fi.g
    public final boolean isEmpty() {
        return this.f15900b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<Fi.b> iterator() {
        Ui.d dVar = this.f15900b;
        x xVarH = t.H(v.Q(dVar.getAnnotations()), this.f15902d);
        p087dj.f fVar = Oi.d.f15170a;
        return new Fj.e.a(t.C(t.K(xVarH, Oi.d.a(s.a.f1534m, dVar, this.f15899a)), new q(0)));
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c fqName) {
        Fi.b bVarInvoke;
        l.g(fqName, "fqName");
        Ui.d dVar = this.f15900b;
        InterfaceC2500a interfaceC2500aX = dVar.x(fqName);
        if (interfaceC2500aX != null && (bVarInvoke = this.f15902d.invoke(interfaceC2500aX)) != null) {
            return bVarInvoke;
        }
        p087dj.f fVar = Oi.d.f15170a;
        return Oi.d.a(fqName, dVar, this.f15899a);
    }
}
