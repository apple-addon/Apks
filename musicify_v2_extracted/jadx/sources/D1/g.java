package D1;

import I.C0;
import I.P0;
import S.AbstractC2067h0;
import S.t1;
import V0.C;
import V0.C2558y;
import W.C2632b0;
import W.C2636d0;
import androidx.drawerlayout.widget.DrawerLayout;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.MainActivity;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5474v;
import p291o1.K0;
import p291o1.L0;
import p506z0.InterfaceC7000t0;
import p506z0.S;
import p507z1.C7015c;
import p507z1.C7030s;
import p507z1.C7031t;
import p507z1.P;
import p507z1.Q;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2502b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f2501a = i10;
        this.f2502b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC5474v interfaceC5474v;
        Q q2;
        Object[] objArr = 0;
        Q q10 = null;
        Object obj2 = this.f2502b;
        switch (this.f2501a) {
            case 0:
                x xVar = (x) obj;
                return ((i) obj2).b(new x(null, xVar.f2530b, xVar.f2531c, xVar.f2532d, xVar.f2533e)).getValue();
            case 1:
                return new P0.a((C0) obj2);
            case 2:
                L0 l10 = (L0) obj;
                kotlin.jvm.internal.l.e(l10, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
                AbstractC2067h0 abstractC2067h0 = (AbstractC2067h0) l10;
                t1 t1Var = ((AbstractC2067h0) obj2).f18778M;
                if (!kotlin.jvm.internal.l.c(abstractC2067h0.f18777L, t1Var)) {
                    abstractC2067h0.f18777L = t1Var;
                    abstractC2067h0.s2();
                }
                return K0.SkipSubtreeAndContinueTraversal;
            case 3:
                ((InterfaceC7000t0) obj2).setValue((Rb.q) obj);
                return Unit.f62964a;
            case 4:
                return new C2636d0((C2632b0) obj2, objArr == true ? 1 : 0);
            case 5:
                S DisposableEffect = (S) obj;
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                com.apple.android.music.metrics.c.i((PlaylistEditFragment) obj2, null);
                return new PlaylistEditFragment.f();
            case 6:
                DrawerLayout drawerLayoutF1 = ((MainActivity) obj2).f1();
                if (drawerLayoutF1 != null) {
                    drawerLayoutF1.close();
                }
                return Unit.f62964a;
            default:
                List list = (List) obj;
                p290o0.q qVar = (p290o0.q) obj2;
                p290o0.f fVarR2 = qVar.r2();
                X x10 = qVar.f66429M;
                C c10 = qVar.f66435X;
                X xE = X.e(x10, c10 != null ? c10.a() : C2558y.f23311i, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                O1.n nVar = fVarR2.f66352o;
                if (nVar == null || (interfaceC5474v = fVarR2.f66347i) == null) {
                    q2 = null;
                } else {
                    C7015c c7015c = new C7015c(fVarR2.f66339a);
                    if (fVarR2.f66348j == null || fVarR2.f66351n == null) {
                        q2 = null;
                    } else {
                        long j10 = fVarR2.f66353p & (-8589934589L);
                        p042bi.x xVar2 = p042bi.x.f36258a;
                        int i10 = fVarR2.f66344f;
                        boolean z10 = fVarR2.f66343e;
                        int i11 = fVarR2.f66342d;
                        f.a aVar = fVarR2.f66341c;
                        q2 = new Q(new P(c7015c, xE, xVar2, i10, z10, i11, interfaceC5474v, nVar, aVar, j10), new C7030s(new C7031t(c7015c, xE, xVar2, interfaceC5474v, aVar), j10, fVarR2.f66344f, fVarR2.f66342d), fVarR2.l);
                    }
                }
                if (q2 != null) {
                    list.add(q2);
                    q10 = q2;
                }
                return Boolean.valueOf(q10 != null);
        }
    }
}
