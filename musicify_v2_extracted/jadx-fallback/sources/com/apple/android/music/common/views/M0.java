package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOffFromDraggingState$1", f = "VocalAttenuationControl.kt", l = {532, 597}, m = "invokeSuspend")
public final class M0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42378b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42379a;

        public a(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                r0 = this;
                r0.f42379a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42379a
                r1.resetPivot()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42380a;

        public b(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                r0 = this;
                r0.f42380a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42380a
                q8.eg r1 = r1.f42506e
                com.apple.android.music.common.views.MaskingView r1 = r1.f72273a0
                r2 = 4
                r1.setVisibility(r2)
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42380a
                q8.eg r1 = r1.f42506e
                android.widget.ImageView r1 = r1.f72272Z
                r2 = 0
                r1.setVisibility(r2)
                return
        }
    }

    public M0(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.M0> r2) {
            r0 = this;
            r0.f42378b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.common.views.M0 r1 = new com.apple.android.music.common.views.M0
            com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42378b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.views.M0 r0 = (com.apple.android.music.common.views.M0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f42377a
            r2 = 1
            r3 = 2
            com.apple.android.music.common.views.VocalAttenuationControl r4 = r7.f42378b
            if (r1 == 0) goto L1f
            if (r1 == r2) goto L1b
            if (r1 != r3) goto L13
            p020ai.r.b(r8)
            goto Le3
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            p020ai.r.b(r8)
            goto L38
        L1f:
            p020ai.r.b(r8)
            int r8 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            boolean r8 = r4.l
            if (r8 == 0) goto Le3
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r8 = r4.f42513y
            androidx.lifecycle.C r1 = r4.getLifecycleOwner()
            r7.f42377a = r2
            java.lang.Object r8 = com.apple.android.music.common.views.G.h(r8, r1, r7)
            if (r8 != r0) goto L38
            goto Le2
        L38:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Le3
            r8 = 0
            r4.l = r8
            com.apple.android.music.common.views.VocalAttenuationControl.l(r4)
            android.content.res.Resources r1 = r4.getResources()
            r5 = 2132017750(0x7f140256, float:1.9673787E38)
            java.lang.String r1 = r1.getString(r5)
            r4.setContentDescription(r1)
            r4.setAccessibilityLiveRegion(r8)
            com.apple.android.music.common.views.VocalAttenuationControl$c r1 = r4.getOnTouchStateListener()
            if (r1 == 0) goto L64
            com.apple.android.music.common.views.VocalAttenuationControl$d r5 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            com.apple.android.music.player.fragment.U r1 = (com.apple.android.music.player.fragment.U) r1
            r1.b(r5)
        L64:
            com.apple.android.music.common.views.VocalAttenuationControl$c r1 = r4.getOnTouchStateListener()
            if (r1 == 0) goto L71
            com.apple.android.music.common.views.VocalAttenuationControl$d r5 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.player.fragment.U r1 = (com.apple.android.music.player.fragment.U) r1
            r1.a(r5)
        L71:
            com.apple.android.music.common.views.VocalAttenuationControl$b r1 = r4.getOnStateTransitionListener()
            if (r1 == 0) goto L80
            com.apple.android.music.common.views.VocalAttenuationControl$d r5 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.common.views.VocalAttenuationControl$d r6 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            com.apple.android.music.player.fragment.V r1 = (com.apple.android.music.player.fragment.V) r1
            r1.b(r5, r6)
        L80:
            q8.eg r1 = r4.f42506e
            com.apple.android.music.common.views.MaskingView r5 = r1.f72273a0
            r5.setActivated(r8)
            android.widget.ImageView r1 = r1.f72272Z
            r1.setActivated(r8)
            Nj.r0 r1 = r4.f42501Q
            if (r1 == 0) goto L95
            java.lang.String r5 = "Transitioning to OFF state; cancel the previous auto-off task"
            J3.I.a(r1, r5)
        L95:
            r1 = 0
            r4.f42501Q = r1
            java.util.ArrayList r1 = com.apple.android.music.common.views.VocalAttenuationControl.i(r4)
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto Lb5
            android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
            r5.<init>()
            r5.playTogether(r1)
            com.apple.android.music.common.views.M0$a r1 = new com.apple.android.music.common.views.M0$a
            r1.<init>(r4)
            r5.addListener(r1)
            r5.start()
        Lb5:
            int r1 = r4.f42509h
            float r1 = (float) r1
            float r5 = com.apple.android.music.common.views.VocalAttenuationControl.f42487a0
            java.util.ArrayList r1 = com.apple.android.music.common.views.VocalAttenuationControl.f(r4, r1, r5)
            java.util.List r8 = com.apple.android.music.common.views.VocalAttenuationControl.g(r4, r8)
            java.util.Collection r8 = (java.util.Collection) r8
            r1.addAll(r8)
            android.animation.AnimatorSet r8 = new android.animation.AnimatorSet
            r8.<init>()
            r8.playTogether(r1)
            com.apple.android.music.common.views.M0$b r1 = new com.apple.android.music.common.views.M0$b
            r1.<init>(r4)
            r8.addListener(r1)
            r8.start()
            r7.f42377a = r3
            java.lang.Object r7 = com.apple.android.music.common.views.G.b(r8, r2, r7)
            if (r7 != r0) goto Le3
        Le2:
            return r0
        Le3:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
