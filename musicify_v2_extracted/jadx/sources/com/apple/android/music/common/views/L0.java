package com.apple.android.music.common.views;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$expandToDraggingState$1", f = "VocalAttenuationControl.kt", l = {1117, 1134}, m = "invokeSuspend")
public final class L0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VocalAttenuationControl f42360b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(VocalAttenuationControl vocalAttenuationControl, Continuation continuation) {
        super(2, continuation);
        this.f42360b = vocalAttenuationControl;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new L0(this.f42360b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((L0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0187, code lost:
    
        if (com.apple.android.music.common.views.G.b(r3, true, r16) == r1) goto L19;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.views.L0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
