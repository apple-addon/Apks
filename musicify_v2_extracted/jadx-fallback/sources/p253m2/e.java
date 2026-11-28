package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements m2.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m2.e.c[] f65044a;

        public b(m2.e.c[] r1) {
                r0 = this;
                r0.<init>()
                r0.f65044a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f65045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f65046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f65047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f65048d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f65049e;

        public c(int r1, int r2, int r3, java.lang.String r4, java.lang.String r5, boolean r6) {
                r0 = this;
                r0.<init>()
                r0.f65045a = r1
                r0.f65046b = r6
                r0.f65047c = r5
                r0.f65048d = r2
                r0.f65049e = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements m2.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p392t2.f f65050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p392t2.f f65051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f65052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f65053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f65054e;

        public d(p392t2.f r1, p392t2.f r2, int r3, int r4, java.lang.String r5) {
                r0 = this;
                r0.<init>()
                r0.f65050a = r1
                r0.f65051b = r2
                r0.f65053d = r3
                r0.f65052c = r4
                r0.f65054e = r5
                return
        }
    }

    public static m2.e.a a(android.content.res.XmlResourceParser r24, android.content.res.Resources r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r0 = r25
        L2:
            int r1 = r24.next()
            r2 = 1
            r3 = 2
            if (r1 == r3) goto Ld
            if (r1 == r2) goto Ld
            goto L2
        Ld:
            if (r1 != r3) goto L136
            r1 = 0
            java.lang.String r4 = "font-family"
            r5 = r24
            r5.require(r3, r1, r4)
            java.lang.String r6 = r5.getName()
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L130
            android.util.AttributeSet r4 = android.util.Xml.asAttributeSet(r5)
            int[] r6 = p194j2.a.f59997b
            android.content.res.TypedArray r4 = r0.obtainAttributes(r4, r6)
            r6 = 0
            java.lang.String r7 = r4.getString(r6)
            r8 = 5
            java.lang.String r9 = r4.getString(r8)
            r10 = 6
            java.lang.String r11 = r4.getString(r10)
            java.lang.String r12 = r4.getString(r3)
            int r13 = r4.getResourceId(r2, r6)
            r14 = 3
            int r18 = r4.getInteger(r14, r2)
            r15 = 4
            r16 = r1
            r1 = 500(0x1f4, float:7.0E-43)
            int r19 = r4.getInteger(r15, r1)
            r1 = 7
            java.lang.String r20 = r4.getString(r1)
            r4.recycle()
            if (r7 == 0) goto L85
            if (r9 == 0) goto L85
            if (r11 == 0) goto L85
        L5e:
            int r1 = r5.next()
            if (r1 == r14) goto L68
            c(r5)
            goto L5e
        L68:
            java.util.List r0 = b(r0, r13)
            if (r12 == 0) goto L76
            t2.f r1 = new t2.f
            r1.<init>(r7, r9, r0, r12)
            r17 = r1
            goto L78
        L76:
            r17 = r16
        L78:
            m2.e$d r15 = new m2.e$d
            t2.f r1 = new t2.f
            r1.<init>(r7, r9, r0, r11)
            r16 = r1
            r15.<init>(r16, r17, r18, r19, r20)
            return r15
        L85:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L8a:
            int r7 = r5.next()
            if (r7 == r14) goto L11b
            int r7 = r5.getEventType()
            if (r7 == r3) goto L97
            goto L8a
        L97:
            java.lang.String r7 = r5.getName()
            java.lang.String r9 = "font"
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L116
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r5)
            int[] r9 = p194j2.a.f59998c
            android.content.res.TypedArray r7 = r0.obtainAttributes(r7, r9)
            r9 = 8
            boolean r11 = r7.hasValue(r9)
            if (r11 == 0) goto Lb6
            goto Lb7
        Lb6:
            r9 = r2
        Lb7:
            r11 = 400(0x190, float:5.6E-43)
            int r18 = r7.getInt(r9, r11)
            boolean r9 = r7.hasValue(r10)
            if (r9 == 0) goto Lc5
            r9 = r10
            goto Lc6
        Lc5:
            r9 = r3
        Lc6:
            int r9 = r7.getInt(r9, r6)
            if (r2 != r9) goto Lcf
            r23 = r2
            goto Ld1
        Lcf:
            r23 = r6
        Ld1:
            r9 = 9
            boolean r11 = r7.hasValue(r9)
            if (r11 == 0) goto Lda
            goto Ldb
        Lda:
            r9 = r14
        Ldb:
            boolean r11 = r7.hasValue(r1)
            if (r11 == 0) goto Le3
            r11 = r1
            goto Le4
        Le3:
            r11 = r15
        Le4:
            java.lang.String r22 = r7.getString(r11)
            int r19 = r7.getInt(r9, r6)
            boolean r9 = r7.hasValue(r8)
            if (r9 == 0) goto Lf4
            r9 = r8
            goto Lf5
        Lf4:
            r9 = r6
        Lf5:
            int r20 = r7.getResourceId(r9, r6)
            java.lang.String r21 = r7.getString(r9)
            r7.recycle()
        L100:
            int r7 = r5.next()
            if (r7 == r14) goto L10a
            c(r5)
            goto L100
        L10a:
            m2.e$c r17 = new m2.e$c
            r17.<init>(r18, r19, r20, r21, r22, r23)
            r7 = r17
            r4.add(r7)
            goto L8a
        L116:
            c(r5)
            goto L8a
        L11b:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L122
            return r16
        L122:
            m2.e$b r0 = new m2.e$b
            m2.e$c[] r1 = new m2.e.c[r6]
            java.lang.Object[] r1 = r4.toArray(r1)
            m2.e$c[] r1 = (m2.e.c[]) r1
            r0.<init>(r1)
            return r0
        L130:
            r16 = r1
            c(r5)
            return r16
        L136:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "No start tag found"
            r0.<init>(r1)
            throw r0
    }

    public static java.util.List<java.util.List<byte[]>> b(android.content.res.Resources r8, int r9) {
            if (r9 != 0) goto L5
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            return r8
        L5:
            android.content.res.TypedArray r0 = r8.obtainTypedArray(r9)
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            java.util.List r8 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L15
            r0.recycle()
            return r8
        L15:
            r8 = move-exception
            goto L70
        L17:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            r2 = 0
            int r3 = r0.getType(r2)     // Catch: java.lang.Throwable -> L15
            r4 = 1
            if (r3 != r4) goto L50
            r9 = r2
        L25:
            int r3 = r0.length()     // Catch: java.lang.Throwable -> L15
            if (r9 >= r3) goto L6c
            int r3 = r0.getResourceId(r9, r2)     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L4d
            java.lang.String[] r3 = r8.getStringArray(r3)     // Catch: java.lang.Throwable -> L15
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15
            r4.<init>()     // Catch: java.lang.Throwable -> L15
            int r5 = r3.length     // Catch: java.lang.Throwable -> L15
            r6 = r2
        L3c:
            if (r6 >= r5) goto L4a
            r7 = r3[r6]     // Catch: java.lang.Throwable -> L15
            byte[] r7 = android.util.Base64.decode(r7, r2)     // Catch: java.lang.Throwable -> L15
            r4.add(r7)     // Catch: java.lang.Throwable -> L15
            int r6 = r6 + 1
            goto L3c
        L4a:
            r1.add(r4)     // Catch: java.lang.Throwable -> L15
        L4d:
            int r9 = r9 + 1
            goto L25
        L50:
            java.lang.String[] r8 = r8.getStringArray(r9)     // Catch: java.lang.Throwable -> L15
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15
            r9.<init>()     // Catch: java.lang.Throwable -> L15
            int r3 = r8.length     // Catch: java.lang.Throwable -> L15
            r4 = r2
        L5b:
            if (r4 >= r3) goto L69
            r5 = r8[r4]     // Catch: java.lang.Throwable -> L15
            byte[] r5 = android.util.Base64.decode(r5, r2)     // Catch: java.lang.Throwable -> L15
            r9.add(r5)     // Catch: java.lang.Throwable -> L15
            int r4 = r4 + 1
            goto L5b
        L69:
            r1.add(r9)     // Catch: java.lang.Throwable -> L15
        L6c:
            r0.recycle()
            return r1
        L70:
            r0.recycle()
            throw r8
    }

    public static void c(android.content.res.XmlResourceParser r3) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r0 = 1
        L1:
            if (r0 <= 0) goto L14
            int r1 = r3.next()
            r2 = 2
            if (r1 == r2) goto L11
            r2 = 3
            if (r1 == r2) goto Le
            goto L1
        Le:
            int r0 = r0 + (-1)
            goto L1
        L11:
            int r0 = r0 + 1
            goto L1
        L14:
            return
    }
}
