package androidx.navigation.fragment;

import Fj.t;
import K.C1550o;
import O4.C1808s;
import O4.C1812w;
import O4.L;
import O4.S;
import R4.n;
import S.o1;
import S.z1;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.C2875x;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.fragment.app.G.r;
import androidx.fragment.app.G.s;
import androidx.fragment.app.G.t;
import androidx.fragment.app.K;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.H;
import p042bi.o;
import p042bi.s;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@S.b("fragment")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0006\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "LO4/S;", "Landroidx/navigation/fragment/FragmentNavigator$a;", "", "id", "", "isPop", "deduplicate", "", "addPendingOps", "(Ljava/lang/String;ZZ)V", "", "savedIds", "Ljava/util/Set;", CarrierLinkQueryParameters.ADAM_ID, "b", "ClearEntryStateViewModel", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FragmentNavigator extends S<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f32407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f32408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f32410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f32411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o1 f32412h;
    private final Set<String> savedIds;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "onCleared", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "completeTransition", "Ljava/lang/ref/WeakReference;", "getCompleteTransition", "()Ljava/lang/ref/WeakReference;", "setCompleteTransition", "(Ljava/lang/ref/WeakReference;)V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ClearEntryStateViewModel extends b0 {
        public WeakReference<p308oi.a<Unit>> completeTransition;

        public final WeakReference<p308oi.a<Unit>> getCompleteTransition() {
            WeakReference<p308oi.a<Unit>> weakReference = this.completeTransition;
            if (weakReference != null) {
                return weakReference;
            }
            l.m("completeTransition");
            throw null;
        }

        @Override // androidx.lifecycle.b0
        public void onCleared() {
            super.onCleared();
            p308oi.a<Unit> aVar = getCompleteTransition().get();
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public final void setCompleteTransition(WeakReference<p308oi.a<Unit>> weakReference) {
            l.g(weakReference, "<set-?>");
            this.completeTransition = weakReference;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends O4.G {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f32413g;

        public a() {
            throw null;
        }

        @Override // O4.G
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof a) && super.equals(obj) && l.c(this.f32413g, ((a) obj).f32413g);
        }

        @Override // O4.G
        public final int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f32413g;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // O4.G
        public final void s(Context context, AttributeSet attributeSet) {
            super.s(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, j.f32441b);
            l.f(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                this.f32413g = string;
            }
            Unit unit = Unit.f62964a;
            typedArrayObtainAttributes.recycle();
        }

        @Override // O4.G
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append(" class=");
            String str = this.f32413g;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            String string = sb2.toString();
            l.f(string, "toString(...)");
            return string;
        }

        public final String u() {
            String str = this.f32413g;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            l.e(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements S.a {
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.navigation.fragment.c] */
    public FragmentNavigator(Context context, G fragmentManager, int i10) {
        l.g(fragmentManager, "fragmentManager");
        this.f32407c = context;
        this.f32408d = fragmentManager;
        this.f32409e = i10;
        this.savedIds = new LinkedHashSet();
        this.f32410f = new ArrayList();
        this.f32411g = new A() { // from class: androidx.navigation.fragment.c
            @Override // androidx.lifecycle.A
            public final void i(C c10, AbstractC2922u.a aVar) {
                if (aVar == AbstractC2922u.a.ON_DESTROY) {
                    ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) c10;
                    FragmentNavigator fragmentNavigator = this.f32427a;
                    Object obj = null;
                    for (Object obj2 : (Iterable) fragmentNavigator.b().f14703f.f16135a.getValue()) {
                        if (l.c(((C1808s) obj2).f14725f, componentCallbacksC2867o.getTag())) {
                            obj = obj2;
                        }
                    }
                    C1808s c1808s = (C1808s) obj;
                    if (c1808s != null) {
                        if (FragmentNavigator.n()) {
                            c1808s.toString();
                            c10.toString();
                        }
                        fragmentNavigator.b().b(c1808s);
                    }
                }
            }
        };
        this.f32412h = new o1(this, 3);
    }

    private final void addPendingOps(String id2, boolean isPop, boolean deduplicate) {
        ArrayList arrayList = this.f32410f;
        if (deduplicate) {
            s.K(arrayList, new n(id2, 2));
        }
        arrayList.add(new Pair(id2, Boolean.valueOf(isPop)));
    }

    public static /* synthetic */ void k(FragmentNavigator fragmentNavigator, String str, int i10) {
        fragmentNavigator.addPendingOps(str, (i10 & 2) == 0, (i10 & 4) != 0);
    }

    public static boolean n() {
        return Log.isLoggable("FragmentManager", 2) || Log.isLoggable("FragmentNavigator", 2);
    }

    @Override // O4.S
    public final O4.G a() {
        return new a(this);
    }

    @Override // O4.S
    public void d(List<C1808s> list, L l, S.a aVar) {
        G g10 = this.f32408d;
        if (g10.Q()) {
            return;
        }
        for (C1808s c1808s : list) {
            boolean zIsEmpty = ((List) b().f14702e.f16135a.getValue()).isEmpty();
            if (l == null || zIsEmpty || !l.f14650b || !this.savedIds.remove(c1808s.f14725f)) {
                C2853a c2853aM = m(c1808s, l);
                if (!zIsEmpty) {
                    C1808s c1808s2 = (C1808s) v.m0((List) b().f14702e.f16135a.getValue());
                    if (c1808s2 != null) {
                        k(this, c1808s2.f14725f, 6);
                    }
                    String str = c1808s.f14725f;
                    k(this, str, 6);
                    c2853aM.c(str);
                }
                if (aVar instanceof b) {
                    ((b) aVar).getClass();
                    H.z(null);
                    throw null;
                }
                c2853aM.h(false);
                if (n()) {
                    c1808s.toString();
                }
                b().i(c1808s);
            } else {
                g10.w(g10.new s(c1808s.f14725f), false);
                b().i(c1808s);
            }
        }
    }

    @Override // O4.S
    public final void e(final C1812w.a aVar) {
        super.e(aVar);
        n();
        K k10 = new K() { // from class: androidx.navigation.fragment.e
            @Override // androidx.fragment.app.K
            public final void b(G g10, ComponentCallbacksC2867o componentCallbacksC2867o) {
                Object objPrevious;
                l.g(g10, "<unused var>");
                C1812w.a aVar2 = aVar;
                List list = (List) aVar2.f14702e.f16135a.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!l.c(((C1808s) objPrevious).f14725f, componentCallbacksC2867o.getTag()));
                C1808s c1808s = (C1808s) objPrevious;
                FragmentNavigator fragmentNavigator = this;
                fragmentNavigator.getClass();
                if (FragmentNavigator.n()) {
                    componentCallbacksC2867o.toString();
                    Objects.toString(c1808s);
                    Objects.toString(fragmentNavigator.f32408d);
                }
                if (c1808s != null) {
                    componentCallbacksC2867o.getViewLifecycleOwnerLiveData().observe(componentCallbacksC2867o, new FragmentNavigator$sam$androidx_lifecycle_Observer$0(new Y9.c(fragmentNavigator, componentCallbacksC2867o, c1808s, 1)));
                    componentCallbacksC2867o.getLifecycle().a(fragmentNavigator.f32411g);
                    fragmentNavigator.l(componentCallbacksC2867o, c1808s, aVar2);
                }
            }
        };
        G g10 = this.f32408d;
        g10.f30894o.add(k10);
        g10.b(new g(aVar, this));
    }

    @Override // O4.S
    public final void f(C1808s c1808s) {
        G g10 = this.f32408d;
        if (g10.Q()) {
            return;
        }
        C2853a c2853aM = m(c1808s, null);
        List list = (List) b().f14702e.f16135a.getValue();
        if (list.size() > 1) {
            C1808s c1808s2 = (C1808s) v.e0(o.s(list) - 1, list);
            if (c1808s2 != null) {
                k(this, c1808s2.f14725f, 6);
            }
            String str = c1808s.f14725f;
            k(this, str, 4);
            g10.w(g10.new r(str, -1, 1), false);
            k(this, str, 2);
            c2853aM.c(str);
        }
        c2853aM.h(false);
        b().c(c1808s);
    }

    @Override // O4.S
    public final void g(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            p042bi.s.D(stringArrayList, this.savedIds);
        }
    }

    @Override // O4.S
    public final Bundle h() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return p352r2.c.a(new Pair("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds)));
    }

    @Override // O4.S
    public final void i(C1808s c1808s, boolean z10) {
        G g10 = this.f32408d;
        if (g10.Q()) {
            return;
        }
        List list = (List) b().f14702e.f16135a.getValue();
        int iIndexOf = list.indexOf(c1808s);
        List listSubList = list.subList(iIndexOf, list.size());
        C1808s c1808s2 = (C1808s) v.b0(list);
        C1808s c1808s3 = (C1808s) v.e0(iIndexOf - 1, list);
        if (c1808s3 != null) {
            k(this, c1808s3.f14725f, 6);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            C1808s c1808s4 = (C1808s) obj;
            if (!t.y(t.H(v.Q(this.f32410f), new z1(2)), c1808s4.f14725f)) {
                if (!l.c(c1808s4.f14725f, c1808s2.f14725f)) {
                }
            }
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k(this, ((C1808s) it.next()).f14725f, 4);
        }
        if (z10) {
            for (C1808s c1808s5 : v.x0(list2)) {
                if (l.c(c1808s5, c1808s2)) {
                    Objects.toString(c1808s5);
                } else {
                    g10.w(g10.new t(c1808s5.f14725f), false);
                    this.savedIds.add(c1808s5.f14725f);
                }
            }
        } else {
            g10.w(g10.new r(c1808s.f14725f, -1, 1), false);
        }
        if (n()) {
            c1808s.toString();
        }
        b().f(c1808s, z10);
    }

    public final void l(ComponentCallbacksC2867o fragment, C1808s c1808s, C1812w.a aVar) {
        l.g(fragment, "fragment");
        f0 viewModelStore = fragment.getViewModelStore();
        l.f(viewModelStore, "<get-viewModelStore>(...)");
        p374s3.c cVar = new p374s3.c();
        cVar.a(kotlin.jvm.internal.G.f62970a.b(ClearEntryStateViewModel.class), new C1550o(4));
        p374s3.b bVarB = cVar.b();
        p374s3.a.C0822a defaultCreationExtras = p374s3.a.C0822a.f75177b;
        l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(viewModelStore, bVarB, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(ClearEntryStateViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((ClearEntryStateViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).setCompleteTransition(new WeakReference<>(new f(c1808s, aVar, this, fragment)));
    }

    public final C2853a m(C1808s c1808s, L l) {
        O4.G g10 = c1808s.f14721b;
        l.e(g10, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleA = c1808s.f14727h.a();
        String strU = ((a) g10).u();
        char cCharAt = strU.charAt(0);
        Context context = this.f32407c;
        if (cCharAt == '.') {
            strU = context.getPackageName() + strU;
        }
        G g11 = this.f32408d;
        C2875x c2875xK = g11.K();
        context.getClassLoader();
        ComponentCallbacksC2867o componentCallbacksC2867oA = c2875xK.a(strU);
        l.f(componentCallbacksC2867oA, "instantiate(...)");
        componentCallbacksC2867oA.setArguments(bundleA);
        C2853a c2853a = new C2853a(g11);
        int i10 = l != null ? l.f14654f : -1;
        int i11 = l != null ? l.f14655g : -1;
        int i12 = l != null ? l.f14656h : -1;
        int i13 = l != null ? l.f14657i : -1;
        if (i10 != -1 || i11 != -1 || i12 != -1 || i13 != -1) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i11 == -1) {
                i11 = 0;
            }
            if (i12 == -1) {
                i12 = 0;
            }
            int i14 = i13 != -1 ? i13 : 0;
            c2853a.f30980b = i10;
            c2853a.f30981c = i11;
            c2853a.f30982d = i12;
            c2853a.f30983e = i14;
        }
        c2853a.e(this.f32409e, componentCallbacksC2867oA, c1808s.f14725f);
        c2853a.o(componentCallbacksC2867oA);
        c2853a.f30993p = true;
        return c2853a;
    }
}
