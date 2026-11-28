package androidx.recyclerview.widget;

import J3.C1366x;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p468x2.Q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2963g extends F {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f33409s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<RecyclerView.D> f33410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<RecyclerView.D> f33411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<e> f33412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<d> f33413k;
    public ArrayList<ArrayList<RecyclerView.D>> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<ArrayList<e>> f33414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<ArrayList<d>> f33415n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<RecyclerView.D> f33416o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<RecyclerView.D> f33417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<RecyclerView.D> f33418q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<RecyclerView.D> f33419r;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f33420a;

        public a(ArrayList arrayList) {
            this.f33420a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f33420a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C2963g c2963g = C2963g.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c2963g.f33414m.remove(arrayList);
                    return;
                }
                e eVar = (e) it.next();
                RecyclerView.D d10 = eVar.f33432a;
                c2963g.getClass();
                View view = d10.f33215a;
                int i10 = eVar.f33435d - eVar.f33433b;
                int i11 = eVar.f33436e - eVar.f33434c;
                if (i10 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i11 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                c2963g.f33417p.add(d10);
                viewPropertyAnimatorAnimate.setDuration(c2963g.f33244e).setListener(new C2966j(c2963g, d10, i10, view, i11, viewPropertyAnimatorAnimate)).start();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f33422a;

        public b(ArrayList arrayList) {
            this.f33422a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f33422a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C2963g c2963g = C2963g.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c2963g.f33415n.remove(arrayList);
                    return;
                }
                d dVar = (d) it.next();
                c2963g.getClass();
                RecyclerView.D d10 = dVar.f33426a;
                View view = d10 == null ? null : d10.f33215a;
                RecyclerView.D d11 = dVar.f33427b;
                View view2 = d11 != null ? d11.f33215a : null;
                ArrayList<RecyclerView.D> arrayList2 = c2963g.f33419r;
                long j10 = c2963g.f33245f;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(j10);
                    arrayList2.add(dVar.f33426a);
                    duration.translationX(dVar.f33430e - dVar.f33428c);
                    duration.translationY(dVar.f33431f - dVar.f33429d);
                    duration.alpha(0.0f).setListener(new k(c2963g, dVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    arrayList2.add(dVar.f33427b);
                    viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j10).alpha(1.0f).setListener(new l(c2963g, dVar, viewPropertyAnimatorAnimate, view2)).start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f33424a;

        public c(ArrayList arrayList) {
            this.f33424a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f33424a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C2963g c2963g = C2963g.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c2963g.l.remove(arrayList);
                    return;
                }
                RecyclerView.D d10 = (RecyclerView.D) it.next();
                c2963g.getClass();
                View view = d10.f33215a;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                c2963g.f33416o.add(d10);
                viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(c2963g.f33242c).setListener(new C2965i(view, viewPropertyAnimatorAnimate, c2963g, d10)).start();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.D f33426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.D f33427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33430e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33431f;

        @SuppressLint({"UnknownNullness"})
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f33426a);
            sb2.append(", newHolder=");
            sb2.append(this.f33427b);
            sb2.append(", fromX=");
            sb2.append(this.f33428c);
            sb2.append(", fromY=");
            sb2.append(this.f33429d);
            sb2.append(", toX=");
            sb2.append(this.f33430e);
            sb2.append(", toY=");
            return C1366x.d(sb2, this.f33431f, '}');
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.D f33432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33436e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean b(RecyclerView.D d10, List<Object> list) {
        return (list.isEmpty() && this.f33051g && !d10.h()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    @SuppressLint({"UnknownNullness"})
    public final void e(RecyclerView.D d10) {
        View view = d10.f33215a;
        view.animate().cancel();
        ArrayList<e> arrayList = this.f33412j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f33432a == d10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(d10);
                arrayList.remove(size);
            }
        }
        v(this.f33413k, d10);
        if (this.f33410h.remove(d10)) {
            view.setAlpha(1.0f);
            o(d10);
        }
        if (this.f33411i.remove(d10)) {
            view.setAlpha(1.0f);
            c(d10);
        }
        ArrayList<ArrayList<d>> arrayList2 = this.f33415n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<d> arrayList3 = arrayList2.get(size2);
            v(arrayList3, d10);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<e>> arrayList4 = this.f33414m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<e> arrayList5 = arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (arrayList5.get(size4).f33432a == d10) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(d10);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList<ArrayList<RecyclerView.D>> arrayList6 = this.l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.D> arrayList7 = arrayList6.get(size5);
            if (arrayList7.remove(d10)) {
                view.setAlpha(1.0f);
                c(d10);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f33418q.remove(d10);
        this.f33416o.remove(d10);
        this.f33419r.remove(d10);
        this.f33417p.remove(d10);
        u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void f() {
        ArrayList<e> arrayList = this.f33412j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            e eVar = arrayList.get(size);
            View view = eVar.f33432a.f33215a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(eVar.f33432a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.D> arrayList2 = this.f33410h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            o(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.D> arrayList3 = this.f33411i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.D d10 = arrayList3.get(size3);
            d10.f33215a.setAlpha(1.0f);
            c(d10);
            arrayList3.remove(size3);
        }
        ArrayList<d> arrayList4 = this.f33413k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            d dVar = arrayList4.get(size4);
            RecyclerView.D d11 = dVar.f33426a;
            if (d11 != null) {
                w(dVar, d11);
            }
            RecyclerView.D d12 = dVar.f33427b;
            if (d12 != null) {
                w(dVar, d12);
            }
        }
        arrayList4.clear();
        if (g()) {
            ArrayList<ArrayList<e>> arrayList5 = this.f33414m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<e> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    e eVar2 = arrayList6.get(size6);
                    View view2 = eVar2.f33432a.f33215a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(eVar2.f33432a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.D>> arrayList7 = this.l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.D> arrayList8 = arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.D d13 = arrayList8.get(size8);
                    d13.f33215a.setAlpha(1.0f);
                    c(d13);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList<ArrayList<d>> arrayList9 = this.f33415n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<d> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    d dVar2 = arrayList10.get(size10);
                    RecyclerView.D d14 = dVar2.f33426a;
                    if (d14 != null) {
                        w(dVar2, d14);
                    }
                    RecyclerView.D d15 = dVar2.f33427b;
                    if (d15 != null) {
                        w(dVar2, d15);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            t(this.f33418q);
            t(this.f33417p);
            t(this.f33416o);
            t(this.f33419r);
            d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean g() {
        return (this.f33411i.isEmpty() && this.f33413k.isEmpty() && this.f33412j.isEmpty() && this.f33410h.isEmpty() && this.f33417p.isEmpty() && this.f33418q.isEmpty() && this.f33416o.isEmpty() && this.f33419r.isEmpty() && this.f33414m.isEmpty() && this.l.isEmpty() && this.f33415n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void j() {
        long j10;
        ArrayList<RecyclerView.D> arrayList = this.f33410h;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<e> arrayList2 = this.f33412j;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<d> arrayList3 = this.f33413k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList<RecyclerView.D> arrayList4 = this.f33411i;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.D> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            j10 = this.f33243d;
            if (!zHasNext) {
                break;
            }
            RecyclerView.D next = it.next();
            View view = next.f33215a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.f33418q.add(next);
            viewPropertyAnimatorAnimate.setDuration(j10).alpha(0.0f).setListener(new C2964h(view, viewPropertyAnimatorAnimate, this, next)).start();
        }
        arrayList.clear();
        if (!zIsEmpty2) {
            ArrayList<e> arrayList5 = new ArrayList<>();
            arrayList5.addAll(arrayList2);
            this.f33414m.add(arrayList5);
            arrayList2.clear();
            a aVar = new a(arrayList5);
            if (zIsEmpty) {
                aVar.run();
            } else {
                View view2 = arrayList5.get(0).f33432a.f33215a;
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                view2.postOnAnimationDelayed(aVar, j10);
            }
        }
        if (!zIsEmpty3) {
            ArrayList<d> arrayList6 = new ArrayList<>();
            arrayList6.addAll(arrayList3);
            this.f33415n.add(arrayList6);
            arrayList3.clear();
            b bVar = new b(arrayList6);
            if (zIsEmpty) {
                bVar.run();
            } else {
                View view3 = arrayList6.get(0).f33426a.f33215a;
                WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
                view3.postOnAnimationDelayed(bVar, j10);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.D> arrayList7 = new ArrayList<>();
        arrayList7.addAll(arrayList4);
        this.l.add(arrayList7);
        arrayList4.clear();
        c cVar = new c(arrayList7);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
            return;
        }
        if (zIsEmpty) {
            j10 = 0;
        }
        long jMax = Math.max(!zIsEmpty2 ? this.f33244e : 0L, zIsEmpty3 ? 0L : this.f33245f) + j10;
        View view4 = arrayList7.get(0).f33215a;
        WeakHashMap<View, Q> weakHashMap3 = p468x2.E.f82782a;
        view4.postOnAnimationDelayed(cVar, jMax);
    }

    @Override // androidx.recyclerview.widget.F
    @SuppressLint({"UnknownNullness"})
    public final void k(RecyclerView.D d10) {
        x(d10);
        d10.f33215a.setAlpha(0.0f);
        this.f33411i.add(d10);
    }

    @Override // androidx.recyclerview.widget.F
    @SuppressLint({"UnknownNullness"})
    public final boolean l(RecyclerView.D d10, RecyclerView.D d11, int i10, int i11, int i12, int i13) {
        if (d10 == d11) {
            return m(d10, i10, i11, i12, i13);
        }
        View view = d10.f33215a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        x(d10);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        x(d11);
        float f10 = -((int) ((i12 - i10) - translationX));
        View view2 = d11.f33215a;
        view2.setTranslationX(f10);
        view2.setTranslationY(-((int) ((i13 - i11) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList<d> arrayList = this.f33413k;
        d dVar = new d();
        dVar.f33426a = d10;
        dVar.f33427b = d11;
        dVar.f33428c = i10;
        dVar.f33429d = i11;
        dVar.f33430e = i12;
        dVar.f33431f = i13;
        arrayList.add(dVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.F
    @SuppressLint({"UnknownNullness"})
    public final boolean m(RecyclerView.D d10, int i10, int i11, int i12, int i13) {
        View view = d10.f33215a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) d10.f33215a.getTranslationY());
        x(d10);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            c(d10);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        ArrayList<e> arrayList = this.f33412j;
        e eVar = new e();
        eVar.f33432a = d10;
        eVar.f33433b = translationX;
        eVar.f33434c = translationY;
        eVar.f33435d = i12;
        eVar.f33436e = i13;
        arrayList.add(eVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.F
    @SuppressLint({"UnknownNullness"})
    public final void n(RecyclerView.D d10) {
        x(d10);
        this.f33410h.add(d10);
    }

    public final void t(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((RecyclerView.D) arrayList.get(size)).f33215a.animate().cancel();
        }
    }

    public final void u() {
        if (g()) {
            return;
        }
        d();
    }

    public final void v(ArrayList arrayList, RecyclerView.D d10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (w(dVar, d10) && dVar.f33426a == null && dVar.f33427b == null) {
                arrayList.remove(dVar);
            }
        }
    }

    public final boolean w(d dVar, RecyclerView.D d10) {
        if (dVar.f33427b == d10) {
            dVar.f33427b = null;
        } else {
            if (dVar.f33426a != d10) {
                return false;
            }
            dVar.f33426a = null;
        }
        d10.f33215a.setAlpha(1.0f);
        View view = d10.f33215a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(d10);
        return true;
    }

    public final void x(RecyclerView.D d10) {
        if (f33409s == null) {
            f33409s = new ValueAnimator().getInterpolator();
        }
        d10.f33215a.animate().setInterpolator(f33409s);
        e(d10);
    }
}
