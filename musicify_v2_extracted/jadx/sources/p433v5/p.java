package p433v5;

import A3.f;
import F.C1093a;
import F.C1112u;
import I.B0;
import J3.C1367y;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p426uj.AbstractC6315g;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements Cloneable {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Animator[] f77329a0 = new Animator[0];

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int[] f77330b0 = {2, 1, 3, 4};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final a f77331c0 = new a();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ThreadLocal<C1093a<Animator, b>> f77332d0 = new ThreadLocal<>();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public d[] f77333H;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public c f77342Y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList<v> f77354x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList<v> f77355y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77344a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f77345b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f77346c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f77347d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<Integer> f77348e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<View> f77349f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<String> f77350g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w f77351h = new w();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w f77352j = new w();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u f77353k = null;
    public final int[] l = f77330b0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ArrayList<Animator> f77334L = new ArrayList<>();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Animator[] f77335M = f77329a0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f77336Q = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f77337T = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f77338U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p f77339V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ArrayList<d> f77340W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public ArrayList<Animator> f77341X = new ArrayList<>();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public a f77343Z = f77331c0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6315g {
        public final Path d(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f77356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f77357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public v f77358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public WindowId f77359d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p f77360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Animator f77361f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a();

        default void b(p pVar) {
            f(pVar);
        }

        void c(p pVar);

        void d();

        void e(p pVar);

        void f(p pVar);

        default void g(p pVar) {
            e(pVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final C1367y f77362K = new C1367y();

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public static final I8.a f77363N = new I8.a();

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public static final B0 f77364O = new B0();

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public static final f f77365P = new f(7);

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public static final Hd.a f77366R = new Hd.a(9);

        void e(d dVar, p pVar);
    }

    public static void c(w wVar, View view, v vVar) {
        wVar.f77388a.put(view, vVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            SparseArray<View> sparseArray = wVar.f77389b;
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        String strE = E.d.e(view);
        if (strE != null) {
            C1093a<String, View> c1093a = wVar.f77391d;
            if (c1093a.containsKey(strE)) {
                c1093a.put(strE, null);
            } else {
                c1093a.put(strE, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C1112u<View> c1112u = wVar.f77390c;
                if (c1112u.c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c1112u.i(itemIdAtPosition, view);
                    return;
                }
                View viewB = c1112u.b(itemIdAtPosition);
                if (viewB != null) {
                    viewB.setHasTransientState(false);
                    c1112u.i(itemIdAtPosition, null);
                }
            }
        }
    }

    public static C1093a<Animator, b> q() {
        ThreadLocal<C1093a<Animator, b>> threadLocal = f77332d0;
        C1093a<Animator, b> c1093a = threadLocal.get();
        if (c1093a != null) {
            return c1093a;
        }
        C1093a<Animator, b> c1093a2 = new C1093a<>();
        threadLocal.set(c1093a2);
        return c1093a2;
    }

    public void A(View view) {
        if (this.f77337T) {
            if (!this.f77338U) {
                ArrayList<Animator> arrayList = this.f77334L;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f77335M);
                this.f77335M = f77329a0;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f77335M = animatorArr;
                w(this, e.f77366R);
            }
            this.f77337T = false;
        }
    }

    public void B() {
        I();
        C1093a<Animator, b> c1093aQ = q();
        for (Animator animator : this.f77341X) {
            if (c1093aQ.containsKey(animator)) {
                I();
                if (animator != null) {
                    animator.addListener(new q(this, c1093aQ));
                    long j10 = this.f77346c;
                    if (j10 >= 0) {
                        animator.setDuration(j10);
                    }
                    long j11 = this.f77345b;
                    if (j11 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j11);
                    }
                    TimeInterpolator timeInterpolator = this.f77347d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new r(this));
                    animator.start();
                }
            }
        }
        this.f77341X.clear();
        n();
    }

    public void C(long j10) {
        this.f77346c = j10;
    }

    public void D(c cVar) {
        this.f77342Y = cVar;
    }

    public void E(TimeInterpolator timeInterpolator) {
        this.f77347d = timeInterpolator;
    }

    public void F(a aVar) {
        if (aVar == null) {
            this.f77343Z = f77331c0;
        } else {
            this.f77343Z = aVar;
        }
    }

    public void H(long j10) {
        this.f77345b = j10;
    }

    public final void I() {
        if (this.f77336Q == 0) {
            w(this, e.f77362K);
            this.f77338U = false;
        }
        this.f77336Q++;
    }

    public String J(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f77346c != -1) {
            sb2.append("dur(");
            sb2.append(this.f77346c);
            sb2.append(") ");
        }
        if (this.f77345b != -1) {
            sb2.append("dly(");
            sb2.append(this.f77345b);
            sb2.append(") ");
        }
        if (this.f77347d != null) {
            sb2.append("interp(");
            sb2.append(this.f77347d);
            sb2.append(") ");
        }
        ArrayList<Integer> arrayList = this.f77348e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f77349f;
        if (size > 0 || arrayList2.size() > 0) {
            sb2.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList.get(i10));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList2.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public void a(d dVar) {
        if (this.f77340W == null) {
            this.f77340W = new ArrayList<>();
        }
        this.f77340W.add(dVar);
    }

    public void b(View view) {
        this.f77349f.add(view);
    }

    public void cancel() {
        ArrayList<Animator> arrayList = this.f77334L;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f77335M);
        this.f77335M = f77329a0;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f77335M = animatorArr;
        w(this, e.f77364O);
    }

    public abstract void e(v vVar);

    public final void f(View view, boolean z10) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            v vVar = new v(view);
            if (z10) {
                h(vVar);
            } else {
                e(vVar);
            }
            vVar.f77387c.add(this);
            g(vVar);
            if (z10) {
                c(this.f77351h, view, vVar);
            } else {
                c(this.f77352j, view, vVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                f(viewGroup.getChildAt(i10), z10);
            }
        }
    }

    public abstract void h(v vVar);

    public final void i(ViewGroup viewGroup, boolean z10) {
        j(z10);
        ArrayList<Integer> arrayList = this.f77348e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f77349f;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z10);
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i10).intValue());
            if (viewFindViewById != null) {
                v vVar = new v(viewFindViewById);
                if (z10) {
                    h(vVar);
                } else {
                    e(vVar);
                }
                vVar.f77387c.add(this);
                g(vVar);
                if (z10) {
                    c(this.f77351h, viewFindViewById, vVar);
                } else {
                    c(this.f77352j, viewFindViewById, vVar);
                }
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view = arrayList2.get(i11);
            v vVar2 = new v(view);
            if (z10) {
                h(vVar2);
            } else {
                e(vVar2);
            }
            vVar2.f77387c.add(this);
            g(vVar2);
            if (z10) {
                c(this.f77351h, view, vVar2);
            } else {
                c(this.f77352j, view, vVar2);
            }
        }
    }

    public final void j(boolean z10) {
        if (z10) {
            this.f77351h.f77388a.clear();
            this.f77351h.f77389b.clear();
            this.f77351h.f77390c.a();
        } else {
            this.f77352j.f77388a.clear();
            this.f77352j.f77389b.clear();
            this.f77352j.f77390c.a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p clone() {
        try {
            p pVar = (p) super.clone();
            pVar.f77341X = new ArrayList<>();
            pVar.f77351h = new w();
            pVar.f77352j = new w();
            pVar.f77354x = null;
            pVar.f77355y = null;
            pVar.f77339V = this;
            pVar.f77340W = null;
            return pVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Animator l(ViewGroup viewGroup, v vVar, v vVar2) {
        return null;
    }

    public void m(ViewGroup viewGroup, w wVar, w wVar2, ArrayList<v> arrayList, ArrayList<v> arrayList2) {
        int i10;
        int i11;
        View view;
        v vVar;
        Animator animator;
        v vVar2;
        C1093a<Animator, b> c1093aQ = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        p().getClass();
        int i12 = 0;
        while (i12 < size) {
            v vVar3 = arrayList.get(i12);
            v vVar4 = arrayList2.get(i12);
            if (vVar3 != null && !vVar3.f77387c.contains(this)) {
                vVar3 = null;
            }
            if (vVar4 != null && !vVar4.f77387c.contains(this)) {
                vVar4 = null;
            }
            if ((vVar3 != null || vVar4 != null) && (vVar3 == null || vVar4 == null || t(vVar3, vVar4))) {
                Animator animatorL = l(viewGroup, vVar3, vVar4);
                if (animatorL != null) {
                    String str = this.f77344a;
                    if (vVar4 != null) {
                        String[] strArrR = r();
                        view = vVar4.f77386b;
                        if (strArrR != null && strArrR.length > 0) {
                            vVar2 = new v(view);
                            v vVar5 = wVar2.f77388a.get(view);
                            i10 = size;
                            if (vVar5 != null) {
                                int i13 = 0;
                                while (i13 < strArrR.length) {
                                    HashMap map = vVar2.f77385a;
                                    int i14 = i12;
                                    String str2 = strArrR[i13];
                                    map.put(str2, vVar5.f77385a.get(str2));
                                    i13++;
                                    i12 = i14;
                                }
                            }
                            i11 = i12;
                            int i15 = c1093aQ.f3590c;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= i15) {
                                    animator = animatorL;
                                    break;
                                }
                                b bVar = c1093aQ.get(c1093aQ.h(i16));
                                if (bVar.f77358c != null && bVar.f77356a == view && bVar.f77357b.equals(str) && bVar.f77358c.equals(vVar2)) {
                                    animator = null;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            i10 = size;
                            i11 = i12;
                            animator = animatorL;
                            vVar2 = null;
                        }
                        animatorL = animator;
                        vVar = vVar2;
                    } else {
                        i10 = size;
                        i11 = i12;
                        view = vVar3.f77386b;
                        vVar = null;
                    }
                    if (animatorL != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        b bVar2 = new b();
                        bVar2.f77356a = view;
                        bVar2.f77357b = str;
                        bVar2.f77358c = vVar;
                        bVar2.f77359d = windowId;
                        bVar2.f77360e = this;
                        bVar2.f77361f = animatorL;
                        c1093aQ.put(animatorL, bVar2);
                        this.f77341X.add(animatorL);
                    }
                }
                i12 = i11 + 1;
                size = i10;
            }
            i10 = size;
            i11 = i12;
            i12 = i11 + 1;
            size = i10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i17 = 0; i17 < sparseIntArray.size(); i17++) {
                b bVar3 = c1093aQ.get(this.f77341X.get(sparseIntArray.keyAt(i17)));
                bVar3.f77361f.setStartDelay(bVar3.f77361f.getStartDelay() + (((long) sparseIntArray.valueAt(i17)) - Long.MAX_VALUE));
            }
        }
    }

    public final void n() {
        int i10 = this.f77336Q - 1;
        this.f77336Q = i10;
        if (i10 == 0) {
            w(this, e.f77363N);
            for (int i11 = 0; i11 < this.f77351h.f77390c.k(); i11++) {
                View viewL = this.f77351h.f77390c.l(i11);
                if (viewL != null) {
                    viewL.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f77352j.f77390c.k(); i12++) {
                View viewL2 = this.f77352j.f77390c.l(i12);
                if (viewL2 != null) {
                    viewL2.setHasTransientState(false);
                }
            }
            this.f77338U = true;
        }
    }

    public final v o(View view, boolean z10) {
        u uVar = this.f77353k;
        if (uVar != null) {
            return uVar.o(view, z10);
        }
        ArrayList<v> arrayList = z10 ? this.f77354x : this.f77355y;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            v vVar = arrayList.get(i10);
            if (vVar == null) {
                return null;
            }
            if (vVar.f77386b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f77355y : this.f77354x).get(i10);
        }
        return null;
    }

    public final p p() {
        u uVar = this.f77353k;
        return uVar != null ? uVar.p() : this;
    }

    public String[] r() {
        return null;
    }

    public final v s(View view, boolean z10) {
        u uVar = this.f77353k;
        if (uVar != null) {
            return uVar.s(view, z10);
        }
        return (z10 ? this.f77351h : this.f77352j).f77388a.get(view);
    }

    public boolean t(v vVar, v vVar2) {
        if (vVar != null && vVar2 != null) {
            String[] strArrR = r();
            HashMap map = vVar.f77385a;
            HashMap map2 = vVar2.f77385a;
            if (strArrR != null) {
                for (String str : strArrR) {
                    Object obj = map.get(str);
                    Object obj2 = map2.get(str);
                    if ((obj == null && obj2 == null) ? false : (obj == null || obj2 == null) ? true : !obj.equals(obj2)) {
                        return true;
                    }
                }
            } else {
                for (String str2 : map.keySet()) {
                    Object obj3 = map.get(str2);
                    Object obj4 = map2.get(str2);
                    if ((obj3 == null && obj4 == null) ? false : (obj3 == null || obj4 == null) ? true : !obj3.equals(obj4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final String toString() {
        return J("");
    }

    public final boolean v(View view) {
        int id2 = view.getId();
        if (this.f77350g != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (E.d.e(view) != null && this.f77350g.contains(E.d.e(view))) {
                return false;
            }
        }
        ArrayList<Integer> arrayList = this.f77348e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f77349f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id2)) || arrayList2.contains(view);
    }

    public final void w(p pVar, e eVar) {
        p pVar2 = this.f77339V;
        if (pVar2 != null) {
            pVar2.w(pVar, eVar);
        }
        ArrayList<d> arrayList = this.f77340W;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f77340W.size();
        d[] dVarArr = this.f77333H;
        if (dVarArr == null) {
            dVarArr = new d[size];
        }
        this.f77333H = null;
        d[] dVarArr2 = (d[]) this.f77340W.toArray(dVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            eVar.e(dVarArr2[i10], pVar);
            dVarArr2[i10] = null;
        }
        this.f77333H = dVarArr2;
    }

    public void x(ViewGroup viewGroup) {
        if (this.f77338U) {
            return;
        }
        ArrayList<Animator> arrayList = this.f77334L;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f77335M);
        this.f77335M = f77329a0;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f77335M = animatorArr;
        w(this, e.f77365P);
        this.f77337T = true;
    }

    public p y(d dVar) {
        p pVar;
        ArrayList<d> arrayList = this.f77340W;
        if (arrayList != null) {
            if (!arrayList.remove(dVar) && (pVar = this.f77339V) != null) {
                pVar.y(dVar);
            }
            if (this.f77340W.size() == 0) {
                this.f77340W = null;
            }
        }
        return this;
    }

    public void z(View view) {
        this.f77349f.remove(view);
    }

    public void G() {
    }

    public void g(v vVar) {
    }
}
