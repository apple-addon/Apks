package M9;

import O4.C1808s;
import O4.C1812w;
import O4.L;
import O4.S;
import androidx.fragment.app.C2875x;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.G;
import androidx.fragment.app.K;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.J;
import p020ai.InterfaceC2824d;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@S.b("dialog")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LM9/l;", "LO4/S;", "Landroidx/navigation/fragment/b$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends S<androidx.navigation.fragment.b.a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f12347h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MainContentActivity f12348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f12349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f12350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f12351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f12352g;

    public l(MainContentActivity mainContentActivity, G fragmentManager) {
        kotlin.jvm.internal.l.g(fragmentManager, "fragmentManager");
        this.f12348c = mainContentActivity;
        this.f12349d = fragmentManager;
        this.f12350e = new LinkedHashSet();
        this.f12351f = new k(this);
        this.f12352g = new LinkedHashMap();
    }

    @Override // O4.S
    public final O4.G a() {
        return new androidx.navigation.fragment.b.a(this);
    }

    @Override // O4.S
    public final void d(List<C1808s> list, L l, S.a aVar) {
        G g10 = this.f12349d;
        if (g10.Q()) {
            return;
        }
        for (C1808s c1808s : list) {
            k(c1808s).show(g10, c1808s.f14725f);
            C1808s c1808s2 = (C1808s) v.m0((List) b().f14702e.f16135a.getValue());
            boolean zT = v.T((Iterable) b().f14703f.f16135a.getValue(), c1808s2);
            b().i(c1808s);
            if (c1808s2 != null && !zT) {
                b().b(c1808s2);
            }
        }
    }

    @Override // O4.S
    public final void e(C1812w.a aVar) {
        AbstractC2922u lifecycle;
        super.e(aVar);
        Iterator it = ((List) aVar.f14702e.f16135a.getValue()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            G g10 = this.f12349d;
            if (!zHasNext) {
                g10.f30894o.add(new K() { // from class: M9.j
                    @Override // androidx.fragment.app.K
                    public final void b(G g11, ComponentCallbacksC2867o componentCallbacksC2867o) {
                        kotlin.jvm.internal.l.g(g11, "<unused var>");
                        l lVar = this.f12344a;
                        LinkedHashSet linkedHashSet = lVar.f12350e;
                        if (J.a(linkedHashSet).remove(componentCallbacksC2867o.getTag())) {
                            componentCallbacksC2867o.getLifecycle().a(lVar.f12351f);
                        }
                        LinkedHashMap linkedHashMap = lVar.f12352g;
                        J.b(linkedHashMap).remove(componentCallbacksC2867o.getTag());
                    }
                });
                return;
            }
            C1808s c1808s = (C1808s) it.next();
            DialogFragment dialogFragment = (DialogFragment) g10.E(c1808s.f14725f);
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.f12350e.add(c1808s.f14725f);
            } else {
                lifecycle.a(this.f12351f);
            }
        }
    }

    @Override // O4.S
    public final void f(C1808s c1808s) {
        G g10 = this.f12349d;
        if (g10.Q()) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f12352g;
        String str = c1808s.f14725f;
        DialogFragment dialogFragment = (DialogFragment) linkedHashMap.get(str);
        if (dialogFragment == null) {
            ComponentCallbacksC2867o componentCallbacksC2867oE = g10.E(str);
            dialogFragment = componentCallbacksC2867oE instanceof DialogFragment ? (DialogFragment) componentCallbacksC2867oE : null;
        }
        if (dialogFragment != null) {
            dialogFragment.getLifecycle().d(this.f12351f);
            ExtensionsKt.w(dialogFragment);
        }
        k(c1808s).show(g10, str);
        b().d(c1808s);
    }

    @Override // O4.S
    public final void i(C1808s c1808s, boolean z10) {
        G g10 = this.f12349d;
        if (g10.Q()) {
            return;
        }
        List list = (List) b().f14702e.f16135a.getValue();
        int iIndexOf = list.indexOf(c1808s);
        Iterator it = v.x0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            ComponentCallbacksC2867o componentCallbacksC2867oE = g10.E(((C1808s) it.next()).f14725f);
            if (componentCallbacksC2867oE != null) {
                ExtensionsKt.w((DialogFragment) componentCallbacksC2867oE);
            }
        }
        l(iIndexOf, c1808s, z10);
    }

    public final DialogFragment k(C1808s c1808s) {
        O4.G g10 = c1808s.f14721b;
        kotlin.jvm.internal.l.e(g10, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        androidx.navigation.fragment.b.a aVar = (androidx.navigation.fragment.b.a) g10;
        String strU = aVar.u();
        char cCharAt = strU.charAt(0);
        MainContentActivity mainContentActivity = this.f12348c;
        if (cCharAt == '.') {
            strU = A.c.d(mainContentActivity.getPackageName(), strU);
        }
        C2875x c2875xK = this.f12349d.K();
        mainContentActivity.getClassLoader();
        ComponentCallbacksC2867o componentCallbacksC2867oA = c2875xK.a(strU);
        kotlin.jvm.internal.l.f(componentCallbacksC2867oA, "instantiate(...)");
        if (!DialogFragment.class.isAssignableFrom(componentCallbacksC2867oA.getClass())) {
            throw new IllegalArgumentException(F9.j.c("Dialog destination ", aVar.u(), " is not an instance of DialogFragment").toString());
        }
        DialogFragment dialogFragment = (DialogFragment) componentCallbacksC2867oA;
        dialogFragment.setArguments(c1808s.f14727h.a());
        dialogFragment.getLifecycle().a(this.f12351f);
        this.f12352g.put(c1808s.f14725f, dialogFragment);
        return dialogFragment;
    }

    public final void l(int i10, C1808s c1808s, boolean z10) {
        C1808s c1808s2 = (C1808s) v.e0(i10 - 1, (List) b().f14702e.f16135a.getValue());
        boolean zT = v.T((Iterable) b().f14703f.f16135a.getValue(), c1808s2);
        b().f(c1808s, z10);
        if (c1808s2 == null || zT) {
            return;
        }
        b().b(c1808s2);
    }
}
