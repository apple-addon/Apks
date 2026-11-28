package p514Yh;

import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p353Qh.EnumC4810g;
import p374Rh.C5429a;
import p374Rh.C5434f;
import p374Rh.EnumC5435g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Yh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7995a<T> implements InterfaceC25920f<T>, InterfaceC25951c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25920f f27349a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25951c f27350b;

    /* JADX INFO: renamed from: c */
    public boolean f27351c;

    /* JADX INFO: renamed from: d */
    public C5429a<Object> f27352d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f27353e;

    public C7995a(InterfaceC25920f interfaceC25920f) {
        this.f27349a = interfaceC25920f;
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: b */
    public final void mo3780b() {
        if (this.f27353e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f27353e) {
                    return;
                }
                if (!this.f27351c) {
                    this.f27353e = true;
                    this.f27351c = true;
                    this.f27349a.mo3780b();
                } else {
                    C5429a<Object> c5429a = this.f27352d;
                    if (c5429a == null) {
                        c5429a = new C5429a<>();
                        this.f27352d = c5429a;
                    }
                    c5429a.m8053a(EnumC5435g.COMPLETE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: c */
    public final void mo3785c(T t9) {
        Object obj;
        if (this.f27353e) {
            return;
        }
        if (t9 == null) {
            this.f27350b.cancel();
            onError(C5434f.m8060a("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f27353e) {
                    return;
                }
                if (this.f27351c) {
                    C5429a<Object> c5429a = this.f27352d;
                    if (c5429a == null) {
                        c5429a = new C5429a<>();
                        this.f27352d = c5429a;
                    }
                    c5429a.m8053a(t9);
                    return;
                }
                this.f27351c = true;
                this.f27349a.mo3785c(t9);
                while (true) {
                    synchronized (this) {
                        try {
                            C5429a<Object> c5429a2 = this.f27352d;
                            if (c5429a2 == null) {
                                this.f27351c = false;
                                return;
                            }
                            this.f27352d = null;
                            InterfaceC25920f interfaceC25920f = this.f27349a;
                            for (Object[] objArr = c5429a2.f18534a; objArr != null; objArr = (Object[]) objArr[4]) {
                                for (int i10 = 0; i10 < 4 && (obj = objArr[i10]) != null; i10++) {
                                    if (obj == EnumC5435g.COMPLETE) {
                                        interfaceC25920f.mo3780b();
                                        return;
                                    } else {
                                        if (obj instanceof EnumC5435g.b) {
                                            interfaceC25920f.onError(((EnumC5435g.b) obj).f18539a);
                                            return;
                                        }
                                        if (obj instanceof EnumC5435g.c) {
                                            interfaceC25920f.mo3781d(null);
                                        } else {
                                            interfaceC25920f.mo3785c(obj);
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

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
        this.f27350b.cancel();
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: d */
    public final void mo3781d(InterfaceC25951c interfaceC25951c) {
        if (EnumC4810g.m7091n(this.f27350b, interfaceC25951c)) {
            this.f27350b = interfaceC25951c;
            this.f27349a.mo3781d(this);
        }
    }

    @Override // p1003zk.InterfaceC25950b
    public final void onError(Throwable th2) {
        if (this.f27353e) {
            C7220a.m9702a(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f27353e) {
                    if (this.f27351c) {
                        this.f27353e = true;
                        C5429a<Object> c5429a = this.f27352d;
                        if (c5429a == null) {
                            c5429a = new C5429a<>();
                            this.f27352d = c5429a;
                        }
                        c5429a.f18534a[0] = new EnumC5435g.b(th2);
                        return;
                    }
                    this.f27353e = true;
                    this.f27351c = true;
                    z10 = false;
                }
                if (z10) {
                    C7220a.m9702a(th2);
                } else {
                    this.f27349a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        this.f27350b.mo3783s(j10);
    }
}
