package C4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f1848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f1849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4.g f1853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String[] f1854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f1855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f1856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C4.c f1857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.lang.Integer> f1858k;
    public final java.util.HashMap<java.lang.String, java.lang.Integer> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.util.ArrayList f1859m;

    public c(java.lang.String r1, java.lang.String r2, long r3, long r5, C4.g r7, java.lang.String[] r8, java.lang.String r9, java.lang.String r10, C4.c r11) {
            r0 = this;
            r0.<init>()
            r0.f1848a = r1
            r0.f1849b = r2
            r0.f1856i = r10
            r0.f1853f = r7
            r0.f1854g = r8
            if (r2 == 0) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            r0.f1850c = r1
            r0.f1851d = r3
            r0.f1852e = r5
            r9.getClass()
            r0.f1855h = r9
            r0.f1857j = r11
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f1858k = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.l = r1
            return
    }

    public static C4.c a(java.lang.String r12) {
            C4.c r0 = new C4.c
            java.lang.String r1 = "\r\n"
            java.lang.String r2 = "\n"
            java.lang.String r12 = r12.replaceAll(r1, r2)
            java.lang.String r1 = " *\n *"
            java.lang.String r12 = r12.replaceAll(r1, r2)
            java.lang.String r1 = " "
            java.lang.String r12 = r12.replaceAll(r2, r1)
            java.lang.String r2 = "[ \t\\x0B\f\r]+"
            java.lang.String r2 = r12.replaceAll(r2, r1)
            r10 = 0
            r11 = 0
            r1 = 0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 0
            r8 = 0
            java.lang.String r9 = ""
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            return r0
    }

    public static android.text.SpannableStringBuilder e(java.lang.String r2, java.util.TreeMap r3) {
            boolean r0 = r3.containsKey(r2)
            if (r0 != 0) goto L16
            B3.a$a r0 = new B3.a$a
            r0.<init>()
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            r1.<init>()
            r0.b(r1)
            r3.put(r2, r0)
        L16:
            java.lang.Object r2 = r3.get(r2)
            B3.a$a r2 = (B3.a.C0012a) r2
            java.lang.CharSequence r2 = r2.f851a
            r2.getClass()
            android.text.SpannableStringBuilder r2 = (android.text.SpannableStringBuilder) r2
            return r2
    }

    public final C4.c b(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f1859m
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.get(r1)
            C4.c r0 = (C4.c) r0
            return r0
        Lb:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            r0.<init>()
            throw r0
    }

    public final int c() {
            r0 = this;
            java.util.ArrayList r0 = r0.f1859m
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.size()
            return r0
    }

    public final void d(java.util.TreeSet<java.lang.Long> r7, boolean r8) {
            r6 = this;
            java.lang.String r0 = "p"
            java.lang.String r1 = r6.f1848a
            boolean r0 = r0.equals(r1)
            java.lang.String r2 = "div"
            boolean r1 = r2.equals(r1)
            if (r8 != 0) goto L18
            if (r0 != 0) goto L18
            if (r1 == 0) goto L37
            java.lang.String r1 = r6.f1856i
            if (r1 == 0) goto L37
        L18:
            long r1 = r6.f1851d
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L2a
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r7.add(r1)
        L2a:
            long r1 = r6.f1852e
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L37
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r7.add(r1)
        L37:
            java.util.ArrayList r1 = r6.f1859m
            if (r1 != 0) goto L3c
            goto L5c
        L3c:
            r1 = 0
            r2 = r1
        L3e:
            java.util.ArrayList r3 = r6.f1859m
            int r3 = r3.size()
            if (r2 >= r3) goto L5c
            java.util.ArrayList r3 = r6.f1859m
            java.lang.Object r3 = r3.get(r2)
            C4.c r3 = (C4.c) r3
            if (r8 != 0) goto L55
            if (r0 == 0) goto L53
            goto L55
        L53:
            r4 = r1
            goto L56
        L55:
            r4 = 1
        L56:
            r3.d(r7, r4)
            int r2 = r2 + 1
            goto L3e
        L5c:
            return
    }

    public final boolean f(long r8) {
            r7 = this;
            long r0 = r7.f1851d
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            long r5 = r7.f1852e
            if (r4 != 0) goto L11
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 == 0) goto L29
        L11:
            int r7 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r7 > 0) goto L19
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 == 0) goto L29
        L19:
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 != 0) goto L21
            int r7 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r7 < 0) goto L29
        L21:
            int r7 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r7 > 0) goto L2b
            int r7 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r7 >= 0) goto L2b
        L29:
            r7 = 1
            return r7
        L2b:
            r7 = 0
            return r7
    }

    public final void g(long r3, java.lang.String r5, java.util.ArrayList r6) {
            r2 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = r2.f1855h
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb
            goto Lc
        Lb:
            r5 = r1
        Lc:
            boolean r0 = r2.f(r3)
            if (r0 == 0) goto L29
            java.lang.String r0 = "div"
            java.lang.String r1 = r2.f1848a
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L29
            java.lang.String r0 = r2.f1856i
            if (r0 == 0) goto L29
            android.util.Pair r2 = new android.util.Pair
            r2.<init>(r5, r0)
            r6.add(r2)
            return
        L29:
            r0 = 0
        L2a:
            int r1 = r2.c()
            if (r0 >= r1) goto L3a
            C4.c r1 = r2.b(r0)
            r1.g(r3, r5, r6)
            int r0 = r0 + 1
            goto L2a
        L3a:
            return
    }

    public final void h(long r21, java.util.Map r23, java.util.HashMap r24, java.lang.String r25, java.util.TreeMap r26) {
            r20 = this;
            r0 = r20
            r4 = r23
            r1 = -1
            r8 = 1
            boolean r2 = r20.f(r21)
            if (r2 != 0) goto Le
            goto L2f8
        Le:
            java.lang.String r2 = ""
            java.lang.String r3 = r0.f1855h
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1b
            r6 = r25
            goto L1c
        L1b:
            r6 = r3
        L1c:
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r0.l
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L26:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2db
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r7 = r3.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.util.HashMap<java.lang.String, java.lang.Integer> r9 = r0.f1858k
            boolean r10 = r9.containsKey(r7)
            if (r10 == 0) goto L4b
            java.lang.Object r9 = r9.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            goto L4c
        L4b:
            r9 = 0
        L4c:
            java.lang.Object r3 = r3.getValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r9 == r3) goto L2cd
            r10 = r26
            java.lang.Object r7 = r10.get(r7)
            B3.a$a r7 = (B3.a.C0012a) r7
            r7.getClass()
            r11 = r24
            java.lang.Object r12 = r11.get(r6)
            C4.e r12 = (C4.e) r12
            r12.getClass()
            C4.g r13 = r0.f1853f
            java.lang.String[] r14 = r0.f1854g
            C4.g r13 = C4.f.k(r13, r14, r4)
            java.lang.CharSequence r14 = r7.f851a
            android.text.SpannableStringBuilder r14 = (android.text.SpannableStringBuilder) r14
            if (r14 != 0) goto L84
            android.text.SpannableStringBuilder r14 = new android.text.SpannableStringBuilder
            r14.<init>()
            r7.b(r14)
        L84:
            if (r13 == 0) goto L2d1
            int r15 = r13.f1892h
            if (r15 != r1) goto L90
            int r5 = r13.f1893i
            if (r5 != r1) goto L90
            r5 = r1
            goto L9d
        L90:
            if (r15 != r8) goto L94
            r5 = r8
            goto L95
        L94:
            r5 = 0
        L95:
            int r15 = r13.f1893i
            if (r15 != r8) goto L9b
            r15 = 2
            goto L9c
        L9b:
            r15 = 0
        L9c:
            r5 = r5 | r15
        L9d:
            if (r5 == r1) goto Lc6
            android.text.style.StyleSpan r5 = new android.text.style.StyleSpan
            int r15 = r13.f1892h
            if (r15 != r1) goto Lad
            int r8 = r13.f1893i
            if (r8 != r1) goto Lac
            r15 = r1
            r8 = 1
            goto Lbd
        Lac:
            r8 = 1
        Lad:
            if (r15 != r8) goto Lb2
            r17 = r8
            goto Lb4
        Lb2:
            r17 = 0
        Lb4:
            int r15 = r13.f1893i
            if (r15 != r8) goto Lba
            r15 = 2
            goto Lbb
        Lba:
            r15 = 0
        Lbb:
            r15 = r17 | r15
        Lbd:
            r5.<init>(r15)
            r15 = 33
            r14.setSpan(r5, r9, r3, r15)
            goto Lc8
        Lc6:
            r15 = 33
        Lc8:
            int r5 = r13.f1890f
            if (r5 != r8) goto Ld4
            android.text.style.StrikethroughSpan r5 = new android.text.style.StrikethroughSpan
            r5.<init>()
            r14.setSpan(r5, r9, r3, r15)
        Ld4:
            int r5 = r13.f1891g
            if (r5 != r8) goto Le0
            android.text.style.UnderlineSpan r5 = new android.text.style.UnderlineSpan
            r5.<init>()
            r14.setSpan(r5, r9, r3, r15)
        Le0:
            boolean r5 = r13.f1887c
            if (r5 == 0) goto Lfb
            android.text.style.ForegroundColorSpan r5 = new android.text.style.ForegroundColorSpan
            boolean r8 = r13.f1887c
            if (r8 == 0) goto Lf3
            int r8 = r13.f1886b
            r5.<init>(r8)
            B3.h.f(r14, r5, r9, r3)
            goto Lfb
        Lf3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Font color has not been defined."
            r0.<init>(r1)
            throw r0
        Lfb:
            boolean r5 = r13.f1889e
            if (r5 == 0) goto L116
            android.text.style.BackgroundColorSpan r5 = new android.text.style.BackgroundColorSpan
            boolean r8 = r13.f1889e
            if (r8 == 0) goto L10e
            int r8 = r13.f1888d
            r5.<init>(r8)
            B3.h.f(r14, r5, r9, r3)
            goto L116
        L10e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Background color has not been defined."
            r0.<init>(r1)
            throw r0
        L116:
            java.lang.String r5 = r13.f1885a
            if (r5 == 0) goto L124
            android.text.style.TypefaceSpan r5 = new android.text.style.TypefaceSpan
            java.lang.String r8 = r13.f1885a
            r5.<init>(r8)
            B3.h.f(r14, r5, r9, r3)
        L124:
            C4.b r5 = r13.f1901r
            r8 = 3
            if (r5 == 0) goto L150
            int r15 = r5.f1845a
            if (r15 != r1) goto L13e
            int r12 = r12.f1883j
            r15 = 2
            if (r12 == r15) goto L138
            r15 = 1
            if (r12 != r15) goto L136
            goto L138
        L136:
            r12 = 1
            goto L139
        L138:
            r12 = r8
        L139:
            r15 = r12
            r12 = 1
        L13b:
            r18 = r1
            goto L141
        L13e:
            int r12 = r5.f1846b
            goto L13b
        L141:
            r1 = -2
            int r5 = r5.f1847c
            if (r5 != r1) goto L147
            r5 = 1
        L147:
            B3.i r1 = new B3.i
            r1.<init>(r15, r12, r5)
            B3.h.f(r14, r1, r9, r3)
            goto L152
        L150:
            r18 = r1
        L152:
            int r1 = r13.f1896m
            r15 = 2
            if (r1 == r15) goto L16b
            if (r1 == r8) goto L160
            r5 = 4
            if (r1 == r5) goto L160
        L15c:
            r15 = r18
            goto L20f
        L160:
            C4.a r1 = new C4.a
            r1.<init>()
            r15 = 33
            r14.setSpan(r1, r9, r3, r15)
            goto L15c
        L16b:
            C4.c r1 = r0.f1857j
        L16d:
            if (r1 == 0) goto L182
            C4.g r12 = r1.f1853f
            java.lang.String[] r15 = r1.f1854g
            C4.g r12 = C4.f.k(r12, r15, r4)
            if (r12 == 0) goto L17f
            int r12 = r12.f1896m
            r15 = 1
            if (r12 != r15) goto L17f
            goto L183
        L17f:
            C4.c r1 = r1.f1857j
            goto L16d
        L182:
            r1 = 0
        L183:
            if (r1 != 0) goto L186
            goto L15c
        L186:
            java.util.ArrayDeque r12 = new java.util.ArrayDeque
            r12.<init>()
            r12.push(r1)
        L18e:
            boolean r15 = r12.isEmpty()
            if (r15 != 0) goto L1c1
            java.lang.Object r15 = r12.pop()
            C4.c r15 = (C4.c) r15
            C4.g r5 = r15.f1853f
            java.lang.String[] r8 = r15.f1854g
            C4.g r5 = C4.f.k(r5, r8, r4)
            if (r5 == 0) goto L1ab
            int r5 = r5.f1896m
            r8 = 3
            if (r5 != r8) goto L1ab
            r5 = r15
            goto L1c2
        L1ab:
            int r5 = r15.c()
            r17 = 1
            int r5 = r5 + (-1)
        L1b3:
            if (r5 < 0) goto L1bf
            C4.c r8 = r15.b(r5)
            r12.push(r8)
            int r5 = r5 + (-1)
            goto L1b3
        L1bf:
            r8 = 3
            goto L18e
        L1c1:
            r5 = 0
        L1c2:
            if (r5 != 0) goto L1c5
            goto L15c
        L1c5:
            int r8 = r5.c()
            r15 = 1
            if (r8 != r15) goto L208
            r8 = 0
            C4.c r12 = r5.b(r8)
            java.lang.String r12 = r12.f1849b
            if (r12 == 0) goto L208
            C4.c r12 = r5.b(r8)
            java.lang.String r12 = r12.f1849b
            int r15 = C3.d0.f1720a
            C4.g r15 = r5.f1853f
            java.lang.String[] r5 = r5.f1854g
            C4.g r5 = C4.f.k(r15, r5, r4)
            if (r5 == 0) goto L1ec
            int r5 = r5.f1897n
            r15 = r18
            goto L1ef
        L1ec:
            r5 = r18
            r15 = r5
        L1ef:
            if (r5 != r15) goto L1fd
            C4.g r8 = r1.f1853f
            java.lang.String[] r1 = r1.f1854g
            C4.g r1 = C4.f.k(r8, r1, r4)
            if (r1 == 0) goto L1fd
            int r5 = r1.f1897n
        L1fd:
            B3.g r1 = new B3.g
            r1.<init>(r12, r5)
            r5 = 33
            r14.setSpan(r1, r9, r3, r5)
            goto L20f
        L208:
            r15 = r18
            java.lang.String r1 = "Skipping rubyText node without exactly one text child."
            C3.C1005x.f(r1)
        L20f:
            int r1 = r13.f1900q
            r8 = 1
            if (r1 != r8) goto L21c
            B3.e r1 = new B3.e
            r1.<init>()
            B3.h.f(r14, r1, r9, r3)
        L21c:
            int r1 = r13.f1894j
            r5 = 1120403456(0x42c80000, float:100.0)
            if (r1 == r8) goto L296
            r8 = 2
            if (r1 == r8) goto L287
            r8 = 3
            if (r1 == r8) goto L22e
            r19 = r2
            r16 = r5
            goto L2a6
        L22e:
            float r1 = r13.f1895k
            float r1 = r1 / r5
            java.lang.Class<android.text.style.RelativeSizeSpan> r8 = android.text.style.RelativeSizeSpan.class
            java.lang.Object[] r8 = r14.getSpans(r9, r3, r8)
            android.text.style.RelativeSizeSpan[] r8 = (android.text.style.RelativeSizeSpan[]) r8
            int r12 = r8.length
            r16 = r5
            r5 = 0
        L23d:
            if (r5 >= r12) goto L27a
            r15 = r8[r5]
            r19 = r2
            int r2 = r14.getSpanStart(r15)
            if (r2 > r9) goto L255
            int r2 = r14.getSpanEnd(r15)
            if (r2 < r3) goto L255
            float r2 = r15.getSizeChange()
            float r2 = r2 * r1
            r1 = r2
        L255:
            int r2 = r14.getSpanStart(r15)
            if (r2 != r9) goto L26f
            int r2 = r14.getSpanEnd(r15)
            if (r2 != r3) goto L26f
            int r2 = r14.getSpanFlags(r15)
            r4 = 33
            if (r2 != r4) goto L26c
            r14.removeSpan(r15)
        L26c:
            r17 = 1
            goto L272
        L26f:
            r4 = 33
            goto L26c
        L272:
            int r5 = r5 + 1
            r4 = r23
            r2 = r19
            r15 = -1
            goto L23d
        L27a:
            r19 = r2
            r4 = 33
            android.text.style.RelativeSizeSpan r2 = new android.text.style.RelativeSizeSpan
            r2.<init>(r1)
            r14.setSpan(r2, r9, r3, r4)
            goto L2a6
        L287:
            r19 = r2
            r16 = r5
            android.text.style.RelativeSizeSpan r1 = new android.text.style.RelativeSizeSpan
            float r2 = r13.f1895k
            r1.<init>(r2)
            B3.h.f(r14, r1, r9, r3)
            goto L2a6
        L296:
            r19 = r2
            r16 = r5
            android.text.style.AbsoluteSizeSpan r1 = new android.text.style.AbsoluteSizeSpan
            float r2 = r13.f1895k
            int r2 = (int) r2
            r15 = 1
            r1.<init>(r2, r15)
            B3.h.f(r14, r1, r9, r3)
        L2a6:
            java.lang.String r1 = "p"
            java.lang.String r2 = r0.f1848a
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L2d3
            float r1 = r13.f1902s
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L2c0
            r2 = -1028390912(0xffffffffc2b40000, float:-90.0)
            float r1 = r1 * r2
            float r1 = r1 / r16
            r7.f866q = r1
        L2c0:
            android.text.Layout$Alignment r1 = r13.f1898o
            if (r1 == 0) goto L2c6
            r7.f853c = r1
        L2c6:
            android.text.Layout$Alignment r1 = r13.f1899p
            if (r1 == 0) goto L2d3
            r7.f854d = r1
            goto L2d3
        L2cd:
            r11 = r24
            r10 = r26
        L2d1:
            r19 = r2
        L2d3:
            r4 = r23
            r2 = r19
            r1 = -1
            r8 = 1
            goto L26
        L2db:
            r8 = 0
        L2dc:
            r11 = r24
            r10 = r26
            int r1 = r0.c()
            if (r8 >= r1) goto L2f8
            C4.c r1 = r0.b(r8)
            r2 = r21
            r4 = r23
            r7 = r10
            r5 = r11
            r1.h(r2, r4, r5, r6, r7)
            r17 = 1
            int r8 = r8 + 1
            goto L2dc
        L2f8:
            return
    }

    public final void i(long r12, boolean r14, java.lang.String r15, java.util.TreeMap r16) {
            r11 = this;
            r5 = r16
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r11.f1858k
            r0.clear()
            java.util.HashMap<java.lang.String, java.lang.Integer> r6 = r11.l
            r6.clear()
            java.lang.String r1 = "metadata"
            java.lang.String r2 = r11.f1848a
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L18
            goto Lfa
        L18:
            java.lang.String r1 = ""
            java.lang.String r3 = r11.f1855h
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L24
            r4 = r15
            goto L25
        L24:
            r4 = r3
        L25:
            boolean r1 = r11.f1850c
            if (r1 == 0) goto L38
            if (r14 == 0) goto L38
            android.text.SpannableStringBuilder r12 = e(r4, r5)
            java.lang.String r11 = r11.f1849b
            r11.getClass()
            r12.append(r11)
            return
        L38:
            java.lang.String r1 = "br"
            boolean r1 = r1.equals(r2)
            r7 = 10
            if (r1 == 0) goto L4c
            if (r14 == 0) goto L4c
            android.text.SpannableStringBuilder r11 = e(r4, r5)
            r11.append(r7)
            return
        L4c:
            boolean r1 = r11.f(r12)
            if (r1 == 0) goto Lfa
            java.util.Set r1 = r5.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L5a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L83
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r8 = r3.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r3.getValue()
            B3.a$a r3 = (B3.a.C0012a) r3
            java.lang.CharSequence r3 = r3.f851a
            r3.getClass()
            int r3 = r3.length()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.put(r8, r3)
            goto L5a
        L83:
            java.lang.String r0 = "p"
            boolean r8 = r0.equals(r2)
            r9 = 0
            r10 = r9
        L8b:
            int r0 = r11.c()
            r1 = 1
            if (r10 >= r0) goto La6
            C4.c r0 = r11.b(r10)
            if (r14 != 0) goto L9e
            if (r8 == 0) goto L9b
            goto L9e
        L9b:
            r3 = r9
        L9c:
            r1 = r12
            goto La0
        L9e:
            r3 = r1
            goto L9c
        La0:
            r0.i(r1, r3, r4, r5)
            int r10 = r10 + 1
            goto L8b
        La6:
            if (r8 == 0) goto Lc9
            android.text.SpannableStringBuilder r11 = e(r4, r5)
            int r12 = r11.length()
            int r12 = r12 - r1
        Lb1:
            if (r12 < 0) goto Lbe
            char r13 = r11.charAt(r12)
            r14 = 32
            if (r13 != r14) goto Lbe
            int r12 = r12 + (-1)
            goto Lb1
        Lbe:
            if (r12 < 0) goto Lc9
            char r12 = r11.charAt(r12)
            if (r12 == r7) goto Lc9
            r11.append(r7)
        Lc9:
            java.util.Set r11 = r5.entrySet()
            java.util.Iterator r11 = r11.iterator()
        Ld1:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lfa
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getKey()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r12 = r12.getValue()
            B3.a$a r12 = (B3.a.C0012a) r12
            java.lang.CharSequence r12 = r12.f851a
            r12.getClass()
            int r12 = r12.length()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r6.put(r13, r12)
            goto Ld1
        Lfa:
            return
    }
}
