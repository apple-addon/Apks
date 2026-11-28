package p507z1;

/* JADX INFO: renamed from: z1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7017e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p507z1.C7015c f86361a = null;

    static {
            z1.c r0 = new z1.c
            java.lang.String r1 = ""
            r0.<init>(r1)
            p507z1.C7017e.f86361a = r0
            return
    }

    public static final java.util.List a(p507z1.C7015c r9, int r10, int r11, I.J0 r12) {
            if (r10 != r11) goto L3
            goto L7
        L3:
            java.util.List<z1.c$d<? extends z1.c$a>> r0 = r9.f86346a
            if (r0 != 0) goto L9
        L7:
            r9 = 0
            return r9
        L9:
            r1 = 0
            if (r10 != 0) goto L45
            java.lang.String r9 = r9.f86347b
            int r9 = r9.length()
            if (r11 < r9) goto L45
            if (r12 != 0) goto L17
            return r0
        L17:
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = r0.size()
            r9.<init>(r10)
            r10 = r0
            java.util.Collection r10 = (java.util.Collection) r10
            int r10 = r10.size()
        L27:
            if (r1 >= r10) goto L44
            java.lang.Object r11 = r0.get(r1)
            r2 = r11
            z1.c$d r2 = (p507z1.C7015c.d) r2
            T r2 = r2.f86357a
            java.lang.Object r2 = r12.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L41
            r9.add(r11)
        L41:
            int r1 = r1 + 1
            goto L27
        L44:
            return r9
        L45:
            java.util.ArrayList r9 = new java.util.ArrayList
            int r2 = r0.size()
            r9.<init>(r2)
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = r1
        L56:
            if (r3 >= r2) goto L9e
            java.lang.Object r4 = r0.get(r3)
            z1.c$d r4 = (p507z1.C7015c.d) r4
            r5 = 1
            if (r12 == 0) goto L6e
            T r6 = r4.f86357a
            java.lang.Object r6 = r12.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            goto L6f
        L6e:
            r6 = r5
        L6f:
            if (r6 == 0) goto L7c
            int r6 = r4.f86358b
            int r7 = r4.f86359c
            boolean r6 = b(r10, r11, r6, r7)
            if (r6 == 0) goto L7c
            goto L7d
        L7c:
            r5 = r1
        L7d:
            if (r5 == 0) goto L9b
            java.lang.String r5 = r4.f86360d
            T r6 = r4.f86357a
            z1.c$a r6 = (p507z1.C7015c.a) r6
            int r7 = r4.f86358b
            int r7 = p425ui.j.h(r7, r10, r11)
            int r7 = r7 - r10
            int r4 = r4.f86359c
            int r4 = p425ui.j.h(r4, r10, r11)
            int r4 = r4 - r10
            z1.c$d r8 = new z1.c$d
            r8.<init>(r6, r7, r4, r5)
            r9.add(r8)
        L9b:
            int r3 = r3 + 1
            goto L56
        L9e:
            return r9
    }

    public static final boolean b(int r4, int r5, int r6, int r7) {
            r0 = 0
            r1 = 1
            if (r4 != r5) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            if (r6 != r7) goto Lb
            r3 = r1
            goto Lc
        Lb:
            r3 = r0
        Lc:
            r2 = r2 | r3
            if (r4 != r6) goto L11
            r3 = r1
            goto L12
        L11:
            r3 = r0
        L12:
            r2 = r2 & r3
            if (r4 >= r7) goto L17
            r4 = r1
            goto L18
        L17:
            r4 = r0
        L18:
            if (r6 >= r5) goto L1b
            r0 = r1
        L1b:
            r4 = r4 & r0
            r4 = r4 | r2
            return r4
    }
}
