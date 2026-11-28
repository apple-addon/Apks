package p008a6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends wk.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a6.d f28816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28817c;

    public e(wk.G r1, p008a6.d r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f28816b = r2
            return
    }

    @Override // wk.m, wk.G
    public final void a0(wk.C6716f r2, long r3) {
            r1 = this;
            boolean r0 = r1.f28817c
            if (r0 == 0) goto L8
            r2.C(r3)
            return
        L8:
            super.a0(r2, r3)     // Catch: java.io.IOException -> Lc
            return
        Lc:
            r2 = move-exception
            r3 = 1
            r1.f28817c = r3
            a6.d r1 = r1.f28816b
            r1.invoke(r2)
            return
    }

    @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            super.close()     // Catch: java.io.IOException -> L4
            return
        L4:
            r0 = move-exception
            r1 = 1
            r2.f28817c = r1
            a6.d r2 = r2.f28816b
            r2.invoke(r0)
            return
    }

    @Override // wk.m, wk.G, java.io.Flushable
    public final void flush() {
            r2 = this;
            super.flush()     // Catch: java.io.IOException -> L4
            return
        L4:
            r0 = move-exception
            r1 = 1
            r2.f28817c = r1
            a6.d r2 = r2.f28816b
            r2.invoke(r0)
            return
    }
}
