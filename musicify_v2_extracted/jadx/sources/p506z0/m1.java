package p506z0;

import N0.e;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 implements e, Iterable<Object>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f86078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86080c;

    public m1(l1 l1Var, int i10, int i11) {
        this.f86078a = l1Var;
        this.f86079b = i10;
        this.f86080c = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return m1Var.f86079b == this.f86079b && m1Var.f86080c == this.f86080c && l.c(m1Var.f86078a, this.f86078a);
    }

    public final int hashCode() {
        return (this.f86078a.hashCode() * 31) + this.f86079b;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        l1 l1Var = this.f86078a;
        if (l1Var.f86074h != this.f86080c) {
            n1.f();
        }
        int i10 = this.f86079b;
        C6954a0 c6954a0S = l1Var.s(i10);
        return c6954a0S != null ? new B1(l1Var, i10, c6954a0S, new C6956b(i10)) : new Z(l1Var, i10 + 1, l1Var.f86067a[(i10 * 5) + 3] + i10);
    }
}
