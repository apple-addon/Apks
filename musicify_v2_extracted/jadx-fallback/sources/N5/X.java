package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N5.C1665p f13003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V5.b f13004b;

    public X(N5.C1665p r2, V5.b r3) {
            r1 = this;
            java.lang.String r0 = "processor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workTaskExecutor"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f13003a = r2
            r1.f13004b = r3
            return
    }

    public final void a(N5.C1670v r3, androidx.work.WorkerParameters.a r4) {
            r2 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r3, r0)
            N5.W r0 = new N5.W
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            V5.b r2 = r2.f13004b
            r2.c(r0)
            return
    }

    public final void b(N5.C1670v r4, int r5) {
            r3 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.work.impl.utils.o r0 = new androidx.work.impl.utils.o
            N5.p r1 = r3.f13003a
            r2 = 0
            r0.<init>(r1, r4, r2, r5)
            V5.b r3 = r3.f13004b
            r3.c(r0)
            return
    }
}
