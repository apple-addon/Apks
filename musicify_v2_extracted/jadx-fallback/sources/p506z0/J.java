package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J<T> extends p506z0.O0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.K<T> f85894b;

    public J(p308oi.l<? super p506z0.D, ? extends T> r3) {
            r2 = this;
            M.b r0 = new M.b
            r1 = 7
            r0.<init>(r1)
            r2.<init>(r0)
            z0.K r0 = new z0.K
            r0.<init>(r3)
            r2.f85894b = r0
            return
    }

    @Override // p506z0.C
    public final p506z0.I1 a() {
            r0 = this;
            z0.K<T> r0 = r0.f85894b
            return r0
    }

    @Override // p506z0.O0
    public final p506z0.P0<T> b(T r7) {
            r6 = this;
            z0.P0 r0 = new z0.P0
            if (r7 != 0) goto L7
            r1 = 1
        L5:
            r3 = r1
            goto L9
        L7:
            r1 = 0
            goto L5
        L9:
            r5 = 1
            r4 = 0
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
