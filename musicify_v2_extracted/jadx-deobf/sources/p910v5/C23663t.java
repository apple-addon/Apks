package p910v5;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p108F.C1199a;
import p108F.C1226u;

/* JADX INFO: renamed from: v5.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23663t {

    /* JADX INFO: renamed from: a */
    public static final C23645b f79127a = new C23645b();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<WeakReference<C1199a<ViewGroup, ArrayList<AbstractC23659p>>>> f79128b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c */
    public static final ArrayList<ViewGroup> f79129c = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public static void m30036a(ViewGroup viewGroup, AbstractC23659p abstractC23659p) {
        ArrayList<ViewGroup> arrayList = f79129c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (abstractC23659p == null) {
            abstractC23659p = f79127a;
        }
        AbstractC23659p abstractC23659pClone = abstractC23659p.clone();
        ArrayList<AbstractC23659p> arrayList2 = m30037b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<AbstractC23659p> it = arrayList2.iterator();
            while (it.hasNext()) {
                it.next().mo30031x(viewGroup);
            }
        }
        abstractC23659pClone.m30021i(viewGroup, true);
        if (((C23658o) viewGroup.getTag(R.id.transition_current_scene)) != null) {
            throw null;
        }
        viewGroup.setTag(R.id.transition_current_scene, null);
        a aVar = new a();
        aVar.f79130a = abstractC23659pClone;
        aVar.f79131b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: renamed from: b */
    public static C1199a<ViewGroup, ArrayList<AbstractC23659p>> m30037b() {
        C1199a<ViewGroup, ArrayList<AbstractC23659p>> c1199a;
        ThreadLocal<WeakReference<C1199a<ViewGroup, ArrayList<AbstractC23659p>>>> threadLocal = f79128b;
        WeakReference<C1199a<ViewGroup, ArrayList<AbstractC23659p>>> weakReference = threadLocal.get();
        if (weakReference != null && (c1199a = weakReference.get()) != null) {
            return c1199a;
        }
        C1199a<ViewGroup, ArrayList<AbstractC23659p>> c1199a2 = new C1199a<>();
        threadLocal.set(new WeakReference<>(c1199a2));
        return c1199a2;
    }

    /* JADX INFO: renamed from: v5.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public AbstractC23659p f79130a;

        /* JADX INFO: renamed from: b */
        public ViewGroup f79131b;

        /* JADX INFO: renamed from: v5.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26275a extends C23662s {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1199a f79132a;

            public C26275a(C1199a c1199a) {
                this.f79132a = c1199a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p910v5.AbstractC23659p.d
            /* JADX INFO: renamed from: e */
            public final void mo17323e(AbstractC23659p abstractC23659p) {
                ((ArrayList) this.f79132a.get(a.this.f79131b)).remove(abstractC23659p);
                abstractC23659p.mo30032y(this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:100:0x020b  */
        /* JADX WARN: Code duplicated, block: B:102:0x0219  */
        /* JADX WARN: Code duplicated, block: B:106:0x0239  */
        /* JADX WARN: Code duplicated, block: B:133:0x02a3  */
        /* JADX WARN: Code duplicated, block: B:135:0x02b2  */
        /* JADX WARN: Code duplicated, block: B:140:0x01e4 A[EDGE_INSN: B:140:0x01e4->B:90:0x01e4 BREAK  A[LOOP:1: B:19:0x0084->B:89:0x01dd], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x004f  */
        /* JADX WARN: Code duplicated, block: B:170:0x0203 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:173:0x0223 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:17:0x0059 A[LOOP:0: B:15:0x0053->B:17:0x0059, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:185:0x02ba A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:21:0x0089  */
        /* JADX WARN: Code duplicated, block: B:23:0x008d  */
        /* JADX WARN: Code duplicated, block: B:25:0x0090  */
        /* JADX WARN: Code duplicated, block: B:27:0x0093  */
        /* JADX WARN: Code duplicated, block: B:30:0x009c  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:44:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:49:0x010d  */
        /* JADX WARN: Code duplicated, block: B:62:0x0150  */
        /* JADX WARN: Code duplicated, block: B:64:0x015d  */
        /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:79:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:95:0x01f9  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ArrayList arrayList;
            AbstractC23659p abstractC23659p;
            int i10;
            C23666w c23666w;
            C23666w c23666w2;
            C1199a c1199a;
            C1199a c1199a2;
            int i11;
            int[] iArr;
            boolean z10;
            int i12;
            int i13;
            C1199a<Animator, AbstractC23659p.b> c1199aM30006q;
            ArrayList arrayList2;
            int i14;
            int i15;
            AbstractC23659p abstractC23659p2;
            Animator animatorM2095h;
            AbstractC23659p.b bVar;
            View view;
            C23665v c23665v;
            C23665v c23665v2;
            int i16;
            boolean z11;
            int i17;
            int i18;
            View view2;
            C23665v c23665v3;
            C1199a<String, View> c1199a3;
            int i19;
            int i20;
            View viewM2099l;
            View view3;
            SparseArray<View> sparseArray;
            int size;
            int i21;
            View viewValueAt;
            View view4;
            C1226u<View> c1226u;
            int iM2131k;
            int i22;
            View viewM2132l;
            boolean z12;
            int i23;
            Iterator it;
            ViewGroup viewGroup = this.f79131b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList3 = C23663t.f79129c;
            ViewGroup viewGroup2 = this.f79131b;
            boolean z13 = true;
            if (!arrayList3.remove(viewGroup2)) {
                return true;
            }
            C1199a<ViewGroup, ArrayList<AbstractC23659p>> c1199aM30037b = C23663t.m30037b();
            ArrayList<AbstractC23659p> arrayList4 = c1199aM30037b.get(viewGroup2);
            if (arrayList4 != null) {
                arrayList = arrayList4.size() > 0 ? new ArrayList(arrayList4) : null;
                abstractC23659p = this.f79130a;
                arrayList4.add(abstractC23659p);
                abstractC23659p.m30017a(new C26275a(c1199aM30037b));
                i10 = 0;
                abstractC23659p.m30021i(viewGroup2, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((AbstractC23659p) it.next()).mo30007A(viewGroup2);
                    }
                }
                abstractC23659p.f79111x = new ArrayList<>();
                abstractC23659p.f79112y = new ArrayList<>();
                c23666w = abstractC23659p.f79107h;
                c23666w2 = abstractC23659p.f79108j;
                c1199a = new C1199a(c23666w.f79145a);
                c1199a2 = new C1199a(c23666w2.f79145a);
                i11 = 0;
                while (true) {
                    iArr = abstractC23659p.f79110l;
                    if (i11 < iArr.length) {
                        break;
                    }
                    i16 = iArr[i11];
                    if (i16 != z13) {
                        z11 = z13;
                        i17 = i11;
                        for (i18 = c1199a.f3600c - 1; i18 >= 0; i18--) {
                            view2 = (View) c1199a.m2095h(i18);
                            if (view2 == null && abstractC23659p.m30029v(view2) && (c23665v3 = (C23665v) c1199a2.remove(view2)) != null && abstractC23659p.m30029v(c23665v3.f79143b)) {
                                abstractC23659p.f79111x.add((C23665v) c1199a.mo2097j(i18));
                                abstractC23659p.f79112y.add(c23665v3);
                            }
                        }
                    } else if (i16 != 2) {
                        z11 = z13;
                        i17 = i11;
                        c1199a3 = c23666w.f79148d;
                        C1199a<String, View> c1199a4 = c23666w2.f79148d;
                        i19 = c1199a3.f3600c;
                        for (i20 = 0; i20 < i19; i20++) {
                            viewM2099l = c1199a3.m2099l(i20);
                            if (viewM2099l == null && abstractC23659p.m30029v(viewM2099l) && (view3 = c1199a4.get(c1199a3.m2095h(i20))) != null && abstractC23659p.m30029v(view3)) {
                                C23665v c23665v4 = (C23665v) c1199a.get(viewM2099l);
                                C23665v c23665v5 = (C23665v) c1199a2.get(view3);
                                if (c23665v4 != null && c23665v5 != null) {
                                    abstractC23659p.f79111x.add(c23665v4);
                                    abstractC23659p.f79112y.add(c23665v5);
                                    c1199a.remove(viewM2099l);
                                    c1199a2.remove(view3);
                                }
                            }
                        }
                    } else if (i16 != 3) {
                        if (i16 == 4) {
                            c1226u = c23666w.f79147c;
                            C1226u<View> c1226u2 = c23666w2.f79147c;
                            iM2131k = c1226u.m2131k();
                            i22 = i10;
                            while (i22 < iM2131k) {
                                viewM2132l = c1226u.m2132l(i22);
                                if (viewM2132l == null && abstractC23659p.m30029v(viewM2132l)) {
                                    boolean z14 = z13;
                                    i23 = i11;
                                    View viewM2125b = c1226u2.m2125b(c1226u.m2128h(i22));
                                    if (viewM2125b == null || !abstractC23659p.m30029v(viewM2125b)) {
                                        z12 = z14;
                                    } else {
                                        C23665v c23665v6 = (C23665v) c1199a.get(viewM2132l);
                                        C23665v c23665v7 = (C23665v) c1199a2.get(viewM2125b);
                                        if (c23665v6 == null || c23665v7 == null) {
                                            z12 = z14;
                                        } else {
                                            z12 = z14;
                                            abstractC23659p.f79111x.add(c23665v6);
                                            abstractC23659p.f79112y.add(c23665v7);
                                            c1199a.remove(viewM2132l);
                                            c1199a2.remove(viewM2125b);
                                        }
                                    }
                                } else {
                                    z12 = z13;
                                    i23 = i11;
                                }
                                i22++;
                                i11 = i23;
                                z13 = z12;
                            }
                        }
                        z11 = z13;
                        i17 = i11;
                    } else {
                        z11 = z13;
                        i17 = i11;
                        sparseArray = c23666w.f79146b;
                        SparseArray<View> sparseArray2 = c23666w2.f79146b;
                        size = sparseArray.size();
                        for (i21 = 0; i21 < size; i21++) {
                            viewValueAt = sparseArray.valueAt(i21);
                            if (viewValueAt == null && abstractC23659p.m30029v(viewValueAt) && (view4 = sparseArray2.get(sparseArray.keyAt(i21))) != null && abstractC23659p.m30029v(view4)) {
                                C23665v c23665v8 = (C23665v) c1199a.get(viewValueAt);
                                C23665v c23665v9 = (C23665v) c1199a2.get(view4);
                                if (c23665v8 != null && c23665v9 != null) {
                                    abstractC23659p.f79111x.add(c23665v8);
                                    abstractC23659p.f79112y.add(c23665v9);
                                    c1199a.remove(viewValueAt);
                                    c1199a2.remove(view4);
                                }
                            }
                        }
                    }
                    i11 = i17 + 1;
                    z13 = z11;
                    i10 = 0;
                }
                z10 = z13;
                for (i12 = 0; i12 < c1199a.f3600c; i12++) {
                    c23665v2 = (C23665v) c1199a.m2099l(i12);
                    if (abstractC23659p.m30029v(c23665v2.f79143b)) {
                        abstractC23659p.f79111x.add(c23665v2);
                        abstractC23659p.f79112y.add(null);
                    }
                }
                for (i13 = 0; i13 < c1199a2.f3600c; i13++) {
                    c23665v = (C23665v) c1199a2.m2099l(i13);
                    if (abstractC23659p.m30029v(c23665v.f79143b)) {
                        abstractC23659p.f79112y.add(c23665v);
                        abstractC23659p.f79111x.add(null);
                    }
                }
                c1199aM30006q = AbstractC23659p.m30006q();
                int i24 = c1199aM30006q.f3600c;
                WindowId windowId = viewGroup2.getWindowId();
                arrayList2 = new ArrayList();
                i14 = i24 - 1;
                while (i14 >= 0) {
                    animatorM2095h = c1199aM30006q.m2095h(i14);
                    if (animatorM2095h == null && (bVar = c1199aM30006q.get(animatorM2095h)) != null && (view = bVar.f79113a) != null && windowId.equals(bVar.f79116d)) {
                        boolean z15 = z10;
                        C23665v c23665vM30028s = abstractC23659p.m30028s(view, z15);
                        C23665v c23665vM30026o = abstractC23659p.m30026o(view, z15);
                        if (c23665vM30028s == null && c23665vM30026o == null) {
                            c23665vM30026o = abstractC23659p.f79108j.f79145a.get(view);
                        }
                        if (c23665vM30028s != null || c23665vM30026o != null) {
                            C23665v c23665v10 = bVar.f79115c;
                            AbstractC23659p abstractC23659p3 = bVar.f79117e;
                            if (abstractC23659p3.mo29990t(c23665v10, c23665vM30026o)) {
                                abstractC23659p3.m30027p().getClass();
                                if (animatorM2095h.isRunning() || animatorM2095h.isStarted()) {
                                    animatorM2095h.cancel();
                                } else {
                                    c1199aM30006q.mo2097j(i14);
                                }
                            }
                        }
                    }
                    i14--;
                    z10 = true;
                }
                for (i15 = 0; i15 < arrayList2.size(); i15++) {
                    abstractC23659p2 = (AbstractC23659p) arrayList2.get(i15);
                    abstractC23659p2.m30030w(abstractC23659p2, AbstractC23659p.e.f79121O);
                    if (!abstractC23659p2.f79094U) {
                        abstractC23659p2.f79094U = true;
                        abstractC23659p2.m30030w(abstractC23659p2, AbstractC23659p.e.f79120N);
                    }
                }
                abstractC23659p.mo30024m(viewGroup2, abstractC23659p.f79107h, abstractC23659p.f79108j, abstractC23659p.f79111x, abstractC23659p.f79112y);
                abstractC23659p.mo30008B();
                return true;
            }
            arrayList4 = new ArrayList<>();
            c1199aM30037b.put(viewGroup2, arrayList4);
            abstractC23659p = this.f79130a;
            arrayList4.add(abstractC23659p);
            abstractC23659p.m30017a(new C26275a(c1199aM30037b));
            i10 = 0;
            abstractC23659p.m30021i(viewGroup2, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC23659p) it.next()).mo30007A(viewGroup2);
                }
            }
            abstractC23659p.f79111x = new ArrayList<>();
            abstractC23659p.f79112y = new ArrayList<>();
            c23666w = abstractC23659p.f79107h;
            c23666w2 = abstractC23659p.f79108j;
            c1199a = new C1199a(c23666w.f79145a);
            c1199a2 = new C1199a(c23666w2.f79145a);
            i11 = 0;
            while (true) {
                iArr = abstractC23659p.f79110l;
                if (i11 < iArr.length) {
                    break;
                    break;
                }
                i16 = iArr[i11];
                if (i16 != z13) {
                    z11 = z13;
                    i17 = i11;
                    while (i18 >= 0) {
                        view2 = (View) c1199a.m2095h(i18);
                        if (view2 == null) {
                        }
                    }
                } else if (i16 != 2) {
                    z11 = z13;
                    i17 = i11;
                    c1199a3 = c23666w.f79148d;
                    C1199a<String, View> c1199a5 = c23666w2.f79148d;
                    i19 = c1199a3.f3600c;
                    while (i20 < i19) {
                        viewM2099l = c1199a3.m2099l(i20);
                        if (viewM2099l == null) {
                        }
                    }
                } else if (i16 != 3) {
                    if (i16 == 4) {
                        c1226u = c23666w.f79147c;
                        C1226u<View> c1226u3 = c23666w2.f79147c;
                        iM2131k = c1226u.m2131k();
                        i22 = i10;
                        while (i22 < iM2131k) {
                            viewM2132l = c1226u.m2132l(i22);
                            if (viewM2132l == null) {
                                z12 = z13;
                                i23 = i11;
                            } else {
                                z12 = z13;
                                i23 = i11;
                            }
                            i22++;
                            i11 = i23;
                            z13 = z12;
                        }
                    }
                    z11 = z13;
                    i17 = i11;
                } else {
                    z11 = z13;
                    i17 = i11;
                    sparseArray = c23666w.f79146b;
                    SparseArray<View> sparseArray3 = c23666w2.f79146b;
                    size = sparseArray.size();
                    while (i21 < size) {
                        viewValueAt = sparseArray.valueAt(i21);
                        if (viewValueAt == null) {
                        }
                    }
                }
                i11 = i17 + 1;
                z13 = z11;
                i10 = 0;
            }
            z10 = z13;
            while (i12 < c1199a.f3600c) {
                c23665v2 = (C23665v) c1199a.m2099l(i12);
                if (abstractC23659p.m30029v(c23665v2.f79143b)) {
                    abstractC23659p.f79111x.add(c23665v2);
                    abstractC23659p.f79112y.add(null);
                }
            }
            while (i13 < c1199a2.f3600c) {
                c23665v = (C23665v) c1199a2.m2099l(i13);
                if (abstractC23659p.m30029v(c23665v.f79143b)) {
                    abstractC23659p.f79112y.add(c23665v);
                    abstractC23659p.f79111x.add(null);
                }
            }
            c1199aM30006q = AbstractC23659p.m30006q();
            int i25 = c1199aM30006q.f3600c;
            WindowId windowId2 = viewGroup2.getWindowId();
            arrayList2 = new ArrayList();
            i14 = i25 - 1;
            while (i14 >= 0) {
                animatorM2095h = c1199aM30006q.m2095h(i14);
                if (animatorM2095h == null) {
                }
                i14--;
                z10 = true;
            }
            while (i15 < arrayList2.size()) {
                abstractC23659p2 = (AbstractC23659p) arrayList2.get(i15);
                abstractC23659p2.m30030w(abstractC23659p2, AbstractC23659p.e.f79121O);
                if (!abstractC23659p2.f79094U) {
                    abstractC23659p2.f79094U = true;
                    abstractC23659p2.m30030w(abstractC23659p2, AbstractC23659p.e.f79120N);
                }
            }
            abstractC23659p.mo30024m(viewGroup2, abstractC23659p.f79107h, abstractC23659p.f79108j, abstractC23659p.f79111x, abstractC23659p.f79112y);
            abstractC23659p.mo30008B();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f79131b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList = C23663t.f79129c;
            ViewGroup viewGroup2 = this.f79131b;
            arrayList.remove(viewGroup2);
            ArrayList<AbstractC23659p> arrayList2 = C23663t.m30037b().get(viewGroup2);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator<AbstractC23659p> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().mo30007A(viewGroup2);
                }
            }
            this.f79130a.m30022j(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
