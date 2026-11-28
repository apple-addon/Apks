package androidx.navigation.fragment;

import O4.C1808s;
import O4.C1812w;
import O4.InterfaceC1800j;
import O4.L;
import O4.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.C2875x;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.G;
import androidx.fragment.app.K;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@S.b("dialog")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/fragment/b;", "LO4/S;", "Landroidx/navigation/fragment/b$a;", CarrierLinkQueryParameters.ADAM_ID, "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends S<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f32419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f32420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f32421e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0381b f32422f = new C0381b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f32423g = new LinkedHashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends O4.G implements InterfaceC1800j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f32424g;

        public a() {
            throw null;
        }

        @Override // O4.G
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof a) && super.equals(obj) && l.c(this.f32424g, ((a) obj).f32424g);
        }

        @Override // O4.G
        public final int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f32424g;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // O4.G
        public final void s(Context context, AttributeSet attributeSet) {
            super.s(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, j.f32440a);
            l.f(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                this.f32424g = string;
            }
            typedArrayObtainAttributes.recycle();
        }

        public final String u() {
            String str = this.f32424g;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            l.e(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0381b implements A {

        /* JADX INFO: renamed from: androidx.navigation.fragment.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32426a;

            static {
                int[] iArr = new int[AbstractC2922u.a.values().length];
                try {
                    iArr[AbstractC2922u.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC2922u.a.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AbstractC2922u.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AbstractC2922u.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f32426a = iArr;
            }
        }

        public C0381b() {
        }

        @Override // androidx.lifecycle.A
        public final void i(C c10, AbstractC2922u.a aVar) {
            int iNextIndex;
            int i10 = a.f32426a[aVar.ordinal()];
            b bVar = b.this;
            if (i10 == 1) {
                DialogFragment dialogFragment = (DialogFragment) c10;
                Iterable iterable = (Iterable) bVar.b().f14702e.f16135a.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (l.c(((C1808s) it.next()).f14725f, dialogFragment.getTag())) {
                            return;
                        }
                    }
                }
                dialogFragment.dismiss();
                return;
            }
            Object obj = null;
            if (i10 == 2) {
                DialogFragment dialogFragment2 = (DialogFragment) c10;
                for (Object obj2 : (Iterable) bVar.b().f14703f.f16135a.getValue()) {
                    if (l.c(((C1808s) obj2).f14725f, dialogFragment2.getTag())) {
                        obj = obj2;
                    }
                }
                C1808s c1808s = (C1808s) obj;
                if (c1808s != null) {
                    bVar.b().b(c1808s);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                DialogFragment dialogFragment3 = (DialogFragment) c10;
                for (Object obj3 : (Iterable) bVar.b().f14703f.f16135a.getValue()) {
                    if (l.c(((C1808s) obj3).f14725f, dialogFragment3.getTag())) {
                        obj = obj3;
                    }
                }
                C1808s c1808s2 = (C1808s) obj;
                if (c1808s2 != null) {
                    bVar.b().b(c1808s2);
                }
                dialogFragment3.getLifecycle().d(this);
                return;
            }
            DialogFragment dialogFragment4 = (DialogFragment) c10;
            if (dialogFragment4.requireDialog().isShowing()) {
                return;
            }
            List list = (List) bVar.b().f14702e.f16135a.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (l.c(((C1808s) listIterator.previous()).f14725f, dialogFragment4.getTag())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            C1808s c1808s3 = (C1808s) v.e0(iNextIndex, list);
            if (!l.c(v.m0(list), c1808s3)) {
                dialogFragment4.toString();
            }
            if (c1808s3 != null) {
                bVar.l(iNextIndex, c1808s3, false);
            }
        }
    }

    public b(Context context, G g10) {
        this.f32419c = context;
        this.f32420d = g10;
    }

    @Override // O4.S
    public final O4.G a() {
        return new a(this);
    }

    @Override // O4.S
    public final void d(List<C1808s> list, L l, S.a aVar) {
        G g10 = this.f32420d;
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
            G g10 = this.f32420d;
            if (!zHasNext) {
                g10.f30894o.add(new K() { // from class: androidx.navigation.fragment.a
                    @Override // androidx.fragment.app.K
                    public final void b(G g11, ComponentCallbacksC2867o componentCallbacksC2867o) {
                        l.g(g11, "<unused var>");
                        b bVar = this.f32418a;
                        LinkedHashSet linkedHashSet = bVar.f32421e;
                        if (J.a(linkedHashSet).remove(componentCallbacksC2867o.getTag())) {
                            componentCallbacksC2867o.getLifecycle().a(bVar.f32422f);
                        }
                        LinkedHashMap linkedHashMap = bVar.f32423g;
                        J.b(linkedHashMap).remove(componentCallbacksC2867o.getTag());
                    }
                });
                return;
            }
            C1808s c1808s = (C1808s) it.next();
            DialogFragment dialogFragment = (DialogFragment) g10.E(c1808s.f14725f);
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.f32421e.add(c1808s.f14725f);
            } else {
                lifecycle.a(this.f32422f);
            }
        }
    }

    @Override // O4.S
    public final void f(C1808s c1808s) {
        G g10 = this.f32420d;
        if (g10.Q()) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f32423g;
        String str = c1808s.f14725f;
        DialogFragment dialogFragment = (DialogFragment) linkedHashMap.get(str);
        if (dialogFragment == null) {
            ComponentCallbacksC2867o componentCallbacksC2867oE = g10.E(str);
            dialogFragment = componentCallbacksC2867oE instanceof DialogFragment ? (DialogFragment) componentCallbacksC2867oE : null;
        }
        if (dialogFragment != null) {
            dialogFragment.getLifecycle().d(this.f32422f);
            dialogFragment.dismiss();
        }
        k(c1808s).show(g10, str);
        b().d(c1808s);
    }

    @Override // O4.S
    public final void i(C1808s c1808s, boolean z10) {
        G g10 = this.f32420d;
        if (g10.Q()) {
            return;
        }
        List list = (List) b().f14702e.f16135a.getValue();
        int iIndexOf = list.indexOf(c1808s);
        Iterator it = v.x0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            ComponentCallbacksC2867o componentCallbacksC2867oE = g10.E(((C1808s) it.next()).f14725f);
            if (componentCallbacksC2867oE != null) {
                ((DialogFragment) componentCallbacksC2867oE).dismiss();
            }
        }
        l(iIndexOf, c1808s, z10);
    }

    public final DialogFragment k(C1808s c1808s) {
        O4.G g10 = c1808s.f14721b;
        l.e(g10, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        a aVar = (a) g10;
        String strU = aVar.u();
        char cCharAt = strU.charAt(0);
        Context context = this.f32419c;
        if (cCharAt == '.') {
            strU = context.getPackageName() + strU;
        }
        C2875x c2875xK = this.f32420d.K();
        context.getClassLoader();
        ComponentCallbacksC2867o componentCallbacksC2867oA = c2875xK.a(strU);
        l.f(componentCallbacksC2867oA, "instantiate(...)");
        if (!DialogFragment.class.isAssignableFrom(componentCallbacksC2867oA.getClass())) {
            throw new IllegalArgumentException(("Dialog destination " + aVar.u() + " is not an instance of DialogFragment").toString());
        }
        DialogFragment dialogFragment = (DialogFragment) componentCallbacksC2867oA;
        dialogFragment.setArguments(c1808s.f14727h.a());
        dialogFragment.getLifecycle().a(this.f32422f);
        this.f32423g.put(c1808s.f14725f, dialogFragment);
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
