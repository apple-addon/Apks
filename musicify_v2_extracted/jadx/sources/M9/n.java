package M9;

import O4.C1808s;
import O4.L;
import O4.S;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.C2875x;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.fragment.app.G.s;
import androidx.lifecycle.AbstractC2922u;
import androidx.navigation.fragment.FragmentNavigator;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.J;
import p042bi.H;
import p042bi.v;
import p503yi.AbstractC6943p;
import p503yi.C6951y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@S.b("fragment")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"LM9/n;", "Landroidx/navigation/fragment/FragmentNavigator;", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n extends FragmentNavigator {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f12353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final G f12354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12355k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements S.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f12356a;

        public a() {
            this(b.REPLACE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f12356a == ((a) obj).f12356a;
        }

        public final int hashCode() {
            return this.f12356a.hashCode();
        }

        public final String toString() {
            return "Extras(txStrategy=" + this.f12356a + ")";
        }

        public a(b txStrategy) {
            kotlin.jvm.internal.l.g(txStrategy, "txStrategy");
            this.f12356a = txStrategy;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ADD;
        public static final b REPLACE;

        static {
            b bVar = new b("ADD", 0);
            ADD = bVar;
            b bVar2 = new b("REPLACE", 1);
            REPLACE = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public n(Context context, G g10) {
        super(context, g10, R.id.nested_nav_host_fragment);
        this.f12353i = context;
        this.f12354j = g10;
        this.f12355k = R.id.nested_nav_host_fragment;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    public static void o(n nVar, String str) {
        Object objCall;
        Object next;
        nVar.getClass();
        Collection<AbstractC6943p<?>> collectionA = ((C6951y.a) ((C6951y) kotlin.jvm.internal.G.f62970a.b(FragmentNavigator.class)).f85800c.getValue()).a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionA.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            AbstractC6943p abstractC6943p = (AbstractC6943p) next2;
            if (!(abstractC6943p.r().O() != null) && (abstractC6943p instanceof p445vi.g)) {
                arrayList.add(next2);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            objCall = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!kotlin.jvm.internal.l.c(((p445vi.g) next).getName(), "addPendingOps"));
        p445vi.g gVar = (p445vi.g) next;
        if (gVar != null) {
            p483xi.a.b(gVar);
        } else {
            gVar = null;
        }
        if (gVar != null) {
            objCall = gVar.call(nVar, str, false, true);
            Objects.toString(objCall);
        }
        if (objCall == null) {
            new ReflectiveOperationException();
        }
    }

    /* JADX WARN: Type inference failed for: r11v10, types: [ai.k, java.lang.Object] */
    @Override // androidx.navigation.fragment.FragmentNavigator, O4.S
    public final void d(List<C1808s> list, L l, S.a aVar) {
        Object next;
        if (aVar instanceof a) {
            a aVar2 = (a) aVar;
            if (aVar2.f12356a != b.REPLACE) {
                G g10 = this.f12354j;
                if (g10.Q()) {
                    return;
                }
                for (C1808s c1808s : list) {
                    boolean zIsEmpty = ((List) b().f14702e.f16135a.getValue()).isEmpty();
                    if (l != null && !zIsEmpty && l.f14650b) {
                        C6951y.a aVar3 = (C6951y.a) ((C6951y) kotlin.jvm.internal.G.f62970a.b(FragmentNavigator.class)).f85800c.getValue();
                        aVar3.getClass();
                        p445vi.l<Object> lVar = C6951y.a.f85801n[13];
                        Object objInvoke = aVar3.l.invoke();
                        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : (Collection) objInvoke) {
                            AbstractC6943p abstractC6943p = (AbstractC6943p) obj;
                            if (!(abstractC6943p.r().O() != null) && (abstractC6943p instanceof p445vi.n)) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!kotlin.jvm.internal.l.c(((p445vi.n) next).getName(), "savedIds"));
                        p445vi.n nVar = (p445vi.n) next;
                        if (nVar != null) {
                            p483xi.a.b(nVar);
                        } else {
                            nVar = null;
                        }
                        Object obj2 = nVar != null ? nVar.get(this) : null;
                        Set linkedHashSet = J.g(obj2) ? (Set) obj2 : null;
                        if (linkedHashSet == null) {
                            new ReflectiveOperationException();
                            linkedHashSet = new LinkedHashSet();
                        }
                        if (linkedHashSet.remove(c1808s.f14725f)) {
                            g10.w(g10.new s(c1808s.f14725f), false);
                            b().i(c1808s);
                        }
                    }
                    O4.G g11 = c1808s.f14721b;
                    kotlin.jvm.internal.l.e(g11, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
                    Bundle bundleA = c1808s.f14727h.a();
                    String strU = ((FragmentNavigator.a) g11).u();
                    char cCharAt = strU.charAt(0);
                    Context context = this.f12353i;
                    if (cCharAt == '.') {
                        strU = A.c.d(context.getPackageName(), strU);
                    }
                    C2875x c2875xK = g10.K();
                    context.getClassLoader();
                    ComponentCallbacksC2867o componentCallbacksC2867oA = c2875xK.a(strU);
                    kotlin.jvm.internal.l.f(componentCallbacksC2867oA, "instantiate(...)");
                    componentCallbacksC2867oA.setArguments(bundleA);
                    C2853a c2853a = new C2853a(g10);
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
                        if (i13 == -1) {
                            i13 = 0;
                        }
                        c2853a.f30980b = i10;
                        c2853a.f30981c = i11;
                        c2853a.f30982d = i12;
                        c2853a.f30983e = i13;
                    }
                    String str = c1808s.f14725f;
                    int i14 = this.f12355k;
                    if (aVar == null || aVar2.f12356a == b.REPLACE) {
                        c2853a.e(i14, componentCallbacksC2867oA, str);
                    } else {
                        ComponentCallbacksC2867o componentCallbacksC2867o = g10.f30903y;
                        if (componentCallbacksC2867o != null) {
                            c2853a.n(componentCallbacksC2867o, AbstractC2922u.b.STARTED);
                        }
                        c2853a.d(i14, componentCallbacksC2867oA, str, 1);
                    }
                    c2853a.o(componentCallbacksC2867oA);
                    c2853a.f30993p = true;
                    if (!zIsEmpty) {
                        C1808s c1808s2 = (C1808s) v.m0((List) b().f14702e.f16135a.getValue());
                        if (c1808s2 != null) {
                            o(this, c1808s2.f14725f);
                        }
                        o(this, str);
                        c2853a.c(str);
                    }
                    if (aVar instanceof FragmentNavigator.b) {
                        ((FragmentNavigator.b) aVar).getClass();
                        H.z(null);
                        throw null;
                    }
                    c2853a.h(false);
                    c1808s.toString();
                    b().i(c1808s);
                }
                return;
            }
        }
        super.d(list, l, aVar);
    }
}
