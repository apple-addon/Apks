package p506z0;

import F.AbstractC1101i;
import F.H;
import F.P;
import Fj.l;
import Fj.t;
import Gj.s;
import p042bi.v;

/* JADX INFO: renamed from: z0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6984l extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P<Object> f86062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f86063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1101i f86064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86065d;

    public C6984l(P p8, H h3, AbstractC1101i abstractC1101i, int i10, Exception exc) {
        super(exc);
        this.f86062a = p8;
        this.f86063b = h3;
        this.f86064c = abstractC1101i;
        this.f86065d = i10;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return s.m("\n            |Failed to execute op number " + this.f86065d + ":\n            |" + v.j0(v.H0(50, t.M(new l(new C6982k(this, null)))), "\n", null, null, null, 62) + "\n            ");
    }
}
