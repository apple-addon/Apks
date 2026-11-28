package Sh;

import Rh.f;
import Rh.g;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> implements k<T>, Ah.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<? super T> f20649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ah.b f20650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rh.a<Object> f20652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f20653e;

    public c(k<? super T> kVar) {
        this.f20649a = kVar;
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        if (Eh.b.p(this.f20650b, bVar)) {
            this.f20650b = bVar;
            this.f20649a.a(this);
        }
    }

    @Override // p522zh.k
    public final void b() {
        if (this.f20653e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f20653e) {
                    return;
                }
                if (!this.f20651c) {
                    this.f20653e = true;
                    this.f20651c = true;
                    this.f20649a.b();
                } else {
                    Rh.a<Object> aVar = this.f20652d;
                    if (aVar == null) {
                        aVar = new Rh.a<>();
                        this.f20652d = aVar;
                    }
                    aVar.a(g.COMPLETE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p522zh.k
    public final void c(T t9) {
        Object obj;
        if (this.f20653e) {
            return;
        }
        if (t9 == null) {
            this.f20650b.dispose();
            onError(f.a("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f20653e) {
                    return;
                }
                if (this.f20651c) {
                    Rh.a<Object> aVar = this.f20652d;
                    if (aVar == null) {
                        aVar = new Rh.a<>();
                        this.f20652d = aVar;
                    }
                    aVar.a(t9);
                    return;
                }
                this.f20651c = true;
                this.f20649a.c(t9);
                while (true) {
                    synchronized (this) {
                        try {
                            Rh.a<Object> aVar2 = this.f20652d;
                            if (aVar2 == null) {
                                this.f20651c = false;
                                return;
                            }
                            this.f20652d = null;
                            k<? super T> kVar = this.f20649a;
                            for (Object[] objArr = aVar2.f18297a; objArr != null; objArr = (Object[]) objArr[4]) {
                                for (int i10 = 0; i10 < 4 && (obj = objArr[i10]) != null; i10++) {
                                    if (obj == g.COMPLETE) {
                                        kVar.b();
                                        return;
                                    } else {
                                        if (obj instanceof g.b) {
                                            kVar.onError(((g.b) obj).f18302a);
                                            return;
                                        }
                                        if (obj instanceof g.a) {
                                            kVar.a(null);
                                        } else {
                                            kVar.c(obj);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // Ah.b
    public final void dispose() {
        this.f20653e = true;
        this.f20650b.dispose();
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f20650b.e();
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        if (this.f20653e) {
            Vh.a.a(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f20653e) {
                    if (this.f20651c) {
                        this.f20653e = true;
                        Rh.a<Object> aVar = this.f20652d;
                        if (aVar == null) {
                            aVar = new Rh.a<>();
                            this.f20652d = aVar;
                        }
                        aVar.f18297a[0] = new g.b(th2);
                        return;
                    }
                    this.f20653e = true;
                    this.f20651c = true;
                    z10 = false;
                }
                if (z10) {
                    Vh.a.a(th2);
                } else {
                    this.f20649a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
