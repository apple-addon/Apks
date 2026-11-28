package fk;

import J3.C1334e;
import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class O implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088dk.e f58276a;

    public O(p088dk.e eVar) {
        this.f58276a = eVar;
    }

    @Override // p088dk.e
    public final int c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        Integer numQ = Gj.v.q(name);
        if (numQ != null) {
            return numQ.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid list index"));
    }

    @Override // p088dk.e
    public final int d() {
        return 1;
    }

    @Override // p088dk.e
    public final String e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o10 = (O) obj;
        return kotlin.jvm.internal.l.c(this.f58276a, o10.f58276a) && kotlin.jvm.internal.l.c(h(), o10.h());
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        if (i10 >= 0) {
            return p042bi.x.f36258a;
        }
        StringBuilder sbC = C1334e.c(i10, "Illegal index ", ", ");
        sbC.append(h());
        sbC.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbC.toString().toString());
    }

    @Override // p088dk.e
    public final p088dk.e g(int i10) {
        if (i10 >= 0) {
            return this.f58276a;
        }
        StringBuilder sbC = C1334e.c(i10, "Illegal index ", ", ");
        sbC.append(h());
        sbC.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbC.toString().toString());
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
        return dk.j.b.f56977a;
    }

    public final int hashCode() {
        return h().hashCode() + (this.f58276a.hashCode() * 31);
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        StringBuilder sbC = C1334e.c(i10, "Illegal index ", ", ");
        sbC.append(h());
        sbC.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbC.toString().toString());
    }

    public final String toString() {
        return h() + '(' + this.f58276a + ')';
    }
}
