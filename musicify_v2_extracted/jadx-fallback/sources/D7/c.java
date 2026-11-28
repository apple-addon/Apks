package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends androidx.paging.b0<java.lang.Integer, D7.h> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<D7.h> f2680b;

    public c(java.util.List<D7.h> r2) {
            r1 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f2680b = r2
            return
    }

    @Override // androidx.paging.b0
    public final java.lang.Integer b(androidx.paging.d0<java.lang.Integer, D7.h> r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.paging.b0
    public final java.lang.Object d(androidx.paging.b0.a r7, p150gi.c r8) {
            r6 = this;
            androidx.paging.b0$b$b r0 = new androidx.paging.b0$b$b
            java.util.List<D7.h> r1 = r6.f2680b
            java.lang.String r6 = "data"
            kotlin.jvm.internal.l.g(r1, r6)
            r2 = 0
            r3 = 0
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
