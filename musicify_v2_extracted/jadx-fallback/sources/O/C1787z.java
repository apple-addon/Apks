package O;

/* JADX INFO: renamed from: O.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1787z<T> implements O.Y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f14325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f14326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14327c;

    public C1787z(java.util.List<? extends T> r3, float[] r4) {
            r2 = this;
            r2.<init>()
            r2.f14325a = r3
            r2.f14326b = r4
            int r0 = r3.size()
            int r1 = r4.length
            if (r0 != r1) goto Lf
            goto L2c
        Lf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DraggableAnchors were constructed with inconsistent key-value sizes. Keys: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " | Anchors: "
            r0.append(r3)
            java.util.List r3 = p042bi.n.j0(r4)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            R.d.a(r3)
        L2c:
            int r3 = r4.length
            r2.f14327c = r3
            return
    }

    @Override // O.Y
    public final T a(float r12, boolean r13) {
            r11 = this;
            float[] r0 = r11.f14326b
            int r1 = r0.length
            r2 = -1
            r3 = 2139095040(0x7f800000, float:Infinity)
            r4 = 0
            r6 = r2
            r7 = r3
            r5 = r4
        La:
            if (r4 >= r1) goto L26
            r8 = r0[r4]
            int r9 = r5 + 1
            if (r13 == 0) goto L14
            float r8 = r8 - r12
            goto L16
        L14:
            float r8 = r12 - r8
        L16:
            r10 = 0
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 >= 0) goto L1c
            r8 = r3
        L1c:
            int r10 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r10 > 0) goto L22
            r6 = r5
            r7 = r8
        L22:
            int r4 = r4 + 1
            r5 = r9
            goto La
        L26:
            if (r6 != r2) goto L2a
            r11 = 0
            return r11
        L2a:
            java.lang.Object r11 = r11.f14325a
            java.lang.Object r11 = r11.get(r6)
            return r11
    }

    @Override // O.Y
    public final T b(float r11) {
            r10 = this;
            float[] r0 = r10.f14326b
            int r1 = r0.length
            r2 = -1
            r3 = 2139095040(0x7f800000, float:Infinity)
            r4 = 0
            r6 = r2
            r5 = r4
        L9:
            if (r4 >= r1) goto L1f
            r7 = r0[r4]
            int r8 = r5 + 1
            float r7 = r11 - r7
            float r7 = java.lang.Math.abs(r7)
            int r9 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r9 > 0) goto L1b
            r6 = r5
            r3 = r7
        L1b:
            int r4 = r4 + 1
            r5 = r8
            goto L9
        L1f:
            if (r6 != r2) goto L23
            r10 = 0
            return r10
        L23:
            java.lang.Object r10 = r10.f14325a
            java.lang.Object r10 = r10.get(r6)
            return r10
    }

    @Override // O.Y
    public final float c(T r2) {
            r1 = this;
            java.lang.Object r0 = r1.f14325a
            int r2 = r0.indexOf(r2)
            if (r2 < 0) goto L10
            float[] r1 = r1.f14326b
            int r0 = r1.length
            if (r2 >= r0) goto L10
            r1 = r1[r2]
            return r1
        L10:
            r1 = 2143289344(0x7fc00000, float:NaN)
            return r1
    }

    @Override // O.Y
    public final boolean d(T r1) {
            r0 = this;
            java.lang.Object r0 = r0.f14325a
            int r0 = r0.indexOf(r1)
            r1 = -1
            if (r0 == r1) goto Lb
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // O.Y
    public final float e() {
            r4 = this;
            float[] r4 = r4.f14326b
            int r0 = r4.length
            if (r0 != 0) goto L8
            r4 = 2143289344(0x7fc00000, float:NaN)
            return r4
        L8:
            r0 = 0
            r0 = r4[r0]
            int r1 = r4.length
            r2 = 1
            int r1 = r1 - r2
            if (r2 > r1) goto L1b
        L10:
            r3 = r4[r2]
            float r0 = java.lang.Math.min(r0, r3)
            if (r2 == r1) goto L1b
            int r2 = r2 + 1
            goto L10
        L1b:
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof O.C1787z
            if (r0 != 0) goto L8
            goto L26
        L8:
            O.z r3 = (O.C1787z) r3
            java.lang.Object r0 = r3.f14325a
            java.lang.Object r1 = r2.f14325a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L26
        L15:
            float[] r0 = r2.f14326b
            float[] r1 = r3.f14326b
            boolean r0 = java.util.Arrays.equals(r0, r1)
            if (r0 != 0) goto L20
            goto L26
        L20:
            int r2 = r2.f14327c
            int r3 = r3.f14327c
            if (r2 == r3) goto L28
        L26:
            r2 = 0
            return r2
        L28:
            r2 = 1
            return r2
    }

    @Override // O.Y
    public final float f() {
            r4 = this;
            float[] r4 = r4.f14326b
            int r0 = r4.length
            if (r0 != 0) goto L8
            r4 = 2143289344(0x7fc00000, float:NaN)
            return r4
        L8:
            r0 = 0
            r0 = r4[r0]
            int r1 = r4.length
            r2 = 1
            int r1 = r1 - r2
            if (r2 > r1) goto L1b
        L10:
            r3 = r4[r2]
            float r0 = java.lang.Math.max(r0, r3)
            if (r2 == r1) goto L1b
            int r2 = r2 + 1
            goto L10
        L1b:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            java.lang.Object r0 = r2.f14325a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float[] r1 = r2.f14326b
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r2 = r2.f14327c
            int r1 = r1 + r2
            return r1
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DraggableAnchors(anchors={"
            r0.<init>(r1)
            r1 = 0
        L8:
            int r2 = r6.f14327c
            if (r1 >= r2) goto L41
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Object r4 = r6.f14325a
            java.lang.Object r4 = p042bi.v.e0(r1, r4)
            r3.append(r4)
            r4 = 61
            r3.append(r4)
            if (r1 < 0) goto L29
            float[] r4 = r6.f14326b
            int r5 = r4.length
            if (r1 >= r5) goto L29
            r4 = r4[r1]
            goto L2b
        L29:
            r4 = 2143289344(0x7fc00000, float:NaN)
        L2b:
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L3e
            java.lang.String r2 = ", "
            r0.append(r2)
        L3e:
            int r1 = r1 + 1
            goto L8
        L41:
            java.lang.String r6 = "})"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            return r6
    }
}
