package p331q0;

/* JADX INFO: renamed from: q0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", l = {283}, m = "invokeSuspend", v = 1)
public final class C5761h extends p150gi.i implements p308oi.q<p331q0.InterfaceC5749b, p331q0.J<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p331q0.C5763i f69178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.C1743c0 f69179c;

    public C5761h(p331q0.C5763i r1, O.C1743c0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f69178b = r1
            r0.f69179c = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(p331q0.InterfaceC5749b r1, p331q0.J<java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            q0.b r1 = (p331q0.InterfaceC5749b) r1
            q0.J r2 = (p331q0.J) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            q0.h r1 = new q0.h
            O.c0 r2 = r0.f69179c
            q0.i r0 = r0.f69178b
            r1.<init>(r0, r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f69177a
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
            q0.i r4 = r3.f69178b
            q0.i$a r4 = r4.f69193a
            r3.f69177a = r2
            O.c0 r1 = r3.f69179c
            java.lang.Object r3 = r1.invoke(r4, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
