package Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Q.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qj.o0 f15575a;

    public l() {
            r4 = this;
            r4.<init>()
            Pj.a r0 = Pj.a.DROP_OLDEST
            r1 = 0
            r2 = 16
            r3 = 1
            Qj.o0 r0 = Qj.q0.b(r1, r2, r0, r3)
            r4.f15575a = r0
            return
    }

    @Override // Q.k
    public final boolean a(Q.j r1) {
            r0 = this;
            Qj.o0 r0 = r0.f15575a
            boolean r0 = r0.a(r1)
            return r0
    }

    @Override // Q.k
    public final java.lang.Object b(Q.j r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.o0 r0 = r0.f15575a
            java.lang.Object r0 = r0.emit(r1, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // Q.k
    public final Qj.o0 c() {
            r0 = this;
            Qj.o0 r0 = r0.f15575a
            return r0
    }
}
