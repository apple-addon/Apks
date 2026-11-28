package ad;

/* JADX INFO: renamed from: ad.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8490j implements InterfaceC8485e, InterfaceC8484d {

    /* JADX INFO: renamed from: a */
    public final Object f29460a;

    /* JADX INFO: renamed from: b */
    public final Object f29461b;

    /* JADX INFO: renamed from: c */
    public volatile C8489i f29462c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC8484d f29463d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8485e.a f29464e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8485e.a f29465f;

    /* JADX INFO: renamed from: g */
    public boolean f29466g;

    public C8490j(Object obj, InterfaceC8485e interfaceC8485e) {
        InterfaceC8485e.a aVar = InterfaceC8485e.a.CLEARED;
        this.f29464e = aVar;
        this.f29465f = aVar;
        this.f29461b = obj;
        this.f29460a = interfaceC8485e;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: a */
    public final boolean mo10984a() {
        boolean z10;
        synchronized (this.f29461b) {
            z10 = this.f29464e == InterfaceC8485e.a.SUCCESS;
        }
        return z10;
    }

    @Override // ad.InterfaceC8485e, ad.InterfaceC8484d
    /* JADX INFO: renamed from: b */
    public final boolean mo10985b() {
        boolean z10;
        synchronized (this.f29461b) {
            try {
                z10 = this.f29463d.mo10985b() || this.f29462c.mo10985b();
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
        synchronized (this.f29461b) {
            try {
                ?? r10 = this.f29460a;
                z10 = (r10 == 0 || r10.mo10986c(this)) && interfaceC8484d.equals(this.f29462c) && this.f29464e != InterfaceC8485e.a.PAUSED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    public final void clear() {
        synchronized (this.f29461b) {
            this.f29466g = false;
            InterfaceC8485e.a aVar = InterfaceC8485e.a.CLEARED;
            this.f29464e = aVar;
            this.f29465f = aVar;
            this.f29463d.clear();
            this.f29462c.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    @Override // ad.InterfaceC8485e
    /* JADX INFO: renamed from: d */
    public final boolean mo10987d(InterfaceC8484d interfaceC8484d) {
        boolean z10;
        synchronized (this.f29461b) {
            try {
                ?? r10 = this.f29460a;
                z10 = (r10 == 0 || r10.mo10987d(this)) && (interfaceC8484d.equals(this.f29462c) || this.f29464e != InterfaceC8485e.a.SUCCESS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [ad.e, java.lang.Object] */
    @Override // ad.InterfaceC8485e
    /* JADX INFO: renamed from: e */
    public final void mo10988e(InterfaceC8484d interfaceC8484d) {
        synchronized (this.f29461b) {
            try {
                if (!interfaceC8484d.equals(this.f29462c)) {
                    this.f29465f = InterfaceC8485e.a.FAILED;
                    return;
                }
                this.f29464e = InterfaceC8485e.a.FAILED;
                ?? r10 = this.f29460a;
                if (r10 != 0) {
                    r10.mo10988e(this);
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
        synchronized (this.f29461b) {
            z10 = this.f29464e == InterfaceC8485e.a.CLEARED;
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: g */
    public final boolean mo10990g(InterfaceC8484d interfaceC8484d) {
        if (!(interfaceC8484d instanceof C8490j)) {
            return false;
        }
        C8490j c8490j = (C8490j) interfaceC8484d;
        if (this.f29462c == null) {
            if (c8490j.f29462c != null) {
                return false;
            }
        } else if (!this.f29462c.mo10990g(c8490j.f29462c)) {
            return false;
        }
        if (this.f29463d == null) {
            return c8490j.f29463d == null;
        }
        return this.f29463d.mo10990g(c8490j.f29463d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ad.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ad.e] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // ad.InterfaceC8485e
    public final InterfaceC8485e getRoot() {
        ?? root;
        synchronized (this.f29461b) {
            try {
                ?? r10 = this.f29460a;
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
        synchronized (this.f29461b) {
            try {
                if (interfaceC8484d.equals(this.f29463d)) {
                    this.f29465f = InterfaceC8485e.a.SUCCESS;
                    return;
                }
                this.f29464e = InterfaceC8485e.a.SUCCESS;
                ?? r10 = this.f29460a;
                if (r10 != 0) {
                    r10.mo10991h(this);
                }
                if (!this.f29465f.m10995a()) {
                    this.f29463d.clear();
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
        synchronized (this.f29461b) {
            try {
                ?? r10 = this.f29460a;
                z10 = (r10 == 0 || r10.mo10992i(this)) && interfaceC8484d.equals(this.f29462c) && !mo10985b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f29461b) {
            z10 = this.f29464e == InterfaceC8485e.a.RUNNING;
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: j */
    public final void mo10993j() {
        synchronized (this.f29461b) {
            try {
                this.f29466g = true;
                try {
                    if (this.f29464e != InterfaceC8485e.a.SUCCESS) {
                        InterfaceC8485e.a aVar = this.f29465f;
                        InterfaceC8485e.a aVar2 = InterfaceC8485e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f29465f = aVar2;
                            this.f29463d.mo10993j();
                        }
                    }
                    if (this.f29466g) {
                        InterfaceC8485e.a aVar3 = this.f29464e;
                        InterfaceC8485e.a aVar4 = InterfaceC8485e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f29464e = aVar4;
                            this.f29462c.mo10993j();
                        }
                    }
                    this.f29466g = false;
                } catch (Throwable th2) {
                    this.f29466g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // ad.InterfaceC8484d
    public final void pause() {
        synchronized (this.f29461b) {
            try {
                if (!this.f29465f.m10995a()) {
                    this.f29465f = InterfaceC8485e.a.PAUSED;
                    this.f29463d.pause();
                }
                if (!this.f29464e.m10995a()) {
                    this.f29464e = InterfaceC8485e.a.PAUSED;
                    this.f29462c.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
