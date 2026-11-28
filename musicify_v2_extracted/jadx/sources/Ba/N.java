package Ba;

import Sb.T4;
import X.C2677d;
import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.apple.android.music.R;
import com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment;
import com.apple.android.music.social.fragments.SocialUpsellFragment;
import kotlin.Unit;
import p202ja.C5107c;
import p233l0.C5306t0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1039b;

    public /* synthetic */ N(Object obj, int i10) {
        this.f1038a = i10;
        this.f1039b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f1039b;
        switch (this.f1038a) {
            case 0:
                M9.p.d((Context) obj, R.id.action_settings, null, 6);
                return Unit.f62964a;
            case 1:
                return (K1.k) obj;
            case 2:
                C5107c.f60731a.getClass();
                C5107c.f().h(C5107c.f60707C, Boolean.TRUE);
                ((InterfaceC7000t0) obj).setValue(T4.NONE);
                return Unit.f62964a;
            case 3:
                return ((p251m0.q) obj).p(false, false);
            case 4:
                return Integer.valueOf(((Number) ((C2677d) obj).f25251u.getValue()).intValue());
            case 5:
                int i10 = AudioQualitySettingsFragment.f49321f;
                ((AudioQualitySettingsFragment) obj).s1(com.apple.android.music.settings2.model.a.CELLULAR);
                return Unit.f62964a;
            case 6:
                ((SocialUpsellFragment) obj).finish();
                return Unit.f62964a;
            case 7:
                return Boolean.valueOf(((U.L) obj).f21611i.b());
            default:
                Object systemService = ((C5306t0) obj).f63377a.getContext().getSystemService("input_method");
                kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
        }
    }
}
