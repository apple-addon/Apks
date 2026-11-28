package ad;

/* JADX INFO: renamed from: ad.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8482b implements InterfaceC8485e, InterfaceC8484d {

    /* JADX INFO: renamed from: a */
    public final Object f29419a;

    /* JADX INFO: renamed from: b */
    public final Object f29420b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC8484d f29421c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC8484d f29422d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8485e.a f29423e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8485e.a f29424f;

    public C8482b(Object obj, InterfaceC8485e interfaceC8485e) {
        InterfaceC8485e.a aVar = InterfaceC8485e.a.CLEARED;
        this.f29423e = aVar;
        this.f29424f = aVar;
        this.f29419a = obj;
        this.f29420b = interfaceC8485e;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: a */
    public final boolean mo10984a() {
        boolean z10;
        synchronized (this.f29419a) {
            try {
                InterfaceC8485e.a aVar = this.f29423e;
                InterfaceC8485e.a aVar2 = InterfaceC8485e.a.SUCCESS;
                z10 = aVar == aVar2 || this.f29424f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // ad.InterfaceC8485e, ad.InterfaceC8484d
    /* JADX INFO: renamed from: b */
    public final boolean mo10985b() {
        boolean z10;
        synchronized (this.f29419a) {
            try {
                z10 = this.f29421c.mo10985b() || this.f29422d.mo10985b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    @Override // ad.InterfaceC8485e
    /* JADX INFO: renamed from: c */
    public final boolean mo10986c(InterfaceC8484d interfaceC8484d) {
        boolean z10;
        synchronized (this.f29419a) {
            ?? r10 = this.f29420b;
            z10 = (r10 == 0 || r10.mo10986c(this)) && interfaceC8484d.equals(this.f29421c);
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    public final void clear() {
        synchronized (this.f29419a) {
            try {
                InterfaceC8485e.a aVar = InterfaceC8485e.a.CLEARED;
                this.f29423e = aVar;
                this.f29421c.clear();
                if (this.f29424f != aVar) {
                    this.f29424f = aVar;
                    this.f29422d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ad.e, java.lang.Object] */
    @Override // ad.InterfaceC8485e
    /* JADX INFO: renamed from: d */
    public final boolean mo10987d(InterfaceC8484d interfaceC8484d) {
        boolean z10;
        synchronized (this.f29419a) {
            ?? r10 = this.f29420b;
            z10 = r10 == 0 || r10.mo10987d(this);
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ad.e, java.lang.Object] */
    @Override // ad.InterfaceC8485e
    /* JADX INFO: renamed from: e */
    public final void mo10988e(InterfaceC8484d interfaceC8484d) {
        synchronized (this.f29419a) {
            try {
                if (interfaceC8484d.equals(this.f29422d)) {
                    this.f29424f = InterfaceC8485e.a.FAILED;
                    ?? r10 = this.f29420b;
                    if (r10 != 0) {
                        r10.mo10988e(this);
                    }
                    return;
                }
                this.f29423e = InterfaceC8485e.a.FAILED;
                InterfaceC8485e.a aVar = this.f29424f;
                InterfaceC8485e.a aVar2 = InterfaceC8485e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f29424f = aVar2;
                    this.f29422d.mo10993j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: f */
    public final boolean mo10989f() {
        boolean z10;
        synchronized (this.f29419a) {
            try {
                InterfaceC8485e.a aVar = this.f29423e;
                InterfaceC8485e.a aVar2 = InterfaceC8485e.a.CLEARED;
                z10 = aVar == aVar2 && this.f29424f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: g */
    public final boolean mo10990g(InterfaceC8484d interfaceC8484d) {
        if (interfaceC8484d instanceof C8482b) {
            C8482b c8482b = (C8482b) interfaceC8484d;
            if (this.f29421c.mo10990g(c8482b.f29421c) && this.f29422d.mo10990g(c8482b.f29422d)) {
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
    @Override // ad.InterfaceC8485e
    public final InterfaceC8485e getRoot() {
        ?? root;
        synchronized (this.f29419a) {
            try {
                ?? r10 = this.f29420b;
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
    @Override // ad.InterfaceC8485e
    /* JADX INFO: renamed from: h */
    public final void mo10991h(InterfaceC8484d interfaceC8484d) {
        synchronized (this.f29419a) {
            try {
                if (interfaceC8484d.equals(this.f29421c)) {
                    this.f29423e = InterfaceC8485e.a.SUCCESS;
                } else if (interfaceC8484d.equals(this.f29422d)) {
                    this.f29424f = InterfaceC8485e.a.SUCCESS;
                }
                ?? r10 = this.f29420b;
                if (r10 != 0) {
                    r10.mo10991h(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    @Override // ad.InterfaceC8485e
    /* JADX INFO: renamed from: i */
    public final boolean mo10992i(InterfaceC8484d interfaceC8484d) {
        boolean z10;
        boolean zEquals;
        InterfaceC8485e.a aVar;
        synchronized (this.f29419a) {
            ?? r10 = this.f29420b;
            z10 = false;
            if (r10 == 0 || r10.mo10992i(this)) {
                InterfaceC8485e.a aVar2 = this.f29423e;
                InterfaceC8485e.a aVar3 = InterfaceC8485e.a.FAILED;
                if (aVar2 != aVar3) {
                    zEquals = interfaceC8484d.equals(this.f29421c);
                } else {
                    zEquals = interfaceC8484d.equals(this.f29422d) && ((aVar = this.f29424f) == InterfaceC8485e.a.SUCCESS || aVar == aVar3);
                }
                if (zEquals) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f29419a) {
            try {
                InterfaceC8485e.a aVar = this.f29423e;
                InterfaceC8485e.a aVar2 = InterfaceC8485e.a.RUNNING;
                z10 = aVar == aVar2 || this.f29424f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: j */
    public final void mo10993j() {
        synchronized (this.f29419a) {
            try {
                InterfaceC8485e.a aVar = this.f29423e;
                InterfaceC8485e.a aVar2 = InterfaceC8485e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f29423e = aVar2;
                    this.f29421c.mo10993j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ad.InterfaceC8484d
    public final void pause() {
        synchronized (this.f29419a) {
            try {
                InterfaceC8485e.a aVar = this.f29423e;
                InterfaceC8485e.a aVar2 = InterfaceC8485e.a.RUNNING;
                if (aVar == aVar2) {
                    this.f29423e = InterfaceC8485e.a.PAUSED;
                    this.f29421c.pause();
                }
                if (this.f29424f == aVar2) {
                    this.f29424f = InterfaceC8485e.a.PAUSED;
                    this.f29422d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
