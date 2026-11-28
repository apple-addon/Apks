package p303od;

import Ad.m;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;
import p082de.AbstractC4927f;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends AbstractC4927f implements Serializable, Type {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f67370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f67372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f67373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f67374f;

    public g(Class<?> cls, int i10, Object obj, Object obj2, boolean z10) {
        super(false, 21);
        this.f67370b = cls;
        this.f67371c = cls.getName().hashCode() + i10;
        this.f67372d = obj;
        this.f67373e = obj2;
        this.f67374f = z10;
    }

    public abstract g A1(Class<?> cls, m mVar, g gVar, g[] gVarArr);

    public abstract g B1(g gVar);

    public abstract g C1(d dVar);

    public g D1(g gVar) {
        Object obj = gVar.f67373e;
        g gVarF1 = obj != this.f67373e ? F1(obj) : this;
        Object obj2 = this.f67372d;
        Object obj3 = gVar.f67372d;
        return obj3 != obj2 ? gVarF1.G1(obj3) : gVarF1;
    }

    public abstract g E1();

    public abstract g F1(Object obj);

    public abstract g G1(Object obj);

    public abstract boolean equals(Object obj);

    public abstract g h1(int i10);

    public final int hashCode() {
        return this.f67371c;
    }

    public abstract int i1();

    public abstract g j1(Class<?> cls);

    public abstract m k1();

    public g l1() {
        return null;
    }

    public abstract StringBuilder m1(StringBuilder sb2);

    public abstract List<g> n1();

    public g o1() {
        return null;
    }

    @Override // p082de.AbstractC4927f
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public g U0() {
        return null;
    }

    public abstract g r1();

    public boolean t1() {
        return i1() > 0;
    }

    public boolean u1() {
        return (this.f67373e == null && this.f67372d == null) ? false : true;
    }

    public final boolean v1(Class<?> cls) {
        return this.f67370b == cls;
    }

    public boolean w1() {
        return false;
    }

    public abstract boolean x1();

    public final boolean y1() {
        return this.f67370b == Object.class;
    }

    public boolean z1() {
        return false;
    }
}
