package p024b0;

import F.G;
import H0.j;
import M0.w;
import O.D0;
import O1.n;
import U0.d;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p252m1.InterfaceC5440d0;
import p252m1.y0;
import p308oi.l;
import p506z0.M;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34270e;

    public /* synthetic */ J0(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f34266a = i11;
        this.f34268c = obj;
        this.f34269d = obj2;
        this.f34270e = obj3;
        this.f34267b = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f34266a) {
            case 0:
                y0.a aVar = (y0.a) obj;
                K0 k10 = (K0) this.f34268c;
                O1 o1Invoke = k10.f34283d.invoke();
                Q q2 = o1Invoke != null ? o1Invoke.f34333a : null;
                boolean z10 = ((InterfaceC5440d0) this.f34269d).getLayoutDirection() == n.Rtl;
                y0 y0Var = (y0) this.f34270e;
                d dVarA = H1.a(aVar, k10.f34281b, k10.f34282c, q2, z10, y0Var.f65019a);
                D0 d10 = D0.Horizontal;
                int i10 = y0Var.f65019a;
                J1 j10 = k10.f34280a;
                j10.a(d10, dVarA, this.f34267b, i10);
                y0.a.k(aVar, y0Var, Math.round(-j10.f34272a.a()), 0);
                return Unit.f62964a;
            default:
                if (obj == ((M) this.f34268c)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof w) {
                    int i11 = ((j) this.f34269d).f5946a - this.f34267b;
                    G g10 = (G) this.f34270e;
                    int iA = g10.a(obj);
                    g10.h(Math.min(i11, iA >= 0 ? g10.f3522c[iA] : Log.LOG_LEVEL_OFF), obj);
                }
                return Unit.f62964a;
        }
    }
}
