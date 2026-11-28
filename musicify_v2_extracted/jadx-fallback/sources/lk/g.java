package lk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends wk.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.jvm.internal.n f64604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f64605c;

    public g(wk.G r2, p308oi.l<? super java.io.IOException, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            kotlin.jvm.internal.n r3 = (kotlin.jvm.internal.n) r3
            r1.f64604b = r3
            return
    }

    @Override // wk.m, wk.G
    public final void a0(wk.C6716f r2, long r3) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f64605c
            if (r0 == 0) goto Ld
            r2.C(r3)
            return
        Ld:
            super.a0(r2, r3)     // Catch: java.io.IOException -> L11
            return
        L11:
            r2 = move-exception
            r3 = 1
            r1.f64605c = r3
            kotlin.jvm.internal.n r1 = r1.f64604b
            r1.invoke(r2)
            return
    }

    @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            boolean r0 = r2.f64605c
            if (r0 == 0) goto L5
            goto L12
        L5:
            super.close()     // Catch: java.io.IOException -> L9
            return
        L9:
            r0 = move-exception
            r1 = 1
            r2.f64605c = r1
            kotlin.jvm.internal.n r2 = r2.f64604b
            r2.invoke(r0)
        L12:
            return
    }

    @Override // wk.m, wk.G, java.io.Flushable
    public final void flush() {
            r2 = this;
            boolean r0 = r2.f64605c
            if (r0 == 0) goto L5
            goto L12
        L5:
            super.flush()     // Catch: java.io.IOException -> L9
            return
        L9:
            r0 = move-exception
            r1 = 1
            r2.f64605c = r1
            kotlin.jvm.internal.n r2 = r2.f64604b
            r2.invoke(r0)
        L12:
            return
    }
}
