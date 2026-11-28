package androidx.navigation.fragment;

import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p298O4.C4386s;
import p298O4.C4390w;

/* JADX INFO: renamed from: androidx.navigation.fragment.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9275g implements AbstractC8989G.p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4390w.a f32929a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FragmentNavigator f32930b;

    public C9275g(C4390w.a aVar, FragmentNavigator fragmentNavigator) {
        this.f32929a = aVar;
        this.f32930b = fragmentNavigator;
    }

    @Override // androidx.fragment.app.AbstractC8989G.p
    /* JADX INFO: renamed from: a */
    public final void mo12228a(ComponentCallbacksC9028o fragment, boolean z10) {
        Object obj;
        Object objPrevious;
        C19981l.m26525g(fragment, "fragment");
        C4390w.a aVar = this.f32929a;
        ArrayList arrayListM14465u0 = C10083v.m14465u0((Iterable) aVar.f14891f.f16334a.getValue(), (Collection) aVar.f14890e.f16334a.getValue());
        ListIterator listIterator = arrayListM14465u0.listIterator(arrayListM14465u0.size());
        do {
            obj = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!C19981l.m26521c(((C4386s) objPrevious).f14913f, fragment.getTag()));
        C4386s c4386s = (C4386s) objPrevious;
        FragmentNavigator fragmentNavigator = this.f32930b;
        boolean z11 = z10 && fragmentNavigator.f32903f.isEmpty() && fragment.isRemoving();
        for (Object obj2 : fragmentNavigator.f32903f) {
            if (C19981l.m26521c(((Pair) obj2).getFirst(), fragment.getTag())) {
                obj = obj2;
                break;
            }
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            fragmentNavigator.f32903f.remove(pair);
        }
        if (!z11 && FragmentNavigator.m13108n()) {
            fragment.toString();
            Objects.toString(c4386s);
        }
        boolean z12 = pair != null && ((Boolean) pair.getSecond()).booleanValue();
        if (!z10 && !z12 && c4386s == null) {
            throw new IllegalArgumentException(C0001b.m4d("The fragment ", fragment, " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
        }
        if (c4386s != null) {
            fragmentNavigator.m13109l(fragment, c4386s, aVar);
            if (z11) {
                if (FragmentNavigator.m13108n()) {
                    fragment.toString();
                    c4386s.toString();
                }
                aVar.m6704f(c4386s, false);
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC8989G.p
    /* JADX INFO: renamed from: b */
    public final void mo12229b(ComponentCallbacksC9028o fragment, boolean z10) {
        Object objPrevious;
        C19981l.m26525g(fragment, "fragment");
        if (z10) {
            C4390w.a aVar = this.f32929a;
            List list = (List) aVar.f14890e.f16334a.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!C19981l.m26521c(((C4386s) objPrevious).f14913f, fragment.getTag()));
            C4386s c4386s = (C4386s) objPrevious;
            this.f32930b.getClass();
            if (FragmentNavigator.m13108n()) {
                fragment.toString();
                Objects.toString(c4386s);
            }
            if (c4386s != null) {
                aVar.mo6705g(c4386s);
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC8989G.p
    /* JADX INFO: renamed from: c */
    public final void mo5665c() {
    }
}
