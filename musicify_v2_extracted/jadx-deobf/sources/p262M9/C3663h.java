package p262M9;

import androidx.fragment.app.AbstractC9000S;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.navigation.fragment.NavHostFragment;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: renamed from: M9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C3663h {

    /* JADX INFO: renamed from: e */
    public static final HashMap<Integer, String> f12490e = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public String f12491a;

    /* JADX INFO: renamed from: b */
    public final HashSet<NavHostFragment> f12492b = new HashSet<>();

    /* JADX INFO: renamed from: c */
    public String f12493c = null;

    /* JADX INFO: renamed from: d */
    public int f12494d;

    /* JADX INFO: renamed from: a */
    public final NavHostFragment m5666a(C8990H c8990h) {
        int i10 = this.f12494d;
        ComponentCallbacksC9028o componentCallbacksC9028o = c8990h.f31362y;
        if (componentCallbacksC9028o != null && (componentCallbacksC9028o instanceof NavHostFragment)) {
            return (NavHostFragment) componentCallbacksC9028o;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o2 : c8990h.f31340c.m12262f()) {
            if (componentCallbacksC9028o2.getId() == i10 && componentCallbacksC9028o2.isVisible() && (componentCallbacksC9028o2 instanceof NavHostFragment)) {
                return (NavHostFragment) componentCallbacksC9028o2;
            }
        }
        for (int iM12160H = c8990h.m12160H() - 1; iM12160H >= 0; iM12160H--) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = c8990h.m12158E(c8990h.f31341d.get(iM12160H).getName());
            if (componentCallbacksC9028oM12158E != null && (componentCallbacksC9028oM12158E instanceof NavHostFragment)) {
                return (NavHostFragment) componentCallbacksC9028oM12158E;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m5667b(C8990H c8990h, int i10) {
        String str = f12490e.get(Integer.valueOf(i10));
        if (c8990h.m12166Q()) {
            return;
        }
        C9008a c9008a = new C9008a(c8990h);
        NavHostFragment navHostFragmentM5666a = m5666a(c8990h);
        if (navHostFragmentM5666a != null) {
            c9008a.m12301l(navHostFragmentM5666a);
        }
        NavHostFragment navHostFragment = (NavHostFragment) c8990h.m12158E(str);
        Objects.toString(navHostFragment);
        navHostFragment.setArguments(null);
        if (navHostFragment.isDetached()) {
            c9008a.m12266b(new AbstractC9000S.a(navHostFragment, 7));
        }
        c9008a.m12305p(navHostFragment);
        if (this.f12493c != null) {
            c9008a.m12267c(str);
        }
        c9008a.m12304o(navHostFragment);
        c9008a.f31454p = true;
        c9008a.m12297h(false);
        c8990h.m12155B();
    }
}
