package p024b0;

import H.C1151a;
import I.C1231c;
import I.C1255o;
import V0.O;
import V0.r;
import X0.a;
import X0.b;
import X0.c;
import X0.e;
import X0.g;
import kotlin.Unit;
import p252m1.y0;
import p308oi.l;
import p446w0.U5;

/* JADX INFO: renamed from: b0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2986a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34459a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f34460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34462d;

    public /* synthetic */ C2986a(float f10, O o10, r rVar) {
        this.f34460b = f10;
        this.f34461c = o10;
        this.f34462d = rVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f34459a) {
            case 0:
                float f10 = this.f34460b;
                O o10 = (O) this.f34461c;
                r rVar = (r) this.f34462d;
                c cVar = (c) obj;
                cVar.Z1();
                a.b bVarE1 = cVar.E1();
                long jD = bVarE1.d();
                bVarE1.a().save();
                try {
                    b bVar = bVarE1.f25374a;
                    g.e(bVar, f10, 0.0f, 2);
                    bVar.d(0L, 45.0f);
                    e.U0(cVar, o10, 0L, 0.0f, rVar, 0, 46);
                    return Unit.f62964a;
                } finally {
                    C1151a.i(bVarE1, jD);
                }
            default:
                y0.a aVar = (y0.a) obj;
                C1231c<Float, C1255o> c1231c = ((U5) this.f34462d).f78649U;
                y0.a.k(aVar, (y0) this.f34461c, (int) (c1231c != null ? c1231c.d().floatValue() : this.f34460b), 0);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C2986a(y0 y0Var, U5 u9, float f10) {
        this.f34461c = y0Var;
        this.f34462d = u9;
        this.f34460b = f10;
    }
}
