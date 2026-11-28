package Ad;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f421y = 0;
    public final p303od.g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f422x;

    public a(p303od.g gVar, m mVar, Object obj, Object obj2, Object obj3, boolean z10) {
        super(obj.getClass(), mVar, null, null, gVar.f67371c, obj2, obj3, z10);
        this.l = gVar;
        this.f422x = obj;
    }

    @Override // p303od.g
    public final p303od.g A1(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr) {
        return null;
    }

    @Override // p303od.g
    public final p303od.g B1(p303od.g gVar) {
        return new a(gVar, this.f436j, Array.newInstance(gVar.f67370b, 0), this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public final p303od.g C1(p440vd.d dVar) {
        p303od.g gVar = this.l;
        if (dVar == gVar.f67373e) {
            return this;
        }
        return new a(gVar.F1(dVar), this.f436j, this.f422x, this.f67372d, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    /* JADX INFO: renamed from: E1 */
    public final p303od.g K1() {
        if (this.f67374f) {
            return this;
        }
        return new a(this.l.K1(), this.f436j, this.f422x, this.f67372d, this.f67373e, true);
    }

    @Override // p303od.g
    public final p303od.g F1(Object obj) {
        if (obj == this.f67373e) {
            return this;
        }
        return new a(this.l, this.f436j, this.f422x, this.f67372d, obj, this.f67374f);
    }

    @Override // p303od.g
    public final p303od.g G1(Object obj) {
        if (obj == this.f67372d) {
            return this;
        }
        return new a(this.l, this.f436j, this.f422x, obj, this.f67373e, this.f67374f);
    }

    @Override // p303od.g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == a.class) {
            return this.l.equals(((a) obj).l);
        }
        return false;
    }

    @Override // p303od.g
    public final p303od.g l1() {
        return this.l;
    }

    @Override // p303od.g
    public final StringBuilder m1(StringBuilder sb2) {
        sb2.append('[');
        return this.l.m1(sb2);
    }

    @Override // p303od.g
    public final boolean t1() {
        return this.l.t1();
    }

    public final String toString() {
        return "[array type, component type: " + this.l + "]";
    }

    @Override // p303od.g
    public final boolean u1() {
        return super.u1() || this.l.u1();
    }

    @Override // p303od.g
    public final boolean x1() {
        return true;
    }
}
