package mc;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.AbstractC9384F;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p195J3.C2533x;
import p196J4.RunnableC2785t2;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: mc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C20650y extends AbstractC9384F {

    /* JADX INFO: renamed from: v */
    public static TimeInterpolator f67076v;

    /* JADX INFO: renamed from: w */
    public static PathInterpolator f67077w;

    /* JADX INFO: renamed from: x */
    public static PathInterpolator f67078x;

    /* JADX INFO: renamed from: y */
    public static int f67079y;

    /* JADX INFO: renamed from: h */
    public final ArrayList<RecyclerView.AbstractC9399D> f67080h = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    public final ArrayList<RecyclerView.AbstractC9399D> f67081i = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public final ArrayList<e> f67082j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public final ArrayList<d> f67083k = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    public final ArrayList<ArrayList<RecyclerView.AbstractC9399D>> f67084l = new ArrayList<>();

    /* JADX INFO: renamed from: m */
    public final ArrayList<ArrayList<e>> f67085m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    public final ArrayList<ArrayList<d>> f67086n = new ArrayList<>();

    /* JADX INFO: renamed from: o */
    public final ArrayList<RecyclerView.AbstractC9399D> f67087o = new ArrayList<>();

    /* JADX INFO: renamed from: p */
    public final ArrayList<RecyclerView.AbstractC9399D> f67088p = new ArrayList<>();

    /* JADX INFO: renamed from: q */
    public final ArrayList<RecyclerView.AbstractC9399D> f67089q = new ArrayList<>();

    /* JADX INFO: renamed from: r */
    public final ArrayList<RecyclerView.AbstractC9399D> f67090r = new ArrayList<>();

    /* JADX INFO: renamed from: s */
    public final SparseIntArray f67091s = new SparseIntArray();

    /* JADX INFO: renamed from: t */
    public final SparseArray<Float> f67092t = new SparseArray<>();

    /* JADX INFO: renamed from: u */
    public int f67093u = -1;

    /* JADX INFO: renamed from: mc.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f67094a;

        public a(ArrayList arrayList) {
            this.f67094a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f67094a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C20650y c20650y = C20650y.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c20650y.f67085m.remove(arrayList);
                    return;
                }
                e eVar = (e) it.next();
                RecyclerView.AbstractC9399D abstractC9399D = eVar.f67106a;
                c20650y.getClass();
                View view = abstractC9399D.f33718a;
                int i10 = eVar.f67109d - eVar.f67107b;
                int i11 = eVar.f67110e - eVar.f67108c;
                if (i10 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i11 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                c20650y.f67088p.add(abstractC9399D);
                if (c20650y.f67093u == -1 || C20650y.f67078x == null) {
                    PathInterpolator pathInterpolator = C20650y.f67077w;
                    if (pathInterpolator != null) {
                        viewPropertyAnimatorAnimate.setInterpolator(pathInterpolator);
                    }
                } else {
                    int iM13514c = abstractC9399D.m13514c();
                    int i12 = c20650y.f67093u;
                    if (iM13514c > i12) {
                        long j10 = C20650y.f67079y;
                        int iMin = Math.min(iM13514c - i12, 4);
                        viewPropertyAnimatorAnimate.setStartDelay(Math.round(((double) (j10 * 0.25f)) * (((double) (5 * iMin)) - (((double) ((iMin + 1) * iMin)) / 2.0d))));
                        viewPropertyAnimatorAnimate.setInterpolator(C20650y.f67078x);
                    } else {
                        viewPropertyAnimatorAnimate.setStartDelay(0L);
                        PathInterpolator pathInterpolator2 = C20650y.f67077w;
                        if (pathInterpolator2 != null) {
                            viewPropertyAnimatorAnimate.setInterpolator(pathInterpolator2);
                        }
                    }
                }
                viewPropertyAnimatorAnimate.setDuration(c20650y.f33748e).setListener(new C20605B(c20650y, abstractC9399D, i10, view, i11, viewPropertyAnimatorAnimate)).start();
            }
        }
    }

    /* JADX INFO: renamed from: mc.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f67096a;

        public b(ArrayList arrayList) {
            this.f67096a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f67096a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C20650y c20650y = C20650y.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c20650y.f67086n.remove(arrayList);
                    return;
                }
                d dVar = (d) it.next();
                c20650y.getClass();
                RecyclerView.AbstractC9399D abstractC9399D = dVar.f67100a;
                View view = abstractC9399D == null ? null : abstractC9399D.f33718a;
                RecyclerView.AbstractC9399D abstractC9399D2 = dVar.f67101b;
                View view2 = abstractC9399D2 != null ? abstractC9399D2.f33718a : null;
                ArrayList<RecyclerView.AbstractC9399D> arrayList2 = c20650y.f67090r;
                long j10 = c20650y.f33749f;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(j10);
                    arrayList2.add(dVar.f67100a);
                    duration.translationX(dVar.f67104e - dVar.f67102c);
                    duration.translationY(dVar.f67105f - dVar.f67103d);
                    duration.alpha(0.0f).setListener(new C20606C(c20650y, dVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    arrayList2.add(dVar.f67101b);
                    viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(j10).alpha(1.0f).setListener(new C20607D(c20650y, dVar, viewPropertyAnimatorAnimate, view2)).start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: mc.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f67098a;

        public c(ArrayList arrayList) {
            this.f67098a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f67098a;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C20650y c20650y = C20650y.this;
                if (!zHasNext) {
                    arrayList.clear();
                    c20650y.f67084l.remove(arrayList);
                    return;
                }
                RecyclerView.AbstractC9399D abstractC9399D = (RecyclerView.AbstractC9399D) it.next();
                c20650y.getClass();
                View view = abstractC9399D.f33718a;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                c20650y.f67087o.add(abstractC9399D);
                viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(c20650y.f33746c).setListener(new C20604A(view, viewPropertyAnimatorAnimate, abstractC9399D, c20650y)).start();
            }
        }
    }

    /* JADX INFO: renamed from: mc.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC9399D f67100a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC9399D f67101b;

        /* JADX INFO: renamed from: c */
        public int f67102c;

        /* JADX INFO: renamed from: d */
        public int f67103d;

        /* JADX INFO: renamed from: e */
        public int f67104e;

        /* JADX INFO: renamed from: f */
        public int f67105f;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.f67100a);
            sb2.append(", newHolder=");
            sb2.append(this.f67101b);
            sb2.append(", fromX=");
            sb2.append(this.f67102c);
            sb2.append(", fromY=");
            sb2.append(this.f67103d);
            sb2.append(", toX=");
            sb2.append(this.f67104e);
            sb2.append(", toY=");
            return C2533x.m4043d(sb2, this.f67105f, '}');
        }
    }

    /* JADX INFO: renamed from: mc.y$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC9399D f67106a;

        /* JADX INFO: renamed from: b */
        public int f67107b;

        /* JADX INFO: renamed from: c */
        public int f67108c;

        /* JADX INFO: renamed from: d */
        public int f67109d;

        /* JADX INFO: renamed from: e */
        public int f67110e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: e */
    public final void mo13551e(RecyclerView.AbstractC9399D abstractC9399D) {
        View view = abstractC9399D.f33718a;
        view.animate().cancel();
        ArrayList<e> arrayList = this.f67082j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (arrayList.get(size).f67106a == abstractC9399D) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m13549c(abstractC9399D);
                arrayList.remove(size);
            }
        }
        m27216v(this.f67083k, abstractC9399D);
        if (this.f67080h.remove(abstractC9399D)) {
            view.setAlpha(1.0f);
            m13313o(abstractC9399D);
        }
        if (this.f67081i.remove(abstractC9399D)) {
            view.setAlpha(1.0f);
            m13549c(abstractC9399D);
        }
        ArrayList<ArrayList<d>> arrayList2 = this.f67086n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList<d> arrayList3 = arrayList2.get(size2);
            m27216v(arrayList3, abstractC9399D);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList<ArrayList<e>> arrayList4 = this.f67085m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList<e> arrayList5 = arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (arrayList5.get(size4).f67106a == abstractC9399D) {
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
        ArrayList<ArrayList<RecyclerView.AbstractC9399D>> arrayList6 = this.f67084l;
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
        this.f67089q.remove(abstractC9399D);
        this.f67087o.remove(abstractC9399D);
        this.f67090r.remove(abstractC9399D);
        this.f67088p.remove(abstractC9399D);
        m27215u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: f */
    public final void mo13552f() {
        ArrayList<e> arrayList = this.f67082j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            e eVar = arrayList.get(size);
            View view = eVar.f67106a.f33718a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m13549c(eVar.f67106a);
            arrayList.remove(size);
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList2 = this.f67080h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            m13313o(arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList3 = this.f67081i;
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
        ArrayList<d> arrayList4 = this.f67083k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            d dVar = arrayList4.get(size4);
            RecyclerView.AbstractC9399D abstractC9399D2 = dVar.f67100a;
            if (abstractC9399D2 != null) {
                m27217w(dVar, abstractC9399D2);
            }
            RecyclerView.AbstractC9399D abstractC9399D3 = dVar.f67101b;
            if (abstractC9399D3 != null) {
                m27217w(dVar, abstractC9399D3);
            }
        }
        arrayList4.clear();
        if (mo13553g()) {
            ArrayList<ArrayList<e>> arrayList5 = this.f67085m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList<e> arrayList6 = arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    e eVar2 = arrayList6.get(size6);
                    View view2 = eVar2.f67106a.f33718a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m13549c(eVar2.f67106a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList<ArrayList<RecyclerView.AbstractC9399D>> arrayList7 = this.f67084l;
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
            ArrayList<ArrayList<d>> arrayList9 = this.f67086n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList<d> arrayList10 = arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    d dVar2 = arrayList10.get(size10);
                    RecyclerView.AbstractC9399D abstractC9399D5 = dVar2.f67100a;
                    if (abstractC9399D5 != null) {
                        m27217w(dVar2, abstractC9399D5);
                    }
                    RecyclerView.AbstractC9399D abstractC9399D6 = dVar2.f67101b;
                    if (abstractC9399D6 != null) {
                        m27217w(dVar2, abstractC9399D6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            m27214t(this.f67089q);
            m27214t(this.f67088p);
            m27214t(this.f67087o);
            m27214t(this.f67090r);
            m13550d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: g */
    public final boolean mo13553g() {
        return (this.f67081i.isEmpty() && this.f67083k.isEmpty() && this.f67082j.isEmpty() && this.f67080h.isEmpty() && this.f67088p.isEmpty() && this.f67089q.isEmpty() && this.f67087o.isEmpty() && this.f67090r.isEmpty() && this.f67085m.isEmpty() && this.f67084l.isEmpty() && this.f67086n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
    /* JADX INFO: renamed from: j */
    public final void mo13556j() {
        ArrayList<RecyclerView.AbstractC9399D> arrayList = this.f67080h;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<e> arrayList2 = this.f67082j;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList<d> arrayList3 = this.f67083k;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList<RecyclerView.AbstractC9399D> arrayList4 = this.f67081i;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.AbstractC9399D> it = arrayList.iterator();
        long j10 = this.f33747d;
        long jMax = j10;
        while (it.hasNext()) {
            RecyclerView.AbstractC9399D next = it.next();
            View view = next.f33718a;
            ArrayList<RecyclerView.AbstractC9399D> arrayList5 = arrayList;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            boolean z10 = zIsEmpty;
            SparseIntArray sparseIntArray = this.f67091s;
            boolean z11 = zIsEmpty2;
            long j11 = sparseIntArray.indexOfKey(view.getId()) < 0 ? j10 : sparseIntArray.get(view.getId());
            SparseArray<Float> sparseArray = this.f67092t;
            boolean z12 = zIsEmpty4;
            float fFloatValue = sparseArray.indexOfKey(view.getId()) < 0 ? 0.0f : sparseArray.get(view.getId()).floatValue();
            this.f67089q.add(next);
            viewPropertyAnimatorAnimate.setDuration(j11).alpha(fFloatValue).setListener(new C20651z(view, viewPropertyAnimatorAnimate, next, this)).start();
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
            this.f67085m.add(arrayList6);
            arrayList2.clear();
            a aVar = new a(arrayList6);
            if (z13) {
                aVar.run();
            } else {
                View view2 = arrayList6.get(0).f67106a.f33718a;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                view2.postOnAnimationDelayed(aVar, jMax);
            }
        }
        if (!zIsEmpty3) {
            ArrayList<d> arrayList7 = new ArrayList<>();
            arrayList7.addAll(arrayList3);
            this.f67086n.add(arrayList7);
            arrayList3.clear();
            b bVar = new b(arrayList7);
            if (z13) {
                bVar.run();
            } else {
                View view3 = arrayList7.get(0).f67100a.f33718a;
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                view3.postOnAnimationDelayed(bVar, jMax);
            }
        }
        if (z15) {
            return;
        }
        ArrayList<RecyclerView.AbstractC9399D> arrayList8 = new ArrayList<>();
        arrayList8.addAll(arrayList4);
        this.f67084l.add(arrayList8);
        arrayList4.clear();
        c cVar = new c(arrayList8);
        if (z13 && z14 && zIsEmpty3) {
            cVar.run();
            return;
        }
        if (z13) {
            jMax = 0;
        }
        long jMax2 = Math.max(!z14 ? this.f33748e : 0L, zIsEmpty3 ? 0L : this.f33749f) + jMax;
        View view4 = arrayList8.get(0).f33718a;
        WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
        view4.postOnAnimationDelayed(cVar, jMax2);
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    /* JADX INFO: renamed from: k */
    public final void mo13309k(RecyclerView.AbstractC9399D abstractC9399D) {
        m27218x(abstractC9399D);
        abstractC9399D.f33718a.setAlpha(0.0f);
        this.f67081i.add(abstractC9399D);
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    /* JADX INFO: renamed from: l */
    public final boolean mo13310l(RecyclerView.AbstractC9399D abstractC9399D, RecyclerView.AbstractC9399D abstractC9399D2, int i10, int i11, int i12, int i13) {
        if (abstractC9399D == abstractC9399D2) {
            return mo13311m(abstractC9399D, i10, i11, i12, i13);
        }
        View view = abstractC9399D.f33718a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        m27218x(abstractC9399D);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        m27218x(abstractC9399D2);
        float f10 = -((int) ((i12 - i10) - translationX));
        View view2 = abstractC9399D2.f33718a;
        view2.setTranslationX(f10);
        view2.setTranslationY(-((int) ((i13 - i11) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList<d> arrayList = this.f67083k;
        d dVar = new d();
        dVar.f67100a = abstractC9399D;
        dVar.f67101b = abstractC9399D2;
        dVar.f67102c = i10;
        dVar.f67103d = i11;
        dVar.f67104e = i12;
        dVar.f67105f = i13;
        arrayList.add(dVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    /* JADX INFO: renamed from: m */
    public final boolean mo13311m(RecyclerView.AbstractC9399D abstractC9399D, int i10, int i11, int i12, int i13) {
        View view = abstractC9399D.f33718a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) abstractC9399D.f33718a.getTranslationY());
        m27218x(abstractC9399D);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            PlayerLyricsViewFragment.C13727u c13727u = (PlayerLyricsViewFragment.C13727u) this;
            RunnableC2785t2 runnableC2785t2 = new RunnableC2785t2(c13727u, 2, abstractC9399D);
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            if (playerLyricsViewFragment.f47820U0) {
                playerLyricsViewFragment.f47821V0.offer(runnableC2785t2);
            } else {
                runnableC2785t2.run();
            }
            m13549c(abstractC9399D);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        ArrayList<e> arrayList = this.f67082j;
        e eVar = new e();
        eVar.f67106a = abstractC9399D;
        eVar.f67107b = translationX;
        eVar.f67108c = translationY;
        eVar.f67109d = i12;
        eVar.f67110e = i13;
        arrayList.add(eVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC9384F
    /* JADX INFO: renamed from: n */
    public final void mo13312n(RecyclerView.AbstractC9399D abstractC9399D) {
        m27218x(abstractC9399D);
        this.f67080h.add(abstractC9399D);
    }

    /* JADX INFO: renamed from: t */
    public final void m27214t(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((RecyclerView.AbstractC9399D) arrayList.get(size)).f33718a.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m27215u() {
        if (mo13553g()) {
            return;
        }
        m13550d();
    }

    /* JADX INFO: renamed from: v */
    public final void m27216v(ArrayList arrayList, RecyclerView.AbstractC9399D abstractC9399D) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (m27217w(dVar, abstractC9399D) && dVar.f67100a == null && dVar.f67101b == null) {
                arrayList.remove(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m27217w(d dVar, RecyclerView.AbstractC9399D abstractC9399D) {
        if (dVar.f67101b == abstractC9399D) {
            dVar.f67101b = null;
        } else {
            if (dVar.f67100a != abstractC9399D) {
                return false;
            }
            dVar.f67100a = null;
        }
        abstractC9399D.f33718a.setAlpha(1.0f);
        View view = abstractC9399D.f33718a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        m13549c(abstractC9399D);
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final void m27218x(RecyclerView.AbstractC9399D abstractC9399D) {
        if (f67076v == null) {
            f67076v = new ValueAnimator().getInterpolator();
        }
        abstractC9399D.f33718a.animate().setInterpolator(f67076v);
        mo13551e(abstractC9399D);
    }
}
