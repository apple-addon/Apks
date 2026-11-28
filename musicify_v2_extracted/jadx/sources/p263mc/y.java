package p263mc;

import J3.C1366x;
import J4.RunnableC1466t2;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.F;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class y extends F {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static TimeInterpolator f65422v;
    public static PathInterpolator w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static PathInterpolator f65423x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f65424y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<RecyclerView.D> f65425h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<RecyclerView.D> f65426i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<e> f65427j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<d> f65428k = new ArrayList<>();
    public final ArrayList<ArrayList<RecyclerView.D>> l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<ArrayList<e>> f65429m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<ArrayList<d>> f65430n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<RecyclerView.D> f65431o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<RecyclerView.D> f65432p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList<RecyclerView.D> f65433q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList<RecyclerView.D> f65434r = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseIntArray f65435s = new SparseIntArray();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SparseArray<Float> f65436t = new SparseArray<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f65437u = -1;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f65438a;

        public a(ArrayList arrayList) {
            this.f65438a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f65438a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                y yVar = y.this;
                if (!zHasNext) {
                    arrayList.clear();
                    yVar.f65429m.remove(arrayList);
                    return;
                }
                e eVar = (e) it.next();
                RecyclerView.D d10 = eVar.f65450a;
                yVar.getClass();
                View view = d10.f33215a;
                int i10 = eVar.f65453d - eVar.f65451b;
                int i11 = eVar.f65454e - eVar.f65452c;
                if (i10 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i11 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                yVar.f65432p.add(d10);
                if (yVar.f65437u == -1 || y.f65423x == null) {
                    PathInterpolator pathInterpolator = y.w;
                    if (pathInterpolator != null) {
                        viewPropertyAnimatorAnimate.setInterpolator(pathInterpolator);
                    }
                } else {
                    int iC = d10.c();
                    int i12 = yVar.f65437u;
                    if (iC > i12) {
                        long j10 = y.f65424y;
                        int iMin = Math.min(iC - i12, 4);
                        viewPropertyAnimatorAnimate.setStartDelay(Math.round(((double) (j10 * 0.25f)) * (((double) (5 * iMin)) - (((double) ((iMin + 1) * iMin)) / 2.0d))));
                        viewPropertyAnimatorAnimate.setInterpolator(y.f65423x);
                    } else {
                        viewPropertyAnimatorAnimate.setStartDelay(0L);
                        PathInterpolator pathInterpolator2 = y.w;
                        if (pathInterpolator2 != null) {
                            viewPropertyAnimatorAnimate.setInterpolator(pathInterpolator2);
                        }
                    }
                }
                viewPropertyAnimatorAnimate.setDuration(yVar.f33244e).setListener(new B(yVar, d10, i10, view, i11, viewPropertyAnimatorAnimate)).start();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f65440a;

        public b(ArrayList arrayList) {
            this.f65440a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f65440a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                y yVar = y.this;
                if (!zHasNext) {
                    arrayList.clear();
                    yVar.f65430n.remove(arrayList);
                    return;
                }
                d dVar = (d) it.next();
                yVar.getClass();
                RecyclerView.D d10 = dVar.f65444a;
                View view = d10 == null ? null : d10.f33215a;
                RecyclerView.D d11 = dVar.f65445b;
                View view2 = d11 != null ? d11.f33215a : null;
                ArrayList<RecyclerView.D> arrayList2 = yVar.f65434r;
                long j10 = yVar.f33245f;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(j10);
                    arrayList2.add(dVar.f65444a);
                    duration.translationX(dVar.f65448e - dVar.f65446c);
                    duration.translationY(dVar.f65449f - dVar.f65447d);
                    duration.alpha(0.0f).setListener(new C(yVar, dVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    arrayList2.add(dVar.f65445b);
                    viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j10).alpha(1.0f).setListener(new D(yVar, dVar, viewPropertyAnimatorAnimate, view2)).start();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f65442a;

        public c(ArrayList arrayList) {
            this.f65442a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f65442a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                y yVar = y.this;
                if (!zHasNext) {
                    arrayList.clear();
                    yVar.l.remove(arrayList);
                    return;
                }
                RecyclerView.D d10 = (RecyclerView.D) it.next();
                yVar.getClass();
                View view = d10.f33215a;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                yVar.f65431o.add(d10);
                viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(yVar.f33242c).setListener(new A(view, viewPropertyAnimatorAnimate, d10, yVar)).start();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.D f65444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.D f65445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f65448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f65449f;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f65444a);
            sb2.append(", newHolder=");
            sb2.append(this.f65445b);
            sb2.append(", fromX=");
            sb2.append(this.f65446c);
            sb2.append(", fromY=");
            sb2.append(this.f65447d);
            sb2.append(", toX=");
            sb2.append(this.f65448e);
            sb2.append(", toY=");
            return C1366x.d(sb2, this.f65449f, '}');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.D f65450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f65451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f65454e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void e(RecyclerView.D d10) {
        View view = d10.f33215a;
        view.animate().cancel();
        ArrayList<e> arrayList = this.f65427j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f65450a == d10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(d10);
                arrayList.remove(size);
            }
        }
        v(this.f65428k, d10);
        if (this.f65425h.remove(d10)) {
            view.setAlpha(1.0f);
            o(d10);
        }
        if (this.f65426i.remove(d10)) {
            view.setAlpha(1.0f);
            c(d10);
        }
        ArrayList<ArrayList<d>> arrayList2 = this.f65430n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<d> arrayList3 = arrayList2.get(size2);
            v(arrayList3, d10);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<e>> arrayList4 = this.f65429m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<e> arrayList5 = arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (arrayList5.get(size4).f65450a == d10) {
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
        this.f65433q.remove(d10);
        this.f65431o.remove(d10);
        this.f65434r.remove(d10);
        this.f65432p.remove(d10);
        u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void f() {
        ArrayList<e> arrayList = this.f65427j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            e eVar = arrayList.get(size);
            View view = eVar.f65450a.f33215a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(eVar.f65450a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.D> arrayList2 = this.f65425h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            o(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.D> arrayList3 = this.f65426i;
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
        ArrayList<d> arrayList4 = this.f65428k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            d dVar = arrayList4.get(size4);
            RecyclerView.D d11 = dVar.f65444a;
            if (d11 != null) {
                w(dVar, d11);
            }
            RecyclerView.D d12 = dVar.f65445b;
            if (d12 != null) {
                w(dVar, d12);
            }
        }
        arrayList4.clear();
        if (g()) {
            ArrayList<ArrayList<e>> arrayList5 = this.f65429m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<e> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    e eVar2 = arrayList6.get(size6);
                    View view2 = eVar2.f65450a.f33215a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(eVar2.f65450a);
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
            ArrayList<ArrayList<d>> arrayList9 = this.f65430n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<d> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    d dVar2 = arrayList10.get(size10);
                    RecyclerView.D d14 = dVar2.f65444a;
                    if (d14 != null) {
                        w(dVar2, d14);
                    }
                    RecyclerView.D d15 = dVar2.f65445b;
                    if (d15 != null) {
                        w(dVar2, d15);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            t(this.f65433q);
            t(this.f65432p);
            t(this.f65431o);
            t(this.f65434r);
            d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean g() {
        return (this.f65426i.isEmpty() && this.f65428k.isEmpty() && this.f65427j.isEmpty() && this.f65425h.isEmpty() && this.f65432p.isEmpty() && this.f65433q.isEmpty() && this.f65431o.isEmpty() && this.f65434r.isEmpty() && this.f65429m.isEmpty() && this.l.isEmpty() && this.f65430n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void j() {
        ArrayList<RecyclerView.D> arrayList = this.f65425h;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<e> arrayList2 = this.f65427j;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<d> arrayList3 = this.f65428k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList<RecyclerView.D> arrayList4 = this.f65426i;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.D> it = arrayList.iterator();
        long j10 = this.f33243d;
        long jMax = j10;
        while (it.hasNext()) {
            RecyclerView.D next = it.next();
            View view = next.f33215a;
            ArrayList<RecyclerView.D> arrayList5 = arrayList;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            boolean z10 = zIsEmpty;
            SparseIntArray sparseIntArray = this.f65435s;
            boolean z11 = zIsEmpty2;
            long j11 = sparseIntArray.indexOfKey(view.getId()) < 0 ? j10 : sparseIntArray.get(view.getId());
            SparseArray<Float> sparseArray = this.f65436t;
            boolean z12 = zIsEmpty4;
            float fFloatValue = sparseArray.indexOfKey(view.getId()) < 0 ? 0.0f : sparseArray.get(view.getId()).floatValue();
            this.f65433q.add(next);
            viewPropertyAnimatorAnimate.setDuration(j11).alpha(fFloatValue).setListener(new z(view, viewPropertyAnimatorAnimate, next, this)).start();
            jMax = Math.max(jMax, j11);
            arrayList = arrayList5;
            zIsEmpty = z10;
            zIsEmpty2 = z11;
            it = it;
            zIsEmpty4 = z12;
        }
        boolean z13 = zIsEmpty;
        boolean z14 = zIsEmpty2;
        boolean z15 = zIsEmpty4;
        arrayList.clear();
        if (!z14) {
            ArrayList<e> arrayList6 = new ArrayList<>();
            arrayList6.addAll(arrayList2);
            this.f65429m.add(arrayList6);
            arrayList2.clear();
            a aVar = new a(arrayList6);
            if (z13) {
                aVar.run();
            } else {
                View view2 = arrayList6.get(0).f65450a.f33215a;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                view2.postOnAnimationDelayed(aVar, jMax);
            }
        }
        if (!zIsEmpty3) {
            ArrayList<d> arrayList7 = new ArrayList<>();
            arrayList7.addAll(arrayList3);
            this.f65430n.add(arrayList7);
            arrayList3.clear();
            b bVar = new b(arrayList7);
            if (z13) {
                bVar.run();
            } else {
                View view3 = arrayList7.get(0).f65444a.f33215a;
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                view3.postOnAnimationDelayed(bVar, jMax);
            }
        }
        if (z15) {
            return;
        }
        ArrayList<RecyclerView.D> arrayList8 = new ArrayList<>();
        arrayList8.addAll(arrayList4);
        this.l.add(arrayList8);
        arrayList4.clear();
        c cVar = new c(arrayList8);
        if (z13 && z14 && zIsEmpty3) {
            cVar.run();
            return;
        }
        if (z13) {
            jMax = 0;
        }
        long jMax2 = Math.max(!z14 ? this.f33244e : 0L, zIsEmpty3 ? 0L : this.f33245f) + jMax;
        View view4 = arrayList8.get(0).f33215a;
        WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
        view4.postOnAnimationDelayed(cVar, jMax2);
    }

    @Override // androidx.recyclerview.widget.F
    public final void k(RecyclerView.D d10) {
        x(d10);
        d10.f33215a.setAlpha(0.0f);
        this.f65426i.add(d10);
    }

    @Override // androidx.recyclerview.widget.F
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
        ArrayList<d> arrayList = this.f65428k;
        d dVar = new d();
        dVar.f65444a = d10;
        dVar.f65445b = d11;
        dVar.f65446c = i10;
        dVar.f65447d = i11;
        dVar.f65448e = i12;
        dVar.f65449f = i13;
        arrayList.add(dVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.F
    public final boolean m(RecyclerView.D d10, int i10, int i11, int i12, int i13) {
        View view = d10.f33215a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) d10.f33215a.getTranslationY());
        x(d10);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            PlayerLyricsViewFragment.u uVar = (PlayerLyricsViewFragment.u) this;
            RunnableC1466t2 runnableC1466t2 = new RunnableC1466t2(uVar, 2, d10);
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            if (playerLyricsViewFragment.f46549U0) {
                playerLyricsViewFragment.f46550V0.offer(runnableC1466t2);
            } else {
                runnableC1466t2.run();
            }
            c(d10);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        ArrayList<e> arrayList = this.f65427j;
        e eVar = new e();
        eVar.f65450a = d10;
        eVar.f65451b = translationX;
        eVar.f65452c = translationY;
        eVar.f65453d = i12;
        eVar.f65454e = i13;
        arrayList.add(eVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.F
    public final void n(RecyclerView.D d10) {
        x(d10);
        this.f65425h.add(d10);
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
            if (w(dVar, d10) && dVar.f65444a == null && dVar.f65445b == null) {
                arrayList.remove(dVar);
            }
        }
    }

    public final boolean w(d dVar, RecyclerView.D d10) {
        if (dVar.f65445b == d10) {
            dVar.f65445b = null;
        } else {
            if (dVar.f65444a != d10) {
                return false;
            }
            dVar.f65444a = null;
        }
        d10.f33215a.setAlpha(1.0f);
        View view = d10.f33215a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(d10);
        return true;
    }

    public final void x(RecyclerView.D d10) {
        if (f65422v == null) {
            f65422v = new ValueAnimator().getInterpolator();
        }
        d10.f33215a.animate().setInterpolator(f65422v);
        e(d10);
    }
}
