package W;

import p252m1.InterfaceC5477w0;

/* JADX INFO: renamed from: W.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2632b0 implements InterfaceC5477w0, InterfaceC5477w0.a, C2638e0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2638e0 f24469b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC5477w0.a f24472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24473f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24470c = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f24474g = C4.f.h(null);

    public C2632b0(Object obj, C2638e0 c2638e0) {
        this.f24468a = obj;
        this.f24469b = c2638e0;
    }

    @Override // p252m1.InterfaceC5477w0
    public final C2632b0 a() {
        if (this.f24473f) {
            R.d.c("Pin should not be called on an already disposed item ");
        }
        if (this.f24471d == 0) {
            this.f24469b.f24491a.add(this);
            InterfaceC5477w0 interfaceC5477w0 = (InterfaceC5477w0) this.f24474g.getValue();
            this.f24472e = interfaceC5477w0 != null ? interfaceC5477w0.a() : null;
        }
        this.f24471d++;
        return this;
    }

    @Override // W.C2638e0.a
    public final int getIndex() {
        return this.f24470c;
    }

    @Override // W.C2638e0.a
    public final Object getKey() {
        return this.f24468a;
    }

    @Override // p252m1.InterfaceC5477w0.a
    public final void release() {
        if (this.f24473f) {
            return;
        }
        if (this.f24471d <= 0) {
            R.d.c("Release should only be called once");
        }
        int i10 = this.f24471d - 1;
        this.f24471d = i10;
        if (i10 == 0) {
            this.f24469b.f24491a.remove(this);
            InterfaceC5477w0.a aVar = this.f24472e;
            if (aVar != null) {
                aVar.release();
            }
            this.f24472e = null;
        }
    }
}
