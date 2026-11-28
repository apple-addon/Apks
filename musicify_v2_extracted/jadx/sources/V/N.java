package V;

import W.C2630a0;
import p506z0.A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0 f23043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0 f23044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f23046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2630a0 f23047e;

    public N(int i10, int i11) {
        this.f23043a = new A0(i10);
        this.f23044b = new A0(i11);
        this.f23047e = new C2630a0(i10, 90, 200);
    }

    public final void a(int i10, int i11) {
        if (i10 < 0.0f) {
            R.d.a("Index should be non-negative");
        }
        this.f23043a.f(i10);
        this.f23047e.d(i10);
        this.f23044b.f(i11);
    }
}
