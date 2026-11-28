package p233l0;

import Nj.C1727u0;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p213k0.b;
import p251m0.L;
import p308oi.q;
import p456wa.B0;
import p456wa.C6690m;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f63129b;

    public /* synthetic */ Z0(Object obj, int i10) {
        this.f63128a = i10;
        this.f63129b = obj;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z10;
        Object obj4 = this.f63129b;
        Integer num = (Integer) obj;
        switch (this.f63128a) {
            case 0:
                int iIntValue = num.intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                b1 b1Var = (b1) obj4;
                b bVarB = zBooleanValue ? b1Var.f63153Q.f63325a.b() : b1Var.f63153Q.d();
                long j10 = bVarB.f61739d;
                if (!b1Var.f63157W || Math.min(iIntValue, iIntValue2) < 0 || Math.max(iIntValue, iIntValue2) > bVarB.f61738c.length()) {
                    z10 = false;
                } else {
                    int i10 = W.f86328c;
                    z10 = true;
                    if (iIntValue != ((int) (j10 >> 32)) || iIntValue2 != ((int) (j10 & 4294967295L))) {
                        long jD = C1727u0.d(iIntValue, iIntValue2);
                        if (zBooleanValue || iIntValue == iIntValue2) {
                            b1Var.f63155U.w(L.None);
                        } else {
                            b1Var.f63155U.w(L.Selection);
                        }
                        if (zBooleanValue) {
                            b1Var.f63153Q.k(jD);
                        } else {
                            b1Var.f63153Q.j(jD);
                        }
                    }
                }
                return Boolean.valueOf(z10);
            default:
                int iIntValue3 = num.intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                Bundle extras = (Bundle) obj3;
                l.g(entities, "entities");
                l.g(extras, "extras");
                Bundle bundle = new Bundle();
                int i11 = ReplayInAppFragment.f48404e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj4;
                B0 value = replayInAppFragment.t1().getSelectedTabStateFlow().getValue();
                bundle.putString("intent_key_tab_id", value != null ? value.getId() : null);
                B0 value2 = replayInAppFragment.t1().getSelectedTabStateFlow().getValue();
                if (value2 != null) {
                    bundle.putInt("intent_key_selected_year", value2.getYear());
                    if (value2 instanceof C6690m) {
                        bundle.putInt("intent_key_selected_month", ((C6690m) value2).f82109f);
                    }
                }
                bundle.putAll(extras);
                Unit unit = Unit.f62964a;
                replayInAppFragment.onLockupClicked(iIntValue3, entities, bundle);
                return Unit.f62964a;
        }
    }
}
