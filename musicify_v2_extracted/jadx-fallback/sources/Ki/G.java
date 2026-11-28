package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G implements Ui.w {
    public G() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.lang.reflect.Type H();

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ki.G
            if (r0 == 0) goto L16
            java.lang.reflect.Type r1 = r1.H()
            Ki.G r2 = (Ki.G) r2
            java.lang.reflect.Type r2 = r2.H()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.H()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.reflect.Type r2 = r2.H()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Ui.d
    public Ui.InterfaceC2500a x(p087dj.c r3) {
            r2 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Collection r2 = r2.getAnnotations()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            r1 = r0
            Ui.a r1 = (Ui.InterfaceC2500a) r1
            dj.b r1 = r1.e()
            dj.c r1 = r1.a()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto Lf
            goto L2c
        L2b:
            r0 = 0
        L2c:
            Ui.a r0 = (Ui.InterfaceC2500a) r0
            return r0
    }
}
