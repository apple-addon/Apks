package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p<Z> implements v<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v<Z> f10915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f10916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f10917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10919g;

    public p(v vVar, boolean z10, boolean z11, o oVar, m mVar) {
        P0.o.h(vVar, "Argument must not be null");
        this.f10915c = vVar;
        this.f10913a = z10;
        this.f10914b = z11;
        this.f10917e = oVar;
        P0.o.h(mVar, "Argument must not be null");
        this.f10916d = mVar;
    }

    public final synchronized void a() {
        if (this.f10919g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f10918f++;
    }

    @Override // Kc.v
    public final synchronized void b() {
        if (this.f10918f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f10919g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f10919g = true;
        if (this.f10914b) {
            this.f10915c.b();
        }
    }

    @Override // Kc.v
    public final Class<Z> c() {
        return this.f10915c.c();
    }

    public final void d() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f10918f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f10918f = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f10916d.d(this.f10917e, this);
        }
    }

    @Override // Kc.v
    public final Z get() {
        return this.f10915c.get();
    }

    @Override // Kc.v
    public final int getSize() {
        return this.f10915c.getSize();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f10913a + ", listener=" + this.f10916d + ", key=" + this.f10917e + ", acquired=" + this.f10918f + ", isRecycled=" + this.f10919g + ", resource=" + this.f10915c + '}';
    }
}
