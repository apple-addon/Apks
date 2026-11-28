package p389Sb;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19965G;
import p047C3.C0532k;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5640w1;
import p377S.C5643x1;
import p609e.ActivityC18198i;
import p628f.C18348g;
import p890u3.C23411d;
import p920w0.C24132k6;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Sb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6157v {

    /* JADX INFO: renamed from: a */
    public static final C6157v f20766a = new C6157v();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static float m8443c(InterfaceC25604n interfaceC25604n) {
        InterfaceC25623t0 interfaceC25623t0M16722g;
        InterfaceC25623t0 interfaceC25623t0M16722g2;
        interfaceC25604n.mo31810P(-222726552);
        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
        float fMo8153a = C5643x1.m8246b(C5640w1.a.m8242c(interfaceC25604n).f19119l, interfaceC25604n).mo8153a();
        Activity activity = (Activity) interfaceC25604n.mo31835y(C18348g.f58979a);
        interfaceC25604n.mo31810P(313589911);
        boolean z10 = activity instanceof MainActivity;
        if (z10) {
            ActivityC18198i activityC18198i = (ActivityC18198i) activity;
            new C6115p(activityC18198i);
            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(MainActivityViewModel.class);
            new C6122q(activityC18198i);
            new C6129r(activityC18198i);
            C9167f0 viewModelStore = activityC18198i.getViewModelStore();
            C9165e0.c defaultViewModelProviderFactory = activityC18198i.getDefaultViewModelProviderFactory();
            C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, activityC18198i.getDefaultViewModelCreationExtras());
            String strMo26514h = interfaceC23815dMo26494b.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            interfaceC25623t0M16722g = C13012j.m16722g(((MainActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b)).getLiveNavTabsHeight(), interfaceC25604n);
        } else {
            interfaceC25623t0M16722g = null;
        }
        interfaceC25604n.mo31804J();
        Integer num = interfaceC25623t0M16722g != null ? (Integer) interfaceC25623t0M16722g.getValue() : null;
        interfaceC25604n.mo31810P(313598249);
        C4292f c4292f = num == null ? null : new C4292f(ExtensionsKt.m19316v(interfaceC25604n, num.intValue()));
        interfaceC25604n.mo31804J();
        float f10 = c4292f != null ? c4292f.f14580a : 0;
        interfaceC25604n.mo31810P(313600090);
        if (z10) {
            ActivityC18198i activityC18198i2 = (ActivityC18198i) activity;
            new C6136s(activityC18198i2);
            InterfaceC23815d interfaceC23815dMo26494b2 = C19965G.f64588a.mo26494b(MainActivityViewModel.class);
            new C6143t(activityC18198i2);
            new C6150u(activityC18198i2);
            C9167f0 viewModelStore2 = activityC18198i2.getViewModelStore();
            C9165e0.c defaultViewModelProviderFactory2 = activityC18198i2.getDefaultViewModelProviderFactory();
            C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, activityC18198i2.getDefaultViewModelCreationExtras());
            String strMo26514h2 = interfaceC23815dMo26494b2.mo26514h();
            if (strMo26514h2 == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            interfaceC25623t0M16722g2 = C13012j.m16722g(((MainActivityViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dMo26494b2)).getLiveMiniPlayerHeight(), interfaceC25604n);
        } else {
            interfaceC25623t0M16722g2 = null;
        }
        interfaceC25604n.mo31804J();
        Integer num2 = interfaceC25623t0M16722g2 != null ? (Integer) interfaceC25623t0M16722g2.getValue() : null;
        C4292f c4292f2 = num2 != null ? new C4292f(ExtensionsKt.m19316v(interfaceC25604n, num2.intValue())) : null;
        float f11 = c4292f2 != null ? c4292f2.f14580a : 0;
        C4292f.m6473g(fMo8153a);
        C4292f.m6473g(f10);
        C4292f.m6473g(f11);
        float f12 = fMo8153a + f10 + f11;
        interfaceC25604n.mo31804J();
        return f12;
    }

    /* JADX INFO: renamed from: d */
    public static C5559T0 m8444d(float f10, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        interfaceC25604n.mo31810P(-1482219382);
        if ((i11 & 1) != 0) {
            f10 = 0;
        }
        C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, 0.0f, 0.0f, m8443c(interfaceC25604n) + f10, 7);
        interfaceC25604n.mo31804J();
        return c5559t0M8144b;
    }

    /* JADX INFO: renamed from: e */
    public static C5559T0 m8445e(boolean z10, float f10, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        interfaceC25604n.mo31810P(2138065039);
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            f10 = 0;
        }
        C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, m8446f(z10, interfaceC25604n), 0.0f, m8443c(interfaceC25604n) + f10, 5);
        interfaceC25604n.mo31804J();
        return c5559t0M8144b;
    }

    /* JADX INFO: renamed from: f */
    public static float m8446f(boolean z10, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-1156410150);
        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
        float fMo8156d = C5643x1.m8246b(C5640w1.a.m8242c(interfaceC25604n).f19119l, interfaceC25604n).mo8156d() + (z10 ? C24132k6.f81136a : 0);
        interfaceC25604n.mo31804J();
        return fMo8156d;
    }

    /* JADX INFO: renamed from: g */
    public static C5559T0 m8447g(boolean z10, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        interfaceC25604n.mo31810P(2006454806);
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, m8446f(z10, interfaceC25604n), 0.0f, 0.0f, 13);
        interfaceC25604n.mo31804J();
        return c5559t0M8144b;
    }

    /* JADX INFO: renamed from: a */
    public final void m8448a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1221929821);
        if ((i10 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, m8443c(c25613qMo31819i)), c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6108o(i10, 0, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8449b(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1290869127);
        if ((i10 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, m8446f(true, c25613qMo31819i)), c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6101n(i10, 0, this);
        }
    }
}
