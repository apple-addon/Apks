package fk;

import H.C1151a;
import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p088dk.d f58316b;

    public g0(String str, p088dk.d kind) {
        kotlin.jvm.internal.l.g(kind, "kind");
        this.f58315a = str;
        this.f58316b = kind;
    }

    public final void a() {
        throw new IllegalStateException(J3.B.a(new StringBuilder("Primitive descriptor "), this.f58315a, " does not have elements"));
    }

    @Override // p088dk.e
    public final int c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        a();
        throw null;
    }

    @Override // p088dk.e
    public final int d() {
        return 0;
    }

    @Override // p088dk.e
    public final String e(int i10) {
        a();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (kotlin.jvm.internal.l.c(this.f58315a, g0Var.f58315a)) {
            if (kotlin.jvm.internal.l.c(this.f58316b, g0Var.f58316b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        a();
        throw null;
    }

    @Override // p088dk.e
    public final p088dk.e g(int i10) {
        a();
        throw null;
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
        return this.f58316b;
    }

    @Override // p088dk.e
    public final String h() {
        return this.f58315a;
    }

    public final int hashCode() {
        return (this.f58316b.hashCode() * 31) + this.f58315a.hashCode();
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        a();
        throw null;
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("PrimitiveDescriptor("), this.f58315a, ')');
    }
}
