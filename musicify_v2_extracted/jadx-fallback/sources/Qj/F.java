package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f15957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15958b;

    public F(Qj.InterfaceC1832g r1, p308oi.p r2) {
            r0 = this;
            r0.<init>()
            r0.f15957a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f15958b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            kotlin.jvm.internal.B r0 = new kotlin.jvm.internal.B
            r0.<init>()
            Qj.G r1 = new Qj.G
            gi.i r2 = r3.f15958b
            r1.<init>(r0, r4, r2)
            Qj.g r3 = r3.f15957a
            java.lang.Object r3 = r3.collect(r1, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L17
            return r3
        L17:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
