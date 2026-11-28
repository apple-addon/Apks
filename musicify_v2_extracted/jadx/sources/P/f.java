package P;

import I.C1250l0;
import I.C1253n;
import I.C1255o;
import I.InterfaceC1274y;
import K.C1522a;
import Nj.G;
import O.i1;
import X.C2677d;
import X.InterfaceC2686m;
import X.J;
import X.O;
import com.apple.android.music.library3.N0;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {134, BR.friendsSetting}, m = "invokeSuspend", v = 1)
public final class f extends p150gi.i implements p<G, Continuation<? super a<Float, C1255o>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f15208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f15210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f15211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Float, Unit> f15212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1.a f15213f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, float f10, p308oi.l lVar, i1.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f15210c = iVar;
        this.f15211d = f10;
        this.f15212e = lVar;
        this.f15213f = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.f15210c, this.f15211d, this.f15212e, this.f15213f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super a<Float, C1255o>> continuation) {
        return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        float f10;
        float fSignum;
        C c10;
        Object objC;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15209b;
        p308oi.l<Float, Unit> lVar = this.f15212e;
        i iVar = this.f15210c;
        if (i10 == 0) {
            r.b(obj);
            InterfaceC1274y<Float> interfaceC1274y = iVar.f15221b;
            float f11 = this.f15211d;
            float fE = R6.b.e(interfaceC1274y, 0.0f, f11);
            c cVar = iVar.f15220a;
            C2677d c2677d = (C2677d) cVar.f15198a;
            int iP = ((J) c2677d.f25246p.getValue()).f25181c + c2677d.p();
            if (iP == 0) {
                f11 = f11;
                fSignum = 0.0f;
                f10 = 0.0f;
            } else {
                int i11 = f11 < 0.0f ? c2677d.f25236e + 1 : c2677d.f25236e;
                int iH = p425ui.j.h(((int) (fE / iP)) + i11, 0, c2677d.o());
                c2677d.p();
                int i12 = ((J) c2677d.f25246p.getValue()).f25181c;
                long j10 = i11;
                f10 = 0.0f;
                long j11 = ((O) cVar.f15200c).f25208a;
                long j12 = j10 - j11;
                int i13 = (int) (j12 < 0 ? 0L : j12);
                long j13 = j10 + j11;
                if (j13 > 2147483647L) {
                    j13 = 2147483647L;
                }
                int iAbs = Math.abs((p425ui.j.h(p425ui.j.h(iH, i13, (int) j13), 0, c2677d.o()) - i11) * iP) - iP;
                if (iAbs < 0) {
                    iAbs = 0;
                }
                fSignum = iAbs == 0 ? iAbs : iAbs * Math.signum(f11);
            }
            if (Float.isNaN(fSignum)) {
                R.d.c("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            c10 = new C();
            float fSignum2 = Math.signum(f11) * Math.abs(fSignum);
            c10.f62966a = fSignum2;
            lVar.invoke(new Float(fSignum2));
            float f12 = c10.f62966a;
            C1522a c1522a = new C1522a(c10, 1, lVar);
            this.f15208a = c10;
            this.f15209b = 1;
            objC = i.c(this.f15210c, this.f15213f, f12, this.f15211d, c1522a, this);
            if (objC != aVar) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        C c11 = this.f15208a;
        r.b(obj);
        f10 = 0.0f;
        c10 = c11;
        objC = obj;
        C1253n c1253n = (C1253n) objC;
        c cVar2 = iVar.f15220a;
        float fFloatValue = ((Number) c1253n.d()).floatValue();
        C2677d c2677d2 = (C2677d) cVar2.f15198a;
        o oVarL = c2677d2.n().l();
        List<InterfaceC2686m> listI = c2677d2.n().i();
        int size = listI.size();
        float f13 = Float.NEGATIVE_INFINITY;
        float f14 = Float.POSITIVE_INFINITY;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC2686m interfaceC2686m = listI.get(i14);
            N0.g(c2677d2.n());
            c2677d2.n().d();
            c2677d2.n().f();
            c2677d2.n().h();
            int iA = interfaceC2686m.a();
            c2677d2.o();
            oVarL.getClass();
            float f15 = iA - 0;
            if (f15 <= f10 && f15 > f13) {
                f13 = f15;
            }
            if (f15 >= f10 && f15 < f14) {
                f14 = f15;
            }
        }
        if (f13 == Float.NEGATIVE_INFINITY) {
            f13 = f14;
        }
        if (f14 == Float.POSITIVE_INFINITY) {
            f14 = f13;
        }
        if (!c2677d2.d()) {
            if (Gj.f.l(c2677d2, fFloatValue)) {
                f13 = f10;
                f14 = f13;
            } else {
                f14 = f10;
            }
        }
        if (!c2677d2.c()) {
            f13 = f10;
            if (!Gj.f.l(c2677d2, fFloatValue)) {
                f14 = f13;
            }
        }
        Pair pair = new Pair(Float.valueOf(f13), Float.valueOf(f14));
        float fFloatValue2 = ((Number) pair.component1()).floatValue();
        float fFloatValue3 = ((Number) pair.component2()).floatValue();
        float fFloatValue4 = ((Number) ((X.r) cVar2.f15199b).invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue3))).floatValue();
        if (fFloatValue4 != fFloatValue2 && fFloatValue4 != fFloatValue3 && fFloatValue4 != f10) {
            R.d.c("Final Snapping Offset Should Be one of " + fFloatValue2 + ", " + fFloatValue3 + " or 0.0");
        }
        if (fFloatValue4 == Float.POSITIVE_INFINITY || fFloatValue4 == Float.NEGATIVE_INFINITY) {
            fFloatValue4 = f10;
        }
        if (Float.isNaN(fFloatValue4)) {
            R.d.c("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        c10.f62966a = fFloatValue4;
        float f16 = f10;
        C1253n c1253nE = Gj.p.e(c1253n, f16, f16, 30);
        C1250l0 c1250l0 = iVar.f15222c;
        e eVar = new e(c10, 0, lVar);
        this.f15208a = null;
        this.f15209b = 2;
        Object objB = n.b(this.f15213f, fFloatValue4, fFloatValue4, c1253nE, c1250l0, eVar, this);
        return objB == aVar ? aVar : objB;
    }
}
