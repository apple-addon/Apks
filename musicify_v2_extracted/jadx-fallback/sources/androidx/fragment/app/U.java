package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U extends androidx.fragment.app.Y {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.transition.Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.graphics.Rect f31006a;

        public a(android.graphics.Rect r1) {
                r0 = this;
                r0.f31006a = r1
                r0.<init>()
                return
        }

        @Override // android.transition.Transition.EpicenterCallback
        public final android.graphics.Rect onGetEpicenter(android.transition.Transition r1) {
                r0 = this;
                android.graphics.Rect r0 = r0.f31006a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.transition.Transition.TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f31007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f31008b;

        public b(android.view.View r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f31007a = r1
                r0.f31008b = r2
                return
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionCancel(android.transition.Transition r1) {
                r0 = this;
                return
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionEnd(android.transition.Transition r4) {
                r3 = this;
                r4.removeListener(r3)
                android.view.View r4 = r3.f31007a
                r0 = 8
                r4.setVisibility(r0)
                java.util.ArrayList r3 = r3.f31008b
                int r4 = r3.size()
                r0 = 0
                r1 = r0
            L12:
                if (r1 >= r4) goto L20
                java.lang.Object r2 = r3.get(r1)
                android.view.View r2 = (android.view.View) r2
                r2.setVisibility(r0)
                int r1 = r1 + 1
                goto L12
            L20:
                return
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionPause(android.transition.Transition r1) {
                r0 = this;
                return
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionResume(android.transition.Transition r1) {
                r0 = this;
                return
        }

        @Override // android.transition.Transition.TransitionListener
        public final void onTransitionStart(android.transition.Transition r1) {
                r0 = this;
                r1.removeListener(r0)
                r1.addListener(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.transition.Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.graphics.Rect f31009a;

        public c(android.graphics.Rect r1) {
                r0 = this;
                r0.f31009a = r1
                r0.<init>()
                return
        }

        @Override // android.transition.Transition.EpicenterCallback
        public final android.graphics.Rect onGetEpicenter(android.transition.Transition r1) {
                r0 = this;
                android.graphics.Rect r0 = r0.f31009a
                if (r0 == 0) goto Lc
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto Lb
                goto Lc
            Lb:
                return r0
            Lc:
                r0 = 0
                return r0
        }
    }

    public static boolean s(android.transition.Transition r1) {
            java.util.List r0 = r1.getTargetIds()
            boolean r0 = androidx.fragment.app.Y.h(r0)
            if (r0 == 0) goto L21
            java.util.List r0 = r1.getTargetNames()
            boolean r0 = androidx.fragment.app.Y.h(r0)
            if (r0 == 0) goto L21
            java.util.List r1 = r1.getTargetTypes()
            boolean r1 = androidx.fragment.app.Y.h(r1)
            if (r1 != 0) goto L1f
            goto L21
        L1f:
            r1 = 0
            return r1
        L21:
            r1 = 1
            return r1
    }

    @Override // androidx.fragment.app.Y
    public final void a(android.view.View r1, java.lang.Object r2) {
            r0 = this;
            android.transition.Transition r2 = (android.transition.Transition) r2
            r2.addTarget(r1)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void b(java.lang.Object r4, java.util.ArrayList<android.view.View> r5) {
            r3 = this;
            android.transition.Transition r4 = (android.transition.Transition) r4
            if (r4 != 0) goto L5
            goto L3e
        L5:
            boolean r0 = r4 instanceof android.transition.TransitionSet
            r1 = 0
            if (r0 == 0) goto L1c
            android.transition.TransitionSet r4 = (android.transition.TransitionSet) r4
            int r0 = r4.getTransitionCount()
        L10:
            if (r1 >= r0) goto L3e
            android.transition.Transition r2 = r4.getTransitionAt(r1)
            r3.b(r2, r5)
            int r1 = r1 + 1
            goto L10
        L1c:
            boolean r3 = s(r4)
            if (r3 != 0) goto L3e
            java.util.List r3 = r4.getTargets()
            boolean r3 = androidx.fragment.app.Y.h(r3)
            if (r3 == 0) goto L3e
            int r3 = r5.size()
        L30:
            if (r1 >= r3) goto L3e
            java.lang.Object r0 = r5.get(r1)
            android.view.View r0 = (android.view.View) r0
            r4.addTarget(r0)
            int r1 = r1 + 1
            goto L30
        L3e:
            return
    }

    @Override // androidx.fragment.app.Y
    public final void c(android.view.ViewGroup r1, java.lang.Object r2) {
            r0 = this;
            android.transition.Transition r2 = (android.transition.Transition) r2
            android.transition.TransitionManager.beginDelayedTransition(r1, r2)
            return
    }

    @Override // androidx.fragment.app.Y
    public final boolean e(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof android.transition.Transition
            return r0
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object f(java.lang.Object r1) {
            r0 = this;
            if (r1 == 0) goto L9
            android.transition.Transition r1 = (android.transition.Transition) r1
            android.transition.Transition r0 = r1.clone()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object i(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            android.transition.Transition r1 = (android.transition.Transition) r1
            android.transition.Transition r2 = (android.transition.Transition) r2
            android.transition.Transition r3 = (android.transition.Transition) r3
            if (r1 == 0) goto L1d
            if (r2 == 0) goto L1d
            android.transition.TransitionSet r0 = new android.transition.TransitionSet
            r0.<init>()
            android.transition.TransitionSet r0 = r0.addTransition(r1)
            android.transition.TransitionSet r0 = r0.addTransition(r2)
            r1 = 1
            android.transition.TransitionSet r1 = r0.setOrdering(r1)
            goto L25
        L1d:
            if (r1 == 0) goto L20
            goto L25
        L20:
            if (r2 == 0) goto L24
            r1 = r2
            goto L25
        L24:
            r1 = 0
        L25:
            if (r3 == 0) goto L35
            android.transition.TransitionSet r0 = new android.transition.TransitionSet
            r0.<init>()
            if (r1 == 0) goto L31
            r0.addTransition(r1)
        L31:
            r0.addTransition(r3)
            return r0
        L35:
            return r1
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object j(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            android.transition.TransitionSet r0 = new android.transition.TransitionSet
            r0.<init>()
            if (r1 == 0) goto Lc
            android.transition.Transition r1 = (android.transition.Transition) r1
            r0.addTransition(r1)
        Lc:
            android.transition.Transition r2 = (android.transition.Transition) r2
            r0.addTransition(r2)
            return r0
    }

    @Override // androidx.fragment.app.Y
    public final void k(java.lang.Object r1, android.view.View r2, java.util.ArrayList<android.view.View> r3) {
            r0 = this;
            android.transition.Transition r1 = (android.transition.Transition) r1
            androidx.fragment.app.U$b r0 = new androidx.fragment.app.U$b
            r0.<init>(r2, r3)
            r1.addListener(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void l(java.lang.Object r7, java.lang.Object r8, java.util.ArrayList r9, java.lang.Object r10, java.util.ArrayList r11) {
            r6 = this;
            android.transition.Transition r7 = (android.transition.Transition) r7
            androidx.fragment.app.V r0 = new androidx.fragment.app.V
            r1 = r6
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r7.addListener(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void m(android.view.View r1, java.lang.Object r2) {
            r0 = this;
            if (r1 == 0) goto L14
            android.transition.Transition r2 = (android.transition.Transition) r2
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            androidx.fragment.app.Y.g(r0, r1)
            androidx.fragment.app.U$a r1 = new androidx.fragment.app.U$a
            r1.<init>(r0)
            r2.setEpicenterCallback(r1)
        L14:
            return
    }

    @Override // androidx.fragment.app.Y
    public final void n(java.lang.Object r1, android.graphics.Rect r2) {
            r0 = this;
            android.transition.Transition r1 = (android.transition.Transition) r1
            androidx.fragment.app.U$c r0 = new androidx.fragment.app.U$c
            r0.<init>(r2)
            r1.setEpicenterCallback(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void o(java.lang.Object r1, p352r2.d r2, C3.RunnableC0987e r3) {
            r0 = this;
            android.transition.Transition r1 = (android.transition.Transition) r1
            androidx.fragment.app.W r0 = new androidx.fragment.app.W
            r0.<init>(r3)
            r1.addListener(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void p(java.lang.Object r5, android.view.View r6, java.util.ArrayList<android.view.View> r7) {
            r4 = this;
            android.transition.TransitionSet r5 = (android.transition.TransitionSet) r5
            java.util.List r0 = r5.getTargets()
            r0.clear()
            int r1 = r7.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L1c
            java.lang.Object r3 = r7.get(r2)
            android.view.View r3 = (android.view.View) r3
            androidx.fragment.app.Y.d(r3, r0)
            int r2 = r2 + 1
            goto Le
        L1c:
            r0.add(r6)
            r7.add(r6)
            r4.b(r5, r7)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void q(java.lang.Object r2, java.util.ArrayList<android.view.View> r3, java.util.ArrayList<android.view.View> r4) {
            r1 = this;
            android.transition.TransitionSet r2 = (android.transition.TransitionSet) r2
            if (r2 == 0) goto L15
            java.util.List r0 = r2.getTargets()
            r0.clear()
            java.util.List r0 = r2.getTargets()
            r0.addAll(r4)
            r1.t(r2, r3, r4)
        L15:
            return
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object r(java.lang.Object r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            android.transition.TransitionSet r0 = new android.transition.TransitionSet
            r0.<init>()
            android.transition.Transition r1 = (android.transition.Transition) r1
            r0.addTransition(r1)
            return r0
    }

    public final void t(java.lang.Object r4, @android.annotation.SuppressLint({"UnknownNullness"}) java.util.ArrayList<android.view.View> r5, @android.annotation.SuppressLint({"UnknownNullness"}) java.util.ArrayList<android.view.View> r6) {
            r3 = this;
            android.transition.Transition r4 = (android.transition.Transition) r4
            boolean r0 = r4 instanceof android.transition.TransitionSet
            r1 = 0
            if (r0 == 0) goto L19
            android.transition.TransitionSet r4 = (android.transition.TransitionSet) r4
            int r0 = r4.getTransitionCount()
        Ld:
            if (r1 >= r0) goto L5f
            android.transition.Transition r2 = r4.getTransitionAt(r1)
            r3.t(r2, r5, r6)
            int r1 = r1 + 1
            goto Ld
        L19:
            boolean r3 = s(r4)
            if (r3 != 0) goto L5f
            java.util.List r3 = r4.getTargets()
            if (r3 == 0) goto L5f
            int r0 = r3.size()
            int r2 = r5.size()
            if (r0 != r2) goto L5f
            boolean r3 = r3.containsAll(r5)
            if (r3 == 0) goto L5f
            if (r6 != 0) goto L39
            r3 = r1
            goto L3d
        L39:
            int r3 = r6.size()
        L3d:
            if (r1 >= r3) goto L4b
            java.lang.Object r0 = r6.get(r1)
            android.view.View r0 = (android.view.View) r0
            r4.addTarget(r0)
            int r1 = r1 + 1
            goto L3d
        L4b:
            int r3 = r5.size()
            int r3 = r3 + (-1)
        L51:
            if (r3 < 0) goto L5f
            java.lang.Object r6 = r5.get(r3)
            android.view.View r6 = (android.view.View) r6
            r4.removeTarget(r6)
            int r3 = r3 + (-1)
            goto L51
        L5f:
            return
    }
}
