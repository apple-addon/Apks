package p910v5;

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
import p003A3.C0051f;
import p108F.C1199a;
import p108F.C1226u;
import p163Hd.C1938a;
import p170I.C2044B0;
import p179I8.C2316a;
import p195J3.C2535y;
import p903uj.AbstractC23577g;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: v5.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23659p implements Cloneable {

    /* JADX INFO: renamed from: a0 */
    public static final Animator[] f79085a0 = new Animator[0];

    /* JADX INFO: renamed from: b0 */
    public static final int[] f79086b0 = {2, 1, 3, 4};

    /* JADX INFO: renamed from: c0 */
    public static final a f79087c0 = new a();

    /* JADX INFO: renamed from: d0 */
    public static final ThreadLocal<C1199a<Animator, b>> f79088d0 = new ThreadLocal<>();

    /* JADX INFO: renamed from: H */
    public d[] f79089H;

    /* JADX INFO: renamed from: Y */
    public c f79098Y;

    /* JADX INFO: renamed from: x */
    public ArrayList<C23665v> f79111x;

    /* JADX INFO: renamed from: y */
    public ArrayList<C23665v> f79112y;

    /* JADX INFO: renamed from: a */
    public final String f79100a = getClass().getName();

    /* JADX INFO: renamed from: b */
    public long f79101b = -1;

    /* JADX INFO: renamed from: c */
    public long f79102c = -1;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f79103d = null;

    /* JADX INFO: renamed from: e */
    public final ArrayList<Integer> f79104e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public final ArrayList<View> f79105f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public ArrayList<String> f79106g = null;

    /* JADX INFO: renamed from: h */
    public C23666w f79107h = new C23666w();

    /* JADX INFO: renamed from: j */
    public C23666w f79108j = new C23666w();

    /* JADX INFO: renamed from: k */
    public C23664u f79109k = null;

    /* JADX INFO: renamed from: l */
    public final int[] f79110l = f79086b0;

    /* JADX INFO: renamed from: L */
    public final ArrayList<Animator> f79090L = new ArrayList<>();

    /* JADX INFO: renamed from: M */
    public Animator[] f79091M = f79085a0;

    /* JADX INFO: renamed from: Q */
    public int f79092Q = 0;

    /* JADX INFO: renamed from: T */
    public boolean f79093T = false;

    /* JADX INFO: renamed from: U */
    public boolean f79094U = false;

    /* JADX INFO: renamed from: V */
    public AbstractC23659p f79095V = null;

    /* JADX INFO: renamed from: W */
    public ArrayList<d> f79096W = null;

    /* JADX INFO: renamed from: X */
    public ArrayList<Animator> f79097X = new ArrayList<>();

    /* JADX INFO: renamed from: Z */
    public a f79099Z = f79087c0;

    /* JADX INFO: renamed from: v5.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC23577g {
        /* JADX INFO: renamed from: d */
        public final Path m30034d(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: renamed from: v5.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public View f79113a;

        /* JADX INFO: renamed from: b */
        public String f79114b;

        /* JADX INFO: renamed from: c */
        public C23665v f79115c;

        /* JADX INFO: renamed from: d */
        public WindowId f79116d;

        /* JADX INFO: renamed from: e */
        public AbstractC23659p f79117e;

        /* JADX INFO: renamed from: f */
        public Animator f79118f;
    }

    /* JADX INFO: renamed from: v5.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
    }

    /* JADX INFO: renamed from: v5.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo29991a();

        /* JADX INFO: renamed from: b */
        default void mo30001b(AbstractC23659p abstractC23659p) {
            mo17324f(abstractC23659p);
        }

        /* JADX INFO: renamed from: c */
        void mo17451c(AbstractC23659p abstractC23659p);

        /* JADX INFO: renamed from: d */
        void mo29992d();

        /* JADX INFO: renamed from: e */
        void mo17323e(AbstractC23659p abstractC23659p);

        /* JADX INFO: renamed from: f */
        void mo17324f(AbstractC23659p abstractC23659p);

        /* JADX INFO: renamed from: g */
        default void m30035g(AbstractC23659p abstractC23659p) {
            mo17323e(abstractC23659p);
        }
    }

    /* JADX INFO: renamed from: v5.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {

        /* JADX INFO: renamed from: K */
        public static final C2535y f79119K = new C2535y();

        /* JADX INFO: renamed from: N */
        public static final C2316a f79120N = new C2316a();

        /* JADX INFO: renamed from: O */
        public static final C2044B0 f79121O = new C2044B0();

        /* JADX INFO: renamed from: P */
        public static final C0051f f79122P = new C0051f(7);

        /* JADX INFO: renamed from: R */
        public static final C1938a f79123R = new C1938a(9);

        /* JADX INFO: renamed from: e */
        void mo136e(d dVar, AbstractC23659p abstractC23659p);
    }

    /* JADX INFO: renamed from: c */
    public static void m30005c(C23666w c23666w, View view, C23665v c23665v) {
        c23666w.f79145a.put(view, c23665v);
        int id2 = view.getId();
        if (id2 >= 0) {
            SparseArray<View> sparseArray = c23666w.f79146b;
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        String strM30936e = C24861E.d.m30936e(view);
        if (strM30936e != null) {
            C1199a<String, View> c1199a = c23666w.f79148d;
            if (c1199a.containsKey(strM30936e)) {
                c1199a.put(strM30936e, null);
            } else {
                c1199a.put(strM30936e, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C1226u<View> c1226u = c23666w.f79147c;
                if (c1226u.m2126c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c1226u.m2129i(itemIdAtPosition, view);
                    return;
                }
                View viewM2125b = c1226u.m2125b(itemIdAtPosition);
                if (viewM2125b != null) {
                    viewM2125b.setHasTransientState(false);
                    c1226u.m2129i(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static C1199a<Animator, b> m30006q() {
        ThreadLocal<C1199a<Animator, b>> threadLocal = f79088d0;
        C1199a<Animator, b> c1199a = threadLocal.get();
        if (c1199a != null) {
            return c1199a;
        }
        C1199a<Animator, b> c1199a2 = new C1199a<>();
        threadLocal.set(c1199a2);
        return c1199a2;
    }

    /* JADX INFO: renamed from: A */
    public void mo30007A(View view) {
        if (this.f79093T) {
            if (!this.f79094U) {
                ArrayList<Animator> arrayList = this.f79090L;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f79091M);
                this.f79091M = f79085a0;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f79091M = animatorArr;
                m30030w(this, e.f79123R);
            }
            this.f79093T = false;
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo30008B() {
        m30015I();
        C1199a<Animator, b> c1199aM30006q = m30006q();
        for (Animator animator : this.f79097X) {
            if (c1199aM30006q.containsKey(animator)) {
                m30015I();
                if (animator != null) {
                    animator.addListener(new C23660q(this, c1199aM30006q));
                    long j10 = this.f79102c;
                    if (j10 >= 0) {
                        animator.setDuration(j10);
                    }
                    long j11 = this.f79101b;
                    if (j11 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j11);
                    }
                    TimeInterpolator timeInterpolator = this.f79103d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C23661r(this));
                    animator.start();
                }
            }
        }
        this.f79097X.clear();
        m30025n();
    }

    /* JADX INFO: renamed from: C */
    public void mo30009C(long j10) {
        this.f79102c = j10;
    }

    /* JADX INFO: renamed from: D */
    public void mo30010D(c cVar) {
        this.f79098Y = cVar;
    }

    /* JADX INFO: renamed from: E */
    public void mo30011E(TimeInterpolator timeInterpolator) {
        this.f79103d = timeInterpolator;
    }

    /* JADX INFO: renamed from: F */
    public void mo30012F(a aVar) {
        if (aVar == null) {
            this.f79099Z = f79087c0;
        } else {
            this.f79099Z = aVar;
        }
    }

    /* JADX INFO: renamed from: H */
    public void mo30014H(long j10) {
        this.f79101b = j10;
    }

    /* JADX INFO: renamed from: I */
    public final void m30015I() {
        if (this.f79092Q == 0) {
            m30030w(this, e.f79119K);
            this.f79094U = false;
        }
        this.f79092Q++;
    }

    /* JADX INFO: renamed from: J */
    public String mo30016J(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f79102c != -1) {
            sb2.append("dur(");
            sb2.append(this.f79102c);
            sb2.append(") ");
        }
        if (this.f79101b != -1) {
            sb2.append("dly(");
            sb2.append(this.f79101b);
            sb2.append(") ");
        }
        if (this.f79103d != null) {
            sb2.append("interp(");
            sb2.append(this.f79103d);
            sb2.append(") ");
        }
        ArrayList<Integer> arrayList = this.f79104e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f79105f;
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

    /* JADX INFO: renamed from: a */
    public void m30017a(d dVar) {
        if (this.f79096W == null) {
            this.f79096W = new ArrayList<>();
        }
        this.f79096W.add(dVar);
    }

    /* JADX INFO: renamed from: b */
    public void mo30018b(View view) {
        this.f79105f.add(view);
    }

    public void cancel() {
        ArrayList<Animator> arrayList = this.f79090L;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f79091M);
        this.f79091M = f79085a0;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f79091M = animatorArr;
        m30030w(this, e.f79121O);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo25121e(C23665v c23665v);

    /* JADX INFO: renamed from: f */
    public final void m30019f(View view, boolean z10) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            C23665v c23665v = new C23665v(view);
            if (z10) {
                mo25122h(c23665v);
            } else {
                mo25121e(c23665v);
            }
            c23665v.f79144c.add(this);
            mo30020g(c23665v);
            if (z10) {
                m30005c(this.f79107h, view, c23665v);
            } else {
                m30005c(this.f79108j, view, c23665v);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                m30019f(viewGroup.getChildAt(i10), z10);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo25122h(C23665v c23665v);

    /* JADX INFO: renamed from: i */
    public final void m30021i(ViewGroup viewGroup, boolean z10) {
        m30022j(z10);
        ArrayList<Integer> arrayList = this.f79104e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f79105f;
        if (size <= 0 && arrayList2.size() <= 0) {
            m30019f(viewGroup, z10);
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i10).intValue());
            if (viewFindViewById != null) {
                C23665v c23665v = new C23665v(viewFindViewById);
                if (z10) {
                    mo25122h(c23665v);
                } else {
                    mo25121e(c23665v);
                }
                c23665v.f79144c.add(this);
                mo30020g(c23665v);
                if (z10) {
                    m30005c(this.f79107h, viewFindViewById, c23665v);
                } else {
                    m30005c(this.f79108j, viewFindViewById, c23665v);
                }
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view = arrayList2.get(i11);
            C23665v c23665v2 = new C23665v(view);
            if (z10) {
                mo25122h(c23665v2);
            } else {
                mo25121e(c23665v2);
            }
            c23665v2.f79144c.add(this);
            mo30020g(c23665v2);
            if (z10) {
                m30005c(this.f79107h, view, c23665v2);
            } else {
                m30005c(this.f79108j, view, c23665v2);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m30022j(boolean z10) {
        if (z10) {
            this.f79107h.f79145a.clear();
            this.f79107h.f79146b.clear();
            this.f79107h.f79147c.m2124a();
        } else {
            this.f79108j.f79145a.clear();
            this.f79108j.f79146b.clear();
            this.f79108j.f79147c.m2124a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC23659p clone() {
        try {
            AbstractC23659p abstractC23659p = (AbstractC23659p) super.clone();
            abstractC23659p.f79097X = new ArrayList<>();
            abstractC23659p.f79107h = new C23666w();
            abstractC23659p.f79108j = new C23666w();
            abstractC23659p.f79111x = null;
            abstractC23659p.f79112y = null;
            abstractC23659p.f79095V = this;
            abstractC23659p.f79096W = null;
            return abstractC23659p;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public Animator mo25123l(ViewGroup viewGroup, C23665v c23665v, C23665v c23665v2) {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public void mo30024m(ViewGroup viewGroup, C23666w c23666w, C23666w c23666w2, ArrayList<C23665v> arrayList, ArrayList<C23665v> arrayList2) {
        int i10;
        int i11;
        View view;
        C23665v c23665v;
        Animator animator;
        C23665v c23665v2;
        C1199a<Animator, b> c1199aM30006q = m30006q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        m30027p().getClass();
        int i12 = 0;
        while (i12 < size) {
            C23665v c23665v3 = arrayList.get(i12);
            C23665v c23665v4 = arrayList2.get(i12);
            if (c23665v3 != null && !c23665v3.f79144c.contains(this)) {
                c23665v3 = null;
            }
            if (c23665v4 != null && !c23665v4.f79144c.contains(this)) {
                c23665v4 = null;
            }
            if ((c23665v3 != null || c23665v4 != null) && (c23665v3 == null || c23665v4 == null || mo29990t(c23665v3, c23665v4))) {
                Animator animatorMo25123l = mo25123l(viewGroup, c23665v3, c23665v4);
                if (animatorMo25123l != null) {
                    String str = this.f79100a;
                    if (c23665v4 != null) {
                        String[] strArrMo25124r = mo25124r();
                        view = c23665v4.f79143b;
                        if (strArrMo25124r != null && strArrMo25124r.length > 0) {
                            c23665v2 = new C23665v(view);
                            C23665v c23665v5 = c23666w2.f79145a.get(view);
                            i10 = size;
                            if (c23665v5 != null) {
                                int i13 = 0;
                                while (i13 < strArrMo25124r.length) {
                                    HashMap map = c23665v2.f79142a;
                                    int i14 = i12;
                                    String str2 = strArrMo25124r[i13];
                                    map.put(str2, c23665v5.f79142a.get(str2));
                                    i13++;
                                    i12 = i14;
                                }
                            }
                            i11 = i12;
                            int i15 = c1199aM30006q.f3600c;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= i15) {
                                    animator = animatorMo25123l;
                                    break;
                                }
                                b bVar = c1199aM30006q.get(c1199aM30006q.m2095h(i16));
                                if (bVar.f79115c != null && bVar.f79113a == view && bVar.f79114b.equals(str) && bVar.f79115c.equals(c23665v2)) {
                                    animator = null;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            i10 = size;
                            i11 = i12;
                            animator = animatorMo25123l;
                            c23665v2 = null;
                        }
                        animatorMo25123l = animator;
                        c23665v = c23665v2;
                    } else {
                        i10 = size;
                        i11 = i12;
                        view = c23665v3.f79143b;
                        c23665v = null;
                    }
                    if (animatorMo25123l != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        b bVar2 = new b();
                        bVar2.f79113a = view;
                        bVar2.f79114b = str;
                        bVar2.f79115c = c23665v;
                        bVar2.f79116d = windowId;
                        bVar2.f79117e = this;
                        bVar2.f79118f = animatorMo25123l;
                        c1199aM30006q.put(animatorMo25123l, bVar2);
                        this.f79097X.add(animatorMo25123l);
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
                b bVar3 = c1199aM30006q.get(this.f79097X.get(sparseIntArray.keyAt(i17)));
                bVar3.f79118f.setStartDelay(bVar3.f79118f.getStartDelay() + (((long) sparseIntArray.valueAt(i17)) - Long.MAX_VALUE));
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m30025n() {
        int i10 = this.f79092Q - 1;
        this.f79092Q = i10;
        if (i10 == 0) {
            m30030w(this, e.f79120N);
            for (int i11 = 0; i11 < this.f79107h.f79147c.m2131k(); i11++) {
                View viewM2132l = this.f79107h.f79147c.m2132l(i11);
                if (viewM2132l != null) {
                    viewM2132l.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f79108j.f79147c.m2131k(); i12++) {
                View viewM2132l2 = this.f79108j.f79147c.m2132l(i12);
                if (viewM2132l2 != null) {
                    viewM2132l2.setHasTransientState(false);
                }
            }
            this.f79094U = true;
        }
    }

    /* JADX INFO: renamed from: o */
    public final C23665v m30026o(View view, boolean z10) {
        C23664u c23664u = this.f79109k;
        if (c23664u != null) {
            return c23664u.m30026o(view, z10);
        }
        ArrayList<C23665v> arrayList = z10 ? this.f79111x : this.f79112y;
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
            C23665v c23665v = arrayList.get(i10);
            if (c23665v == null) {
                return null;
            }
            if (c23665v.f79143b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f79112y : this.f79111x).get(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC23659p m30027p() {
        C23664u c23664u = this.f79109k;
        return c23664u != null ? c23664u.m30027p() : this;
    }

    /* JADX INFO: renamed from: r */
    public String[] mo25124r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final C23665v m30028s(View view, boolean z10) {
        C23664u c23664u = this.f79109k;
        if (c23664u != null) {
            return c23664u.m30028s(view, z10);
        }
        return (z10 ? this.f79107h : this.f79108j).f79145a.get(view);
    }

    /* JADX INFO: renamed from: t */
    public boolean mo29990t(C23665v c23665v, C23665v c23665v2) {
        if (c23665v != null && c23665v2 != null) {
            String[] strArrMo25124r = mo25124r();
            HashMap map = c23665v.f79142a;
            HashMap map2 = c23665v2.f79142a;
            if (strArrMo25124r != null) {
                for (String str : strArrMo25124r) {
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
        return mo30016J("");
    }

    /* JADX INFO: renamed from: v */
    public final boolean m30029v(View view) {
        int id2 = view.getId();
        if (this.f79106g != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (C24861E.d.m30936e(view) != null && this.f79106g.contains(C24861E.d.m30936e(view))) {
                return false;
            }
        }
        ArrayList<Integer> arrayList = this.f79104e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f79105f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id2)) || arrayList2.contains(view);
    }

    /* JADX INFO: renamed from: w */
    public final void m30030w(AbstractC23659p abstractC23659p, e eVar) {
        AbstractC23659p abstractC23659p2 = this.f79095V;
        if (abstractC23659p2 != null) {
            abstractC23659p2.m30030w(abstractC23659p, eVar);
        }
        ArrayList<d> arrayList = this.f79096W;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f79096W.size();
        d[] dVarArr = this.f79089H;
        if (dVarArr == null) {
            dVarArr = new d[size];
        }
        this.f79089H = null;
        d[] dVarArr2 = (d[]) this.f79096W.toArray(dVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            eVar.mo136e(dVarArr2[i10], abstractC23659p);
            dVarArr2[i10] = null;
        }
        this.f79089H = dVarArr2;
    }

    /* JADX INFO: renamed from: x */
    public void mo30031x(ViewGroup viewGroup) {
        if (this.f79094U) {
            return;
        }
        ArrayList<Animator> arrayList = this.f79090L;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f79091M);
        this.f79091M = f79085a0;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f79091M = animatorArr;
        m30030w(this, e.f79122P);
        this.f79093T = true;
    }

    /* JADX INFO: renamed from: y */
    public AbstractC23659p mo30032y(d dVar) {
        AbstractC23659p abstractC23659p;
        ArrayList<d> arrayList = this.f79096W;
        if (arrayList != null) {
            if (!arrayList.remove(dVar) && (abstractC23659p = this.f79095V) != null) {
                abstractC23659p.mo30032y(dVar);
            }
            if (this.f79096W.size() == 0) {
                this.f79096W = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: z */
    public void mo30033z(View view) {
        this.f79105f.remove(view);
    }

    /* JADX INFO: renamed from: G */
    public void mo30013G() {
    }

    /* JADX INFO: renamed from: g */
    public void mo30020g(C23665v c23665v) {
    }
}
