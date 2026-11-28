package gk;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f58934a;

    public o(p308oi.a<? extends p088dk.e> aVar) {
        this.f58934a = p020ai.l.b(aVar);
    }

    public final p088dk.e a() {
        return (p088dk.e) this.f58934a.getValue();
    }

    @Override // p088dk.e
    public final int c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        return a().c(name);
    }

    @Override // p088dk.e
    public final int d() {
        return a().d();
    }

    @Override // p088dk.e
    public final String e(int i10) {
        return a().e(i10);
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        return a().f(i10);
    }

    @Override // p088dk.e
    public final p088dk.e g(int i10) {
        return a().g(i10);
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
        return a().getKind();
    }

    @Override // p088dk.e
    public final String h() {
        return a().h();
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        return a().i(i10);
    }
}
