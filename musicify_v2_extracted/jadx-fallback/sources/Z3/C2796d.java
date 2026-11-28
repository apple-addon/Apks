package Z3;

/* JADX INFO: renamed from: Z3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2796d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f28041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28049i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28050j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f28051k;
    public final java.lang.String l;

    public C2796d(java.util.ArrayList r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, float r11, java.lang.String r12) {
            r0 = this;
            r0.<init>()
            r0.f28041a = r1
            r0.f28042b = r2
            r0.f28043c = r3
            r0.f28044d = r4
            r0.f28045e = r5
            r0.f28046f = r6
            r0.f28047g = r7
            r0.f28048h = r8
            r0.f28049i = r9
            r0.f28050j = r10
            r0.f28051k = r11
            r0.l = r12
            return
    }

    public static Z3.C2796d a(C3.K r17) throws p509z3.B {
            r0 = r17
            r1 = 4
            r0.O(r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r2 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r3 = 3
            r2 = r2 & r3
            int r6 = r2 + 1
            if (r6 == r3) goto Lcd
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r5.<init>()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r2 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r2 = r2 & 31
            r3 = 0
            r4 = r3
        L1d:
            if (r4 >= r2) goto L3e
            int r7 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r8 = r0.f1639b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r0.O(r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r9 = r0.f1638a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r10 = C3.C0994l.f1775a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r10 = r7 + 4
            byte[] r10 = new byte[r10]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r11 = C3.C0994l.f1775a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.System.arraycopy(r11, r3, r10, r3, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.System.arraycopy(r9, r8, r10, r1, r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r5.add(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r4 = r4 + 1
            goto L1d
        L3e:
            int r4 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r7 = r3
        L43:
            if (r7 >= r4) goto L64
            int r8 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r9 = r0.f1639b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r0.O(r8)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r10 = r0.f1638a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r11 = C3.C0994l.f1775a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r11 = r8 + 4
            byte[] r11 = new byte[r11]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r12 = C3.C0994l.f1775a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.System.arraycopy(r12, r3, r11, r3, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.System.arraycopy(r10, r9, r11, r1, r8)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r5.add(r11)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r7 = r7 + 1
            goto L43
        L64:
            if (r2 <= 0) goto Lb7
            java.lang.Object r0 = r5.get(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r0 = (byte[]) r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.Object r2 = r5.get(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r2 = (byte[]) r2     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r0 = r0.length     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            D3.g$m r0 = D3.g.k(r2, r1, r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r1 = r0.f2609e     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r2 = r0.f2610f     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r3 = r0.f2612h     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r3 = r3 + 8
            int r4 = r0.f2613i     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r4 = r4 + 8
            int r7 = r0.f2619p     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r8 = r0.f2620q     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r9 = r0.f2621r     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r10 = r0.f2622s     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            float r11 = r0.f2611g     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r12 = r0.f2605a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r13 = r0.f2606b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            int r0 = r0.f2607c     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            byte[] r14 = C3.C0994l.f1775a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.Object[] r0 = new java.lang.Object[]{r12, r13, r0}     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            java.lang.String r12 = "avc1.%02X%02X%02X"
            java.lang.String r0 = java.lang.String.format(r12, r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r12 = r8
            r13 = r9
            r14 = r10
            r15 = r11
            r8 = r2
            r9 = r3
            r10 = r4
            r11 = r7
            r7 = r1
        Lb4:
            r16 = r0
            goto Lc7
        Lb7:
            r1 = -1
            r11 = 1065353216(0x3f800000, float:1.0)
            r0 = 0
            r10 = 16
            r7 = r1
            r8 = r7
            r9 = r8
            r12 = r9
            r13 = r12
            r14 = r10
            r15 = r11
            r10 = r13
            r11 = r10
            goto Lb4
        Lc7:
            Z3.d r4 = new Z3.d     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            return r4
        Lcd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            r0.<init>()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
            throw r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld3
        Ld3:
            r0 = move-exception
            java.lang.String r1 = "Error parsing AVC config"
            z3.B r0 = p509z3.B.a(r0, r1)
            throw r0
    }
}
