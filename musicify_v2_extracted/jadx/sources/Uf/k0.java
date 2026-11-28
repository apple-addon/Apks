package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0<K, V> extends B<K, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k0<Object, Object> f22814j = new k0<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f22815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f22816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f22818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient k0<V, K> f22819h;

    /* JADX WARN: Multi-variable type inference failed */
    public k0() {
        this.f22815d = null;
        this.f22816e = new Object[0];
        this.f22817f = 0;
        this.f22818g = 0;
        this.f22819h = this;
    }

    @Override // Uf.G
    public final m0.a c() {
        return new m0.a(this, this.f22816e, this.f22817f, this.f22818g);
    }

    @Override // Uf.G
    public final m0.b d() {
        return new m0.b(this, new m0.c(this.f22816e, this.f22817f, this.f22818g));
    }

    @Override // Uf.G, java.util.Map
    public final V get(Object obj) {
        V v9 = (V) m0.l(this.f22815d, this.f22816e, this.f22818g, this.f22817f, obj);
        if (v9 == null) {
            return null;
        }
        return v9;
    }

    @Override // Uf.B
    public final k0 j() {
        return this.f22819h;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22818g;
    }

    public k0(int i10, Object[] objArr) {
        this.f22816e = objArr;
        this.f22818g = i10;
        this.f22817f = 0;
        int iS = i10 >= 2 ? L.s(i10) : 0;
        Object objK = m0.k(objArr, i10, iS, 0);
        if (!(objK instanceof Object[])) {
            this.f22815d = objK;
            Object objK2 = m0.k(objArr, i10, iS, 1);
            if (!(objK2 instanceof Object[])) {
                this.f22819h = new k0<>(objK2, objArr, i10, this);
                return;
            }
            throw ((G.a.C0235a) ((Object[]) objK2)[2]).a();
        }
        throw ((G.a.C0235a) ((Object[]) objK)[2]).a();
    }

    public k0(Object obj, Object[] objArr, int i10, k0<V, K> k0Var) {
        this.f22815d = obj;
        this.f22816e = objArr;
        this.f22817f = 1;
        this.f22818g = i10;
        this.f22819h = k0Var;
    }
}
