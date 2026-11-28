package p910v5;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC9006Y;
import java.util.ArrayList;
import p047C3.RunnableC0520e;
import p177I6.C2281O;
import p843r2.C22903d;

/* JADX INFO: renamed from: v5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C23651h extends AbstractC9006Y {

    /* JADX INFO: renamed from: v5.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC23659p.c {
    }

    /* JADX INFO: renamed from: v5.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractC23659p.c {
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: a */
    public final void mo12275a(View view, Object obj) {
        ((AbstractC23659p) obj).mo30018b(view);
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: b */
    public final void mo12276b(Object obj, ArrayList<View> arrayList) {
        AbstractC23659p abstractC23659p = (AbstractC23659p) obj;
        if (abstractC23659p == null) {
            return;
        }
        int i10 = 0;
        if (abstractC23659p instanceof C23664u) {
            C23664u c23664u = (C23664u) abstractC23659p;
            int size = c23664u.f79134e0.size();
            while (i10 < size) {
                mo12276b((i10 < 0 || i10 >= c23664u.f79134e0.size()) ? null : c23664u.f79134e0.get(i10), arrayList);
                i10++;
            }
            return;
        }
        if (AbstractC9006Y.m12293h(abstractC23659p.f79104e) && AbstractC9006Y.m12293h(abstractC23659p.f79105f)) {
            int size2 = arrayList.size();
            while (i10 < size2) {
                abstractC23659p.mo30018b(arrayList.get(i10));
                i10++;
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: c */
    public final void mo12277c(ViewGroup viewGroup, Object obj) {
        C23663t.m30036a(viewGroup, (AbstractC23659p) obj);
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: e */
    public final boolean mo12278e(Object obj) {
        return obj instanceof AbstractC23659p;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: f */
    public final Object mo12279f(Object obj) {
        if (obj != null) {
            return ((AbstractC23659p) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: i */
    public final Object mo12280i(Object obj, Object obj2, Object obj3) {
        AbstractC23659p abstractC23659p = (AbstractC23659p) obj;
        AbstractC23659p abstractC23659p2 = (AbstractC23659p) obj2;
        AbstractC23659p abstractC23659p3 = (AbstractC23659p) obj3;
        if (abstractC23659p != null && abstractC23659p2 != null) {
            C23664u c23664u = new C23664u();
            c23664u.m30039M(abstractC23659p);
            c23664u.m30039M(abstractC23659p2);
            c23664u.m30042P(1);
            abstractC23659p = c23664u;
        } else if (abstractC23659p == null) {
            abstractC23659p = abstractC23659p2 != null ? abstractC23659p2 : null;
        }
        if (abstractC23659p3 == null) {
            return abstractC23659p;
        }
        C23664u c23664u2 = new C23664u();
        if (abstractC23659p != null) {
            c23664u2.m30039M(abstractC23659p);
        }
        c23664u2.m30039M(abstractC23659p3);
        return c23664u2;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: j */
    public final Object mo12281j(Object obj, Object obj2) {
        C23664u c23664u = new C23664u();
        if (obj != null) {
            c23664u.m30039M((AbstractC23659p) obj);
        }
        c23664u.m30039M((AbstractC23659p) obj2);
        return c23664u;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: k */
    public final void mo12282k(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC23659p) obj).m30017a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: l */
    public final void mo12283l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((AbstractC23659p) obj).m30017a(new C23652i(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: m */
    public final void mo12284m(View view, Object obj) {
        if (view != null) {
            AbstractC9006Y.m12292g(new Rect(), view);
            ((AbstractC23659p) obj).mo30010D(new a());
        }
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: n */
    public final void mo12285n(Object obj, Rect rect) {
        ((AbstractC23659p) obj).mo30010D(new c());
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: o */
    public final void mo12286o(Object obj, C22903d c22903d, RunnableC0520e runnableC0520e) {
        AbstractC23659p abstractC23659p = (AbstractC23659p) obj;
        c22903d.m29231a(new C2281O(abstractC23659p, runnableC0520e));
        abstractC23659p.m30017a(new C23653j(runnableC0520e));
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: p */
    public final void mo12287p(Object obj, View view, ArrayList<View> arrayList) {
        C23664u c23664u = (C23664u) obj;
        ArrayList<View> arrayList2 = c23664u.f79105f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC9006Y.m12291d(arrayList.get(i10), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        mo12276b(c23664u, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: q */
    public final void mo12288q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C23664u c23664u = (C23664u) obj;
        if (c23664u != null) {
            ArrayList<View> arrayList3 = c23664u.f79105f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            m30002s(c23664u, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: r */
    public final Object mo12289r(Object obj) {
        if (obj == null) {
            return null;
        }
        C23664u c23664u = new C23664u();
        c23664u.m30039M((AbstractC23659p) obj);
        return c23664u;
    }

    /* JADX INFO: renamed from: s */
    public final void m30002s(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        AbstractC23659p abstractC23659p = (AbstractC23659p) obj;
        int i10 = 0;
        if (abstractC23659p instanceof C23664u) {
            C23664u c23664u = (C23664u) abstractC23659p;
            int size = c23664u.f79134e0.size();
            while (i10 < size) {
                m30002s((i10 < 0 || i10 >= c23664u.f79134e0.size()) ? null : c23664u.f79134e0.get(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (AbstractC9006Y.m12293h(abstractC23659p.f79104e)) {
            ArrayList<View> arrayList3 = abstractC23659p.f79105f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i10 < size2) {
                    abstractC23659p.mo30018b(arrayList2.get(i10));
                    i10++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    abstractC23659p.mo30033z(arrayList.get(size3));
                }
            }
        }
    }

    /* JADX INFO: renamed from: v5.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements AbstractC23659p.d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f79064a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f79065b;

        public b(View view, ArrayList arrayList) {
            this.f79064a = view;
            this.f79065b = arrayList;
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
            abstractC23659p.mo30032y(this);
            this.f79064a.setVisibility(8);
            ArrayList arrayList = this.f79065b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) arrayList.get(i10)).setVisibility(0);
            }
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: f */
        public final void mo17324f(AbstractC23659p abstractC23659p) {
            abstractC23659p.mo30032y(this);
            abstractC23659p.m30017a(this);
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: a */
        public final void mo29991a() {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: d */
        public final void mo29992d() {
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: c */
        public final void mo17451c(AbstractC23659p abstractC23659p) {
        }
    }
}
