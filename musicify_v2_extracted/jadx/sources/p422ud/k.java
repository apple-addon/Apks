package p422ud;

import L4.h;
import java.lang.reflect.Member;
import p082de.AbstractC4927f;
import p303od.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f76783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f76784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f76785f;

    public k(l lVar, g gVar, D d10, h hVar, int i10) {
        super(d10, hVar);
        this.f76783d = lVar;
        this.f76784e = gVar;
        this.f76785f = i10;
    }

    @Override // p082de.AbstractC4927f
    public final Class<?> T0() {
        return this.f76784e.f67370b;
    }

    @Override // p082de.AbstractC4927f
    public final g V0() {
        return this.f76784e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!Bd.g.k(k.class, obj)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f76783d.equals(this.f76783d) && kVar.f76785f == this.f76785f;
    }

    @Override // p082de.AbstractC4927f
    public final String getName() {
        return "";
    }

    @Override // p422ud.g
    public final Class<?> h1() {
        return this.f76783d.h1();
    }

    public final int hashCode() {
        return this.f76783d.hashCode() + this.f76785f;
    }

    @Override // p422ud.g
    public final Member j1() {
        return this.f76783d.j1();
    }

    @Override // p422ud.g
    public final Object k1(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of ".concat(this.f76783d.h1().getName()));
    }

    @Override // p422ud.g
    public final AbstractC4927f n1(h hVar) {
        if (hVar == this.f76771c) {
            return this;
        }
        l lVar = this.f76783d;
        h[] hVarArr = lVar.f76786d;
        int i10 = this.f76785f;
        hVarArr[i10] = hVar;
        return lVar.o1(i10);
    }

    public final String toString() {
        return "[parameter #" + this.f76785f + ", annotations: " + this.f76771c + "]";
    }
}
