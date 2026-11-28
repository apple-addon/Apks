package G8;

import android.app.Activity;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.M;
import com.apple.android.music.common.N;
import com.apple.android.music.common.O;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Dh.e, p152h.b, Dh.g, PlayerTransitionImageView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5092b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f5091a = i10;
        this.f5092b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Object obj2 = this.f5092b;
        Throwable it = (Throwable) obj;
        switch (this.f5091a) {
            case 0:
                kotlin.jvm.internal.l.g(it, "it");
                ((x) obj2).k("addDownloadableArtist query operation resulted in ERROR ");
                break;
            default:
                if (it != null) {
                    it.getMessage();
                }
                ((NotificationsSettingsFragment) obj2).onResponseError(it);
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        O o10 = (O) obj;
        N n10 = (N) this.f5092b;
        n10.getClass();
        n10.v(o10, new M(o10.f40600d));
        return o10;
    }

    @Override // p152h.b
    public void c(Object obj) {
        StorePageFragment storePageFragment = (StorePageFragment) this.f5092b;
        p152h.a result = (p152h.a) obj;
        kotlin.jvm.internal.l.g(result, "result");
        try {
            ActivityC2871t activityC2871tRequireActivity = storePageFragment.requireActivity();
            C5538m.h(activityC2871tRequireActivity);
            storePageFragment.A1().setCarrierBundlePhoneNumber(new Ee.l((Activity) activityC2871tRequireActivity, new Xd.s()).e(result.f58946b));
        } catch (Exception unused) {
            storePageFragment.A1().setCarrierBundlePhoneNumber(null);
        }
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.a
    public void run() {
        String str = PlayerSongViewFragment.f46687t0;
        ((PlayerSongViewFragment) this.f5092b).g1();
    }
}
