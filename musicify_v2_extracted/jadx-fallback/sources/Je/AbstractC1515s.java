package Je;

/* JADX INFO: renamed from: Je.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1515s extends Je.AbstractC1511n implements java.util.Set {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9366c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Je.r f9367b;

    public AbstractC1515s() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Je.AbstractC1515s q(int r14, java.lang.Object... r15) {
            if (r14 == 0) goto L8a
            r0 = 1
            r1 = 0
            if (r14 == r0) goto L7f
            int r2 = r(r14)
            java.lang.Object[] r8 = new java.lang.Object[r2]
            int r5 = r2 + (-1)
            r3 = r1
            r4 = r3
            r6 = r4
        L11:
            if (r3 >= r14) goto L54
            r7 = r15[r3]
            if (r7 == 0) goto L48
            int r9 = r7.hashCode()
            long r10 = (long) r9
            r12 = -862048943(0xffffffffcc9e2d51, double:NaN)
            long r10 = r10 * r12
            int r10 = (int) r10
            r11 = 15
            int r10 = java.lang.Integer.rotateLeft(r10, r11)
            long r10 = (long) r10
            r12 = 461845907(0x1b873593, double:2.281821963E-315)
            long r10 = r10 * r12
            int r10 = (int) r10
        L2d:
            r11 = r10 & r5
            r12 = r8[r11]
            if (r12 != 0) goto L3c
            int r10 = r6 + 1
            r15[r6] = r7
            r8[r11] = r7
            int r4 = r4 + r9
            r6 = r10
            goto L45
        L3c:
            boolean r11 = r12.equals(r7)
            if (r11 != 0) goto L45
            int r10 = r10 + 1
            goto L2d
        L45:
            int r3 = r3 + 1
            goto L11
        L48:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.String r15 = "at index "
            java.lang.String r15 = F9.c.a(r3, r15)
            r14.<init>(r15)
            throw r14
        L54:
            r3 = 0
            java.util.Arrays.fill(r15, r6, r14, r3)
            if (r6 != r0) goto L65
            r14 = r15[r1]
            java.util.Objects.requireNonNull(r14)
            Je.w r15 = new Je.w
            r15.<init>(r14)
            return r15
        L65:
            int r2 = r2 / 2
            int r14 = r(r6)
            if (r14 >= r2) goto L72
            Je.s r14 = q(r6, r15)
            return r14
        L72:
            if (r6 > 0) goto L78
            java.lang.Object[] r15 = java.util.Arrays.copyOf(r15, r6)
        L78:
            r7 = r15
            Je.v r3 = new Je.v
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L7f:
            r14 = r15[r1]
            java.util.Objects.requireNonNull(r14)
            Je.w r15 = new Je.w
            r15.<init>(r14)
            return r15
        L8a:
            Je.v r14 = Je.C1518v.f9374k
            return r14
    }

    public static int r(int r5) {
            r0 = 2
            int r5 = java.lang.Math.max(r5, r0)
            r0 = 751619276(0x2ccccccc, float:5.8207657E-12)
            if (r5 >= r0) goto L1f
            int r0 = r5 + (-1)
            int r0 = java.lang.Integer.highestOneBit(r0)
        L10:
            int r0 = r0 + r0
            double r1 = (double) r0
            r3 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            double r1 = r1 * r3
            double r3 = (double) r5
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L1e
            goto L10
        L1e:
            return r0
        L1f:
            r0 = 1073741824(0x40000000, float:2.0)
            if (r5 >= r0) goto L24
            return r0
        L24:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "collection too large"
            r5.<init>(r0)
            throw r5
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Je.AbstractC1515s
            r2 = 0
            if (r1 == 0) goto L23
            boolean r1 = r4 instanceof Je.C1518v
            if (r1 == 0) goto L23
            r1 = r5
            Je.s r1 = (Je.AbstractC1515s) r1
            r1.getClass()
            boolean r1 = r1 instanceof Je.C1518v
            if (r1 == 0) goto L23
            int r1 = r4.hashCode()
            int r3 = r5.hashCode()
            if (r1 != r3) goto L22
            goto L23
        L22:
            return r2
        L23:
            if (r5 != r4) goto L26
            return r0
        L26:
            boolean r1 = r5 instanceof java.util.Set
            if (r1 == 0) goto L3e
            java.util.Set r5 = (java.util.Set) r5
            int r1 = r4.size()     // Catch: java.lang.Throwable -> L3e
            int r3 = r5.size()     // Catch: java.lang.Throwable -> L3e
            if (r1 != r3) goto L3e
            boolean r4 = r4.containsAll(r5)     // Catch: java.lang.Throwable -> L3e
            if (r4 != 0) goto L3d
            return r2
        L3d:
            return r0
        L3e:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
            r3 = this;
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
            r1 = r0
        L6:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r3.next()
            if (r2 == 0) goto L17
            int r2 = r2.hashCode()
            goto L18
        L17:
            r2 = r0
        L18:
            int r1 = r1 + r2
            goto L6
        L1a:
            return r1
    }
}
