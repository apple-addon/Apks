package androidx.navigation.fragment;

import O4.C1808s;
import O4.C1812w;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements G.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1812w.a f32436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FragmentNavigator f32437b;

    public g(C1812w.a aVar, FragmentNavigator fragmentNavigator) {
        this.f32436a = aVar;
        this.f32437b = fragmentNavigator;
    }

    @Override // androidx.fragment.app.G.p
    public final void a(ComponentCallbacksC2867o fragment, boolean z10) {
        Object obj;
        Object objPrevious;
        l.g(fragment, "fragment");
        C1812w.a aVar = this.f32436a;
        ArrayList arrayListU0 = v.u0((Iterable) aVar.f14703f.f16135a.getValue(), (Collection) aVar.f14702e.f16135a.getValue());
        ListIterator listIterator = arrayListU0.listIterator(arrayListU0.size());
        do {
            obj = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!l.c(((C1808s) objPrevious).f14725f, fragment.getTag()));
        C1808s c1808s = (C1808s) objPrevious;
        FragmentNavigator fragmentNavigator = this.f32437b;
        boolean z11 = z10 && fragmentNavigator.f32410f.isEmpty() && fragment.isRemoving();
        for (Object obj2 : fragmentNavigator.f32410f) {
            if (l.c(((Pair) obj2).getFirst(), fragment.getTag())) {
                obj = obj2;
                break;
            }
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            fragmentNavigator.f32410f.remove(pair);
        }
        if (!z11 && FragmentNavigator.n()) {
            fragment.toString();
            Objects.toString(c1808s);
        }
        boolean z12 = pair != null && ((Boolean) pair.getSecond()).booleanValue();
        if (!z10 && !z12 && c1808s == null) {
            throw new IllegalArgumentException(A.b.d("The fragment ", fragment, " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
        }
        if (c1808s != null) {
            fragmentNavigator.l(fragment, c1808s, aVar);
            if (z11) {
                if (FragmentNavigator.n()) {
                    fragment.toString();
                    c1808s.toString();
                }
                aVar.f(c1808s, false);
            }
        }
    }

    @Override // androidx.fragment.app.G.p
    public final void b(ComponentCallbacksC2867o fragment, boolean z10) {
        Object objPrevious;
        l.g(fragment, "fragment");
        if (z10) {
            C1812w.a aVar = this.f32436a;
            List list = (List) aVar.f14702e.f16135a.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!l.c(((C1808s) objPrevious).f14725f, fragment.getTag()));
            C1808s c1808s = (C1808s) objPrevious;
            this.f32437b.getClass();
            if (FragmentNavigator.n()) {
                fragment.toString();
                Objects.toString(c1808s);
            }
            if (c1808s != null) {
                aVar.g(c1808s);
            }
        }
    }

    @Override // androidx.fragment.app.G.p
    public final void c() {
    }
}
