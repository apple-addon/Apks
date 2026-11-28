package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {
    public static final java.lang.Object a(J4.C1483x r2, p150gi.i r3) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            com.apple.android.music.common.views.h r3 = new com.apple.android.music.common.views.h
            r3.<init>(r2, r0)
            com.apple.android.music.common.views.g r2 = new com.apple.android.music.common.views.g
            r2.<init>(r3, r0)
            com.apple.android.music.common.views.f r1 = new com.apple.android.music.common.views.f
            r1.<init>(r3, r2)
            r0.u(r1)
            com.apple.android.music.player.C3890e.E(r3)
            com.apple.android.music.player.C3890e.F(r2)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static final java.lang.Object b(android.animation.Animator r2, boolean r3, p150gi.i r4) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            com.apple.android.music.common.views.l r4 = new com.apple.android.music.common.views.l
            r4.<init>(r2, r3)
            r0.u(r4)
            com.apple.android.music.common.views.m r3 = new com.apple.android.music.common.views.m
            r3.<init>(r0)
            r2.addListener(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L26
            return r2
        L26:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static final java.lang.Object c(androidx.recyclerview.widget.RecyclerView.f r6, long r7, p150gi.i r9) {
            com.apple.android.music.common.views.c r2 = new com.apple.android.music.common.views.c
            r2.<init>(r6, r7)
            java.lang.Integer r0 = new java.lang.Integer
            r1 = 0
            r0.<init>(r1)
            int r1 = r6.d()
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r1)
            java.lang.Object r0 = r2.invoke(r0, r3)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 < 0) goto L26
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r0)
            return r6
        L26:
            Nj.l r5 = new Nj.l
            kotlin.coroutines.Continuation r9 = com.apple.android.music.library3.W.c(r9)
            r0 = 1
            r5.<init>(r0, r9)
            r5.s()
            com.apple.android.music.common.views.o r0 = new com.apple.android.music.common.views.o
            r1 = r6
            r3 = r7
            r0.<init>(r1, r2, r3, r5)
            com.apple.android.music.common.views.n r6 = new com.apple.android.music.common.views.n
            r6.<init>(r1, r0)
            r5.u(r6)
            r1.t(r0)
            java.lang.Object r6 = r5.r()
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            return r6
    }

    public static final java.lang.Object d(com.apple.android.music.common.fragment.MusicContentFragment r2, p150gi.i r3) {
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r2 = r2.f41444c
            if (r2 == 0) goto Lc
            int r2 = r2.f54409n0
            r0 = 3
            if (r2 != r0) goto Lc
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lc:
            Nj.l r2 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r0 = 1
            r2.<init>(r0, r3)
            r2.s()
            com.apple.android.music.common.views.u r3 = new com.apple.android.music.common.views.u
            r3.<init>(r2)
            lh.b r0 = p248lh.b.b()
            r1 = 0
            r0.j(r1, r3, r1)
            com.apple.android.music.common.views.t r0 = new com.apple.android.music.common.views.t
            r0.<init>(r3)
            r2.u(r0)
            java.lang.Object r2 = r2.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L37
            return r2
        L37:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static final java.lang.Object e(androidx.databinding.ViewDataBinding r3, p150gi.i r4) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            com.apple.android.music.common.views.y r4 = new com.apple.android.music.common.views.y
            r4.<init>(r3, r0)
            com.apple.android.music.common.views.x r1 = new com.apple.android.music.common.views.x
            r1.<init>(r3, r4)
            r0.u(r1)
            androidx.databinding.c<androidx.databinding.m, androidx.databinding.ViewDataBinding, java.lang.Void> r1 = r3.f30565e
            if (r1 != 0) goto L27
            androidx.databinding.c r1 = new androidx.databinding.c
            androidx.databinding.ViewDataBinding$c r2 = androidx.databinding.ViewDataBinding.f30557U
            r1.<init>(r2)
            r3.f30565e = r1
        L27:
            androidx.databinding.c<androidx.databinding.m, androidx.databinding.ViewDataBinding, java.lang.Void> r3 = r3.f30565e
            r3.a(r4)
            java.lang.Object r3 = r0.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L35
            return r3
        L35:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static final java.lang.Object f(java.lang.String r4, p308oi.a r5, p150gi.c r6) {
            boolean r0 = r6 instanceof com.apple.android.music.common.views.C3566z
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.common.views.z r0 = (com.apple.android.music.common.views.C3566z) r0
            int r1 = r0.f42684c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f42684c = r1
            goto L18
        L13:
            com.apple.android.music.common.views.z r0 = new com.apple.android.music.common.views.z
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f42683b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f42684c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L5c
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            r0.f42682a = r5
            r0.f42684c = r3
            Nj.l r6 = new Nj.l
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            r6.<init>(r3, r0)
            r6.s()
            com.apple.android.music.common.views.B r0 = new com.apple.android.music.common.views.B
            r0.<init>(r4, r6)
            com.apple.android.music.common.views.A r2 = new com.apple.android.music.common.views.A
            r2.<init>(r4, r0)
            r6.u(r2)
            com.apple.android.music.player.C3890e.F(r0)
            r5.invoke()     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r4 = r6.r()
            if (r4 != r1) goto L5c
            return r1
        L5c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L5f:
            r4 = move-exception
            com.apple.android.music.player.C3890e.H(r0)
            throw r4
    }

    public static final java.lang.Object g(androidx.lifecycle.H r2, androidx.lifecycle.C r3, p150gi.c r4) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$2$observer$1 r4 = new com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$2$observer$1
            r4.<init>(r2, r0)
            com.apple.android.music.common.views.D r1 = new com.apple.android.music.common.views.D
            r1.<init>(r2, r4)
            r0.u(r1)
            if (r3 == 0) goto L20
            r2.observe(r3, r4)
            goto L23
        L20:
            r2.observeForever(r4)
        L23:
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static final java.lang.Object h(androidx.lifecycle.MutableLiveData r3, androidx.lifecycle.C r4, p150gi.i r5) {
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            Nj.l r1 = new Nj.l
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.c(r5)
            r2 = 1
            r1.<init>(r2, r5)
            r1.s()
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$4$observer$1 r5 = new com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$4$observer$1
            r5.<init>(r0, r3, r1)
            com.apple.android.music.common.views.E r0 = new com.apple.android.music.common.views.E
            r2 = 0
            r0.<init>(r3, r2, r5)
            r1.u(r0)
            if (r4 == 0) goto L23
            r3.observe(r4, r5)
            goto L26
        L23:
            r3.observeForever(r5)
        L26:
            java.lang.Object r3 = r1.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r3
    }

    public static final java.lang.Object i(androidx.fragment.app.ComponentCallbacksC2867o r2, p150gi.i r3) {
            androidx.lifecycle.H r0 = r2.getViewLifecycleOwnerLiveData()
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            if (r0 != 0) goto L34
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1 r3 = new com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1
            r3.<init>(r2, r0)
            androidx.lifecycle.H r1 = r2.getViewLifecycleOwnerLiveData()
            r1.observe(r2, r3)
            com.apple.android.music.common.views.F r1 = new com.apple.android.music.common.views.F
            r1.<init>(r2, r3)
            r0.u(r1)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
        L34:
            return r0
    }
}
