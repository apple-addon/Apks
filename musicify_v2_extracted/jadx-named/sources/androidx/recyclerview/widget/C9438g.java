package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p195J3.C2533x;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9438g extends AbstractC9384F {

    /* JADX INFO: renamed from: s */
    public static TimeInterpolator f33915s;

    /* JADX INFO: renamed from: h */
    public ArrayList<RecyclerView.AbstractC9399D> f33916h;

    /* JADX INFO: renamed from: i */
    public ArrayList<RecyclerView.AbstractC9399D> f33917i;

    /* JADX INFO: renamed from: j */
    public ArrayList<e> f33918j;

    /* JADX INFO: renamed from: k */
    public ArrayList<d> f33919k;

    /* JADX INFO: renamed from: l */
    public ArrayList<ArrayList<RecyclerView.AbstractC9399D>> f33920l;

    /* JADX INFO: renamed from: m */
    public ArrayList<ArrayList<e>> f33921m;

    /* JADX INFO: renamed from: n */
    public ArrayList<ArrayList<d>> f33922n;

    /* JADX INFO: renamed from: o */
    public ArrayList<RecyclerView.AbstractC9399D> f33923o;

    /* JADX INFO: renamed from: p */
    public ArrayList<RecyclerView.AbstractC9399D> f33924p;

    /* JADX INFO: renamed from: q */
    public ArrayList<RecyclerView.AbstractC9399D> f33925q;

    /* JADX INFO: renamed from: r */
    public ArrayList<RecyclerView.AbstractC9399D> f33926r;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f33927a;

        public a(ArrayList arrayList) {
            this.f33927a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f33927a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C9438g c9438g = C9438g.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c9438g.f33921m.remove(arrayList);
                    return;
                }
                e eVar = (e) it.next();
                RecyclerView.AbstractC9399D abstractC9399D = eVar.f33939a;
                c9438g.getClass();
                View view = abstractC9399D.f33718a;
                int i10 = eVar.f33942d - eVar.f33940b;
                int i11 = eVar.f33943e - eVar.f33941c;
                if (i10 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i11 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                c9438g.f33924p.add(abstractC9399D);
                viewPropertyAnimatorAnimate.setDuration(c9438g.f33748e).setListener(new C9441j(c9438g, abstractC9399D, i10, view, i11, viewPropertyAnimatorAnimate)).start();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f33929a;

        public b(ArrayList arrayList) {
            this.f33929a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f33929a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C9438g c9438g = C9438g.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c9438g.f33922n.remove(arrayList);
                    return;
                }
                d dVar = (d) it.next();
                c9438g.getClass();
                RecyclerView.AbstractC9399D abstractC9399D = dVar.f33933a;
                View view = abstractC9399D == null ? null : abstractC9399D.f33718a;
                RecyclerView.AbstractC9399D abstractC9399D2 = dVar.f33934b;
                View view2 = abstractC9399D2 != null ? abstractC9399D2.f33718a : null;
                ArrayList<RecyclerView.AbstractC9399D> arrayList2 = c9438g.f33926r;
                long j10 = c9438g.f33749f;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(j10);
                    arrayList2.add(dVar.f33933a);
                    duration.translationX(dVar.f33937e - dVar.f33935c);
                    duration.translationY(dVar.f33938f - dVar.f33936d);
                    duration.alpha(0.0f).setListener(new C9442k(c9438g, dVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    arrayList2.add(dVar.f33934b);
                    viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j10).alpha(1.0f).setListener(new C9443l(c9438g, dVar, viewPropertyAnimatorAnimate, view2)).start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f33931a;

        public c(ArrayList arrayList) {
            this.f33931a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f33931a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C9438g c9438g = C9438g.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c9438g.f33920l.remove(arrayList);
                    return;
                }
                RecyclerView.AbstractC9399D abstractC9399D = (RecyclerView.AbstractC9399D) it.next();
                c9438g.getClass();
                View view = abstractC9399D.f33718a;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                c9438g.f33923o.add(abstractC9399D);
                viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(c9438g.f33746c).setListener(new C9440i(view, viewPropertyAnimatorAnimate, c9438g, abstractC9399D)).start();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC9399D f33933a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC9399D f33934b;

        /* JADX INFO: renamed from: c */
        public int f33935c;

        /* JADX INFO: renamed from: d */
        public int f33936d;

        /* JADX INFO: renamed from: e */
        public int f33937e;

        /* JADX INFO: renamed from: f */
        public int f33938f;

        @SuppressLint({"UnknownNullness"})
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f33933a);
            sb2.append(", newHolder=");
            sb2.append(this.f33934b);
            sb2.append(", fromX=");
            sb2.append(this.f33935c);
            sb2.append(", fromY=");
            sb2.append(this.f33936d);
            sb2.append(", toX=");
            sb2.append(this.f33937e);
            sb2.append(", toY=");
            return C2533x.m4043d(sb2, this.f33938f, '}');
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC9399D f33939a;

        /* JADX INFO: renamed from: b */
        public int f33940b;

        /* JADX INFO: renamed from: c */
        public int f33941c;

        /* JADX INFO: renamed from: d */
        public int f33942d;

        /* JADX INFO: renamed from: e */
        public int f33943e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: b */
    public final boolean mo13548b(RecyclerView.AbstractC9399D abstractC9399D, List<Object> list) {
        return (list.isEmpty() && this.f33552g && !abstractC9399D.m13519h()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: e */
    public final void mo13551e(RecyclerView.AbstractC9399D abstractC9399D) {
        View view = abstractC9399D.f33718a;
        view.animate().cancel();
        ArrayList<e> arrayList = this.f33918j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f33939a == abstractC9399D) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m13549c(abstractC9399D);
                arrayList.remove(size);
            }
        }
        m13728v(this.f33919k, abstractC9399D);
        if (this.f33916h.remove(abstractC9399D)) {
            view.setAlpha(1.0f);
            m13313o(abstractC9399D);
        }
        if (this.f33917i.remove(abstractC9399D)) {
            view.setAlpha(1.0f);
            m13549c(abstractC9399D);
        }
        ArrayList<ArrayList<d>> arrayList2 = this.f33922n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<d> arrayList3 = arrayList2.get(size2);
            m13728v(arrayList3, abstractC9399D);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<e>> arrayList4 = this.f33921m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<e> arrayList5 = arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (arrayList5.get(size4).f33939a == abstractC9399D) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m13549c(abstractC9399D);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.AbstractC9399D>> arrayList6 = this.f33920l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC9399D> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(abstractC9399D)) {
                view.setAlpha(1.0f);
                m13549c(abstractC9399D);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f33925q.remove(abstractC9399D);
        this.f33923o.remove(abstractC9399D);
        this.f33926r.remove(abstractC9399D);
        this.f33924p.remove(abstractC9399D);
        m13727u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: f */
    public final void mo13552f() {
        ArrayList<e> arrayList = this.f33918j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            e eVar = arrayList.get(size);
            View view = eVar.f33939a.f33718a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m13549c(eVar.f33939a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList2 = this.f33916h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            m13313o(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList3 = this.f33917i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC9399D abstractC9399D = arrayList3.get(size3);
            abstractC9399D.f33718a.setAlpha(1.0f);
            m13549c(abstractC9399D);
            arrayList3.remove(size3);
        }
        ArrayList<d> arrayList4 = this.f33919k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            d dVar = arrayList4.get(size4);
            RecyclerView.AbstractC9399D abstractC9399D2 = dVar.f33933a;
            if (abstractC9399D2 != null) {
                m13729w(dVar, abstractC9399D2);
            }
            RecyclerView.AbstractC9399D abstractC9399D3 = dVar.f33934b;
            if (abstractC9399D3 != null) {
                m13729w(dVar, abstractC9399D3);
            }
        }
        arrayList4.clear();
        if (mo13553g()) {
            ArrayList<ArrayList<e>> arrayList5 = this.f33921m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<e> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    e eVar2 = arrayList6.get(size6);
                    View view2 = eVar2.f33939a.f33718a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m13549c(eVar2.f33939a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.AbstractC9399D>> arrayList7 = this.f33920l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC9399D> arrayList8 = arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC9399D abstractC9399D4 = arrayList8.get(size8);
                    abstractC9399D4.f33718a.setAlpha(1.0f);
                    m13549c(abstractC9399D4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList<ArrayList<d>> arrayList9 = this.f33922n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<d> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    d dVar2 = arrayList10.get(size10);
                    RecyclerView.AbstractC9399D abstractC9399D5 = dVar2.f33933a;
                    if (abstractC9399D5 != null) {
                        m13729w(dVar2, abstractC9399D5);
                    }
                    RecyclerView.AbstractC9399D abstractC9399D6 = dVar2.f33934b;
                    if (abstractC9399D6 != null) {
                        m13729w(dVar2, abstractC9399D6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            m13726t(this.f33925q);
            m13726t(this.f33924p);
            m13726t(this.f33923o);
            m13726t(this.f33926r);
            m13550d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: g */
    public final boolean mo13553g() {
        return (this.f33917i.isEmpty() && this.f33919k.isEmpty() && this.f33918j.isEmpty() && this.f33916h.isEmpty() && this.f33924p.isEmpty() && this.f33925q.isEmpty() && this.f33923o.isEmpty() && this.f33926r.isEmpty() && this.f33921m.isEmpty() && this.f33920l.isEmpty() && this.f33922n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: j */
    public final void mo13556j() {
        long j10;
        ArrayList<RecyclerView.AbstractC9399D> arrayList = this.f33916h;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<e> arrayList2 = this.f33918j;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<d> arrayList3 = this.f33919k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList<RecyclerView.AbstractC9399D> arrayList4 = this.f33917i;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.AbstractC9399D> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            j10 = this.f33747d;
            if (!zHasNext) {
                break;
            }
            RecyclerView.AbstractC9399D next = it.next();
            View view = next.f33718a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.f33925q.add(next);
            viewPropertyAnimatorAnimate.setDuration(j10).alpha(0.0f).setListener(new C9439h(view, viewPropertyAnimatorAnimate, this, next)).start();
        }
        arrayList.clear();
        if (!zIsEmpty2) {
            ArrayList<e> arrayList5 = new ArrayList<>();
            arrayList5.addAll(arrayList2);
            this.f33921m.add(arrayList5);
            arrayList2.clear();
            a aVar = new a(arrayList5);
            if (zIsEmpty) {
                aVar.run();
            } else {
                View view2 = arrayList5.get(0).f33939a.f33718a;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                view2.postOnAnimationDelayed(aVar, j10);
            }
        }
        if (!zIsEmpty3) {
            ArrayList<d> arrayList6 = new ArrayList<>();
            arrayList6.addAll(arrayList3);
            this.f33922n.add(arrayList6);
            arrayList3.clear();
            b bVar = new b(arrayList6);
            if (zIsEmpty) {
                bVar.run();
            } else {
                View view3 = arrayList6.get(0).f33933a.f33718a;
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                view3.postOnAnimationDelayed(bVar, j10);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList7 = new ArrayList<>();
        arrayList7.addAll(arrayList4);
        this.f33920l.add(arrayList7);
        arrayList4.clear();
        c cVar = new c(arrayList7);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
            return;
        }
        if (zIsEmpty) {
            j10 = 0;
        }
        long jMax = Math.max(!zIsEmpty2 ? this.f33748e : 0L, zIsEmpty3 ? 0L : this.f33749f) + j10;
        View view4 = arrayList7.get(0).f33718a;
        WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
        view4.postOnAnimationDelayed(cVar, jMax);
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: k */
    public final void mo13309k(RecyclerView.AbstractC9399D abstractC9399D) {
        m13730x(abstractC9399D);
        abstractC9399D.f33718a.setAlpha(0.0f);
        this.f33917i.add(abstractC9399D);
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: l */
    public final boolean mo13310l(RecyclerView.AbstractC9399D abstractC9399D, RecyclerView.AbstractC9399D abstractC9399D2, int i10, int i11, int i12, int i13) {
        if (abstractC9399D == abstractC9399D2) {
            return mo13311m(abstractC9399D, i10, i11, i12, i13);
        }
        View view = abstractC9399D.f33718a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        m13730x(abstractC9399D);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        m13730x(abstractC9399D2);
        float f10 = -((int) ((i12 - i10) - translationX));
        View view2 = abstractC9399D2.f33718a;
        view2.setTranslationX(f10);
        view2.setTranslationY(-((int) ((i13 - i11) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList<d> arrayList = this.f33919k;
        d dVar = new d();
        dVar.f33933a = abstractC9399D;
        dVar.f33934b = abstractC9399D2;
        dVar.f33935c = i10;
        dVar.f33936d = i11;
        dVar.f33937e = i12;
        dVar.f33938f = i13;
        arrayList.add(dVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: m */
    public final boolean mo13311m(RecyclerView.AbstractC9399D abstractC9399D, int i10, int i11, int i12, int i13) {
        View view = abstractC9399D.f33718a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) abstractC9399D.f33718a.getTranslationY());
        m13730x(abstractC9399D);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            m13549c(abstractC9399D);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        ArrayList<e> arrayList = this.f33918j;
        e eVar = new e();
        eVar.f33939a = abstractC9399D;
        eVar.f33940b = translationX;
        eVar.f33941c = translationY;
        eVar.f33942d = i12;
        eVar.f33943e = i13;
        arrayList.add(eVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: n */
    public final void mo13312n(RecyclerView.AbstractC9399D abstractC9399D) {
        m13730x(abstractC9399D);
        this.f33916h.add(abstractC9399D);
    }

    /* JADX INFO: renamed from: t */
    public final void m13726t(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((RecyclerView.AbstractC9399D) arrayList.get(size)).f33718a.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m13727u() {
        if (mo13553g()) {
            return;
        }
        m13550d();
    }

    /* JADX INFO: renamed from: v */
    public final void m13728v(ArrayList arrayList, RecyclerView.AbstractC9399D abstractC9399D) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (m13729w(dVar, abstractC9399D) && dVar.f33933a == null && dVar.f33934b == null) {
                arrayList.remove(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m13729w(d dVar, RecyclerView.AbstractC9399D abstractC9399D) {
        if (dVar.f33934b == abstractC9399D) {
            dVar.f33934b = null;
        } else {
            if (dVar.f33933a != abstractC9399D) {
                return false;
            }
            dVar.f33933a = null;
        }
        abstractC9399D.f33718a.setAlpha(1.0f);
        View view = abstractC9399D.f33718a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        m13549c(abstractC9399D);
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final void m13730x(RecyclerView.AbstractC9399D abstractC9399D) {
        if (f33915s == null) {
            f33915s = new ValueAnimator().getInterpolator();
        }
        abstractC9399D.f33718a.animate().setInterpolator(f33915s);
        mo13551e(abstractC9399D);
    }
}
