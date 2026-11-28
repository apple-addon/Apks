package p482xh;

/* JADX INFO: renamed from: xh.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", l = {288}, m = "invokeSuspend")
public final class C6871p extends p150gi.i implements p308oi.q<p482xh.InterfaceC6857b, p482xh.Y<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6870o.c f84087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.C1743c0 f84088c;

    public C6871p(p482xh.C6870o.c r1, O.C1743c0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f84087b = r1
            r0.f84088c = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(p482xh.InterfaceC6857b r1, p482xh.Y<java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            xh.b r1 = (p482xh.InterfaceC6857b) r1
            xh.Y r2 = (p482xh.Y) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            xh.p r1 = new xh.p
            O.c0 r2 = r0.f84088c
            xh.o$c r0 = r0.f84087b
            r1.<init>(r0, r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f84086a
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
            xh.o$c r4 = r3.f84087b
            xh.o$c$a r4 = r4.f84081a
            r3.f84086a = r2
            O.c0 r1 = r3.f84088c
            java.lang.Object r3 = r1.invoke(r4, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
