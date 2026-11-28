package com.apple.android.music;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver$logAppInstallerSource$1", f = "AMApplicationObserver.kt", l = {385, 388}, m = "invokeSuspend")
public final class C3588f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AMApplicationObserver f43094b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3588f(AMApplicationObserver aMApplicationObserver, Continuation<? super C3588f> continuation) {
        super(2, continuation);
        this.f43094b = aMApplicationObserver;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3588f(this.f43094b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3588f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (Nj.S.b(6000, r6) == r0) goto L21;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.C3588f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
