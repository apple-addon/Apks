package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9037x;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.InterfaceC8993K;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10083v;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p298O4.AbstractC4361S;
import p298O4.C4350G;
import p298O4.C4355L;
import p298O4.C4386s;
import p298O4.C4390w;
import p298O4.InterfaceC4377j;

/* JADX INFO: renamed from: androidx.navigation.fragment.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@AbstractC4361S.b("dialog")
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/navigation/fragment/b;", "LO4/S;", "Landroidx/navigation/fragment/b$a;", CarrierLinkQueryParameters.ADAM_ID, "navigation-fragment_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C9270b extends AbstractC4361S<a> {

    /* JADX INFO: renamed from: c */
    public final Context f32912c;

    /* JADX INFO: renamed from: d */
    public final AbstractC8989G f32913d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f32914e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public final b f32915f = new b();

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f32916g = new LinkedHashMap();

    /* JADX INFO: renamed from: androidx.navigation.fragment.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C4350G implements InterfaceC4377j {

        /* JADX INFO: renamed from: g */
        public String f32917g;

        public a() {
            throw null;
        }

        @Override // p298O4.C4350G
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof a) && super.equals(obj) && C19981l.m26521c(this.f32917g, ((a) obj).f32917g);
        }

        @Override // p298O4.C4350G
        public final int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f32917g;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // p298O4.C4350G
        /* JADX INFO: renamed from: s */
        public final void mo6667s(Context context, AttributeSet attributeSet) {
            super.mo6667s(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, C9278j.f32933a);
            C19981l.m26524f(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(0);
            if (string != null) {
                this.f32917g = string;
            }
            typedArrayObtainAttributes.recycle();
        }

        /* JADX INFO: renamed from: u */
        public final String m13115u() {
            String str = this.f32917g;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            C19981l.m26523e(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC9129A {

        /* JADX INFO: renamed from: androidx.navigation.fragment.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f32919a;

            static {
                int[] iArr = new int[AbstractC9187u.a.values().length];
                try {
                    iArr[AbstractC9187u.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC9187u.a.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AbstractC9187u.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AbstractC9187u.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f32919a = iArr;
            }
        }

        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC9129A
        /* JADX INFO: renamed from: i */
        public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            int iNextIndex;
            int i10 = a.f32919a[aVar.ordinal()];
            C9270b c9270b = C9270b.this;
            if (i10 == 1) {
                DialogFragment dialogFragment = (DialogFragment) interfaceC9131C;
                Iterable iterable = (Iterable) c9270b.m6691b().f14890e.f16334a.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (C19981l.m26521c(((C4386s) it.next()).f14913f, dialogFragment.getTag())) {
                            return;
                        }
                    }
                }
                dialogFragment.dismiss();
                return;
            }
            Object obj = null;
            if (i10 == 2) {
                DialogFragment dialogFragment2 = (DialogFragment) interfaceC9131C;
                for (Object obj2 : (Iterable) c9270b.m6691b().f14891f.f16334a.getValue()) {
                    if (C19981l.m26521c(((C4386s) obj2).f14913f, dialogFragment2.getTag())) {
                        obj = obj2;
                    }
                }
                C4386s c4386s = (C4386s) obj;
                if (c4386s != null) {
                    c9270b.m6691b().mo6700b(c4386s);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                DialogFragment dialogFragment3 = (DialogFragment) interfaceC9131C;
                for (Object obj3 : (Iterable) c9270b.m6691b().f14891f.f16334a.getValue()) {
                    if (C19981l.m26521c(((C4386s) obj3).f14913f, dialogFragment3.getTag())) {
                        obj = obj3;
                    }
                }
                C4386s c4386s2 = (C4386s) obj;
                if (c4386s2 != null) {
                    c9270b.m6691b().mo6700b(c4386s2);
                }
                dialogFragment3.getLifecycle().mo12772d(this);
                return;
            }
            DialogFragment dialogFragment4 = (DialogFragment) interfaceC9131C;
            if (dialogFragment4.requireDialog().isShowing()) {
                return;
            }
            List list = (List) c9270b.m6691b().f14890e.f16334a.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (C19981l.m26521c(((C4386s) listIterator.previous()).f14913f, dialogFragment4.getTag())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            C4386s c4386s3 = (C4386s) C10083v.m14449e0(iNextIndex, list);
            if (!C19981l.m26521c(C10083v.m14457m0(list), c4386s3)) {
                dialogFragment4.toString();
            }
            if (c4386s3 != null) {
                c9270b.m13114l(iNextIndex, c4386s3, false);
            }
        }
    }

    public C9270b(Context context, AbstractC8989G abstractC8989G) {
        this.f32912c = context;
        this.f32913d = abstractC8989G;
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: a */
    public final C4350G mo5671a() {
        return new a(this);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: d */
    public final void mo5672d(List<C4386s> list, C4355L c4355l, AbstractC4361S.a aVar) {
        AbstractC8989G abstractC8989G = this.f32913d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        for (C4386s c4386s : list) {
            m13113k(c4386s).show(abstractC8989G, c4386s.f14913f);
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
            AbstractC8989G abstractC8989G = this.f32913d;
            if (!zHasNext) {
                abstractC8989G.f31352o.add(new InterfaceC8993K() { // from class: androidx.navigation.fragment.a
                    @Override // androidx.fragment.app.InterfaceC8993K
                    /* JADX INFO: renamed from: b */
                    public final void mo5670b(AbstractC8989G abstractC8989G2, ComponentCallbacksC9028o componentCallbacksC9028o) {
                        C19981l.m26525g(abstractC8989G2, "<unused var>");
                        C9270b c9270b = this.f32911a;
                        LinkedHashSet linkedHashSet = c9270b.f32914e;
                        if (C19968J.m26503a(linkedHashSet).remove(componentCallbacksC9028o.getTag())) {
                            componentCallbacksC9028o.getLifecycle().mo12769a(c9270b.f32915f);
                        }
                        LinkedHashMap linkedHashMap = c9270b.f32916g;
                        C19968J.m26504b(linkedHashMap).remove(componentCallbacksC9028o.getTag());
                    }
                });
                return;
            }
            C4386s c4386s = (C4386s) it.next();
            DialogFragment dialogFragment = (DialogFragment) abstractC8989G.m12158E(c4386s.f14913f);
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.f32914e.add(c4386s.f14913f);
            } else {
                lifecycle.mo12769a(this.f32915f);
            }
        }
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: f */
    public final void mo5674f(C4386s c4386s) {
        AbstractC8989G abstractC8989G = this.f32913d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f32916g;
        String str = c4386s.f14913f;
        DialogFragment dialogFragment = (DialogFragment) linkedHashMap.get(str);
        if (dialogFragment == null) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = abstractC8989G.m12158E(str);
            dialogFragment = componentCallbacksC9028oM12158E instanceof DialogFragment ? (DialogFragment) componentCallbacksC9028oM12158E : null;
        }
        if (dialogFragment != null) {
            dialogFragment.getLifecycle().mo12772d(this.f32915f);
            dialogFragment.dismiss();
        }
        m13113k(c4386s).show(abstractC8989G, str);
        m6691b().m6702d(c4386s);
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: i */
    public final void mo5675i(C4386s c4386s, boolean z10) {
        AbstractC8989G abstractC8989G = this.f32913d;
        if (abstractC8989G.m12166Q()) {
            return;
        }
        List list = (List) m6691b().f14890e.f16334a.getValue();
        int iIndexOf = list.indexOf(c4386s);
        Iterator it = C10083v.m14468x0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = abstractC8989G.m12158E(((C4386s) it.next()).f14913f);
            if (componentCallbacksC9028oM12158E != null) {
                ((DialogFragment) componentCallbacksC9028oM12158E).dismiss();
            }
        }
        m13114l(iIndexOf, c4386s, z10);
    }

    /* JADX INFO: renamed from: k */
    public final DialogFragment m13113k(C4386s c4386s) {
        C4350G c4350g = c4386s.f14909b;
        C19981l.m26523e(c4350g, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        a aVar = (a) c4350g;
        String strM13115u = aVar.m13115u();
        char cCharAt = strM13115u.charAt(0);
        Context context = this.f32912c;
        if (cCharAt == '.') {
            strM13115u = context.getPackageName() + strM13115u;
        }
        C9037x c9037xM12163K = this.f32913d.m12163K();
        context.getClassLoader();
        ComponentCallbacksC9028o componentCallbacksC9028oMo12219a = c9037xM12163K.mo12219a(strM13115u);
        C19981l.m26524f(componentCallbacksC9028oMo12219a, "instantiate(...)");
        if (!DialogFragment.class.isAssignableFrom(componentCallbacksC9028oMo12219a.getClass())) {
            throw new IllegalArgumentException(("Dialog destination " + aVar.m13115u() + " is not an instance of DialogFragment").toString());
        }
        DialogFragment dialogFragment = (DialogFragment) componentCallbacksC9028oMo12219a;
        dialogFragment.setArguments(c4386s.f14915h.m7299a());
        dialogFragment.getLifecycle().mo12769a(this.f32915f);
        this.f32916g.put(c4386s.f14913f, dialogFragment);
        return dialogFragment;
    }

    /* JADX INFO: renamed from: l */
    public final void m13114l(int i10, C4386s c4386s, boolean z10) {
        C4386s c4386s2 = (C4386s) C10083v.m14449e0(i10 - 1, (List) m6691b().f14890e.f16334a.getValue());
        boolean zM14436T = C10083v.m14436T((Iterable) m6691b().f14891f.f16334a.getValue(), c4386s2);
        m6691b().m6704f(c4386s, z10);
        if (c4386s2 == null || zM14436T) {
            return;
        }
        m6691b().mo6700b(c4386s2);
    }
}
