package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class O0<T> extends p506z0.C<T> {
    public O0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public abstract p506z0.P0<T> b(T r1);

    public final p506z0.I1<T> c(p506z0.P0<T> r3, p506z0.I1<T> r4) {
            r2 = this;
            boolean r2 = r4 instanceof p506z0.U
            r0 = 0
            if (r2 == 0) goto L16
            boolean r2 = r3.f85912d
            if (r2 == 0) goto L44
            r0 = r4
            z0.U r0 = (p506z0.U) r0
            z0.t0<T> r2 = r0.f85926a
            java.lang.Object r4 = r3.a()
            r2.setValue(r4)
            goto L44
        L16:
            boolean r2 = r4 instanceof p506z0.F1
            if (r2 == 0) goto L36
            boolean r2 = r3.f85910b
            if (r2 != 0) goto L22
            T r2 = r3.f85913e
            if (r2 == 0) goto L44
        L22:
            boolean r2 = r3.f85912d
            if (r2 != 0) goto L44
            java.lang.Object r2 = r3.a()
            z0.F1 r4 = (p506z0.F1) r4
            T r1 = r4.f85870a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 == 0) goto L44
        L34:
            r0 = r4
            goto L44
        L36:
            boolean r2 = r4 instanceof p506z0.K
            if (r2 == 0) goto L44
            r3.getClass()
            z0.K r4 = (p506z0.K) r4
            oi.l<z0.D, T> r2 = r4.f85895a
            if (r2 != 0) goto L44
            goto L34
        L44:
            if (r0 != 0) goto L67
            boolean r2 = r3.f85912d
            if (r2 == 0) goto L5d
            z0.U r2 = new z0.U
            z0.t1<T> r4 = r3.f85911c
            if (r4 != 0) goto L52
            z0.G1 r4 = p506z0.G1.f85886a
        L52:
            z0.C0 r0 = new z0.C0
            T r3 = r3.f85913e
            r0.<init>(r3, r4)
            r2.<init>(r0)
            return r2
        L5d:
            z0.F1 r2 = new z0.F1
            java.lang.Object r3 = r3.a()
            r2.<init>(r3)
            return r2
        L67:
            return r0
    }
}
