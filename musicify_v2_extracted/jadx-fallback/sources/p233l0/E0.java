package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 implements java.lang.CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.CharSequence f63031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p233l0.H f63032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63034d;

    public static /* synthetic */ void b(p233l0.E0 r1, int r2, int r3, java.lang.CharSequence r4) {
            int r0 = r4.length()
            r1.a(r2, r3, r0, r4)
            return
    }

    public final void a(int r8, int r9, int r10, java.lang.CharSequence r11) {
            r7 = this;
            if (r8 > r9) goto L3
            goto L1c
        L3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start="
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r1 = " > end="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            R.d.a(r0)
        L1c:
            if (r10 < 0) goto L1f
            goto L30
        L1f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "textStart=0 > textEnd="
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            R.d.a(r0)
        L30:
            if (r8 < 0) goto L33
            goto L44
        L33:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start must be non-negative, but was "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            R.d.a(r0)
        L44:
            l0.H r0 = r7.f63032b
            r1 = 0
            if (r0 != 0) goto L8b
            int r0 = r10 + 128
            r2 = 255(0xff, float:3.57E-43)
            int r0 = java.lang.Math.max(r2, r0)
            char[] r2 = new char[r0]
            r3 = 64
            int r4 = java.lang.Math.min(r8, r3)
            java.lang.CharSequence r5 = r7.f63031a
            int r5 = r5.length()
            int r5 = r5 - r9
            int r3 = java.lang.Math.min(r5, r3)
            java.lang.CharSequence r5 = r7.f63031a
            int r6 = r8 - r4
            Ij.b.h(r5, r2, r1, r6, r8)
            java.lang.CharSequence r8 = r7.f63031a
            int r5 = r0 - r3
            int r3 = r3 + r9
            Ij.b.h(r8, r2, r5, r9, r3)
            Ij.b.h(r11, r2, r4, r1, r10)
            l0.H r8 = new l0.H
            int r4 = r4 + r10
            r8.<init>()
            r8.f63048a = r0
            r8.f63049b = r2
            r8.f63050c = r4
            r8.f63051d = r5
            r7.f63032b = r8
            r7.f63033c = r6
            r7.f63034d = r3
            return
        L8b:
            int r2 = r7.f63033c
            int r3 = r8 - r2
            int r2 = r9 - r2
            if (r3 < 0) goto L124
            int r4 = r0.f63048a
            int r5 = r0.a()
            int r4 = r4 - r5
            if (r2 <= r4) goto L9e
            goto L124
        L9e:
            int r7 = r2 - r3
            int r7 = r10 - r7
            int r8 = r0.a()
            if (r7 > r8) goto La9
            goto Ld5
        La9:
            int r8 = r0.a()
            int r7 = r7 - r8
            int r8 = r0.f63048a
        Lb0:
            int r8 = r8 * 2
            int r9 = r0.f63048a
            int r9 = r8 - r9
            if (r9 >= r7) goto Lb9
            goto Lb0
        Lb9:
            char[] r7 = new char[r8]
            char[] r9 = r0.f63049b
            int r4 = r0.f63050c
            p242la.C5335f0.i(r9, r7, r1, r1, r4)
            int r9 = r0.f63048a
            int r4 = r0.f63051d
            int r9 = r9 - r4
            int r5 = r8 - r9
            char[] r6 = r0.f63049b
            int r9 = r9 + r4
            p242la.C5335f0.i(r6, r7, r5, r4, r9)
            r0.f63049b = r7
            r0.f63048a = r8
            r0.f63051d = r5
        Ld5:
            int r7 = r0.f63050c
            if (r3 >= r7) goto Led
            if (r2 > r7) goto Led
            int r8 = r7 - r2
            char[] r9 = r0.f63049b
            int r4 = r0.f63051d
            int r4 = r4 - r8
            p242la.C5335f0.i(r9, r9, r4, r2, r7)
            r0.f63050c = r3
            int r7 = r0.f63051d
            int r7 = r7 - r8
            r0.f63051d = r7
            goto L117
        Led:
            if (r3 >= r7) goto Lfb
            if (r2 < r7) goto Lfb
            int r7 = r0.a()
            int r7 = r7 + r2
            r0.f63051d = r7
            r0.f63050c = r3
            goto L117
        Lfb:
            int r7 = r0.a()
            int r7 = r7 + r3
            int r8 = r0.a()
            int r8 = r8 + r2
            int r9 = r0.f63051d
            int r2 = r7 - r9
            char[] r3 = r0.f63049b
            int r4 = r0.f63050c
            p242la.C5335f0.i(r3, r3, r4, r9, r7)
            int r7 = r0.f63050c
            int r7 = r7 + r2
            r0.f63050c = r7
            r0.f63051d = r8
        L117:
            char[] r7 = r0.f63049b
            int r8 = r0.f63050c
            Ij.b.h(r11, r7, r8, r1, r10)
            int r7 = r0.f63050c
            int r7 = r7 + r10
            r0.f63050c = r7
            return
        L124:
            java.lang.String r0 = r7.toString()
            r7.f63031a = r0
            r0 = 0
            r7.f63032b = r0
            r0 = -1
            r7.f63033c = r0
            r7.f63034d = r0
            r7.a(r8, r9, r10, r11)
            return
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r5) {
            r4 = this;
            l0.H r0 = r4.f63032b
            if (r0 != 0) goto Lb
            java.lang.CharSequence r4 = r4.f63031a
            char r4 = r4.charAt(r5)
            return r4
        Lb:
            int r1 = r4.f63033c
            if (r5 >= r1) goto L16
            java.lang.CharSequence r4 = r4.f63031a
            char r4 = r4.charAt(r5)
            return r4
        L16:
            int r1 = r0.f63048a
            int r2 = r0.a()
            int r1 = r1 - r2
            int r2 = r4.f63033c
            int r3 = r1 + r2
            if (r5 >= r3) goto L36
            int r5 = r5 - r2
            int r4 = r0.f63050c
            if (r5 >= r4) goto L2d
            char[] r4 = r0.f63049b
            char r4 = r4[r5]
            return r4
        L2d:
            char[] r1 = r0.f63049b
            int r5 = r5 - r4
            int r4 = r0.f63051d
            int r5 = r5 + r4
            char r4 = r1[r5]
            return r4
        L36:
            java.lang.CharSequence r0 = r4.f63031a
            int r4 = r4.f63034d
            int r1 = r1 - r4
            int r1 = r1 + r2
            int r5 = r5 - r1
            char r4 = r0.charAt(r5)
            return r4
    }

    @Override // java.lang.CharSequence
    public final int length() {
            r3 = this;
            l0.H r0 = r3.f63032b
            if (r0 != 0) goto Lb
            java.lang.CharSequence r3 = r3.f63031a
            int r3 = r3.length()
            return r3
        Lb:
            java.lang.CharSequence r1 = r3.f63031a
            int r1 = r1.length()
            int r2 = r3.f63034d
            int r3 = r3.f63033c
            int r2 = r2 - r3
            int r1 = r1 - r2
            int r3 = r0.f63048a
            int r0 = r0.a()
            int r3 = r3 - r0
            int r3 = r3 + r1
            return r3
    }

    @Override // java.lang.CharSequence
    public final java.lang.CharSequence subSequence(int r1, int r2) {
            r0 = this;
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r0 = r0.subSequence(r1, r2)
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.lang.String toString() {
            r5 = this;
            l0.H r0 = r5.f63032b
            if (r0 != 0) goto Lb
            java.lang.CharSequence r5 = r5.f63031a
            java.lang.String r5 = r5.toString()
            return r5
        Lb:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.CharSequence r2 = r5.f63031a
            int r3 = r5.f63033c
            r4 = 0
            r1.append(r2, r4, r3)
            char[] r2 = r0.f63049b
            int r3 = r0.f63050c
            r1.append(r2, r4, r3)
            char[] r2 = r0.f63049b
            int r3 = r0.f63051d
            int r0 = r0.f63048a
            int r0 = r0 - r3
            r1.append(r2, r3, r0)
            java.lang.CharSequence r0 = r5.f63031a
            int r5 = r5.f63034d
            int r2 = r0.length()
            r1.append(r0, r5, r2)
            java.lang.String r5 = r1.toString()
            return r5
    }
}
