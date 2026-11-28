package fk;

/* JADX INFO: renamed from: fk.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4956a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p088dk.e[] f58296a = null;

    static {
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            fk.C4956a0.f58296a = r0
            return
    }

    public static final java.util.Set<java.lang.String> a(p088dk.e r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof fk.InterfaceC4969l
            if (r0 == 0) goto L10
            fk.l r4 = (fk.InterfaceC4969l) r4
            java.util.Set r4 = r4.a()
            return r4
        L10:
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r4.d()
            r0.<init>(r1)
            int r1 = r4.d()
            r2 = 0
        L1e:
            if (r2 >= r1) goto L2a
            java.lang.String r3 = r4.e(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L1e
        L2a:
            return r0
    }

    public static final p088dk.e[] b(java.util.List<? extends p088dk.e> r1) {
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto Lb
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L1d
            java.util.Collection r1 = (java.util.Collection) r1
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.Object[] r1 = r1.toArray(r0)
            dk.e[] r1 = (p088dk.e[]) r1
            if (r1 != 0) goto L1c
            goto L1d
        L1c:
            return r1
        L1d:
            dk.e[] r1 = fk.C4956a0.f58296a
            return r1
    }

    public static final void c(p445vi.d r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            bk.i r0 = new bk.i
            java.lang.String r3 = r3.i()
            if (r3 != 0) goto Lf
            java.lang.String r3 = "<local class name not available>"
        Lf:
            java.lang.String r1 = "Serializer for class '"
            java.lang.String r2 = "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }
}
