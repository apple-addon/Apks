package p032Ba;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.apple.android.music.R;
import com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment;
import com.apple.android.music.settings2.model.EnumC15099a;
import com.apple.android.music.social.fragments.SocialUpsellFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.InterfaceC3079k;
import p262M9.C3671p;
import p389Sb.EnumC5959T4;
import p418U.C6509L;
import p477X.C7541d;
import p712ja.C19422c;
import p740l0.C20102t0;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0291N implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1020a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1021b;

    public /* synthetic */ C0291N(Object obj, int i10) {
        this.f1020a = i10;
        this.f1021b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f1021b;
        switch (this.f1020a) {
            case 0:
                C3671p.m5687d((Context) obj, R.id.action_settings, null, 6);
                return Unit.f64582a;
            case 1:
                return (InterfaceC3079k) obj;
            case 2:
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62287C, Boolean.TRUE);
                ((InterfaceC25623t0) obj).setValue(EnumC5959T4.NONE);
                return Unit.f64582a;
            case 3:
                return ((C20448q) obj).m26974p(false, false);
            case 4:
                return Integer.valueOf(((Number) ((C7541d) obj).f25590u.getValue()).intValue());
            case 5:
                int i10 = AudioQualitySettingsFragment.f50690f;
                ((AudioQualitySettingsFragment) obj).m18997s1(EnumC15099a.CELLULAR);
                return Unit.f64582a;
            case 6:
                ((SocialUpsellFragment) obj).finish();
                return Unit.f64582a;
            case 7:
                return Boolean.valueOf(((C6509L) obj).f21881i.mo4864b());
            default:
                Object systemService = ((C20102t0) obj).f65000a.getContext().getSystemService("input_method");
                C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
        }
    }
}
