package M9;

import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.H;
import androidx.fragment.app.S;
import androidx.navigation.fragment.NavHostFragment;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap<Integer, String> f12338e = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<NavHostFragment> f12340b = new HashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12341c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12342d;

    public final NavHostFragment a(H h3) {
        int i10 = this.f12342d;
        ComponentCallbacksC2867o componentCallbacksC2867o = h3.f30903y;
        if (componentCallbacksC2867o != null && (componentCallbacksC2867o instanceof NavHostFragment)) {
            return (NavHostFragment) componentCallbacksC2867o;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o2 : h3.f30883c.f()) {
            if (componentCallbacksC2867o2.getId() == i10 && componentCallbacksC2867o2.isVisible() && (componentCallbacksC2867o2 instanceof NavHostFragment)) {
                return (NavHostFragment) componentCallbacksC2867o2;
            }
        }
        for (int iH = h3.H() - 1; iH >= 0; iH--) {
            ComponentCallbacksC2867o componentCallbacksC2867oE = h3.E(h3.f30884d.get(iH).getName());
            if (componentCallbacksC2867oE != null && (componentCallbacksC2867oE instanceof NavHostFragment)) {
                return (NavHostFragment) componentCallbacksC2867oE;
            }
        }
        return null;
    }

    public final void b(H h3, int i10) {
        String str = f12338e.get(Integer.valueOf(i10));
        if (h3.Q()) {
            return;
        }
        C2853a c2853a = new C2853a(h3);
        NavHostFragment navHostFragmentA = a(h3);
        if (navHostFragmentA != null) {
            c2853a.l(navHostFragmentA);
        }
        NavHostFragment navHostFragment = (NavHostFragment) h3.E(str);
        Objects.toString(navHostFragment);
        navHostFragment.setArguments(null);
        if (navHostFragment.isDetached()) {
            c2853a.b(new S.a(navHostFragment, 7));
        }
        c2853a.p(navHostFragment);
        if (this.f12341c != null) {
            c2853a.c(str);
        }
        c2853a.o(navHostFragment);
        c2853a.f30993p = true;
        c2853a.h(false);
        h3.B();
    }
}
