package A6;

import C3.C1004w;
import J4.C1441o1;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.e0;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C3615l;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library.fragments.X;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.apple.android.music.utils.ExtensionsKt;
import p468x2.C6761e;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.V;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Dh.g, C1004w.a, InterfaceC6773q, Dh.e, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f343a;

    public /* synthetic */ j(Object obj) {
        this.f343a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        SwipeRefreshLayout swipeRefreshLayout = ((X) this.f343a).f43964a.f43967L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) this.f343a;
        aVar.getClass();
        return sVMediaError.code() == SVMediaError.a.NoError ? p522zh.m.m(aVar.k0(), p522zh.m.g(sVMediaError), new k(aVar)) : p522zh.m.g(sVMediaError);
    }

    @Override // p468x2.InterfaceC6773q
    public V f(View v9, V v10) {
        int i10 = MainActivity.f40503n1;
        kotlin.jvm.internal.l.g(v9, "v");
        V.k kVar = v10.f82818a;
        p272n2.b bVarG = kVar.g(1);
        kotlin.jvm.internal.l.f(bVarG, "getInsets(...)");
        p272n2.b bVarH = kVar.h(2);
        kotlin.jvm.internal.l.f(bVarH, "getInsetsIgnoringVisibility(...)");
        int iMax = Math.max(bVarH.f65673d, v9.getContext().getResources().getDimensionPixelSize(R.dimen.minimum_nav_bar_height));
        MainActivity mainActivity = (MainActivity) this.f343a;
        Integer value = mainActivity.i1().getLiveNavBarHeight().getValue();
        if (value == null || iMax != value.intValue()) {
            ExtensionsKt.x(mainActivity.i1().getLiveNavBarHeight(), Integer.valueOf(iMax));
        }
        C6761e c6761eF = kVar.f();
        int iMax2 = bVarG.f65671b;
        if (c6761eF != null) {
            iMax2 = Math.max(iMax2, c6761eF.f82863a.getSafeInsetTop());
        }
        Integer value2 = mainActivity.i1().getLiveStatusBarHeight().getValue();
        if (value2 == null || iMax2 != value2.intValue()) {
            ExtensionsKt.x(mainActivity.i1().getLiveStatusBarHeight(), Integer.valueOf(iMax2));
        }
        E.g(v9, v10);
        return v10;
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$18((ArtistEpoxyController) this.f343a, (C3615l) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onAvailableCommandsChanged(((C1441o1.c) this.f343a).f8865c);
    }
}
