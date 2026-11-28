package U;

import W.C2630a0;
import p506z0.A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0 f21587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0 f21588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f21590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2630a0 f21591e;

    public F(int i10, int i11) {
        this.f21587a = new A0(i10);
        this.f21588b = new A0(i11);
        this.f21591e = new C2630a0(i10, 30, 100);
    }

    public final void a(int i10, int i11) {
        if (i10 < 0.0f) {
            R.d.a("Index should be non-negative (" + i10 + ')');
        }
        this.f21587a.f(i10);
        this.f21591e.d(i10);
        this.f21588b.f(i11);
    }
}
