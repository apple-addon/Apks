package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.AbstractC8989G.r;
import androidx.fragment.app.AbstractC8989G.s;
import androidx.fragment.app.AbstractC8989G.t;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.C9037x;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.InterfaceC8993K;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10056H;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p128Fj.C1471t;
import p212K.C3034o;
import p298O4.AbstractC4361S;
import p298O4.C4350G;
import p298O4.C4355L;
import p298O4.C4386s;
import p298O4.C4390w;
import p361R4.C5017n;
import p377S.C5616o1;
import p377S.C5649z1;
import p507Y9.C7952c;
import p803oi.InterfaceC21222a;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p865s3.C23016b;
import p865s3.C23017c;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@AbstractC4361S.b("fragment")
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0006\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m26487d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "LO4/S;", "Landroidx/navigation/fragment/FragmentNavigator$a;", "", "id", "", "isPop", "deduplicate", "", "addPendingOps", "(Ljava/lang/String;ZZ)V", "", "savedIds", "Ljava/util/Set;", CarrierLinkQueryParameters.ADAM_ID, "b", "ClearEntryStateViewModel", "navigation-fragment_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class FragmentNavigator extends AbstractC4361S<C9267a> {

    /* JADX INFO: renamed from: c */
    public final Context f32900c;

    /* JADX INFO: renamed from: d */
    public final AbstractC8989G f32901d;

    /* JADX INFO: renamed from: e */
    public final int f32902e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f32903f;

    /* JADX INFO: renamed from: g */
    public final C9271c f32904g;

    /* JADX INFO: renamed from: h */
    public final C5616o1 f32905h;
    private final Set<String> savedIds;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, m26487d2 = {"Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "onCleared", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "completeTransition", "Ljava/lang/ref/WeakReference;", "getCompleteTransition", "()Ljava/lang/ref/WeakReference;", "setCompleteTransition", "(Ljava/lang/ref/WeakReference;)V", "navigation-fragment_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class ClearEntryStateViewModel extends AbstractC9159b0 {
        public WeakReference<InterfaceC21222a<Unit>> completeTransition;

        public final WeakReference<InterfaceC21222a<Unit>> getCompleteTransition() {
            WeakReference<InterfaceC21222a<Unit>> weakReference = this.completeTransition;
            if (weakReference != null) {
                return weakReference;
            }
            C19981l.m26531m("completeTransition");
            throw null;
        }

        @Override // androidx.lifecycle.AbstractC9159b0
        public void onCleared() {
            super.onCleared();
            InterfaceC21222a<Unit> interfaceC21222a = getCompleteTransition().get();
            if (interfaceC21222a != null) {
                interfaceC21222a.invoke();
            }
        }

        public final void setCompleteTransition(WeakReference<InterfaceC21222a<Unit>> weakReference) {
            C19981l.m26525g(weakReference, "<set-?>");
            this.completeTransition = weakReference;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.FragmentNavigator$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9267a extends C4350G {

        /* JADX INFO: renamed from: g */
        public String f32906g;

        public C9267a() {
            throw null;
        }

        @Override // p298O4.C4350G
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof C9267a) && super.equals(obj) && C19981l.m26521c(this.f32906g, ((C9267a) obj).f32906g);
        }

        @Override // p298O4.C4350G
        public final int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f32906g;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // p298O4.C4350G
        /* JADX INFO: renamed from: s */
        public final void mo6667s(Context context, AttributeSet attributeSet) {
            super.mo6667s(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, C9278j.f32934b);
            C19981l.m26524f(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                this.f32906g = string;
            }
            Unit unit = Unit.f64582a;
            typedArrayObtainAttributes.recycle();
        }

        @Override // p298O4.C4350G
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append(" class=");
            String str = this.f32906g;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            String string = sb2.toString();
            C19981l.m26524f(string, "toString(...)");
            return string;
        }

        /* JADX INFO: renamed from: u */
        public final String m13111u() {
            String str = this.f32906g;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            C19981l.m26523e(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.FragmentNavigator$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9268b implements AbstractC4361S.a {
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.navigation.fragment.c] */
    public FragmentNavigator(Context context, AbstractC8989G fragmentManager, int i10) {
        C19981l.m26525g(fragmentManager, "fragmentManager");
        this.f32900c = context;
        this.f32901d = fragmentManager;
        this.f32902e = i10;
        this.savedIds = new LinkedHashSet();
        this.f32903f = new ArrayList();
        this.f32904g = new InterfaceC9129A() { // from class: androidx.navigation.fragment.c
            @Override // androidx.lifecycle.InterfaceC9129A
            /* JADX INFO: renamed from: i */
            public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                if (aVar == AbstractC9187u.a.ON_DESTROY) {
                    ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) interfaceC9131C;
                    FragmentNavigator fragmentNavigator = this.f32920a;
                    Object obj = null;
                    for (Object obj2 : (Iterable) fragmentNavigator.m6691b().f14891f.f16334a.getValue()) {
                        if (C19981l.m26521c(((C4386s) obj2).f14913f, componentCallbacksC9028o.getTag())) {
                            obj = obj2;
                        }
                    }
                    C4386s c4386s = (C4386s) obj;
                    if (c4386s != null) {
                        if (FragmentNavigator.m13108n()) {
                            c4386s.toString();
                            interfaceC9131C.toString();
                        }
                        fragmentNavigator.m6691b().mo6700b(c4386s);
                    }
                }
            }
        };
        this.f32905h = new C5616o1(this, 3);
    }

    private final void addPendingOps(String id2, boolean isPop, boolean deduplicate) {
        ArrayList arrayList = this.f32903f;
        if (deduplicate) {
            C10080s.m14407K(arrayList, new C5017n(id2, 2));
        }
        arrayList.add(new Pair(id2, Boolean.valueOf(isPop)));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m13107k(FragmentNavigator fragmentNavigator, String str, int i10) {
        fragmentNavigator.addPendingOps(str, (i10 & 2) == 0, (i10 & 4) != 0);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m13108n() {
        return Log.isLoggable("FragmentManager", 2) || Log.isLoggable("FragmentNavigator", 2);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: a */
    public final C4350G mo5671a() {
        return new C9267a(this);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: d */
    public void mo5672d(List<C4386s> list, C4355L c4355l, AbstractC4361S.a aVar) {
        AbstractC8989G abstractC8989G = this.f32901d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        for (C4386s c4386s : list) {
            boolean zIsEmpty = ((List) m6691b().f14890e.f16334a.getValue()).isEmpty();
            if (c4355l == null || zIsEmpty || !c4355l.f14837b || !this.savedIds.remove(c4386s.f14913f)) {
                C9008a c9008aM13110m = m13110m(c4386s, c4355l);
                if (!zIsEmpty) {
                    C4386s c4386s2 = (C4386s) C10083v.m14457m0((List) m6691b().f14890e.f16334a.getValue());
                    if (c4386s2 != null) {
                        m13107k(this, c4386s2.f14913f, 6);
                    }
                    String str = c4386s.f14913f;
                    m13107k(this, str, 6);
                    c9008aM13110m.m12267c(str);
                }
                if (aVar instanceof C9268b) {
                    ((C9268b) aVar).getClass();
                    C10056H.m14331z(null);
                    throw null;
                }
                c9008aM13110m.m12297h(false);
                if (m13108n()) {
                    c4386s.toString();
                }
                m6691b().m6707i(c4386s);
            } else {
                abstractC8989G.m12211w(abstractC8989G.new s(c4386s.f14913f), false);
                m6691b().m6707i(c4386s);
            }
        }
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: e */
    public final void mo5673e(final C4390w.a aVar) {
        super.mo5673e(aVar);
        m13108n();
        InterfaceC8993K interfaceC8993K = new InterfaceC8993K() { // from class: androidx.navigation.fragment.e
            @Override // androidx.fragment.app.InterfaceC8993K
            /* JADX INFO: renamed from: b */
            public final void mo5670b(AbstractC8989G abstractC8989G, ComponentCallbacksC9028o componentCallbacksC9028o) {
                Object objPrevious;
                C19981l.m26525g(abstractC8989G, "<unused var>");
                C4390w.a aVar2 = aVar;
                List list = (List) aVar2.f14890e.f16334a.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!C19981l.m26521c(((C4386s) objPrevious).f14913f, componentCallbacksC9028o.getTag()));
                C4386s c4386s = (C4386s) objPrevious;
                FragmentNavigator fragmentNavigator = this;
                fragmentNavigator.getClass();
                if (FragmentNavigator.m13108n()) {
                    componentCallbacksC9028o.toString();
                    Objects.toString(c4386s);
                    Objects.toString(fragmentNavigator.f32901d);
                }
                if (c4386s != null) {
                    componentCallbacksC9028o.getViewLifecycleOwnerLiveData().observe(componentCallbacksC9028o, new FragmentNavigator$sam$androidx_lifecycle_Observer$0(new C7952c(fragmentNavigator, componentCallbacksC9028o, c4386s, 1)));
                    componentCallbacksC9028o.getLifecycle().mo12769a(fragmentNavigator.f32904g);
                    fragmentNavigator.m13109l(componentCallbacksC9028o, c4386s, aVar2);
                }
            }
        };
        AbstractC8989G abstractC8989G = this.f32901d;
        abstractC8989G.f31352o.add(interfaceC8993K);
        abstractC8989G.m12178b(new C9275g(aVar, this));
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: f */
    public final void mo5674f(C4386s c4386s) {
        AbstractC8989G abstractC8989G = this.f32901d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        C9008a c9008aM13110m = m13110m(c4386s, null);
        List list = (List) m6691b().f14890e.f16334a.getValue();
        if (list.size() > 1) {
            C4386s c4386s2 = (C4386s) C10083v.m14449e0(C10076o.m14389s(list) - 1, list);
            if (c4386s2 != null) {
                m13107k(this, c4386s2.f14913f, 6);
            }
            String str = c4386s.f14913f;
            m13107k(this, str, 4);
            abstractC8989G.m12211w(abstractC8989G.new r(str, -1, 1), false);
            m13107k(this, str, 2);
            c9008aM13110m.m12267c(str);
        }
        c9008aM13110m.m12297h(false);
        m6691b().m6701c(c4386s);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: g */
    public final void mo6693g(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            C10080s.m14400D(stringArrayList, this.savedIds);
        }
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: h */
    public final Bundle mo6694h() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return C22902c.m29230a(new Pair("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds)));
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: i */
    public final void mo5675i(C4386s c4386s, boolean z10) {
        AbstractC8989G abstractC8989G = this.f32901d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        List list = (List) m6691b().f14890e.f16334a.getValue();
        int iIndexOf = list.indexOf(c4386s);
        List listSubList = list.subList(iIndexOf, list.size());
        C4386s c4386s2 = (C4386s) C10083v.m14446b0(list);
        C4386s c4386s3 = (C4386s) C10083v.m14449e0(iIndexOf - 1, list);
        if (c4386s3 != null) {
            m13107k(this, c4386s3.f14913f, 6);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            C4386s c4386s4 = (C4386s) obj;
            if (!C1471t.m2523y(C1471t.m2516H(C10083v.m14430Q(this.f32903f), new C5649z1(2)), c4386s4.f14913f)) {
                if (!C19981l.m26521c(c4386s4.f14913f, c4386s2.f14913f)) {
                }
            }
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m13107k(this, ((C4386s) it.next()).f14913f, 4);
        }
        if (z10) {
            for (C4386s c4386s5 : C10083v.m14468x0(list2)) {
                if (C19981l.m26521c(c4386s5, c4386s2)) {
                    Objects.toString(c4386s5);
                } else {
                    abstractC8989G.m12211w(abstractC8989G.new t(c4386s5.f14913f), false);
                    this.savedIds.add(c4386s5.f14913f);
                }
            }
        } else {
            abstractC8989G.m12211w(abstractC8989G.new r(c4386s.f14913f, -1, 1), false);
        }
        if (m13108n()) {
            c4386s.toString();
        }
        m6691b().m6704f(c4386s, z10);
    }

    /* JADX INFO: renamed from: l */
    public final void m13109l(ComponentCallbacksC9028o fragment, C4386s c4386s, C4390w.a aVar) {
        C19981l.m26525g(fragment, "fragment");
        C9167f0 viewModelStore = fragment.getViewModelStore();
        C19981l.m26524f(viewModelStore, "<get-viewModelStore>(...)");
        C23017c c23017c = new C23017c();
        c23017c.m29349a(C19965G.f64588a.mo26494b(ClearEntryStateViewModel.class), new C3034o(4));
        C23016b c23016bM29350b = c23017c.m29350b();
        AbstractC23015a.a defaultCreationExtras = AbstractC23015a.a.f76903b;
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(viewModelStore, c23016bM29350b, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ClearEntryStateViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((ClearEntryStateViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).setCompleteTransition(new WeakReference<>(new C9274f(c4386s, aVar, this, fragment)));
    }

    /* JADX INFO: renamed from: m */
    public final C9008a m13110m(C4386s c4386s, C4355L c4355l) {
        C4350G c4350g = c4386s.f14909b;
        C19981l.m26523e(c4350g, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleM7299a = c4386s.f14915h.m7299a();
        String strM13111u = ((C9267a) c4350g).m13111u();
        char cCharAt = strM13111u.charAt(0);
        Context context = this.f32900c;
        if (cCharAt == '.') {
            strM13111u = context.getPackageName() + strM13111u;
        }
        AbstractC8989G abstractC8989G = this.f32901d;
        C9037x c9037xM12163K = abstractC8989G.m12163K();
        context.getClassLoader();
        ComponentCallbacksC9028o componentCallbacksC9028oMo12219a = c9037xM12163K.mo12219a(strM13111u);
        C19981l.m26524f(componentCallbacksC9028oMo12219a, "instantiate(...)");
        componentCallbacksC9028oMo12219a.setArguments(bundleM7299a);
        C9008a c9008a = new C9008a(abstractC8989G);
        int i10 = c4355l != null ? c4355l.f14841f : -1;
        int i11 = c4355l != null ? c4355l.f14842g : -1;
        int i12 = c4355l != null ? c4355l.f14843h : -1;
        int i13 = c4355l != null ? c4355l.f14844i : -1;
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
            c9008a.f31440b = i10;
            c9008a.f31441c = i11;
            c9008a.f31442d = i12;
            c9008a.f31443e = i14;
        }
        c9008a.m12269e(this.f32902e, componentCallbacksC9028oMo12219a, c4386s.f14913f);
        c9008a.m12304o(componentCallbacksC9028oMo12219a);
        c9008a.f31454p = true;
        return c9008a;
    }
}
