package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d f29009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile d f29010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e.a f29011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e.a f29012f;

    public b(Object obj, e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f29011e = aVar;
        this.f29012f = aVar;
        this.f29007a = obj;
        this.f29008b = eVar;
    }

    @Override // p015ad.d
    public final boolean a() {
        boolean z10;
        synchronized (this.f29007a) {
            try {
                e.a aVar = this.f29011e;
                e.a aVar2 = e.a.SUCCESS;
                z10 = aVar == aVar2 || this.f29012f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p015ad.e, p015ad.d
    public final boolean b() {
        boolean z10;
        synchronized (this.f29007a) {
            try {
                z10 = this.f29009c.b() || this.f29010d.b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    @Override // p015ad.e
    public final boolean c(d dVar) {
        boolean z10;
        synchronized (this.f29007a) {
            ?? r10 = this.f29008b;
            z10 = (r10 == 0 || r10.c(this)) && dVar.equals(this.f29009c);
        }
        return z10;
    }

    @Override // p015ad.d
    public final void clear() {
        synchronized (this.f29007a) {
            try {
                e.a aVar = e.a.CLEARED;
                this.f29011e = aVar;
                this.f29009c.clear();
                if (this.f29012f != aVar) {
                    this.f29012f = aVar;
                    this.f29010d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ad.e, java.lang.Object] */
    @Override // p015ad.e
    public final boolean d(d dVar) {
        boolean z10;
        synchronized (this.f29007a) {
            ?? r10 = this.f29008b;
            z10 = r10 == 0 || r10.d(this);
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ad.e, java.lang.Object] */
    @Override // p015ad.e
    public final void e(d dVar) {
        synchronized (this.f29007a) {
            try {
                if (dVar.equals(this.f29010d)) {
                    this.f29012f = e.a.FAILED;
                    ?? r10 = this.f29008b;
                    if (r10 != 0) {
                        r10.e(this);
                    }
                    return;
                }
                this.f29011e = e.a.FAILED;
                e.a aVar = this.f29012f;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f29012f = aVar2;
                    this.f29010d.j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p015ad.d
    public final boolean f() {
        boolean z10;
        synchronized (this.f29007a) {
            try {
                e.a aVar = this.f29011e;
                e.a aVar2 = e.a.CLEARED;
                z10 = aVar == aVar2 && this.f29012f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p015ad.d
    public final boolean g(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (this.f29009c.g(bVar.f29009c) && this.f29010d.g(bVar.f29010d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ad.e] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p015ad.e
    public final e getRoot() {
        ?? root;
        synchronized (this.f29007a) {
            try {
                ?? r10 = this.f29008b;
                this = this;
                if (r10 != 0) {
                    root = r10.getRoot();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ad.e, java.lang.Object] */
    @Override // p015ad.e
    public final void h(d dVar) {
        synchronized (this.f29007a) {
            try {
                if (dVar.equals(this.f29009c)) {
                    this.f29011e = e.a.SUCCESS;
                } else if (dVar.equals(this.f29010d)) {
                    this.f29012f = e.a.SUCCESS;
                }
                ?? r10 = this.f29008b;
                if (r10 != 0) {
                    r10.h(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    @Override // p015ad.e
    public final boolean i(d dVar) {
        boolean z10;
        boolean zEquals;
        e.a aVar;
        synchronized (this.f29007a) {
            ?? r10 = this.f29008b;
            z10 = false;
            if (r10 == 0 || r10.i(this)) {
                e.a aVar2 = this.f29011e;
                e.a aVar3 = e.a.FAILED;
                if (aVar2 != aVar3) {
                    zEquals = dVar.equals(this.f29009c);
                } else {
                    zEquals = dVar.equals(this.f29010d) && ((aVar = this.f29012f) == e.a.SUCCESS || aVar == aVar3);
                }
                if (zEquals) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    @Override // p015ad.d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f29007a) {
            try {
                e.a aVar = this.f29011e;
                e.a aVar2 = e.a.RUNNING;
                z10 = aVar == aVar2 || this.f29012f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p015ad.d
    public final void j() {
        synchronized (this.f29007a) {
            try {
                e.a aVar = this.f29011e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f29011e = aVar2;
                    this.f29009c.j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p015ad.d
    public final void pause() {
        synchronized (this.f29007a) {
            try {
                e.a aVar = this.f29011e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar == aVar2) {
                    this.f29011e = e.a.PAUSED;
                    this.f29009c.pause();
                }
                if (this.f29012f == aVar2) {
                    this.f29012f = e.a.PAUSED;
                    this.f29010d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
