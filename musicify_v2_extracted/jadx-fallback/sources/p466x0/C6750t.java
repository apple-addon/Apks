package p466x0;

/* JADX INFO: renamed from: x0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", l = {277}, m = "invokeSuspend")
public final class C6750t extends p150gi.i implements p308oi.q<p466x0.InterfaceC6738i, p466x0.V<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6751u f82704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.C1743c0 f82705c;

    public C6750t(p466x0.C6751u r1, O.C1743c0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f82704b = r1
            r0.f82705c = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(p466x0.InterfaceC6738i r1, p466x0.V<java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            x0.i r1 = (p466x0.InterfaceC6738i) r1
            x0.V r2 = (p466x0.V) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            x0.t r1 = new x0.t
            O.c0 r2 = r0.f82705c
            x0.u r0 = r0.f82704b
            r1.<init>(r0, r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f82703a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            x0.u r4 = r3.f82704b
            x0.u$a r4 = r4.f82706a
            r3.f82703a = r2
            O.c0 r1 = r3.f82705c
            java.lang.Object r3 = r1.invoke(r4, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
