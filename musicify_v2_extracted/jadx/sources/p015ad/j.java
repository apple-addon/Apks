package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile i f29048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile d f29049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e.a f29050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e.a f29051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29052g;

    public j(Object obj, e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f29050e = aVar;
        this.f29051f = aVar;
        this.f29047b = obj;
        this.f29046a = eVar;
    }

    @Override // p015ad.d
    public final boolean a() {
        boolean z10;
        synchronized (this.f29047b) {
            z10 = this.f29050e == e.a.SUCCESS;
        }
        return z10;
    }

    @Override // p015ad.e, p015ad.d
    public final boolean b() {
        boolean z10;
        synchronized (this.f29047b) {
            try {
                z10 = this.f29049d.b() || this.f29048c.b();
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
        synchronized (this.f29047b) {
            try {
                ?? r10 = this.f29046a;
                z10 = (r10 == 0 || r10.c(this)) && dVar.equals(this.f29048c) && this.f29050e != e.a.PAUSED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p015ad.d
    public final void clear() {
        synchronized (this.f29047b) {
            this.f29052g = false;
            e.a aVar = e.a.CLEARED;
            this.f29050e = aVar;
            this.f29051f = aVar;
            this.f29049d.clear();
            this.f29048c.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    @Override // p015ad.e
    public final boolean d(d dVar) {
        boolean z10;
        synchronized (this.f29047b) {
            try {
                ?? r10 = this.f29046a;
                z10 = (r10 == 0 || r10.d(this)) && (dVar.equals(this.f29048c) || this.f29050e != e.a.SUCCESS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ad.e, java.lang.Object] */
    @Override // p015ad.e
    public final void e(d dVar) {
        synchronized (this.f29047b) {
            try {
                if (!dVar.equals(this.f29048c)) {
                    this.f29051f = e.a.FAILED;
                    return;
                }
                this.f29050e = e.a.FAILED;
                ?? r10 = this.f29046a;
                if (r10 != 0) {
                    r10.e(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p015ad.d
    public final boolean f() {
        boolean z10;
        synchronized (this.f29047b) {
            z10 = this.f29050e == e.a.CLEARED;
        }
        return z10;
    }

    @Override // p015ad.d
    public final boolean g(d dVar) {
        if (!(dVar instanceof j)) {
            return false;
        }
        j jVar = (j) dVar;
        if (this.f29048c == null) {
            if (jVar.f29048c != null) {
                return false;
            }
        } else if (!this.f29048c.g(jVar.f29048c)) {
            return false;
        }
        if (this.f29049d == null) {
            return jVar.f29049d == null;
        }
        return this.f29049d.g(jVar.f29049d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ad.e] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p015ad.e
    public final e getRoot() {
        ?? root;
        synchronized (this.f29047b) {
            try {
                ?? r10 = this.f29046a;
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
        synchronized (this.f29047b) {
            try {
                if (dVar.equals(this.f29049d)) {
                    this.f29051f = e.a.SUCCESS;
                    return;
                }
                this.f29050e = e.a.SUCCESS;
                ?? r10 = this.f29046a;
                if (r10 != 0) {
                    r10.h(this);
                }
                if (!this.f29051f.a()) {
                    this.f29049d.clear();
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
        synchronized (this.f29047b) {
            try {
                ?? r10 = this.f29046a;
                z10 = (r10 == 0 || r10.i(this)) && dVar.equals(this.f29048c) && !b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p015ad.d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f29047b) {
            z10 = this.f29050e == e.a.RUNNING;
        }
        return z10;
    }

    @Override // p015ad.d
    public final void j() {
        synchronized (this.f29047b) {
            try {
                this.f29052g = true;
                try {
                    if (this.f29050e != e.a.SUCCESS) {
                        e.a aVar = this.f29051f;
                        e.a aVar2 = e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f29051f = aVar2;
                            this.f29049d.j();
                        }
                    }
                    if (this.f29052g) {
                        e.a aVar3 = this.f29050e;
                        e.a aVar4 = e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f29050e = aVar4;
                            this.f29048c.j();
                        }
                    }
                    this.f29052g = false;
                } catch (Throwable th2) {
                    this.f29052g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // p015ad.d
    public final void pause() {
        synchronized (this.f29047b) {
            try {
                if (!this.f29051f.a()) {
                    this.f29051f = e.a.PAUSED;
                    this.f29049d.pause();
                }
                if (!this.f29050e.a()) {
                    this.f29050e = e.a.PAUSED;
                    this.f29048c.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
