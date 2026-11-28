package p024b0;

import L0.a;
import L0.u;
import O.D0;
import U0.d;
import p011a9.p;
import p425ui.j;
import p506z0.A0;
import p506z0.C0;
import p506z0.C7012z0;
import p506z0.G1;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f34271g = a.q(new Cc.a(6), new p(1, 0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7012z0 f34272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C7012z0 f34273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0 f34274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f34275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f34276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f34277f;

    public J1(D0 d10, float f10) {
        this.f34272a = new C7012z0(f10);
        this.f34273b = new C7012z0(0.0f);
        this.f34274c = new A0(0);
        this.f34275d = d.f21744e;
        this.f34276e = W.f86327b;
        this.f34277f = new C0(d10, G1.f85886a);
    }

    public final void a(D0 d10, d dVar, int i10, int i11) {
        float f10;
        float f11 = i11 - i10;
        this.f34273b.o(f11);
        d dVar2 = this.f34275d;
        float f12 = dVar2.f21745a;
        float f13 = dVar.f21745a;
        C7012z0 c7012z0 = this.f34272a;
        float f14 = dVar.f21746b;
        if (f13 != f12 || f14 != dVar2.f21746b) {
            boolean z10 = d10 == D0.Vertical;
            if (z10) {
                f13 = f14;
            }
            float f15 = z10 ? dVar.f21748d : dVar.f21747c;
            float fA = c7012z0.a();
            float f16 = i10;
            float f17 = fA + f16;
            if (f15 <= f17 && (f13 >= fA || f15 - f13 <= f16)) {
                f10 = (f13 >= fA || f15 - f13 > f16) ? 0.0f : f13 - fA;
            } else {
                f10 = f15 - f17;
            }
            c7012z0.o(c7012z0.a() + f10);
            this.f34275d = dVar;
        }
        c7012z0.o(j.g(c7012z0.a(), 0.0f, f11));
        this.f34274c.f(i10);
    }

    public /* synthetic */ J1(D0 d10) {
        this(d10, 0.0f);
    }

    public J1() {
        this(D0.Vertical);
    }
}
