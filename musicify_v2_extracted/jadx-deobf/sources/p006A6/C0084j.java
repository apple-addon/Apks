package p006A6;

import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C12566l;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library.fragments.C12734X;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p196J4.C2754o1;
import p771n2.C20728b;
import p943x2.C24861E;
import p943x2.C24877V;
import p943x2.C24883e;
import p943x2.InterfaceC24895q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: A6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0084j implements InterfaceC0875g, C0549w.a, InterfaceC24895q, InterfaceC0873e, InterfaceC10419e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f306a;

    public /* synthetic */ C0084j(Object obj) {
        this.f306a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        SwipeRefreshLayout swipeRefreshLayout = ((C12734X) this.f306a).f45190a.f45193L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        C10503a c10503a = (C10503a) this.f306a;
        c10503a.getClass();
        return sVMediaError.code() == SVMediaError.EnumC10513a.NoError ? AbstractC25927m.m32288m(c10503a.m15129k0(), AbstractC25927m.m32287g(sVMediaError), new C0085k(c10503a)) : AbstractC25927m.m32287g(sVMediaError);
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View v9, C24877V c24877v) {
        int i10 = MainActivity.f41689n1;
        C19981l.m26525g(v9, "v");
        C24877V.k kVar = c24877v.f84666a;
        C20728b c20728bMo30999g = kVar.mo30999g(1);
        C19981l.m26524f(c20728bMo30999g, "getInsets(...)");
        C20728b c20728bMo31000h = kVar.mo31000h(2);
        C19981l.m26524f(c20728bMo31000h, "getInsetsIgnoringVisibility(...)");
        int iMax = Math.max(c20728bMo31000h.f67329d, v9.getContext().getResources().getDimensionPixelSize(R.dimen.minimum_nav_bar_height));
        MainActivity mainActivity = (MainActivity) this.f306a;
        Integer value = mainActivity.m15797i1().getLiveNavBarHeight().getValue();
        if (value == null || iMax != value.intValue()) {
            ExtensionsKt.m19318x(mainActivity.m15797i1().getLiveNavBarHeight(), Integer.valueOf(iMax));
        }
        C24883e c24883eMo31016f = kVar.mo31016f();
        int iMax2 = c20728bMo30999g.f67327b;
        if (c24883eMo31016f != null) {
            iMax2 = Math.max(iMax2, c24883eMo31016f.f84712a.getSafeInsetTop());
        }
        Integer value2 = mainActivity.m15797i1().getLiveStatusBarHeight().getValue();
        if (value2 == null || iMax2 != value2.intValue()) {
            ExtensionsKt.m19318x(mainActivity.m15797i1().getLiveStatusBarHeight(), Integer.valueOf(iMax2));
        }
        C24861E.m30922g(v9, c24877v);
        return c24877v;
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$18((ArtistEpoxyController) this.f306a, (C12566l) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onAvailableCommandsChanged(((C2754o1.c) this.f306a).f8971c);
    }
}
