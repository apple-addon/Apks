package com.apple.android.music.common.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOffFromDraggingState$1", f = "VocalAttenuationControl.kt", l = {532, 597}, m = "invokeSuspend")
public final class M0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VocalAttenuationControl f42378b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ VocalAttenuationControl f42379a;

        public a(VocalAttenuationControl vocalAttenuationControl) {
            this.f42379a = vocalAttenuationControl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f42379a.resetPivot();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ VocalAttenuationControl f42380a;

        public b(VocalAttenuationControl vocalAttenuationControl) {
            this.f42380a = vocalAttenuationControl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f42380a.f42506e.f72273a0.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f42380a.f42506e.f72272Z.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(VocalAttenuationControl vocalAttenuationControl, Continuation<? super M0> continuation) {
        super(2, continuation);
        this.f42378b = vocalAttenuationControl;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M0(this.f42378b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((M0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e0, code lost:
    
        if (com.apple.android.music.common.views.G.b(r8, true, r7) == r0) goto L34;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.views.M0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
