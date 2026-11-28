package I;

import H.C1151a;
import android.net.Uri;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6688a;

    public /* synthetic */ X0(int i10) {
        this.f6688a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6688a) {
            case 0:
                return new C1255o(((O1.f) obj).f14397a);
            case 1:
                Uri it = (Uri) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Boolean.TRUE;
            case 2:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.v0(true);
                graphicsLayer.B1(p003a0.h.f28635a);
                graphicsLayer.P(1);
                return Unit.f62964a;
            case 3:
                return ((AMSURL) obj).toURL$AMSKit_fullRelease();
            case 4:
                return VerifySMSViewKt.VerifyView$lambda$4$lambda$3$lambda$2((gk.z) obj);
            case 5:
                X0.c cVar = (X0.c) obj;
                X0.a.b bVarE1 = cVar.E1();
                long jD = bVarE1.d();
                bVarE1.a().save();
                try {
                    bVarE1.f25374a.g(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, 1);
                    cVar.Z1();
                    return Unit.f62964a;
                } finally {
                    C1151a.i(bVarE1, jD);
                }
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                L0.u uVar = p507z1.H.f86255i;
                Boolean bool = Boolean.FALSE;
                boolean zC = kotlin.jvm.internal.l.c(obj2, bool);
                p308oi.l lVar = (p308oi.l) uVar.f11357b;
                p507z1.L l = null;
                p507z1.L l10 = (zC || obj2 == null) ? null : (p507z1.L) lVar.invoke(obj2);
                Object obj3 = list.get(1);
                p507z1.L l11 = (kotlin.jvm.internal.l.c(obj3, bool) || obj3 == null) ? null : (p507z1.L) lVar.invoke(obj3);
                Object obj4 = list.get(2);
                p507z1.L l12 = (kotlin.jvm.internal.l.c(obj4, bool) || obj4 == null) ? null : (p507z1.L) lVar.invoke(obj4);
                Object obj5 = list.get(3);
                if (!kotlin.jvm.internal.l.c(obj5, bool) && obj5 != null) {
                    l = (p507z1.L) lVar.invoke(obj5);
                }
                return new p507z1.S(l10, l11, l12, l);
        }
    }
}
