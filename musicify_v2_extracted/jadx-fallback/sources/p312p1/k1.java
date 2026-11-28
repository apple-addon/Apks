package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p312p1.AbstractC5643a f67944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.l1 f67945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p312p1.j1 f67946c;

    public k1(p312p1.AbstractC5643a r1, p312p1.l1 r2, p312p1.j1 r3) {
            r0 = this;
            r0.f67944a = r1
            r0.f67945b = r2
            r0.f67946c = r3
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r2 = this;
            p1.a r0 = r2.f67944a
            p1.l1 r1 = r2.f67945b
            r0.removeOnAttachStateChangeListener(r1)
            p1.j1 r2 = r2.f67946c
            F2.c r0 = F2.a.h(r0)
            java.util.ArrayList<F2.b> r0 = r0.f3703a
            r0.remove(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
