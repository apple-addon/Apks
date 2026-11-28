package p138G8;

import android.app.Activity;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.C11514M;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p102Ee.C1080l;
import p490Xd.C7826s;
import p661h.C18832a;
import p661h.InterfaceC18833b;

/* JADX INFO: renamed from: G8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1584e implements InterfaceC0873e, InterfaceC18833b, InterfaceC0875g, PlayerTransitionImageView.InterfaceC13619a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5129a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5130b;

    public /* synthetic */ C1584e(Object obj, int i10) {
        this.f5129a = i10;
        this.f5130b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Object obj2 = this.f5130b;
        Throwable it = (Throwable) obj;
        switch (this.f5129a) {
            case 0:
                C19981l.m26525g(it, "it");
                ((C1603x) obj2).m2688k("addDownloadableArtist query operation resulted in ERROR ");
                break;
            default:
                if (it != null) {
                    it.getMessage();
                }
                ((NotificationsSettingsFragment) obj2).onResponseError(it);
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        C11557O c11557o = (C11557O) obj;
        EnumC11551N enumC11551N = (EnumC11551N) this.f5130b;
        enumC11551N.getClass();
        enumC11551N.m15829v(c11557o, new C11514M(c11557o.f41786d));
        return c11557o;
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        StorePageFragment storePageFragment = (StorePageFragment) this.f5130b;
        C18832a result = (C18832a) obj;
        C19981l.m26525g(result, "result");
        try {
            ActivityC9033t activityC9033tRequireActivity = storePageFragment.requireActivity();
            C20856m.m27427h(activityC9033tRequireActivity);
            storePageFragment.mo15664A1().setCarrierBundlePhoneNumber(new C1080l((Activity) activityC9033tRequireActivity, new C7826s()).m1794e(result.f60506b));
        } catch (Exception unused) {
            storePageFragment.mo15664A1().setCarrierBundlePhoneNumber(null);
        }
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13619a
    public void run() {
        String str = PlayerSongViewFragment.f47959t0;
        ((PlayerSongViewFragment) this.f5130b).m17445g1();
    }
}
