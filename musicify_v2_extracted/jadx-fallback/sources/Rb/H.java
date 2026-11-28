package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$systemMotionEnabledFlow$2", f = "Utils.kt", l = {262}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.Boolean>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f16988c;

    public H(android.content.Context r1, kotlin.coroutines.Continuation<? super Rb.H> r2) {
            r0 = this;
            r0.f16988c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Rb.H r0 = new Rb.H
            android.content.Context r1 = r1.f16988c
            r0.<init>(r1, r3)
            r0.f16987b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Rb.H r0 = (Rb.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f16986a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L32
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f16987b
            Qj.h r4 = (Qj.InterfaceC1833h) r4
            android.content.Context r1 = r3.f16988c
            kotlin.jvm.internal.l.d(r1)
            boolean r1 = Rb.I.b(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3.f16986a = r2
            java.lang.Object r3 = r4.emit(r1, r3)
            if (r3 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
