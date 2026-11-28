package fk;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements p088dk.e, InterfaceC4969l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088dk.e f58325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f58326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f58327c;

    public j0(p088dk.e original) {
        kotlin.jvm.internal.l.g(original, "original");
        this.f58325a = original;
        this.f58326b = original.h() + '?';
        this.f58327c = C4956a0.a(original);
    }

    @Override // fk.InterfaceC4969l
    public final Set<String> a() {
        return this.f58327c;
    }

    @Override // p088dk.e
    public final boolean b() {
        return true;
    }

    @Override // p088dk.e
    public final int c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        return this.f58325a.c(name);
    }

    @Override // p088dk.e
    public final int d() {
        return this.f58325a.d();
    }

    @Override // p088dk.e
    public final String e(int i10) {
        return this.f58325a.e(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            return kotlin.jvm.internal.l.c(this.f58325a, ((j0) obj).f58325a);
        }
        return false;
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        return this.f58325a.f(i10);
    }

    @Override // p088dk.e
    public final p088dk.e g(int i10) {
        return this.f58325a.g(i10);
    }

    @Override // p088dk.e
    public final List<Annotation> getAnnotations() {
        return this.f58325a.getAnnotations();
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
        return this.f58325a.getKind();
    }

    @Override // p088dk.e
    public final String h() {
        return this.f58326b;
    }

    public final int hashCode() {
        return this.f58325a.hashCode() * 31;
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        return this.f58325a.i(i10);
    }

    @Override // p088dk.e
    public final boolean isInline() {
        return this.f58325a.isInline();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f58325a);
        sb2.append('?');
        return sb2.toString();
    }
}
