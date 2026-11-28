package p388Sa;

import android.content.Context;
import bi.C10076o;
import com.apple.android.music.common.views.C12097N0;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.anthem.Operation;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.pageview.PageView;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p255M2.C3596b;
import p255M2.C3597c;
import p276N2.C3811h;
import p276N2.C3812i;
import p276N2.C3813j;
import p279N5.C3862Q;
import p345Q9.C4767k;
import p377S.C5602k;
import p660gk.C18812g;
import p700ik.AbstractC19247a;
import p700ik.C19248b;
import p700ik.C19251e;
import p712ja.C19422c;
import p712ja.C19441i0;
import p712ja.C19458r;
import p712ja.C19465u0;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Sa.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5821z implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19570a;

    public /* synthetic */ C5821z(int i10) {
        this.f19570a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 8;
        int i11 = 9;
        int i12 = 7;
        switch (this.f19570a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$21(((Boolean) obj).booleanValue());
            case 1:
                int i13 = VocalAttenuationControl.f43685T;
                Objects.toString((Throwable) obj);
                return Unit.f64582a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i14 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment.m18999u1().setAlwaysPlayHLS(zBooleanValue);
                return Unit.f64582a;
            case 3:
                return AMSKit._get_fairPlayCoreProvider_$lambda$15((Session) obj);
            case 4:
                return PageView.isSupportedURL$lambda$0((URLPatternMatcher.Type) obj);
            case 5:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                C3862Q c3862q = new C3862Q(context, i10);
                LinkedHashSet keysToMigrate = C3813j.f12831a;
                C19981l.m26525g(keysToMigrate, "keysToMigrate");
                C3812i c3812i = new C3812i(keysToMigrate, null);
                C3811h c3811h = new C3811h(3, null);
                LinkedHashSet keysToMigrate2 = C3597c.f12116a;
                C19981l.m26525g(keysToMigrate2, "keysToMigrate");
                C3596b c3596b = new C3596b(c3862q, keysToMigrate2, c3812i, c3811h, null, null);
                C3596b c3596bM5809a = C3813j.m5809a(context, "preferences");
                C3596b c3596bM5809a2 = C3813j.m5809a(context, "foothill");
                C3596b c3596bM5809a3 = C3813j.m5809a(context, "storeservices");
                C19422c.f62311a.getClass();
                C19465u0.f62547a.getClass();
                C19458r.f62485a.getClass();
                return C10076o.m14390t(c3596b, c3596bM5809a, c3596bM5809a2, c3596bM5809a3, C19422c.f62320e0, C19441i0.f62438v, C19422c.f62326h0, C19465u0.f62546E, C19458r.f62503s);
            default:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60477h = "type";
                Json.f60472c = true;
                C19251e c19251e = new C19251e();
                C19966H c19966h = C19965G.f64588a;
                InterfaceC23815d kClass = c19966h.mo26494b(Map.class);
                C12097N0 provider = new C12097N0(i12);
                C19981l.m26525g(kClass, "kClass");
                C19981l.m26525g(provider, "provider");
                C19251e.m25607c(c19251e, kClass, new AbstractC19247a.b(provider));
                C19248b c19248b = new C19248b(c19966h.mo26494b(MediaEntity.class));
                c19248b.m25605b(new C5602k(i12));
                c19248b.m25604a(c19251e);
                C19248b c19248b2 = new C19248b(c19966h.mo26494b(Operation.class));
                c19248b2.m25605b(new C4767k(i11));
                c19248b2.m25604a(c19251e);
                Json.f60480k = c19251e.m25608a();
                Json.f60476g = true;
                Json.f60473d = true;
                Json.f60479j = false;
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C5821z(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f19570a = 2;
    }
}
