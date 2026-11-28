package p407ti;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p387si.a {
    @Override // p387si.c
    public final int c(int r1, int r2) {
            r0 = this;
            java.util.concurrent.ThreadLocalRandom r0 = java.util.concurrent.ThreadLocalRandom.current()
            int r0 = r0.nextInt(r1, r2)
            return r0
    }

    @Override // p387si.a
    public final java.util.Random d() {
            r1 = this;
            java.util.concurrent.ThreadLocalRandom r1 = java.util.concurrent.ThreadLocalRandom.current()
            java.lang.String r0 = "current(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
