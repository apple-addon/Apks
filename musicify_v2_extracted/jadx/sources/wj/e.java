package wj;

import Ei.C;
import Ei.D;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.P;
import java.util.Collection;
import java.util.List;
import p020ai.t;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f82345a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.f f82346b = p087dj.f.q(b.ERROR_MODULE.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f82347c = x.f36258a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f82348d = p020ai.l.b(d.f82344a);

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return null;
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        return null;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        return Fi.g.a.f4448a;
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
        return f82346b;
    }

    @Override // Ei.D
    public final <T> T i0(C capability) {
        kotlin.jvm.internal.l.g(capability, "capability");
        return null;
    }

    @Override // Ei.D
    public final Bi.m j() {
        return (Bi.m) f82348d.getValue();
    }

    @Override // Ei.D
    public final P o0(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // Ei.D
    public final Collection<p087dj.c> s(p087dj.c fqName, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return x.f36258a;
    }

    @Override // Ei.D
    public final boolean w(D targetModule) {
        kotlin.jvm.internal.l.g(targetModule, "targetModule");
        return false;
    }

    @Override // Ei.D
    public final List<D> y0() {
        return f82347c;
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k a() {
        return this;
    }
}
