package p426uj;

import java.util.List;
import kotlin.jvm.internal.l;
import p130fj.n;
import p130fj.q;
import p484xj.d;

/* JADX INFO: renamed from: uj.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6327t extends o0 implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f77077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f77078c;

    public AbstractC6327t(H lowerBound, H upperBound) {
        l.g(lowerBound, "lowerBound");
        l.g(upperBound, "upperBound");
        this.f77077b = lowerBound;
        this.f77078c = upperBound;
    }

    @Override // p426uj.AbstractC6333z
    public boolean I0() {
        return O0().I0();
    }

    public abstract H O0();

    public abstract String P0(q qVar, q qVar2);

    @Override // p426uj.AbstractC6333z
    public W U() {
        return O0().U();
    }

    @Override // p426uj.AbstractC6333z
    public p288nj.l l() {
        return O0().l();
    }

    @Override // p426uj.AbstractC6333z
    public final Y n0() {
        return O0().n0();
    }

    public String toString() {
        return n.f58191c.Y(this);
    }

    @Override // p426uj.AbstractC6333z
    public final List<d0> y() {
        return O0().y();
    }
}
