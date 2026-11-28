package Yh;

import Rh.g;
import p522zh.f;
import zk.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements f<T>, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f26982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f26983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rh.a<Object> f26985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f26986e;

    public a(f fVar) {
        this.f26982a = fVar;
    }

    @Override // zk.b
    public final void b() {
        if (this.f26986e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f26986e) {
                    return;
                }
                if (!this.f26984c) {
                    this.f26986e = true;
                    this.f26984c = true;
                    this.f26982a.b();
                } else {
                    Rh.a<Object> aVar = this.f26985d;
                    if (aVar == null) {
                        aVar = new Rh.a<>();
                        this.f26985d = aVar;
                    }
                    aVar.a(g.COMPLETE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zk.b
    public final void c(T t9) {
        Object obj;
        if (this.f26986e) {
            return;
        }
        if (t9 == null) {
            this.f26983b.cancel();
            onError(Rh.f.a("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f26986e) {
                    return;
                }
                if (this.f26984c) {
                    Rh.a<Object> aVar = this.f26985d;
                    if (aVar == null) {
                        aVar = new Rh.a<>();
                        this.f26985d = aVar;
                    }
                    aVar.a(t9);
                    return;
                }
                this.f26984c = true;
                this.f26982a.c(t9);
                while (true) {
                    synchronized (this) {
                        try {
                            Rh.a<Object> aVar2 = this.f26985d;
                            if (aVar2 == null) {
                                this.f26984c = false;
                                return;
                            }
                            this.f26985d = null;
                            f fVar = this.f26982a;
                            for (Object[] objArr = aVar2.f18297a; objArr != null; objArr = (Object[]) objArr[4]) {
                                for (int i10 = 0; i10 < 4 && (obj = objArr[i10]) != null; i10++) {
                                    if (obj == g.COMPLETE) {
                                        fVar.b();
                                        return;
                                    } else {
                                        if (obj instanceof g.b) {
                                            fVar.onError(((g.b) obj).f18302a);
                                            return;
                                        }
                                        if (obj instanceof g.c) {
                                            fVar.d(null);
                                        } else {
                                            fVar.c(obj);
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

    @Override // zk.c
    public final void cancel() {
        this.f26983b.cancel();
    }

    @Override // zk.b
    public final void d(c cVar) {
        if (Qh.g.n(this.f26983b, cVar)) {
            this.f26983b = cVar;
            this.f26982a.d(this);
        }
    }

    @Override // zk.b
    public final void onError(Throwable th2) {
        if (this.f26986e) {
            Vh.a.a(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f26986e) {
                    if (this.f26984c) {
                        this.f26986e = true;
                        Rh.a<Object> aVar = this.f26985d;
                        if (aVar == null) {
                            aVar = new Rh.a<>();
                            this.f26985d = aVar;
                        }
                        aVar.f18297a[0] = new g.b(th2);
                        return;
                    }
                    this.f26986e = true;
                    this.f26984c = true;
                    z10 = false;
                }
                if (z10) {
                    Vh.a.a(th2);
                } else {
                    this.f26982a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // zk.c
    public final void s(long j10) {
        this.f26983b.s(j10);
    }
}
