package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class F<K, V> extends Uf.I<K, V> {
    private static final long serialVersionUID = 0;

    private void readObject(java.io.ObjectInputStream r12) throws java.io.IOException, java.lang.ClassNotFoundException {
            r11 = this;
            r0 = 1
            r12.defaultReadObject()
            int r1 = r12.readInt()
            if (r1 < 0) goto L84
            Uf.G$a r2 = Uf.G.a()
            r3 = 0
            r4 = r3
            r5 = r4
        L11:
            if (r4 >= r1) goto L48
            java.lang.Object r6 = r12.readObject()
            int r7 = r12.readInt()
            if (r7 <= 0) goto L3a
            Uf.E$b r8 = Uf.E.f22670b
            Uf.E$a r8 = new Uf.E$a
            r8.<init>()
            r9 = r3
        L25:
            if (r9 >= r7) goto L30
            java.lang.Object r10 = r12.readObject()
            r8.c(r10)
            int r9 = r9 + r0
            goto L25
        L30:
            Uf.l0 r8 = r8.g()
            r2.d(r6, r8)
            int r5 = r5 + r7
            int r4 = r4 + r0
            goto L11
        L3a:
            java.io.InvalidObjectException r11 = new java.io.InvalidObjectException
            r12 = 31
            java.lang.String r0 = "Invalid value count "
            java.lang.String r12 = J3.C1358q.b(r12, r7, r0)
            r11.<init>(r12)
            throw r11
        L48:
            Uf.m0 r12 = r2.a(r0)     // Catch: java.lang.IllegalArgumentException -> L73
            Uf.r0$a<Uf.I> r0 = Uf.I.b.f22693a
            r0.getClass()
            java.lang.reflect.Field r0 = r0.f22860a     // Catch: java.lang.IllegalAccessException -> L6c
            r0.set(r11, r12)     // Catch: java.lang.IllegalAccessException -> L6c
            Uf.r0$a<Uf.I> r12 = Uf.I.b.f22694b
            r12.getClass()
            java.lang.reflect.Field r12 = r12.f22860a     // Catch: java.lang.IllegalAccessException -> L65
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.IllegalAccessException -> L65
            r12.set(r11, r0)     // Catch: java.lang.IllegalAccessException -> L65
            return
        L65:
            r11 = move-exception
            java.lang.AssertionError r12 = new java.lang.AssertionError
            r12.<init>(r11)
            throw r12
        L6c:
            r11 = move-exception
            java.lang.AssertionError r12 = new java.lang.AssertionError
            r12.<init>(r11)
            throw r12
        L73:
            r11 = move-exception
            java.io.InvalidObjectException r12 = new java.io.InvalidObjectException
            java.lang.String r0 = r11.getMessage()
            r12.<init>(r0)
            java.lang.Throwable r11 = r12.initCause(r11)
            java.io.InvalidObjectException r11 = (java.io.InvalidObjectException) r11
            throw r11
        L84:
            java.io.InvalidObjectException r11 = new java.io.InvalidObjectException
            r12 = 29
            java.lang.String r0 = "Invalid key count "
            java.lang.String r12 = J3.C1358q.b(r12, r1, r0)
            r11.<init>(r12)
            throw r11
    }

    private void writeObject(java.io.ObjectOutputStream r1) throws java.io.IOException {
            r0 = this;
            r1.defaultWriteObject()
            Uf.r0.b(r0, r1)
            return
    }

    @Override // Uf.I, Uf.Z
    public final java.util.Collection get(java.lang.Object r1) {
            r0 = this;
            Uf.m0 r0 = r0.f22690e
            java.lang.Object r0 = r0.get(r1)
            Uf.E r0 = (Uf.E) r0
            if (r0 != 0) goto Le
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
        Le:
            return r0
    }

    @Override // Uf.I
    public final Uf.C i(java.lang.Object r1) {
            r0 = this;
            Uf.m0 r0 = r0.f22690e
            java.lang.Object r0 = r0.get(r1)
            Uf.E r0 = (Uf.E) r0
            if (r0 != 0) goto Le
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
        Le:
            return r0
    }
}
