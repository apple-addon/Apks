package p433v5;

import F.C1093a;
import F.C1112u;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6335b f77370a = new C6335b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<WeakReference<C1093a<ViewGroup, ArrayList<p>>>> f77371b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList<ViewGroup> f77372c = new ArrayList<>();

    public static void a(ViewGroup viewGroup, p pVar) {
        ArrayList<ViewGroup> arrayList = f77372c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (pVar == null) {
            pVar = f77370a;
        }
        p pVarClone = pVar.clone();
        ArrayList<p> arrayList2 = b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<p> it = arrayList2.iterator();
            while (it.hasNext()) {
                it.next().x(viewGroup);
            }
        }
        pVarClone.i(viewGroup, true);
        if (((o) viewGroup.getTag(R.id.transition_current_scene)) != null) {
            throw null;
        }
        viewGroup.setTag(R.id.transition_current_scene, null);
        a aVar = new a();
        aVar.f77373a = pVarClone;
        aVar.f77374b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    public static C1093a<ViewGroup, ArrayList<p>> b() {
        C1093a<ViewGroup, ArrayList<p>> c1093a;
        ThreadLocal<WeakReference<C1093a<ViewGroup, ArrayList<p>>>> threadLocal = f77371b;
        WeakReference<C1093a<ViewGroup, ArrayList<p>>> weakReference = threadLocal.get();
        if (weakReference != null && (c1093a = weakReference.get()) != null) {
            return c1093a;
        }
        C1093a<ViewGroup, ArrayList<p>> c1093a2 = new C1093a<>();
        threadLocal.set(new WeakReference<>(c1093a2));
        return c1093a2;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f77373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ViewGroup f77374b;

        /* JADX INFO: renamed from: v5.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0852a extends s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C1093a f77375a;

            public C0852a(C1093a c1093a) {
                this.f77375a = c1093a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // v5.p.d
            public final void e(p pVar) {
                ((ArrayList) this.f77375a.get(a.this.f77374b)).remove(pVar);
                pVar.y(this);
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
            p pVar;
            int i10;
            w wVar;
            w wVar2;
            C1093a c1093a;
            C1093a c1093a2;
            int i11;
            int[] iArr;
            boolean z10;
            int i12;
            int i13;
            C1093a<Animator, p.b> c1093aQ;
            ArrayList arrayList2;
            int i14;
            int i15;
            p pVar2;
            Animator animatorH;
            p.b bVar;
            View view;
            v vVar;
            v vVar2;
            int i16;
            boolean z11;
            int i17;
            int i18;
            View view2;
            v vVar3;
            C1093a<String, View> c1093a3;
            int i19;
            int i20;
            View viewL;
            View view3;
            SparseArray<View> sparseArray;
            int size;
            int i21;
            View viewValueAt;
            View view4;
            C1112u<View> c1112u;
            int iK;
            int i22;
            View viewL2;
            boolean z12;
            int i23;
            Iterator it;
            ViewGroup viewGroup = this.f77374b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList3 = t.f77372c;
            ViewGroup viewGroup2 = this.f77374b;
            boolean z13 = true;
            if (!arrayList3.remove(viewGroup2)) {
                return true;
            }
            C1093a<ViewGroup, ArrayList<p>> c1093aB = t.b();
            ArrayList<p> arrayList4 = c1093aB.get(viewGroup2);
            if (arrayList4 != null) {
                arrayList = arrayList4.size() > 0 ? new ArrayList(arrayList4) : null;
                pVar = this.f77373a;
                arrayList4.add(pVar);
                pVar.a(new C0852a(c1093aB));
                i10 = 0;
                pVar.i(viewGroup2, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((p) it.next()).A(viewGroup2);
                    }
                }
                pVar.f77354x = new ArrayList<>();
                pVar.f77355y = new ArrayList<>();
                wVar = pVar.f77351h;
                wVar2 = pVar.f77352j;
                c1093a = new C1093a(wVar.f77388a);
                c1093a2 = new C1093a(wVar2.f77388a);
                i11 = 0;
                while (true) {
                    iArr = pVar.l;
                    if (i11 < iArr.length) {
                        break;
                    }
                    i16 = iArr[i11];
                    if (i16 != z13) {
                        z11 = z13;
                        i17 = i11;
                        for (i18 = c1093a.f3590c - 1; i18 >= 0; i18--) {
                            view2 = (View) c1093a.h(i18);
                            if (view2 == null && pVar.v(view2) && (vVar3 = (v) c1093a2.remove(view2)) != null && pVar.v(vVar3.f77386b)) {
                                pVar.f77354x.add((v) c1093a.j(i18));
                                pVar.f77355y.add(vVar3);
                            }
                        }
                    } else if (i16 != 2) {
                        z11 = z13;
                        i17 = i11;
                        c1093a3 = wVar.f77391d;
                        C1093a<String, View> c1093a4 = wVar2.f77391d;
                        i19 = c1093a3.f3590c;
                        for (i20 = 0; i20 < i19; i20++) {
                            viewL = c1093a3.l(i20);
                            if (viewL == null && pVar.v(viewL) && (view3 = c1093a4.get(c1093a3.h(i20))) != null && pVar.v(view3)) {
                                v vVar4 = (v) c1093a.get(viewL);
                                v vVar5 = (v) c1093a2.get(view3);
                                if (vVar4 != null && vVar5 != null) {
                                    pVar.f77354x.add(vVar4);
                                    pVar.f77355y.add(vVar5);
                                    c1093a.remove(viewL);
                                    c1093a2.remove(view3);
                                }
                            }
                        }
                    } else if (i16 != 3) {
                        if (i16 == 4) {
                            c1112u = wVar.f77390c;
                            C1112u<View> c1112u2 = wVar2.f77390c;
                            iK = c1112u.k();
                            i22 = i10;
                            while (i22 < iK) {
                                viewL2 = c1112u.l(i22);
                                if (viewL2 == null && pVar.v(viewL2)) {
                                    boolean z14 = z13;
                                    i23 = i11;
                                    View viewB = c1112u2.b(c1112u.h(i22));
                                    if (viewB == null || !pVar.v(viewB)) {
                                        z12 = z14;
                                    } else {
                                        v vVar6 = (v) c1093a.get(viewL2);
                                        v vVar7 = (v) c1093a2.get(viewB);
                                        if (vVar6 == null || vVar7 == null) {
                                            z12 = z14;
                                        } else {
                                            z12 = z14;
                                            pVar.f77354x.add(vVar6);
                                            pVar.f77355y.add(vVar7);
                                            c1093a.remove(viewL2);
                                            c1093a2.remove(viewB);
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
                        sparseArray = wVar.f77389b;
                        SparseArray<View> sparseArray2 = wVar2.f77389b;
                        size = sparseArray.size();
                        for (i21 = 0; i21 < size; i21++) {
                            viewValueAt = sparseArray.valueAt(i21);
                            if (viewValueAt == null && pVar.v(viewValueAt) && (view4 = sparseArray2.get(sparseArray.keyAt(i21))) != null && pVar.v(view4)) {
                                v vVar8 = (v) c1093a.get(viewValueAt);
                                v vVar9 = (v) c1093a2.get(view4);
                                if (vVar8 != null && vVar9 != null) {
                                    pVar.f77354x.add(vVar8);
                                    pVar.f77355y.add(vVar9);
                                    c1093a.remove(viewValueAt);
                                    c1093a2.remove(view4);
                                }
                            }
                        }
                    }
                    i11 = i17 + 1;
                    z13 = z11;
                    i10 = 0;
                }
                z10 = z13;
                for (i12 = 0; i12 < c1093a.f3590c; i12++) {
                    vVar2 = (v) c1093a.l(i12);
                    if (pVar.v(vVar2.f77386b)) {
                        pVar.f77354x.add(vVar2);
                        pVar.f77355y.add(null);
                    }
                }
                for (i13 = 0; i13 < c1093a2.f3590c; i13++) {
                    vVar = (v) c1093a2.l(i13);
                    if (pVar.v(vVar.f77386b)) {
                        pVar.f77355y.add(vVar);
                        pVar.f77354x.add(null);
                    }
                }
                c1093aQ = p.q();
                int i24 = c1093aQ.f3590c;
                WindowId windowId = viewGroup2.getWindowId();
                arrayList2 = new ArrayList();
                i14 = i24 - 1;
                while (i14 >= 0) {
                    animatorH = c1093aQ.h(i14);
                    if (animatorH == null && (bVar = c1093aQ.get(animatorH)) != null && (view = bVar.f77356a) != null && windowId.equals(bVar.f77359d)) {
                        boolean z15 = z10;
                        v vVarS = pVar.s(view, z15);
                        v vVarO = pVar.o(view, z15);
                        if (vVarS == null && vVarO == null) {
                            vVarO = pVar.f77352j.f77388a.get(view);
                        }
                        if (vVarS != null || vVarO != null) {
                            v vVar10 = bVar.f77358c;
                            p pVar3 = bVar.f77360e;
                            if (pVar3.t(vVar10, vVarO)) {
                                pVar3.p().getClass();
                                if (animatorH.isRunning() || animatorH.isStarted()) {
                                    animatorH.cancel();
                                } else {
                                    c1093aQ.j(i14);
                                }
                            }
                        }
                    }
                    i14--;
                    z10 = true;
                }
                for (i15 = 0; i15 < arrayList2.size(); i15++) {
                    pVar2 = (p) arrayList2.get(i15);
                    pVar2.w(pVar2, p.e.f77364O);
                    if (!pVar2.f77338U) {
                        pVar2.f77338U = true;
                        pVar2.w(pVar2, p.e.f77363N);
                    }
                }
                pVar.m(viewGroup2, pVar.f77351h, pVar.f77352j, pVar.f77354x, pVar.f77355y);
                pVar.B();
                return true;
            }
            arrayList4 = new ArrayList<>();
            c1093aB.put(viewGroup2, arrayList4);
            pVar = this.f77373a;
            arrayList4.add(pVar);
            pVar.a(new C0852a(c1093aB));
            i10 = 0;
            pVar.i(viewGroup2, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((p) it.next()).A(viewGroup2);
                }
            }
            pVar.f77354x = new ArrayList<>();
            pVar.f77355y = new ArrayList<>();
            wVar = pVar.f77351h;
            wVar2 = pVar.f77352j;
            c1093a = new C1093a(wVar.f77388a);
            c1093a2 = new C1093a(wVar2.f77388a);
            i11 = 0;
            while (true) {
                iArr = pVar.l;
                if (i11 < iArr.length) {
                    break;
                    break;
                }
                i16 = iArr[i11];
                if (i16 != z13) {
                    z11 = z13;
                    i17 = i11;
                    while (i18 >= 0) {
                        view2 = (View) c1093a.h(i18);
                        if (view2 == null) {
                        }
                    }
                } else if (i16 != 2) {
                    z11 = z13;
                    i17 = i11;
                    c1093a3 = wVar.f77391d;
                    C1093a<String, View> c1093a5 = wVar2.f77391d;
                    i19 = c1093a3.f3590c;
                    while (i20 < i19) {
                        viewL = c1093a3.l(i20);
                        if (viewL == null) {
                        }
                    }
                } else if (i16 != 3) {
                    if (i16 == 4) {
                        c1112u = wVar.f77390c;
                        C1112u<View> c1112u3 = wVar2.f77390c;
                        iK = c1112u.k();
                        i22 = i10;
                        while (i22 < iK) {
                            viewL2 = c1112u.l(i22);
                            if (viewL2 == null) {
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
                    sparseArray = wVar.f77389b;
                    SparseArray<View> sparseArray3 = wVar2.f77389b;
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
            while (i12 < c1093a.f3590c) {
                vVar2 = (v) c1093a.l(i12);
                if (pVar.v(vVar2.f77386b)) {
                    pVar.f77354x.add(vVar2);
                    pVar.f77355y.add(null);
                }
            }
            while (i13 < c1093a2.f3590c) {
                vVar = (v) c1093a2.l(i13);
                if (pVar.v(vVar.f77386b)) {
                    pVar.f77355y.add(vVar);
                    pVar.f77354x.add(null);
                }
            }
            c1093aQ = p.q();
            int i25 = c1093aQ.f3590c;
            WindowId windowId2 = viewGroup2.getWindowId();
            arrayList2 = new ArrayList();
            i14 = i25 - 1;
            while (i14 >= 0) {
                animatorH = c1093aQ.h(i14);
                if (animatorH == null) {
                }
                i14--;
                z10 = true;
            }
            while (i15 < arrayList2.size()) {
                pVar2 = (p) arrayList2.get(i15);
                pVar2.w(pVar2, p.e.f77364O);
                if (!pVar2.f77338U) {
                    pVar2.f77338U = true;
                    pVar2.w(pVar2, p.e.f77363N);
                }
            }
            pVar.m(viewGroup2, pVar.f77351h, pVar.f77352j, pVar.f77354x, pVar.f77355y);
            pVar.B();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f77374b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            ArrayList<ViewGroup> arrayList = t.f77372c;
            ViewGroup viewGroup2 = this.f77374b;
            arrayList.remove(viewGroup2);
            ArrayList<p> arrayList2 = t.b().get(viewGroup2);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator<p> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().A(viewGroup2);
                }
            }
            this.f77373a.j(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
