package p173i1;

/* JADX INFO: renamed from: i1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5050g extends kotlin.jvm.internal.n implements p308oi.l<p173i1.AbstractC5051h, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p173i1.AbstractC5051h> f59492a;

    public C5050g(kotlin.jvm.internal.F<p173i1.AbstractC5051h> r1) {
            r0 = this;
            r0.f59492a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p173i1.AbstractC5051h r3) {
            r2 = this;
            i1.h r3 = (p173i1.AbstractC5051h) r3
            kotlin.jvm.internal.F<i1.h> r2 = r2.f59492a
            T r0 = r2.f62969a
            if (r0 != 0) goto Lf
            boolean r1 = r3.f59495Q
            if (r1 == 0) goto Lf
            r2.f62969a = r3
            goto L14
        Lf:
            if (r0 == 0) goto L14
            r3.getClass()
        L14:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
    }
}
