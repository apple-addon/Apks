package p394Sh;

import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p374Rh.C5429a;
import p374Rh.C5434f;
import p374Rh.EnumC5435g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Sh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6207c<T> implements InterfaceC25925k<T>, InterfaceC0136b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25925k<? super T> f20911a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0136b f20912b;

    /* JADX INFO: renamed from: c */
    public boolean f20913c;

    /* JADX INFO: renamed from: d */
    public C5429a<Object> f20914d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f20915e;

    public C6207c(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f20911a = interfaceC25925k;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        if (EnumC1101b.m1813p(this.f20912b, interfaceC0136b)) {
            this.f20912b = interfaceC0136b;
            this.f20911a.mo1742a(this);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        if (this.f20915e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f20915e) {
                    return;
                }
                if (!this.f20913c) {
                    this.f20915e = true;
                    this.f20913c = true;
                    this.f20911a.mo1743b();
                } else {
                    C5429a<Object> c5429a = this.f20914d;
                    if (c5429a == null) {
                        c5429a = new C5429a<>();
                        this.f20914d = c5429a;
                    }
                    c5429a.m8053a(EnumC5435g.COMPLETE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(T t9) {
        Object obj;
        if (this.f20915e) {
            return;
        }
        if (t9 == null) {
            this.f20912b.dispose();
            onError(C5434f.m8060a("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f20915e) {
                    return;
                }
                if (this.f20913c) {
                    C5429a<Object> c5429a = this.f20914d;
                    if (c5429a == null) {
                        c5429a = new C5429a<>();
                        this.f20914d = c5429a;
                    }
                    c5429a.m8053a(t9);
                    return;
                }
                this.f20913c = true;
                this.f20911a.mo1744c(t9);
                while (true) {
                    synchronized (this) {
                        try {
                            C5429a<Object> c5429a2 = this.f20914d;
                            if (c5429a2 == null) {
                                this.f20913c = false;
                                return;
                            }
                            this.f20914d = null;
                            InterfaceC25925k<? super T> interfaceC25925k = this.f20911a;
                            for (Object[] objArr = c5429a2.f18534a; objArr != null; objArr = (Object[]) objArr[4]) {
                                for (int i10 = 0; i10 < 4 && (obj = objArr[i10]) != null; i10++) {
                                    if (obj == EnumC5435g.COMPLETE) {
                                        interfaceC25925k.mo1743b();
                                        return;
                                    } else {
                                        if (obj instanceof EnumC5435g.b) {
                                            interfaceC25925k.onError(((EnumC5435g.b) obj).f18539a);
                                            return;
                                        }
                                        if (obj instanceof EnumC5435g.a) {
                                            interfaceC25925k.mo1742a(null);
                                        } else {
                                            interfaceC25925k.mo1744c(obj);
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

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        this.f20915e = true;
        this.f20912b.dispose();
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f20912b.mo318e();
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        if (this.f20915e) {
            C7220a.m9702a(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f20915e) {
                    if (this.f20913c) {
                        this.f20915e = true;
                        C5429a<Object> c5429a = this.f20914d;
                        if (c5429a == null) {
                            c5429a = new C5429a<>();
                            this.f20914d = c5429a;
                        }
                        c5429a.f18534a[0] = new EnumC5435g.b(th2);
                        return;
                    }
                    this.f20915e = true;
                    this.f20913c = true;
                    z10 = false;
                }
                if (z10) {
                    C7220a.m9702a(th2);
                } else {
                    this.f20911a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
