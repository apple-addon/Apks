package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T<T> extends p506z0.O0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.t1<T> f85925b;

    public T(p308oi.a r2) {
            r1 = this;
            z0.G1 r0 = p506z0.G1.f85886a
            r1.<init>(r2)
            r1.f85925b = r0
            return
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
            z0.t1<T> r4 = r6.f85925b
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
