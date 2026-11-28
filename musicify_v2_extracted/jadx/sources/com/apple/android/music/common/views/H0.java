package com.apple.android.music.common.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$collapseFromDraggingState$1", f = "VocalAttenuationControl.kt", l = {1150, 1196}, m = "invokeSuspend")
public final class H0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VocalAttenuationControl f42343b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ VocalAttenuationControl f42344a;

        public a(VocalAttenuationControl vocalAttenuationControl) {
            this.f42344a = vocalAttenuationControl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f42344a.resetPivot();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(VocalAttenuationControl vocalAttenuationControl, Continuation<? super H0> continuation) {
        super(2, continuation);
        this.f42343b = vocalAttenuationControl;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H0(this.f42343b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((H0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d5, code lost:
    
        if (com.apple.android.music.common.views.G.b(r1, true, r7) == r0) goto L28;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.views.H0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
