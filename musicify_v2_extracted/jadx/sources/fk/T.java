package fk;

import J3.C1334e;
import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p088dk.e f58283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p088dk.e f58284c;

    public T(String str, p088dk.e eVar, p088dk.e eVar2) {
        this.f58282a = str;
        this.f58283b = eVar;
        this.f58284c = eVar2;
    }

    @Override // p088dk.e
    public final int c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        Integer numQ = Gj.v.q(name);
        if (numQ != null) {
            return numQ.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // p088dk.e
    public final int d() {
        return 2;
    }

    @Override // p088dk.e
    public final String e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t9 = (T) obj;
        return kotlin.jvm.internal.l.c(this.f58282a, t9.f58282a) && kotlin.jvm.internal.l.c(this.f58283b, t9.f58283b) && kotlin.jvm.internal.l.c(this.f58284c, t9.f58284c);
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        if (i10 >= 0) {
            return p042bi.x.f36258a;
        }
        throw new IllegalArgumentException(J3.B.a(C1334e.c(i10, "Illegal index ", ", "), this.f58282a, " expects only non-negative indices").toString());
    }

    @Override // p088dk.e
    public final p088dk.e g(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(J3.B.a(C1334e.c(i10, "Illegal index ", ", "), this.f58282a, " expects only non-negative indices").toString());
        }
        int i11 = i10 % 2;
        if (i11 == 0) {
            return this.f58283b;
        }
        if (i11 == 1) {
            return this.f58284c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
        return dk.j.c.f56978a;
    }

    @Override // p088dk.e
    public final String h() {
        return this.f58282a;
    }

    public final int hashCode() {
        return this.f58284c.hashCode() + ((this.f58283b.hashCode() + (this.f58282a.hashCode() * 31)) * 31);
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(J3.B.a(C1334e.c(i10, "Illegal index ", ", "), this.f58282a, " expects only non-negative indices").toString());
    }

    public final String toString() {
        return this.f58282a + '(' + this.f58283b + ", " + this.f58284c + ')';
    }
}
