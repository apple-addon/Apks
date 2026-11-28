package p422ud;

import J3.B;
import L4.h;
import java.lang.reflect.Member;
import p082de.AbstractC4927f;
import p303od.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class<?> f76725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f76726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76727f;

    public E(C6303a c6303a, Class cls, String str, g gVar) {
        super(c6303a, null);
        this.f76725d = cls;
        this.f76726e = gVar;
        this.f76727f = str;
    }

    @Override // p082de.AbstractC4927f
    public final Class<?> T0() {
        return this.f76726e.f67370b;
    }

    @Override // p082de.AbstractC4927f
    public final g V0() {
        return this.f76726e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!Bd.g.k(E.class, obj)) {
            return false;
        }
        E e10 = (E) obj;
        return e10.f76725d == this.f76725d && e10.f76727f.equals(this.f76727f);
    }

    @Override // p082de.AbstractC4927f
    public final String getName() {
        return this.f76727f;
    }

    @Override // p422ud.g
    public final Class<?> h1() {
        return this.f76725d;
    }

    public final int hashCode() {
        return this.f76727f.hashCode();
    }

    @Override // p422ud.g
    public final Member j1() {
        return null;
    }

    @Override // p422ud.g
    public final Object k1(Object obj) throws IllegalArgumentException {
        throw new IllegalArgumentException(B.a(new StringBuilder("Cannot get virtual property '"), this.f76727f, "'"));
    }

    public final String toString() {
        return "[virtual " + i1() + "]";
    }

    @Override // p422ud.g
    public final AbstractC4927f n1(h hVar) {
        return this;
    }
}
