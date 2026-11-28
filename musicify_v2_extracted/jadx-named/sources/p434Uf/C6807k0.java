package p434Uf;

/* JADX INFO: renamed from: Uf.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6807k0<K, V> extends AbstractC6762B<K, V> {

    /* JADX INFO: renamed from: j */
    public static final C6807k0<Object, Object> f23106j = new C6807k0<>();

    /* JADX INFO: renamed from: d */
    public final transient Object f23107d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f23108e;

    /* JADX INFO: renamed from: f */
    public final transient int f23109f;

    /* JADX INFO: renamed from: g */
    public final transient int f23110g;

    /* JADX INFO: renamed from: h */
    public final transient C6807k0<V, K> f23111h;

    /* JADX WARN: Multi-variable type inference failed */
    public C6807k0() {
        this.f23107d = null;
        this.f23108e = new Object[0];
        this.f23109f = 0;
        this.f23110g = 0;
        this.f23111h = this;
    }

    @Override // p434Uf.AbstractC6767G
    /* JADX INFO: renamed from: c */
    public final C6811m0.a mo9133c() {
        return new C6811m0.a(this, this.f23108e, this.f23109f, this.f23110g);
    }

    @Override // p434Uf.AbstractC6767G
    /* JADX INFO: renamed from: d */
    public final C6811m0.b mo9134d() {
        return new C6811m0.b(this, new C6811m0.c(this.f23108e, this.f23109f, this.f23110g));
    }

    @Override // p434Uf.AbstractC6767G, java.util.Map
    public final V get(Object obj) {
        V v9 = (V) C6811m0.m9201l(this.f23107d, this.f23108e, this.f23110g, this.f23109f, obj);
        if (v9 == null) {
            return null;
        }
        return v9;
    }

    @Override // p434Uf.AbstractC6762B
    /* JADX INFO: renamed from: j */
    public final C6807k0 mo9095j() {
        return this.f23111h;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f23110g;
    }

    public C6807k0(int i10, Object[] objArr) {
        this.f23108e = objArr;
        this.f23110g = i10;
        this.f23109f = 0;
        int iM9151s = i10 >= 2 ? AbstractC6772L.m9151s(i10) : 0;
        Object objM9200k = C6811m0.m9200k(objArr, i10, iM9151s, 0);
        if (!(objM9200k instanceof Object[])) {
            this.f23107d = objM9200k;
            Object objM9200k2 = C6811m0.m9200k(objArr, i10, iM9151s, 1);
            if (!(objM9200k2 instanceof Object[])) {
                this.f23111h = new C6807k0<>(objM9200k2, objArr, i10, this);
                return;
            }
            throw ((AbstractC6767G.a.C26041a) ((Object[]) objM9200k2)[2]).m9137a();
        }
        throw ((AbstractC6767G.a.C26041a) ((Object[]) objM9200k)[2]).m9137a();
    }

    public C6807k0(Object obj, Object[] objArr, int i10, C6807k0<V, K> c6807k0) {
        this.f23107d = obj;
        this.f23108e = objArr;
        this.f23109f = 1;
        this.f23110g = i10;
        this.f23111h = c6807k0;
    }
}
