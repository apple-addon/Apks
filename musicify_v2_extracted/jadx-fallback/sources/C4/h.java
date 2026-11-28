package C4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p450w4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4.c f1905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f1906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map<java.lang.String, C4.g> f1907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f1908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap f1909e;

    public h(C4.c r3, java.util.HashMap r4, java.util.HashMap r5, java.util.HashMap r6) {
            r2 = this;
            r2.<init>()
            r2.f1905a = r3
            r2.f1908d = r5
            r2.f1909e = r6
            java.util.Map r4 = java.util.Collections.unmodifiableMap(r4)
            r2.f1907c = r4
            java.util.TreeSet r4 = new java.util.TreeSet
            r4.<init>()
            r5 = 0
            r3.d(r4, r5)
            int r3 = r4.size()
            long[] r3 = new long[r3]
            java.util.Iterator r4 = r4.iterator()
        L22:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L38
            java.lang.Object r6 = r4.next()
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            int r6 = r5 + 1
            r3[r5] = r0
            r5 = r6
            goto L22
        L38:
            r2.f1906b = r3
            return
    }

    @Override // p450w4.h
    public final java.util.List<B3.a> getCues(long r11) {
            r10 = this;
            C4.c r0 = r10.f1905a
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.String r1 = r0.f1855h
            r0.g(r11, r1, r7)
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            r3 = 0
            java.lang.String r4 = r0.f1855h
            r1 = r11
            r0.i(r1, r3, r4, r5)
            java.util.HashMap r4 = r10.f1908d
            java.util.Map<java.lang.String, C4.g> r3 = r10.f1907c
            r6 = r5
            java.lang.String r5 = r0.f1855h
            r0.h(r1, r3, r4, r5, r6)
            r5 = r6
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r12 = r7.iterator()
        L2c:
            boolean r0 = r12.hasNext()
            r1 = 0
            if (r0 == 0) goto L88
            java.lang.Object r0 = r12.next()
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r2 = r0.second
            java.util.HashMap r3 = r10.f1909e
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L46
            goto L2c
        L46:
            byte[] r2 = android.util.Base64.decode(r2, r1)
            int r3 = r2.length
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeByteArray(r2, r1, r3)
            java.lang.Object r0 = r0.first
            java.lang.Object r0 = r4.get(r0)
            C4.e r0 = (C4.e) r0
            r0.getClass()
            B3.a$a r3 = new B3.a$a
            r3.<init>()
            r3.f852b = r2
            r2 = 0
            r3.f851a = r2
            float r2 = r0.f1875b
            r3.f858h = r2
            r3.f859i = r1
            float r2 = r0.f1876c
            r3.f855e = r2
            r3.f856f = r1
            int r1 = r0.f1878e
            r3.f857g = r1
            float r1 = r0.f1879f
            r3.l = r1
            float r1 = r0.f1880g
            r3.f862m = r1
            int r0 = r0.f1883j
            r3.f865p = r0
            B3.a r0 = r3.a()
            r11.add(r0)
            goto L2c
        L88:
            java.util.Set r10 = r5.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L90:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L1b2
            java.lang.Object r12 = r10.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r0 = r12.getKey()
            java.lang.Object r0 = r4.get(r0)
            C4.e r0 = (C4.e) r0
            r0.getClass()
            java.lang.Object r12 = r12.getValue()
            B3.a$a r12 = (B3.a.C0012a) r12
            java.lang.CharSequence r2 = r12.f851a
            r2.getClass()
            android.text.SpannableStringBuilder r2 = (android.text.SpannableStringBuilder) r2
            int r3 = r2.length()
            java.lang.Class<C4.a> r5 = C4.a.class
            java.lang.Object[] r3 = r2.getSpans(r1, r3, r5)
            C4.a[] r3 = (C4.a[]) r3
            int r5 = r3.length
            r6 = r1
        Lc4:
            if (r6 >= r5) goto Ld8
            r7 = r3[r6]
            int r8 = r2.getSpanStart(r7)
            int r7 = r2.getSpanEnd(r7)
            java.lang.String r9 = ""
            r2.replace(r8, r7, r9)
            int r6 = r6 + 1
            goto Lc4
        Ld8:
            r3 = r1
        Ld9:
            int r5 = r2.length()
            r6 = 32
            if (r3 >= r5) goto L103
            char r5 = r2.charAt(r3)
            if (r5 != r6) goto L100
            int r5 = r3 + 1
            r7 = r5
        Lea:
            int r8 = r2.length()
            if (r7 >= r8) goto Lf9
            char r8 = r2.charAt(r7)
            if (r8 != r6) goto Lf9
            int r7 = r7 + 1
            goto Lea
        Lf9:
            int r7 = r7 - r5
            if (r7 <= 0) goto L100
            int r7 = r7 + r3
            r2.delete(r3, r7)
        L100:
            int r3 = r3 + 1
            goto Ld9
        L103:
            int r3 = r2.length()
            r5 = 1
            if (r3 <= 0) goto L113
            char r3 = r2.charAt(r1)
            if (r3 != r6) goto L113
            r2.delete(r1, r5)
        L113:
            r3 = r1
        L114:
            int r7 = r2.length()
            int r7 = r7 - r5
            r8 = 10
            if (r3 >= r7) goto L133
            char r7 = r2.charAt(r3)
            if (r7 != r8) goto L130
            int r7 = r3 + 1
            char r8 = r2.charAt(r7)
            if (r8 != r6) goto L130
            int r8 = r3 + 2
            r2.delete(r7, r8)
        L130:
            int r3 = r3 + 1
            goto L114
        L133:
            int r3 = r2.length()
            if (r3 <= 0) goto L150
            int r3 = r2.length()
            int r3 = r3 - r5
            char r3 = r2.charAt(r3)
            if (r3 != r6) goto L150
            int r3 = r2.length()
            int r3 = r3 - r5
            int r7 = r2.length()
            r2.delete(r3, r7)
        L150:
            r3 = r1
        L151:
            int r7 = r2.length()
            int r7 = r7 - r5
            if (r3 >= r7) goto L16c
            char r7 = r2.charAt(r3)
            if (r7 != r6) goto L169
            int r7 = r3 + 1
            char r9 = r2.charAt(r7)
            if (r9 != r8) goto L169
            r2.delete(r3, r7)
        L169:
            int r3 = r3 + 1
            goto L151
        L16c:
            int r3 = r2.length()
            if (r3 <= 0) goto L189
            int r3 = r2.length()
            int r3 = r3 - r5
            char r3 = r2.charAt(r3)
            if (r3 != r8) goto L189
            int r3 = r2.length()
            int r3 = r3 - r5
            int r5 = r2.length()
            r2.delete(r3, r5)
        L189:
            float r2 = r0.f1876c
            r12.f855e = r2
            int r2 = r0.f1877d
            r12.f856f = r2
            int r2 = r0.f1878e
            r12.f857g = r2
            float r2 = r0.f1875b
            r12.f858h = r2
            float r2 = r0.f1879f
            r12.l = r2
            float r2 = r0.f1882i
            r12.f861k = r2
            int r2 = r0.f1881h
            r12.f860j = r2
            int r0 = r0.f1883j
            r12.f865p = r0
            B3.a r12 = r12.a()
            r11.add(r12)
            goto L90
        L1b2:
            return r11
    }

    @Override // p450w4.h
    public final long getEventTime(int r1) {
            r0 = this;
            long[] r0 = r0.f1906b
            r0 = r0[r1]
            return r0
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
            r0 = this;
            long[] r0 = r0.f1906b
            int r0 = r0.length
            return r0
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long r2) {
            r1 = this;
            long[] r1 = r1.f1906b
            r0 = 0
            int r2 = C3.d0.b(r1, r2, r0)
            int r1 = r1.length
            if (r2 >= r1) goto Lb
            return r2
        Lb:
            r1 = -1
            return r1
    }
}
