package D4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p450w4.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f2653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f2657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2659g;

    public a(java.util.List<byte[]> r9) {
            r8 = this;
            r8.<init>()
            C3.K r0 = new C3.K
            r0.<init>()
            r8.f2653a = r0
            int r0 = r9.size()
            r1 = 1062836634(0x3f59999a, float:0.85)
            java.lang.String r2 = "sans-serif"
            r3 = 0
            r4 = 1
            if (r0 != r4) goto La8
            java.lang.Object r0 = r9.get(r3)
            byte[] r0 = (byte[]) r0
            int r0 = r0.length
            r5 = 48
            if (r0 == r5) goto L2d
            java.lang.Object r0 = r9.get(r3)
            byte[] r0 = (byte[]) r0
            int r0 = r0.length
            r5 = 53
            if (r0 != r5) goto La8
        L2d:
            java.lang.Object r9 = r9.get(r3)
            byte[] r9 = (byte[]) r9
            r0 = 24
            r5 = r9[r0]
            r8.f2655c = r5
            r5 = 26
            r5 = r9[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r0 = r5 << 24
            r5 = 27
            r5 = r9[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r0 = r0 | r5
            r5 = 28
            r5 = r9[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            r0 = r0 | r5
            r5 = 29
            r5 = r9[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r0 = r0 | r5
            r8.f2656d = r0
            int r0 = r9.length
            r5 = 43
            int r0 = r0 - r5
            int r6 = C3.d0.f1720a
            java.lang.String r6 = new java.lang.String
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            r6.<init>(r9, r5, r0, r7)
            java.lang.String r0 = "Serif"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L73
            java.lang.String r2 = "serif"
        L73:
            r8.f2657e = r2
            r0 = 25
            r0 = r9[r0]
            int r0 = r0 * 20
            r8.f2659g = r0
            r2 = r9[r3]
            r2 = r2 & 32
            if (r2 == 0) goto L84
            r3 = r4
        L84:
            r8.f2654b = r3
            if (r3 == 0) goto La5
            r1 = 10
            r1 = r9[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r2 = 11
            r9 = r9[r2]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r9 | r1
            float r9 = (float) r9
            float r0 = (float) r0
            float r9 = r9 / r0
            r0 = 0
            r1 = 1064514355(0x3f733333, float:0.95)
            float r9 = C3.d0.i(r9, r0, r1)
            r8.f2658f = r9
            return
        La5:
            r8.f2658f = r1
            return
        La8:
            r8.f2655c = r3
            r9 = -1
            r8.f2656d = r9
            r8.f2657e = r2
            r8.f2654b = r3
            r8.f2658f = r1
            r8.f2659g = r9
            return
    }

    public static void c(android.text.SpannableStringBuilder r0, int r1, int r2, int r3, int r4, int r5) {
            if (r1 == r2) goto L13
            r2 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            int r1 = r1 >>> 8
            r1 = r1 | r2
            android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
            r2.<init>(r1)
            r1 = r5 | 33
            r0.setSpan(r2, r3, r4, r1)
        L13:
            return
    }

    public static void d(android.text.SpannableStringBuilder r5, int r6, int r7, int r8, int r9, int r10) {
            if (r6 == r7) goto L54
            r7 = r10 | 33
            r10 = r6 & 1
            r0 = 1
            r1 = 0
            if (r10 == 0) goto Lc
            r10 = r0
            goto Ld
        Lc:
            r10 = r1
        Ld:
            r2 = r6 & 2
            if (r2 == 0) goto L13
            r2 = r0
            goto L14
        L13:
            r2 = r1
        L14:
            if (r10 == 0) goto L2b
            if (r2 == 0) goto L22
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r4 = 3
            r3.<init>(r4)
            r5.setSpan(r3, r8, r9, r7)
            goto L36
        L22:
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r3.<init>(r0)
            r5.setSpan(r3, r8, r9, r7)
            goto L36
        L2b:
            if (r2 == 0) goto L36
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r4 = 2
            r3.<init>(r4)
            r5.setSpan(r3, r8, r9, r7)
        L36:
            r6 = r6 & 4
            if (r6 == 0) goto L3b
            goto L3c
        L3b:
            r0 = r1
        L3c:
            if (r0 == 0) goto L46
            android.text.style.UnderlineSpan r6 = new android.text.style.UnderlineSpan
            r6.<init>()
            r5.setSpan(r6, r8, r9, r7)
        L46:
            if (r0 != 0) goto L54
            if (r10 != 0) goto L54
            if (r2 != 0) goto L54
            android.text.style.StyleSpan r6 = new android.text.style.StyleSpan
            r6.<init>(r1)
            r5.setSpan(r6, r8, r9, r7)
        L54:
            return
    }

    @Override // p450w4.n
    public final void b(byte[] r18, int r19, int r20, w4.n.b r21, C3.InterfaceC0997o<p450w4.c> r22) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r22
            r3 = 1
            int r4 = r1 + r20
            C3.K r5 = r0.f2653a
            r6 = r18
            r5.L(r6, r4)
            r5.N(r1)
            int r1 = r5.a()
            r4 = 2
            r6 = 0
            if (r1 < r4) goto L1d
            r1 = r3
            goto L1e
        L1d:
            r1 = r6
        L1e:
            F3.m.n(r1)
            int r1 = r5.H()
            if (r1 != 0) goto L2a
            java.lang.String r1 = ""
            goto L3d
        L2a:
            int r7 = r5.f1639b
            java.nio.charset.Charset r8 = r5.J()
            int r9 = r5.f1639b
            int r9 = r9 - r7
            int r1 = r1 - r9
            if (r8 == 0) goto L37
            goto L39
        L37:
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
        L39:
            java.lang.String r1 = r5.y(r1, r8)
        L3d:
            boolean r7 = r1.isEmpty()
            if (r7 == 0) goto L5a
            w4.c r8 = new w4.c
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r9 = Uf.l0.f22820e
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8.<init>(r9, r10, r12)
            r2.accept(r8)
            return
        L5a:
            android.text.SpannableStringBuilder r9 = new android.text.SpannableStringBuilder
            r9.<init>(r1)
            int r13 = r9.length()
            r11 = 0
            r12 = 0
            int r10 = r0.f2655c
            r14 = 16711680(0xff0000, float:2.3418052E-38)
            d(r9, r10, r11, r12, r13, r14)
            int r13 = r9.length()
            r11 = -1
            int r10 = r0.f2656d
            c(r9, r10, r11, r12, r13, r14)
            int r1 = r9.length()
            java.lang.String r7 = "sans-serif"
            java.lang.String r8 = r0.f2657e
            if (r8 == r7) goto L8b
            android.text.style.TypefaceSpan r7 = new android.text.style.TypefaceSpan
            r7.<init>(r8)
            r8 = 16711713(0xff0021, float:2.3418098E-38)
            r9.setSpan(r7, r6, r1, r8)
        L8b:
            float r1 = r0.f2658f
        L8d:
            int r7 = r5.a()
            r8 = 8
            if (r7 < r8) goto L16e
            int r7 = r5.f1639b
            int r8 = r5.m()
            int r10 = r5.m()
            r11 = 1937013100(0x7374796c, float:1.936925E31)
            if (r10 != r11) goto L13c
            int r10 = r5.a()
            if (r10 < r4) goto Lac
            r10 = r3
            goto Lad
        Lac:
            r10 = r6
        Lad:
            F3.m.n(r10)
            int r15 = r5.H()
            r10 = r6
        Lb5:
            if (r10 >= r15) goto L139
            int r11 = r5.a()
            r12 = 12
            if (r11 < r12) goto Lc1
            r11 = r3
            goto Lc2
        Lc1:
            r11 = r6
        Lc2:
            F3.m.n(r11)
            int r12 = r5.H()
            int r11 = r5.H()
            r5.O(r4)
            r13 = r10
            int r10 = r5.A()
            r5.O(r3)
            int r16 = r5.m()
            int r14 = r9.length()
            r21 = r3
            java.lang.String r3 = ")."
            if (r11 <= r14) goto L103
            java.lang.String r14 = "Truncating styl end ("
            java.lang.String r6 = ") to cueText.length() ("
            java.lang.StringBuilder r6 = J3.C1334e.c(r11, r14, r6)
            int r11 = r9.length()
            r6.append(r11)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            C3.C1005x.g(r6)
            int r11 = r9.length()
        L103:
            if (r12 < r11) goto L123
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r10 = "Ignoring styl with start ("
            r6.<init>(r10)
            r6.append(r12)
            java.lang.String r10 = ") >= end ("
            r6.append(r10)
            r6.append(r11)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            C3.C1005x.g(r3)
            r6 = r13
            goto L132
        L123:
            r6 = r13
            r13 = r11
            int r11 = r0.f2655c
            r14 = 0
            d(r9, r10, r11, r12, r13, r14)
            int r11 = r0.f2656d
            r10 = r16
            c(r9, r10, r11, r12, r13, r14)
        L132:
            int r10 = r6 + 1
            r3 = r21
            r6 = 0
            goto Lb5
        L139:
            r21 = r3
            goto L165
        L13c:
            r21 = r3
            r3 = 1952608120(0x74626f78, float:7.176025E31)
            if (r10 != r3) goto L165
            boolean r3 = r0.f2654b
            if (r3 == 0) goto L165
            int r1 = r5.a()
            if (r1 < r4) goto L150
            r1 = r21
            goto L151
        L150:
            r1 = 0
        L151:
            F3.m.n(r1)
            int r1 = r5.H()
            float r1 = (float) r1
            int r3 = r0.f2659g
            float r3 = (float) r3
            float r1 = r1 / r3
            r3 = 0
            r6 = 1064514355(0x3f733333, float:0.95)
            float r1 = C3.d0.i(r1, r3, r6)
        L165:
            int r7 = r7 + r8
            r5.N(r7)
            r3 = r21
            r6 = 0
            goto L8d
        L16e:
            B3.a$a r0 = new B3.a$a
            r0.<init>()
            r0.f851a = r9
            r3 = 0
            r0.f852b = r3
            r0.f855e = r1
            r1 = 0
            r0.f856f = r1
            r0.f857g = r1
            B3.a r0 = r0.a()
            w4.c r3 = new w4.c
            Uf.l0 r4 = Uf.E.E(r0)
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.<init>(r4, r5, r7)
            r2.accept(r3)
            return
    }
}
