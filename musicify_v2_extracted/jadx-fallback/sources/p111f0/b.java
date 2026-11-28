package p111f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt$onRightClickDown$2", f = "RightClickGestures.kt", l = {32, 35}, m = "invokeSuspend", v = 1)
public final class b extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f57470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, kotlin.Unit> f57471c;

    public b(p308oi.l<? super U0.c, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super p111f0.b> r2) {
            r0 = this;
            r0.f57471c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            f0.b r0 = new f0.b
            oi.l<U0.c, kotlin.Unit> r1 = r1.f57471c
            r0.<init>(r1, r3)
            r0.f57470b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            f0.b r0 = (p111f0.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f57469a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r7)
            goto L54
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            java.lang.Object r1 = r6.f57470b
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r7)
            goto L33
        L20:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f57470b
            r1 = r7
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            r6.f57470b = r1
            r6.f57469a = r3
            java.lang.Object r7 = E.a.b(r1, r6)
            if (r7 != r0) goto L33
            goto L53
        L33:
            i1.x r7 = (p173i1.x) r7
            r7.a()
            U0.c r3 = new U0.c
            long r4 = r7.f59533c
            r3.<init>(r4)
            oi.l<U0.c, kotlin.Unit> r7 = r6.f57471c
            r7.invoke(r3)
            r7 = 0
            r6.f57470b = r7
            r6.f57469a = r2
            O.n1$a r7 = O.n1.f14114a
            i1.p r7 = p173i1.EnumC5059p.Main
            java.lang.Object r7 = O.n1.i(r1, r7, r6)
            if (r7 != r0) goto L54
        L53:
            return r0
        L54:
            i1.x r7 = (p173i1.x) r7
            if (r7 == 0) goto L5b
            r7.a()
        L5b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
