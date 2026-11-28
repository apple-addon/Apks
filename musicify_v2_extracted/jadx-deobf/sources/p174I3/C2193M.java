package p174I3;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.view.MenuItem;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.media3.exoplayer.C9200c;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.C11844f0;
import com.apple.android.music.common.C11910g0;
import com.apple.android.music.common.C11912h0;
import com.apple.android.music.common.C11914i0;
import com.apple.android.music.common.C11916j0;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p196J4.AbstractServiceC2541A1;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2677b2;
import p196J4.C2767q2;
import p262M9.C3670o;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2193M implements C0549w.a, BinderC2721i4.f, BottomNavigationView.InterfaceC17554a, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f7062a;

    public /* synthetic */ C2193M(Object obj) {
        this.f7062a = obj;
    }

    @Override // p900uf.AbstractC23524j.a
    /* JADX INFO: renamed from: a */
    public void mo2604a(MenuItem menuItem) {
        Context context;
        AbstractC8989G childFragmentManager;
        C19981l.m26525g(menuItem, "menuItem");
        NavHostFragment navHostFragmentMo5700b = ((MainContentActivity) this.f7062a).mo5700b();
        if (navHostFragmentMo5700b != null && (childFragmentManager = navHostFragmentMo5700b.getChildFragmentManager()) != null && childFragmentManager.m12160H() == 0) {
            ComponentCallbacksC9028o componentCallbacksC9028o = navHostFragmentMo5700b.getChildFragmentManager().f31362y;
            if (componentCallbacksC9028o != null) {
                InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11910g0(new C11844f0(componentCallbacksC9028o), 0));
                ((BaseActivityFragmentViewModel) C9009a0.m12306a(componentCallbacksC9028o, C19965G.f64588a.mo26494b(BaseActivityFragmentViewModel.class), new C11912h0(interfaceC8534kM11030a), new C11914i0(interfaceC8534kM11030a), new C11916j0(componentCallbacksC9028o, interfaceC8534kM11030a)).getValue()).notifyEvent(1);
                return;
            }
            return;
        }
        if (menuItem.getItemId() != R.id.search_fragment_deprecated) {
            C3670o c3670oM5680b = C3670o.m5680b();
            context = navHostFragmentMo5700b != null ? navHostFragmentMo5700b.getContext() : null;
            c3670oM5680b.getClass();
            C3670o.m5679a(context);
            return;
        }
        context = navHostFragmentMo5700b != null ? navHostFragmentMo5700b.getContext() : null;
        C3670o.m5680b().getClass();
        if (C3670o.m5681c(context, R.id.results_search_fragment)) {
            C3670o.m5680b().getClass();
            C3670o.m5682d(context, R.id.results_search_fragment);
            return;
        }
        C3670o.m5680b().getClass();
        if (C3670o.m5681c(context, R.id.recently_search_fragment)) {
            C3670o.m5680b().getClass();
            C3670o.m5682d(context, R.id.recently_search_fragment);
        } else {
            C3670o.m5680b().getClass();
            C3670o.m5679a(context);
        }
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((LibraryCollectionPlaybackQueueItemProvider) this.f7062a).lambda$waitForQueryResults$4((AbstractC10525l) obj);
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        return ((C2677b2) c2572g2).m4317G(eVar, (AbstractServiceC2541A1.a) this.f7062a);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onMediaMetadataChanged(C9200c.this.f32170R);
    }
}
