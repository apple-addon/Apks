package com.apple.android.music;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver$performAMSBootStrap$2", f = "AMApplicationObserver.kt", l = {BR.seeking, BR.shareCount}, m = "invokeSuspend")
public final class C3606i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43281a;

    public C3606i() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3606i(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3606i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f43281a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            goto L4a
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            p020ai.r.b(r5)
            goto L32
        L1c:
            p020ai.r.b(r5)
            ja.B r5 = p202ja.B.f60375a
            r4.f43281a = r3
            ja.E0 r5 = p202ja.B.b()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.B.w
            java.lang.Object r5 = r5.e(r3, r1, r4)
            if (r5 != r0) goto L32
            goto L49
        L32:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L3d
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3d:
            com.apple.mediaservices.amsfacade.AmsApi r5 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()
            r4.f43281a = r2
            java.lang.Object r5 = r5.performBootstrapAuthenticateTask(r4)
            if (r5 != r0) goto L4a
        L49:
            return r0
        L4a:
            com.apple.mediaservices.amsfacade.ErrorCode r5 = (com.apple.mediaservices.amsfacade.ErrorCode) r5
            boolean r4 = com.apple.android.music.AMApplicationObserver.f37857h
            java.util.Objects.toString(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.C3606i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
