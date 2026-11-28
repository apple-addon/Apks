package p245le;

import F.C1094b;
import p206je.C5158e;

/* JADX INFO: renamed from: le.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5413s extends c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1094b f64453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C5400e f64454g;

    public C5413s(InterfaceC5402g interfaceC5402g, C5400e c5400e, C5158e c5158e) {
        super(interfaceC5402g, c5158e);
        this.f64453f = new C1094b(null);
        this.f64454g = c5400e;
        interfaceC5402g.L(this);
    }

    @Override // p245le.C5401f
    public final void d() {
        if (this.f64453f.isEmpty()) {
            return;
        }
        this.f64454g.e(this);
    }

    @Override // p245le.C5401f
    public final void f() {
        this.f64395b = true;
        if (this.f64453f.isEmpty()) {
            return;
        }
        this.f64454g.e(this);
    }

    @Override // p245le.C5401f
    public final void g() {
        this.f64395b = false;
        C5400e c5400e = this.f64454g;
        c5400e.getClass();
        synchronized (C5400e.f64401T) {
            try {
                if (c5400e.l == this) {
                    c5400e.l = null;
                    c5400e.f64415x.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
