package androidx.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements p376s5.b<M5.D> {
    static {
            java.lang.String r0 = "WrkMgrInitializer"
            M5.r.b(r0)
            return
    }

    public WorkManagerInitializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p376s5.b
    public final java.util.List<java.lang.Class<? extends p376s5.b<?>>> a() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    @Override // p376s5.b
    public final M5.D b(android.content.Context r2) {
            r1 = this;
            M5.r r1 = M5.r.a()
            r1.getClass()
            androidx.work.a$a r1 = new androidx.work.a$a
            r1.<init>()
            androidx.work.a r0 = new androidx.work.a
            r0.<init>(r1)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r2, r1)
            N5.Z.g(r2, r0)
            N5.Z r1 = N5.Z.f(r2)
            java.lang.String r2 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }
}
