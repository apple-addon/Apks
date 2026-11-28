package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$collapseFromDraggingState$1", f = "VocalAttenuationControl.kt", l = {1150, 1196}, m = "invokeSuspend")
public final class H0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42343b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42344a;

        public a(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                r0 = this;
                r0.f42344a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42344a
                r1.resetPivot()
                return
        }
    }

    public H0(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.H0> r2) {
            r0 = this;
            r0.f42343b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.common.views.H0 r1 = new com.apple.android.music.common.views.H0
            com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42343b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.views.H0 r0 = (com.apple.android.music.common.views.H0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f42342a
            r2 = 1
            r3 = 2
            com.apple.android.music.common.views.VocalAttenuationControl r4 = r7.f42343b
            if (r1 == 0) goto L1f
            if (r1 == r2) goto L1b
            if (r1 != r3) goto L13
            p020ai.r.b(r8)
            goto Ld8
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
            if (r8 == 0) goto Ld8
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r8 = r4.f42513y
            androidx.lifecycle.C r1 = r4.getLifecycleOwner()
            r7.f42342a = r2
            java.lang.Object r8 = com.apple.android.music.common.views.G.h(r8, r1, r7)
            if (r8 != r0) goto L38
            goto Ld7
        L38:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Ld8
            r8 = 0
            r4.l = r8
            com.apple.android.music.common.views.VocalAttenuationControl.l(r4)
            android.content.res.Resources r1 = r4.getResources()
            float r5 = r4.f42498H
            r6 = 100
            float r6 = (float) r6
            float r5 = r5 * r6
            int r5 = p347qi.a.b(r5)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r6}
            r6 = 2132017752(0x7f140258, float:1.9673791E38)
            java.lang.String r1 = r1.getString(r6, r5)
            r4.setContentDescription(r1)
            r4.setAccessibilityLiveRegion(r8)
            com.apple.android.music.common.views.VocalAttenuationControl$c r1 = r4.getOnTouchStateListener()
            if (r1 == 0) goto L77
            com.apple.android.music.common.views.VocalAttenuationControl$d r5 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            com.apple.android.music.player.fragment.U r1 = (com.apple.android.music.player.fragment.U) r1
            r1.b(r5)
        L77:
            com.apple.android.music.common.views.VocalAttenuationControl$b r1 = r4.getOnStateTransitionListener()
            if (r1 == 0) goto L86
            com.apple.android.music.common.views.VocalAttenuationControl$d r5 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.common.views.VocalAttenuationControl$d r6 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            com.apple.android.music.player.fragment.V r1 = (com.apple.android.music.player.fragment.V) r1
            r1.b(r5, r6)
        L86:
            q8.eg r1 = r4.f42506e
            com.apple.android.music.common.views.MaskingView r5 = r1.f72273a0
            r5.setActivated(r8)
            android.widget.ImageView r1 = r1.f72272Z
            r1.setActivated(r8)
            java.util.ArrayList r8 = com.apple.android.music.common.views.VocalAttenuationControl.i(r4)
            boolean r1 = r8.isEmpty()
            if (r1 != 0) goto Laf
            android.animation.AnimatorSet r1 = new android.animation.AnimatorSet
            r1.<init>()
            r1.playTogether(r8)
            com.apple.android.music.common.views.H0$a r8 = new com.apple.android.music.common.views.H0$a
            r8.<init>(r4)
            r1.addListener(r8)
            r1.start()
        Laf:
            android.content.Context r8 = r4.getContext()
            android.content.res.Resources r8 = r8.getResources()
            r1 = 2131165745(0x7f070231, float:1.7945716E38)
            float r8 = r8.getDimension(r1)
            float r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42488b0
            java.util.ArrayList r8 = com.apple.android.music.common.views.VocalAttenuationControl.f(r4, r8, r1)
            android.animation.AnimatorSet r1 = new android.animation.AnimatorSet
            r1.<init>()
            r1.playTogether(r8)
            r1.start()
            r7.f42342a = r3
            java.lang.Object r7 = com.apple.android.music.common.views.G.b(r1, r2, r7)
            if (r7 != r0) goto Ld8
        Ld7:
            return r0
        Ld8:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
