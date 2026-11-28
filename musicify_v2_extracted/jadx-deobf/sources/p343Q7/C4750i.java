package p343Q7;

import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.common.InterfaceC11509J0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.pushnotifications.BaseDBChangeListener;
import java.util.Objects;

/* JADX INFO: renamed from: Q7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4750i extends BaseDBChangeListener {

    /* JADX INFO: renamed from: a */
    public final TopNavigationActivity f15907a;

    public C4750i(TopNavigationActivity topNavigationActivity) {
        this.f15907a = topNavigationActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m7033a(AbstractC8989G abstractC8989G, String str) {
        for (ComponentCallbacksC9028o componentCallbacksC9028o : abstractC8989G.f31340c.m12262f()) {
            if (componentCallbacksC9028o instanceof InterfaceC11509J0) {
                InterfaceC11509J0 interfaceC11509J0 = (InterfaceC11509J0) componentCallbacksC9028o;
                if (interfaceC11509J0.mo15787z(str)) {
                    interfaceC11509J0.mo15785P();
                }
            }
            m7033a(componentCallbacksC9028o.getChildFragmentManager(), str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static void m7034b(AbstractC8989G abstractC8989G, String str) {
        for (ComponentCallbacksC9028o componentCallbacksC9028o : abstractC8989G.f31340c.m12262f()) {
            if (componentCallbacksC9028o instanceof InterfaceC11509J0) {
                InterfaceC11509J0 interfaceC11509J0 = (InterfaceC11509J0) componentCallbacksC9028o;
                if (interfaceC11509J0.mo15786h0(str)) {
                    interfaceC11509J0.mo15785P();
                }
            }
            Objects.toString(componentCallbacksC9028o);
            componentCallbacksC9028o.isAdded();
            if (componentCallbacksC9028o.isAdded()) {
                m7034b(componentCallbacksC9028o.getChildFragmentManager(), str);
            }
        }
    }

    @Override // com.apple.android.music.model.notifications.DBChangeListener
    public final void onItemRemoved(String str) {
        m7033a(this.f15907a.m12337M(), str);
    }

    @Override // com.apple.android.music.pushnotifications.BaseDBChangeListener, com.apple.android.music.model.notifications.DBChangeListener
    public final void onItemUpdatedByBannerSetId(String str) {
        m7034b(this.f15907a.m12337M(), str);
    }
}
