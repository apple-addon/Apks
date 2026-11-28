package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p103ed.b f7594b;

    public i() {
            r1 = this;
            r1.<init>()
            ed.b r0 = new ed.b
            r0.<init>()
            r1.f7594b = r0
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r7) {
            r6 = this;
            r0 = 0
        L1:
            ed.b r1 = r6.f7594b
            int r2 = r1.f3590c
            if (r0 >= r2) goto L2b
            java.lang.Object r1 = r1.h(r0)
            Ic.h r1 = (Ic.h) r1
            ed.b r2 = r6.f7594b
            java.lang.Object r2 = r2.l(r0)
            Ic.h$b<T> r3 = r1.f7591b
            byte[] r4 = r1.f7593d
            if (r4 != 0) goto L23
            java.lang.String r4 = r1.f7592c
            java.nio.charset.Charset r5 = Ic.f.f7587a
            byte[] r4 = r4.getBytes(r5)
            r1.f7593d = r4
        L23:
            byte[] r1 = r1.f7593d
            r3.a(r1, r2, r7)
            int r0 = r0 + 1
            goto L1
        L2b:
            return
    }

    public final <T> T c(Ic.h<T> r2) {
            r1 = this;
            ed.b r1 = r1.f7594b
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto Ld
            java.lang.Object r1 = r1.get(r2)
            return r1
        Ld:
            T r1 = r2.f7590a
            return r1
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ic.i
            if (r0 == 0) goto Lf
            Ic.i r2 = (Ic.i) r2
            ed.b r1 = r1.f7594b
            ed.b r2 = r2.f7594b
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            ed.b r0 = r0.f7594b
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Options{values="
            r0.<init>(r1)
            ed.b r2 = r2.f7594b
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
