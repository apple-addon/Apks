package I3;

import C3.C1004w;
import J4.A1;
import J4.C1377b2;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import android.content.Context;
import android.view.MenuItem;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.C3459f0;
import com.apple.android.music.common.C3467g0;
import com.apple.android.music.common.C3469h0;
import com.apple.android.music.common.C3471i0;
import com.apple.android.music.common.C3473j0;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements C1004w.a, i4.f, BottomNavigationView.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6994a;

    public /* synthetic */ M(Object obj) {
        this.f6994a = obj;
    }

    @Override // uf.j.a
    public void a(MenuItem menuItem) {
        Context context;
        androidx.fragment.app.G childFragmentManager;
        kotlin.jvm.internal.l.g(menuItem, "menuItem");
        NavHostFragment navHostFragmentB = ((MainContentActivity) this.f6994a).b();
        if (navHostFragmentB != null && (childFragmentManager = navHostFragmentB.getChildFragmentManager()) != null && childFragmentManager.H() == 0) {
            ComponentCallbacksC2867o componentCallbacksC2867o = navHostFragmentB.getChildFragmentManager().f30903y;
            if (componentCallbacksC2867o != null) {
                p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new C3467g0(new C3459f0(componentCallbacksC2867o), 0));
                ((BaseActivityFragmentViewModel) androidx.fragment.app.a0.a(componentCallbacksC2867o, kotlin.jvm.internal.G.f62970a.b(BaseActivityFragmentViewModel.class), new C3469h0(kVarA), new C3471i0(kVarA), new C3473j0(componentCallbacksC2867o, kVarA)).getValue()).notifyEvent(1);
                return;
            }
            return;
        }
        if (menuItem.getItemId() != R.id.search_fragment_deprecated) {
            M9.o oVarB = M9.o.b();
            context = navHostFragmentB != null ? navHostFragmentB.getContext() : null;
            oVarB.getClass();
            M9.o.a(context);
            return;
        }
        context = navHostFragmentB != null ? navHostFragmentB.getContext() : null;
        M9.o.b().getClass();
        if (M9.o.c(context, R.id.results_search_fragment)) {
            M9.o.b().getClass();
            M9.o.d(context, R.id.results_search_fragment);
            return;
        }
        M9.o.b().getClass();
        if (M9.o.c(context, R.id.recently_search_fragment)) {
            M9.o.b().getClass();
            M9.o.d(context, R.id.recently_search_fragment);
        } else {
            M9.o.b().getClass();
            M9.o.a(context);
        }
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((LibraryCollectionPlaybackQueueItemProvider) this.f6994a).lambda$waitForQueryResults$4((com.apple.android.medialibrary.results.l) obj);
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        return ((C1377b2) g10).G(eVar, (A1.a) this.f6994a);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onMediaMetadataChanged(androidx.media3.exoplayer.c.this.f31701R);
    }
}
