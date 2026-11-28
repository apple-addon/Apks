package Ec;

import E1.C1049h;
import Fj.i;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import kotlin.Unit;
import p308oi.l;
import p311p0.g0;
import p447w1.D;
import p447w1.H;
import p447w1.K;
import p447w1.L;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3359a;

    public /* synthetic */ a(int i10) {
        this.f3359a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f3359a) {
            case 0:
                return URLPatternMatcher.match$lambda$1((Byte) obj);
            case 1:
                i it = (i) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.iterator();
            case 2:
                g0 g0Var = (g0) obj;
                Integer numC = g0Var.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue = numC.intValue();
                long j10 = g0Var.f67632f;
                int i10 = W.f86328c;
                return new C1049h(0, iIntValue - ((int) (j10 & 4294967295L)));
            case 3:
                return VerifyEligibilityTask.perform$lambda$0((ExecuteHTTPRequestTask.OptionsBuilder) obj);
            case 4:
                L semantics = (L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p445vi.l<Object>[] lVarArr = H.f80111a;
                K<Unit> k10 = D.f80073h;
                Unit unit = Unit.f62964a;
                semantics.d(k10, unit);
                return unit;
            default:
                String it2 = (String) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return "{\"id\":\"" + it2 + "\",\"type\":\"social-profiles\"}";
        }
    }
}
