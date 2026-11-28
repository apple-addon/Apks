package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f3050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E1.C1056o f3051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3053d;

    public final int a() {
            r3 = this;
            E1.o r0 = r3.f3051b
            if (r0 != 0) goto Lb
            java.lang.String r3 = r3.f3050a
            int r3 = r3.length()
            return r3
        Lb:
            java.lang.String r1 = r3.f3050a
            int r1 = r1.length()
            int r2 = r3.f3053d
            int r3 = r3.f3052c
            int r2 = r2 - r3
            int r1 = r1 - r2
            int r3 = r0.f3142a
            int r0 = r0.a()
            int r3 = r3 - r0
            int r3 = r3 + r1
            return r3
    }

    public final void b(int r9, int r10, java.lang.String r11) {
            r8 = this;
            if (r9 > r10) goto L3
            goto L1c
        L3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start index must be less than or equal to end index: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = " > "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            F1.a.a(r0)
        L1c:
            if (r9 < 0) goto L1f
            goto L30
        L1f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start must be non-negative, but was "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            F1.a.a(r0)
        L30:
            E1.o r0 = r8.f3051b
            r1 = 0
            if (r0 != 0) goto L8b
            int r0 = r11.length()
            int r0 = r0 + 128
            r2 = 255(0xff, float:3.57E-43)
            int r0 = java.lang.Math.max(r2, r0)
            char[] r2 = new char[r0]
            r3 = 64
            int r4 = java.lang.Math.min(r9, r3)
            java.lang.String r5 = r8.f3050a
            int r5 = r5.length()
            int r5 = r5 - r10
            int r3 = java.lang.Math.min(r5, r3)
            java.lang.String r5 = r8.f3050a
            int r6 = r9 - r4
            java.lang.String r7 = "null cannot be cast to non-null type java.lang.String"
            kotlin.jvm.internal.l.e(r5, r7)
            r5.getChars(r6, r9, r2, r1)
            java.lang.String r9 = r8.f3050a
            int r5 = r0 - r3
            int r3 = r3 + r10
            kotlin.jvm.internal.l.e(r9, r7)
            r9.getChars(r10, r3, r2, r5)
            int r9 = r11.length()
            r11.getChars(r1, r9, r2, r4)
            E1.o r9 = new E1.o
            int r10 = r11.length()
            int r10 = r10 + r4
            r9.<init>()
            r9.f3142a = r0
            r9.f3143b = r2
            r9.f3144c = r10
            r9.f3145d = r5
            r8.f3051b = r9
            r8.f3052c = r6
            r8.f3053d = r3
            return
        L8b:
            int r2 = r8.f3052c
            int r3 = r9 - r2
            int r2 = r10 - r2
            if (r3 < 0) goto L12f
            int r4 = r0.f3142a
            int r5 = r0.a()
            int r4 = r4 - r5
            if (r2 <= r4) goto L9e
            goto L12f
        L9e:
            int r8 = r11.length()
            int r9 = r2 - r3
            int r8 = r8 - r9
            int r9 = r0.a()
            if (r8 > r9) goto Lac
            goto Ld8
        Lac:
            int r9 = r0.a()
            int r8 = r8 - r9
            int r9 = r0.f3142a
        Lb3:
            int r9 = r9 * 2
            int r10 = r0.f3142a
            int r10 = r9 - r10
            if (r10 >= r8) goto Lbc
            goto Lb3
        Lbc:
            char[] r8 = new char[r9]
            char[] r10 = r0.f3143b
            int r4 = r0.f3144c
            p242la.C5335f0.i(r10, r8, r1, r1, r4)
            int r10 = r0.f3142a
            int r4 = r0.f3145d
            int r10 = r10 - r4
            int r5 = r9 - r10
            char[] r6 = r0.f3143b
            int r10 = r10 + r4
            p242la.C5335f0.i(r6, r8, r5, r4, r10)
            r0.f3143b = r8
            r0.f3142a = r9
            r0.f3145d = r5
        Ld8:
            int r8 = r0.f3144c
            if (r3 >= r8) goto Lf0
            if (r2 > r8) goto Lf0
            int r9 = r8 - r2
            char[] r10 = r0.f3143b
            int r4 = r0.f3145d
            int r4 = r4 - r9
            p242la.C5335f0.i(r10, r10, r4, r2, r8)
            r0.f3144c = r3
            int r8 = r0.f3145d
            int r8 = r8 - r9
            r0.f3145d = r8
            goto L11a
        Lf0:
            if (r3 >= r8) goto Lfe
            if (r2 < r8) goto Lfe
            int r8 = r0.a()
            int r8 = r8 + r2
            r0.f3145d = r8
            r0.f3144c = r3
            goto L11a
        Lfe:
            int r8 = r0.a()
            int r8 = r8 + r3
            int r9 = r0.a()
            int r9 = r9 + r2
            int r10 = r0.f3145d
            int r2 = r8 - r10
            char[] r3 = r0.f3143b
            int r4 = r0.f3144c
            p242la.C5335f0.i(r3, r3, r4, r10, r8)
            int r8 = r0.f3144c
            int r8 = r8 + r2
            r0.f3144c = r8
            r0.f3145d = r9
        L11a:
            char[] r8 = r0.f3143b
            int r9 = r0.f3144c
            int r10 = r11.length()
            r11.getChars(r1, r10, r8, r9)
            int r8 = r0.f3144c
            int r9 = r11.length()
            int r9 = r9 + r8
            r0.f3144c = r9
            return
        L12f:
            java.lang.String r0 = r8.toString()
            r8.f3050a = r0
            r0 = 0
            r8.f3051b = r0
            r0 = -1
            r8.f3052c = r0
            r8.f3053d = r0
            r8.b(r9, r10, r11)
            return
    }

    public final java.lang.String toString() {
            r5 = this;
            E1.o r0 = r5.f3051b
            if (r0 != 0) goto L7
            java.lang.String r5 = r5.f3050a
            return r5
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.f3050a
            int r3 = r5.f3052c
            r4 = 0
            r1.append(r2, r4, r3)
            char[] r2 = r0.f3143b
            int r3 = r0.f3144c
            r1.append(r2, r4, r3)
            char[] r2 = r0.f3143b
            int r3 = r0.f3145d
            int r0 = r0.f3142a
            int r0 = r0 - r3
            r1.append(r2, r3, r0)
            java.lang.String r0 = r5.f3050a
            int r5 = r5.f3053d
            int r2 = r0.length()
            r1.append(r0, r5, r2)
            java.lang.String r5 = r1.toString()
            return r5
    }
}
