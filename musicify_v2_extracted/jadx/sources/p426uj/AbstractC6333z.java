package p426uj;

import D1.v;
import Fi.a;
import java.util.List;
import p133g1.c;
import p288nj.l;
import p484xj.f;
import vj.g;
import vj.r;

/* JADX INFO: renamed from: uj.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6333z implements a, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77089a;

    public abstract boolean I0();

    public abstract AbstractC6333z J0(g gVar);

    public abstract o0 K0();

    public abstract W U();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC6333z)) {
            return false;
        }
        AbstractC6333z abstractC6333z = (AbstractC6333z) obj;
        if (I0() == abstractC6333z.I0()) {
            return v.m(r.f77928a, K0(), abstractC6333z.K0());
        }
        return false;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        return C6317i.a(U());
    }

    public final int hashCode() {
        int iHashCode;
        int i10 = this.f77089a;
        if (i10 != 0) {
            return i10;
        }
        if (c.l(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (I0() ? 1 : 0) + ((y().hashCode() + (n0().hashCode() * 31)) * 31);
        }
        this.f77089a = iHashCode;
        return iHashCode;
    }

    public abstract l l();

    public abstract Y n0();

    public abstract List<d0> y();
}
