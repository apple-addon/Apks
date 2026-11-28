package p137g5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p116f5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dg.a f58610a;

    public b(Dg.a r1) {
            r0 = this;
            r0.<init>()
            r0.f58610a = r1
            return
    }

    @Override // p116f5.b
    public final <R> java.lang.Object F0(boolean r2, p308oi.p<? super androidx.room.G, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super R> r4) {
            r1 = this;
            Dg.a r1 = r1.f58610a
            java.lang.Object r1 = r1.f2865a
            p5.c r1 = (p316p5.c) r1
            r1.getDatabaseName()
            g5.c r2 = new g5.c
            g5.a r0 = new g5.a
            p5.b r1 = r1.getWritableDatabase()
            r0.<init>(r1)
            r2.<init>(r0)
            java.lang.Object r1 = r3.invoke(r2, r4)
            return r1
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            Dg.a r0 = r0.f58610a
            java.lang.Object r0 = r0.f2865a
            p5.c r0 = (p316p5.c) r0
            r0.close()
            return
    }
}
