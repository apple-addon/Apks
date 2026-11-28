package p262M9;

import ai.InterfaceC8527d;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9037x;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.InterfaceC8993K;
import androidx.lifecycle.AbstractC9187u;
import androidx.navigation.fragment.C9270b;
import bi.C10083v;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p118F9.C1364j;
import p298O4.AbstractC4361S;
import p298O4.C4350G;
import p298O4.C4355L;
import p298O4.C4386s;
import p298O4.C4390w;

/* JADX INFO: renamed from: M9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@AbstractC4361S.b("dialog")
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LM9/l;", "LO4/S;", "Landroidx/navigation/fragment/b$a;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C3667l extends AbstractC4361S<C9270b.a> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f12499h = 0;

    /* JADX INFO: renamed from: c */
    public final MainContentActivity f12500c;

    /* JADX INFO: renamed from: d */
    public final AbstractC8989G f12501d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f12502e;

    /* JADX INFO: renamed from: f */
    public final C3666k f12503f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f12504g;

    public C3667l(MainContentActivity mainContentActivity, AbstractC8989G fragmentManager) {
        C19981l.m26525g(fragmentManager, "fragmentManager");
        this.f12500c = mainContentActivity;
        this.f12501d = fragmentManager;
        this.f12502e = new LinkedHashSet();
        this.f12503f = new C3666k(this);
        this.f12504g = new LinkedHashMap();
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: a */
    public final C4350G mo5671a() {
        return new C9270b.a(this);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: d */
    public final void mo5672d(List<C4386s> list, C4355L c4355l, AbstractC4361S.a aVar) {
        AbstractC8989G abstractC8989G = this.f12501d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        for (C4386s c4386s : list) {
            m5676k(c4386s).show(abstractC8989G, c4386s.f14913f);
            C4386s c4386s2 = (C4386s) C10083v.m14457m0((List) m6691b().f14890e.f16334a.getValue());
            boolean zM14436T = C10083v.m14436T((Iterable) m6691b().f14891f.f16334a.getValue(), c4386s2);
            m6691b().m6707i(c4386s);
            if (c4386s2 != null && !zM14436T) {
                m6691b().mo6700b(c4386s2);
            }
        }
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: e */
    public final void mo5673e(C4390w.a aVar) {
        AbstractC9187u lifecycle;
        super.mo5673e(aVar);
        Iterator it = ((List) aVar.f14890e.f16334a.getValue()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            AbstractC8989G abstractC8989G = this.f12501d;
            if (!zHasNext) {
                abstractC8989G.f31352o.add(new InterfaceC8993K() { // from class: M9.j
                    @Override // androidx.fragment.app.InterfaceC8993K
                    /* JADX INFO: renamed from: b */
                    public final void mo5670b(AbstractC8989G abstractC8989G2, ComponentCallbacksC9028o componentCallbacksC9028o) {
                        C19981l.m26525g(abstractC8989G2, "<unused var>");
                        C3667l c3667l = this.f12496a;
                        LinkedHashSet linkedHashSet = c3667l.f12502e;
                        if (C19968J.m26503a(linkedHashSet).remove(componentCallbacksC9028o.getTag())) {
                            componentCallbacksC9028o.getLifecycle().mo12769a(c3667l.f12503f);
                        }
                        LinkedHashMap linkedHashMap = c3667l.f12504g;
                        C19968J.m26504b(linkedHashMap).remove(componentCallbacksC9028o.getTag());
                    }
                });
                return;
            }
            C4386s c4386s = (C4386s) it.next();
            DialogFragment dialogFragment = (DialogFragment) abstractC8989G.m12158E(c4386s.f14913f);
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.f12502e.add(c4386s.f14913f);
            } else {
                lifecycle.mo12769a(this.f12503f);
            }
        }
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: f */
    public final void mo5674f(C4386s c4386s) {
        AbstractC8989G abstractC8989G = this.f12501d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f12504g;
        String str = c4386s.f14913f;
        DialogFragment dialogFragment = (DialogFragment) linkedHashMap.get(str);
        if (dialogFragment == null) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = abstractC8989G.m12158E(str);
            dialogFragment = componentCallbacksC9028oM12158E instanceof DialogFragment ? (DialogFragment) componentCallbacksC9028oM12158E : null;
        }
        if (dialogFragment != null) {
            dialogFragment.getLifecycle().mo12772d(this.f12503f);
            ExtensionsKt.m19317w(dialogFragment);
        }
        m5676k(c4386s).show(abstractC8989G, str);
        m6691b().m6702d(c4386s);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: i */
    public final void mo5675i(C4386s c4386s, boolean z10) {
        AbstractC8989G abstractC8989G = this.f12501d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        List list = (List) m6691b().f14890e.f16334a.getValue();
        int iIndexOf = list.indexOf(c4386s);
        Iterator it = C10083v.m14468x0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = abstractC8989G.m12158E(((C4386s) it.next()).f14913f);
            if (componentCallbacksC9028oM12158E != null) {
                ExtensionsKt.m19317w((DialogFragment) componentCallbacksC9028oM12158E);
            }
        }
        m5677l(iIndexOf, c4386s, z10);
    }

    /* JADX INFO: renamed from: k */
    public final DialogFragment m5676k(C4386s c4386s) {
        C4350G c4350g = c4386s.f14909b;
        C19981l.m26523e(c4350g, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        C9270b.a aVar = (C9270b.a) c4350g;
        String strM13115u = aVar.m13115u();
        char cCharAt = strM13115u.charAt(0);
        MainContentActivity mainContentActivity = this.f12500c;
        if (cCharAt == '.') {
            strM13115u = C0002c.m10d(mainContentActivity.getPackageName(), strM13115u);
        }
        C9037x c9037xM12163K = this.f12501d.m12163K();
        mainContentActivity.getClassLoader();
        ComponentCallbacksC9028o componentCallbacksC9028oMo12219a = c9037xM12163K.mo12219a(strM13115u);
        C19981l.m26524f(componentCallbacksC9028oMo12219a, "instantiate(...)");
        if (!DialogFragment.class.isAssignableFrom(componentCallbacksC9028oMo12219a.getClass())) {
            throw new IllegalArgumentException(C1364j.m2297c("Dialog destination ", aVar.m13115u(), " is not an instance of DialogFragment").toString());
        }
        DialogFragment dialogFragment = (DialogFragment) componentCallbacksC9028oMo12219a;
        dialogFragment.setArguments(c4386s.f14915h.m7299a());
        dialogFragment.getLifecycle().mo12769a(this.f12503f);
        this.f12504g.put(c4386s.f14913f, dialogFragment);
        return dialogFragment;
    }

    /* JADX INFO: renamed from: l */
    public final void m5677l(int i10, C4386s c4386s, boolean z10) {
        C4386s c4386s2 = (C4386s) C10083v.m14449e0(i10 - 1, (List) m6691b().f14890e.f16334a.getValue());
        boolean zM14436T = C10083v.m14436T((Iterable) m6691b().f14891f.f16334a.getValue(), c4386s2);
        m6691b().m6704f(c4386s, z10);
        if (c4386s2 == null || zM14436T) {
            return;
        }
        m6691b().mo6700b(c4386s2);
    }
}
