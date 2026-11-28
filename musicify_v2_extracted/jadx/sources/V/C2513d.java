package V;

import S.C2057e;

/* JADX INFO: renamed from: V.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2513d implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2516g f23117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23118b = O1.b.b(0, 0, 15);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public P f23120d;

    public C2513d(C2516g c2516g) {
        this.f23117a = c2516g;
    }

    @Override // V.Q
    public final P a(W.W w, long j10) {
        if (this.f23120d != null && O1.a.b(this.f23118b, j10) && this.f23119c == w.getDensity()) {
            P p8 = this.f23120d;
            kotlin.jvm.internal.l.d(p8);
            return p8;
        }
        this.f23118b = j10;
        this.f23119c = w.getDensity();
        C2516g c2516g = this.f23117a;
        if (O1.a.h(j10) == Integer.MAX_VALUE) {
            R.d.a("LazyVerticalGrid's width should be bound by parent.");
        }
        int iH = O1.a.h(j10);
        C2057e.InterfaceC0196e interfaceC0196e = (C2057e.InterfaceC0196e) c2516g.f23136c;
        int[] iArrL0 = p042bi.v.L0(((InterfaceC2511b.a) c2516g.f23135b).a(iH, w.x0(interfaceC0196e.a())));
        int[] iArr = new int[iArrL0.length];
        interfaceC0196e.c(w, iH, iArrL0, O1.n.Ltr, iArr);
        P p10 = new P(iArrL0, iArr);
        this.f23120d = p10;
        return p10;
    }
}
