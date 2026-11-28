package p293O;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.C8878g;
import com.apple.android.music.R;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0810p;
import p150H.C1751H0;
import p150H.C1757K0;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1769Q0;
import p150H.C1778V0;
import p150H.C1781X;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.C1795c1;
import p150H.C1804f1;
import p150H.C1824p0;
import p150H.InterfaceC1825q;
import p170I.C2045C;
import p170I.C2047D;
import p170I.C2115h1;
import p170I.C2128m;
import p449Vb.C7109N;
import p763m7.C20585d;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22108O0;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: O.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4240p0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14353a;

    public /* synthetic */ C4240p0(int i10) {
        this.f14353a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 0;
        switch (this.f14353a) {
            case 0:
                ((Long) obj).longValue();
                return Unit.f64582a;
            case 1:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$6(((Boolean) obj).booleanValue());
            case 2:
                InterfaceC1825q AnimatedContent = (InterfaceC1825q) obj;
                C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
                C2045C c2045c = C2047D.f6662d;
                C1763N0 c1763n0M2991b = C1824p0.m3042e(C2128m.m3509f(640, 0, c2045c, 2), 2).m2991b(C1824p0.m3044g(C2128m.m3508e(0.2f, 0.0f, null, 6), 0.9f)).m2991b(new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1751H0(new C2115h1(2)), C2128m.m3508e(0.5f, 50.0f, null, 4)), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125)));
                C1767P0 c1767p0M2993b = C1824p0.m3043f(C2128m.m3509f(640, 0, c2045c, 2), 2).m2993b(C1824p0.m3045h(C2128m.m3508e(0.2f, 0.0f, null, 6))).m2993b(new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1757K0(new C7109N(i10)), C2128m.m3508e(0.5f, 50.0f, null, 4)), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125)));
                int i11 = C1793c.f5791b;
                return new C1791b0(c1763n0M2991b, c1767p0M2993b);
            case 3:
                ((Integer) obj).getClass();
                int i12 = ReportConcernFragment.f44140c;
                return "CONCERN";
            case 4:
                return WebClientContext.getAccountFromJSAccount$lambda$1((MediaAccountAdaptor) obj);
            case 5:
                Context ctx = (Context) obj;
                C19981l.m26525g(ctx, "ctx");
                return ((AbstractC22108O0) C8878g.m11715d(LayoutInflater.from(ctx), R.layout.bubble_tip_actionable, null, false, C8878g.f31039b)).f31017d;
            case 6:
                C20585d it = (C20585d) obj;
                C19981l.m26525g(it, "it");
                return Integer.valueOf(it.f66783h);
            case 7:
                C24249H.m30474n((InterfaceC24253L) obj, 0);
                return Unit.f64582a;
            default:
                InterfaceC0810p it2 = (InterfaceC0810p) obj;
                C19981l.m26525g(it2, "it");
                return it2.mo1460a();
        }
    }
}
