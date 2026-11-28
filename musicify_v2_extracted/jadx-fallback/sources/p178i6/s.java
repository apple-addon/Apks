package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.request.ViewTargetRequestManager$dispose$1", f = "ViewTargetRequestManager.kt", l = {}, m = "invokeSuspend")
public final class s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p178i6.t f59672a;

    public s(p178i6.t r1, kotlin.coroutines.Continuation<? super p178i6.s> r2) {
            r0 = this;
            r0.f59672a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            i6.s r1 = new i6.s
            i6.t r0 = r0.f59672a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            i6.s r0 = (p178i6.s) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            i6.t r4 = r4.f59672a
            i6.r r5 = r4.f59676d
            r0 = 0
            if (r5 == 0) goto L21
            Nj.r0 r1 = r5.f59671e
            r1.a(r0)
            k6.b<?> r1 = r5.f59669c
            boolean r2 = r1 instanceof androidx.lifecycle.B
            androidx.lifecycle.u r3 = r5.f59670d
            if (r2 == 0) goto L1e
            androidx.lifecycle.B r1 = (androidx.lifecycle.B) r1
            r3.d(r1)
        L1e:
            r3.d(r5)
        L21:
            r4.f59676d = r0
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
