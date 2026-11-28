package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements E1.Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f3054a;

    public D() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public D(int r1) {
            r0 = this;
            r0.<init>()
            r1 = 8226(0x2022, float:1.1527E-41)
            r0.f3054a = r1
            return
    }

    @Override // E1.Z
    public final E1.Y a(p507z1.C7015c r3) {
            r2 = this;
            E1.Y r0 = new E1.Y
            z1.c r1 = new z1.c
            char r2 = r2.f3054a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = r3.f86347b
            int r3 = r3.length()
            java.lang.String r2 = Gj.w.A(r3, r2)
            r1.<init>(r2)
            E1.B$a$a r2 = E1.B.a.f3049a
            r0.<init>(r1, r2)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L12
        L3:
            boolean r0 = r2 instanceof E1.D
            if (r0 != 0) goto L8
            goto L10
        L8:
            E1.D r2 = (E1.D) r2
            char r2 = r2.f3054a
            char r1 = r1.f3054a
            if (r1 == r2) goto L12
        L10:
            r1 = 0
            return r1
        L12:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            char r0 = r0.f3054a
            int r0 = java.lang.Character.hashCode(r0)
            return r0
    }
}
