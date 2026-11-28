package p262M9;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.AbstractC8989G.s;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.C9037x;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.navigation.fragment.FragmentNavigator;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p298O4.AbstractC4361S;
import p298O4.C4350G;
import p298O4.C4355L;
import p298O4.C4386s;
import p679hi.InterfaceC18961a;
import p959xi.C25187a;
import p980yi.AbstractC25488p;
import p980yi.C25499y;
import vi.InterfaceC23818g;
import vi.InterfaceC23823l;
import vi.InterfaceC23825n;

/* JADX INFO: renamed from: M9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@AbstractC4361S.b("fragment")
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m26487d2 = {"LM9/n;", "Landroidx/navigation/fragment/FragmentNavigator;", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C3669n extends FragmentNavigator {

    /* JADX INFO: renamed from: i */
    public final Context f12505i;

    /* JADX INFO: renamed from: j */
    public final AbstractC8989G f12506j;

    /* JADX INFO: renamed from: k */
    public final int f12507k;

    /* JADX INFO: renamed from: M9.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements AbstractC4361S.a {

        /* JADX INFO: renamed from: a */
        public final b f12508a;

        public a() {
            this(b.REPLACE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f12508a == ((a) obj).f12508a;
        }

        public final int hashCode() {
            return this.f12508a.hashCode();
        }

        public final String toString() {
            return "Extras(txStrategy=" + this.f12508a + ")";
        }

        public a(b txStrategy) {
            C19981l.m26525g(txStrategy, "txStrategy");
            this.f12508a = txStrategy;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: M9.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

    public C3669n(Context context, AbstractC8989G abstractC8989G) {
        super(context, abstractC8989G, R.id.nested_nav_host_fragment);
        this.f12505i = context;
        this.f12506j = abstractC8989G;
        this.f12507k = R.id.nested_nav_host_fragment;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: o */
    public static void m5678o(C3669n c3669n, String str) {
        Object objCall;
        Object next;
        c3669n.getClass();
        Collection<AbstractC25488p<?>> collectionM31637a = ((C25499y.a) ((C25499y) C19965G.f64588a.mo26494b(FragmentNavigator.class)).f87703c.getValue()).m31637a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionM31637a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            AbstractC25488p abstractC25488p = (AbstractC25488p) next2;
            if (!(abstractC25488p.mo31588r().mo1853O() != null) && (abstractC25488p instanceof InterfaceC23818g)) {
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
        } while (!C19981l.m26521c(((InterfaceC23818g) next).getName(), "addPendingOps"));
        InterfaceC23818g interfaceC23818g = (InterfaceC23818g) next;
        if (interfaceC23818g != null) {
            C25187a.m31308b(interfaceC23818g);
        } else {
            interfaceC23818g = null;
        }
        if (interfaceC23818g != null) {
            objCall = interfaceC23818g.call(c3669n, str, false, true);
            Objects.toString(objCall);
        }
        if (objCall == null) {
            new ReflectiveOperationException();
        }
    }

    /* JADX WARN: Type inference failed for: r11v10, types: [ai.k, java.lang.Object] */
    @Override // androidx.navigation.fragment.FragmentNavigator, p298O4.AbstractC4361S
    /* JADX INFO: renamed from: d */
    public final void mo5672d(List<C4386s> list, C4355L c4355l, AbstractC4361S.a aVar) {
        Object next;
        if (aVar instanceof a) {
            a aVar2 = (a) aVar;
            if (aVar2.f12508a != b.REPLACE) {
                AbstractC8989G abstractC8989G = this.f12506j;
                if (abstractC8989G.m12166Q()) {
                    return;
                }
                for (C4386s c4386s : list) {
                    boolean zIsEmpty = ((List) m6691b().f14890e.f16334a.getValue()).isEmpty();
                    if (c4355l != null && !zIsEmpty && c4355l.f14837b) {
                        C25499y.a aVar3 = (C25499y.a) ((C25499y) C19965G.f64588a.mo26494b(FragmentNavigator.class)).f87703c.getValue();
                        aVar3.getClass();
                        InterfaceC23823l<Object> interfaceC23823l = C25499y.a.f87704n[13];
                        Object objInvoke = aVar3.f87714l.invoke();
                        C19981l.m26524f(objInvoke, "getValue(...)");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : (Collection) objInvoke) {
                            AbstractC25488p abstractC25488p = (AbstractC25488p) obj;
                            if (!(abstractC25488p.mo31588r().mo1853O() != null) && (abstractC25488p instanceof InterfaceC23825n)) {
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
                        } while (!C19981l.m26521c(((InterfaceC23825n) next).getName(), "savedIds"));
                        InterfaceC23825n interfaceC23825n = (InterfaceC23825n) next;
                        if (interfaceC23825n != null) {
                            C25187a.m31308b(interfaceC23825n);
                        } else {
                            interfaceC23825n = null;
                        }
                        Object obj2 = interfaceC23825n != null ? interfaceC23825n.get(this) : null;
                        Set linkedHashSet = C19968J.m26509g(obj2) ? (Set) obj2 : null;
                        if (linkedHashSet == null) {
                            new ReflectiveOperationException();
                            linkedHashSet = new LinkedHashSet();
                        }
                        if (linkedHashSet.remove(c4386s.f14913f)) {
                            abstractC8989G.m12211w(abstractC8989G.new s(c4386s.f14913f), false);
                            m6691b().m6707i(c4386s);
                        }
                    }
                    C4350G c4350g = c4386s.f14909b;
                    C19981l.m26523e(c4350g, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
                    Bundle bundleM7299a = c4386s.f14915h.m7299a();
                    String strM13111u = ((FragmentNavigator.C9267a) c4350g).m13111u();
                    char cCharAt = strM13111u.charAt(0);
                    Context context = this.f12505i;
                    if (cCharAt == '.') {
                        strM13111u = C0002c.m10d(context.getPackageName(), strM13111u);
                    }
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
                        if (i13 == -1) {
                            i13 = 0;
                        }
                        c9008a.f31440b = i10;
                        c9008a.f31441c = i11;
                        c9008a.f31442d = i12;
                        c9008a.f31443e = i13;
                    }
                    String str = c4386s.f14913f;
                    int i14 = this.f12507k;
                    if (aVar == null || aVar2.f12508a == b.REPLACE) {
                        c9008a.m12269e(i14, componentCallbacksC9028oMo12219a, str);
                    } else {
                        ComponentCallbacksC9028o componentCallbacksC9028o = abstractC8989G.f31362y;
                        if (componentCallbacksC9028o != null) {
                            c9008a.m12303n(componentCallbacksC9028o, AbstractC9187u.b.STARTED);
                        }
                        c9008a.mo12268d(i14, componentCallbacksC9028oMo12219a, str, 1);
                    }
                    c9008a.m12304o(componentCallbacksC9028oMo12219a);
                    c9008a.f31454p = true;
                    if (!zIsEmpty) {
                        C4386s c4386s2 = (C4386s) C10083v.m14457m0((List) m6691b().f14890e.f16334a.getValue());
                        if (c4386s2 != null) {
                            m5678o(this, c4386s2.f14913f);
                        }
                        m5678o(this, str);
                        c9008a.m12267c(str);
                    }
                    if (aVar instanceof FragmentNavigator.C9268b) {
                        ((FragmentNavigator.C9268b) aVar).getClass();
                        C10056H.m14331z(null);
                        throw null;
                    }
                    c9008a.m12297h(false);
                    c4386s.toString();
                    m6691b().m6707i(c4386s);
                }
                return;
            }
        }
        super.mo5672d(list, c4355l, aVar);
    }
}
