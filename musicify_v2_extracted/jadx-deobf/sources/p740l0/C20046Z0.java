package p740l0;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p723k0.C19632b;
import p756m0.EnumC20431L;
import p803oi.InterfaceC21238q;
import p930wa.C24619m;
import p930wa.InterfaceC24556B0;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C20046Z0 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f64749a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f64750b;

    public /* synthetic */ C20046Z0(Object obj, int i10) {
        this.f64749a = i10;
        this.f64750b = obj;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z10;
        Object obj4 = this.f64750b;
        Integer num = (Integer) obj;
        switch (this.f64749a) {
            case 0:
                int iIntValue = num.intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                C20052b1 c20052b1 = (C20052b1) obj4;
                C19632b c19632bM26202b = zBooleanValue ? c20052b1.f64774Q.f64948a.m26202b() : c20052b1.f64774Q.m26627d();
                long j10 = c19632bM26202b.f63341d;
                if (!c20052b1.f64778W || Math.min(iIntValue, iIntValue2) < 0 || Math.max(iIntValue, iIntValue2) > c19632bM26202b.f63340c.length()) {
                    z10 = false;
                } else {
                    int i10 = C25664W.f88246c;
                    z10 = true;
                    if (iIntValue != ((int) (j10 >> 32)) || iIntValue2 != ((int) (j10 & 4294967295L))) {
                        long jM6260d = C4130u0.m6260d(iIntValue, iIntValue2);
                        if (zBooleanValue || iIntValue == iIntValue2) {
                            c20052b1.f64776U.m26981w(EnumC20431L.None);
                        } else {
                            c20052b1.f64776U.m26981w(EnumC20431L.Selection);
                        }
                        if (zBooleanValue) {
                            c20052b1.f64774Q.m26632k(jM6260d);
                        } else {
                            c20052b1.f64774Q.m26631j(jM6260d);
                        }
                    }
                }
                return Boolean.valueOf(z10);
            default:
                int iIntValue3 = num.intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                Bundle extras = (Bundle) obj3;
                C19981l.m26525g(entities, "entities");
                C19981l.m26525g(extras, "extras");
                Bundle bundle = new Bundle();
                int i11 = ReplayInAppFragment.f49762e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj4;
                InterfaceC24556B0 value = replayInAppFragment.m18798t1().getSelectedTabStateFlow().getValue();
                bundle.putString("intent_key_tab_id", value != null ? value.getId() : null);
                InterfaceC24556B0 value2 = replayInAppFragment.m18798t1().getSelectedTabStateFlow().getValue();
                if (value2 != null) {
                    bundle.putInt("intent_key_selected_year", value2.getYear());
                    if (value2 instanceof C24619m) {
                        bundle.putInt("intent_key_selected_month", ((C24619m) value2).f83953f);
                    }
                }
                bundle.putAll(extras);
                Unit unit = Unit.f64582a;
                replayInAppFragment.onLockupClicked(iIntValue3, entities, bundle);
                return Unit.f64582a;
        }
    }
}
