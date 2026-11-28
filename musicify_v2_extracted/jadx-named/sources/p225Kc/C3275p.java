package p225Kc;

import p315P0.C4569o;

/* JADX INFO: renamed from: Kc.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3275p<Z> implements InterfaceC3281v<Z> {

    /* JADX INFO: renamed from: a */
    public final boolean f11038a;

    /* JADX INFO: renamed from: b */
    public final boolean f11039b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3281v<Z> f11040c;

    /* JADX INFO: renamed from: d */
    public final C3272m f11041d;

    /* JADX INFO: renamed from: e */
    public final C3274o f11042e;

    /* JADX INFO: renamed from: f */
    public int f11043f;

    /* JADX INFO: renamed from: g */
    public boolean f11044g;

    public C3275p(InterfaceC3281v interfaceC3281v, boolean z10, boolean z11, C3274o c3274o, C3272m c3272m) {
        C4569o.m6867h(interfaceC3281v, "Argument must not be null");
        this.f11040c = interfaceC3281v;
        this.f11038a = z10;
        this.f11039b = z11;
        this.f11042e = c3274o;
        C4569o.m6867h(c3272m, "Argument must not be null");
        this.f11041d = c3272m;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5161a() {
        if (this.f11044g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f11043f++;
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final synchronized void mo5162b() {
        if (this.f11043f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f11044g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f11044g = true;
        if (this.f11039b) {
            this.f11040c.mo5162b();
        }
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<Z> mo5163c() {
        return this.f11040c.mo5163c();
    }

    /* JADX INFO: renamed from: d */
    public final void m5164d() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f11043f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f11043f = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f11041d.m5150d(this.f11042e, this);
        }
    }

    @Override // p225Kc.InterfaceC3281v
    public final Z get() {
        return this.f11040c.get();
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        return this.f11040c.getSize();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f11038a + ", listener=" + this.f11041d + ", key=" + this.f11042e + ", acquired=" + this.f11043f + ", isRecycled=" + this.f11044g + ", resource=" + this.f11040c + '}';
    }
}
