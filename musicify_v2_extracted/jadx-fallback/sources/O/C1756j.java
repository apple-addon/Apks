package O;

/* JADX INFO: renamed from: O.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1756j extends p150gi.i implements p308oi.r<O.InterfaceC1739b, O.Y<java.lang.Object>, java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ O.InterfaceC1739b f14046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ O.Y f14047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14048c;

    @Override // p308oi.r
    public final java.lang.Object invoke(O.InterfaceC1739b r2, O.Y<java.lang.Object> r3, java.lang.Object r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r1 = this;
            O.b r2 = (O.InterfaceC1739b) r2
            O.Y r3 = (O.Y) r3
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            O.j r1 = new O.j
            r0 = 4
            r1.<init>(r0, r5)
            r1.f14046a = r2
            r1.f14047b = r3
            r1.f14048c = r4
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            O.b r2 = r1.f14046a
            O.Y r0 = r1.f14047b
            java.lang.Object r1 = r1.f14048c
            float r1 = r0.c(r1)
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto L18
            O.InterfaceC1739b.b(r2, r1)
        L18:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
