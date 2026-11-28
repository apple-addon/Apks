package Q7;

import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import com.apple.android.music.common.J0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.pushnotifications.BaseDBChangeListener;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends BaseDBChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TopNavigationActivity f15711a;

    public i(TopNavigationActivity topNavigationActivity) {
        this.f15711a = topNavigationActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(G g10, String str) {
        for (ComponentCallbacksC2867o componentCallbacksC2867o : g10.f30883c.f()) {
            if (componentCallbacksC2867o instanceof J0) {
                J0 j10 = (J0) componentCallbacksC2867o;
                if (j10.z(str)) {
                    j10.P();
                }
            }
            a(componentCallbacksC2867o.getChildFragmentManager(), str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(G g10, String str) {
        for (ComponentCallbacksC2867o componentCallbacksC2867o : g10.f30883c.f()) {
            if (componentCallbacksC2867o instanceof J0) {
                J0 j10 = (J0) componentCallbacksC2867o;
                if (j10.h0(str)) {
                    j10.P();
                }
            }
            Objects.toString(componentCallbacksC2867o);
            componentCallbacksC2867o.isAdded();
            if (componentCallbacksC2867o.isAdded()) {
                b(componentCallbacksC2867o.getChildFragmentManager(), str);
            }
        }
    }

    @Override // com.apple.android.music.model.notifications.DBChangeListener
    public final void onItemRemoved(String str) {
        a(this.f15711a.M(), str);
    }

    @Override // com.apple.android.music.pushnotifications.BaseDBChangeListener, com.apple.android.music.model.notifications.DBChangeListener
    public final void onItemUpdatedByBannerSetId(String str) {
        b(this.f15711a.M(), str);
    }
}
