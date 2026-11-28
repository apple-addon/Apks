package p154h1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Object, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f59033a;

    public h(kotlin.jvm.internal.F<java.lang.Object> r1) {
            r0 = this;
            r0.f59033a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(java.lang.Object r2) {
            r1 = this;
            o1.L0 r2 = (p291o1.L0) r2
            O0.i$c r0 = r2.g()
            boolean r0 = r0.f14366H
            if (r0 == 0) goto L10
            kotlin.jvm.internal.F<java.lang.Object> r1 = r1.f59033a
            r1.f62969a = r2
            r1 = 0
            goto L11
        L10:
            r1 = 1
        L11:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
