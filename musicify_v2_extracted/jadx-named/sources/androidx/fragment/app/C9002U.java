package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p047C3.RunnableC0520e;
import p843r2.C22903d;

/* JADX INFO: renamed from: androidx.fragment.app.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9002U extends AbstractC9006Y {

    /* JADX INFO: renamed from: androidx.fragment.app.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f31467a;

        public a(Rect rect) {
            this.f31467a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public final Rect onGetEpicenter(Transition transition) {
            return this.f31467a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.U$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f31470a;

        public c(Rect rect) {
            this.f31470a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public final Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f31470a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return rect;
        }
    }

    /* JADX INFO: renamed from: s */
    public static boolean m12274s(Transition transition) {
        return (AbstractC9006Y.m12293h(transition.getTargetIds()) && AbstractC9006Y.m12293h(transition.getTargetNames()) && AbstractC9006Y.m12293h(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: a */
    public final void mo12275a(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: b */
    public final void mo12276b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                mo12276b(transitionSet.getTransitionAt(i10), arrayList);
                i10++;
            }
            return;
        }
        if (m12274s(transition) || !AbstractC9006Y.m12293h(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            transition.addTarget(arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: c */
    public final void mo12277c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: e */
    public final boolean mo12278e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: f */
    public final Object mo12279f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: i */
    public final Object mo12280i(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: j */
    public final Object mo12281j(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        transitionSet.addTransition((Transition) obj2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: k */
    public final void mo12282k(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: l */
    public final void mo12283l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((Transition) obj).addListener(new C9003V(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: m */
    public final void mo12284m(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            AbstractC9006Y.m12292g(rect, view);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: n */
    public final void mo12285n(Object obj, Rect rect) {
        ((Transition) obj).setEpicenterCallback(new c(rect));
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: o */
    public final void mo12286o(Object obj, C22903d c22903d, RunnableC0520e runnableC0520e) {
        ((Transition) obj).addListener(new C9004W(runnableC0520e));
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: p */
    public final void mo12287p(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC9006Y.m12291d(arrayList.get(i10), targets);
        }
        targets.add(view);
        arrayList.add(view);
        mo12276b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: q */
    public final void mo12288q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m12290t(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC9006Y
    /* JADX INFO: renamed from: r */
    public final Object mo12289r(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: t */
    public final void m12290t(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                m12290t(transitionSet.getTransitionAt(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (m12274s(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i10 < size) {
            transition.addTarget(arrayList2.get(i10));
            i10++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget(arrayList.get(size2));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f31468a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f31469b;

        public b(View view, ArrayList arrayList) {
            this.f31468a = view;
            this.f31469b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f31468a.setVisibility(8);
            ArrayList arrayList = this.f31469b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) arrayList.get(i10)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionResume(Transition transition) {
        }
    }
}
