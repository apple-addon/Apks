package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.ThreadLocal<android.util.TypedValue> f65057a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.WeakHashMap<m2.g.b, android.util.SparseArray<m2.g.a>> f65058b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f65059c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.ColorStateList f65060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.res.Configuration f65061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f65062c;

        public a(android.content.res.ColorStateList r1, android.content.res.Configuration r2, android.content.res.Resources.Theme r3) {
                r0 = this;
                r0.<init>()
                r0.f65060a = r1
                r0.f65061b = r2
                if (r3 != 0) goto Lb
                r1 = 0
                goto Lf
            Lb:
                int r1 = r3.hashCode()
            Lf:
                r0.f65062c = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.Resources f65063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.res.Resources.Theme f65064b;

        public b(android.content.res.Resources r1, android.content.res.Resources.Theme r2) {
                r0 = this;
                r0.<init>()
                r0.f65063a = r1
                r0.f65064b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L27
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<m2.g$b> r3 = m2.g.b.class
                if (r3 == r2) goto L10
                goto L27
            L10:
                m2.g$b r5 = (m2.g.b) r5
                android.content.res.Resources r2 = r4.f65063a
                android.content.res.Resources r3 = r5.f65063a
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L27
                android.content.res.Resources$Theme r4 = r4.f65064b
                android.content.res.Resources$Theme r5 = r5.f65064b
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L27
                return r0
            L27:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                android.content.res.Resources r0 = r1.f65063a
                android.content.res.Resources$Theme r1 = r1.f65064b
                java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
                int r1 = java.util.Objects.hash(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public final void a(int r4) {
                r3 = this;
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                r0.<init>(r1)
                d9.a r1 = new d9.a
                r2 = 1
                r1.<init>(r4, r2, r3)
                r0.post(r1)
                return
        }

        public abstract void b(int r1);

        public abstract void c(android.graphics.Typeface r1);
    }

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            p253m2.g.f65057a = r0
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r1 = 0
            r0.<init>(r1)
            p253m2.g.f65058b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p253m2.g.f65059c = r0
            return
    }

    public static android.graphics.Typeface a(android.content.Context r7, int r8) throws android.content.res.Resources.NotFoundException {
            boolean r0 = r7.isRestricted()
            if (r0 == 0) goto L8
            r7 = 0
            return r7
        L8:
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r7
            r1 = r8
            android.graphics.Typeface r7 = b(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static android.graphics.Typeface b(android.content.Context r11, int r12, android.util.TypedValue r13, int r14, m2.g.c r15, boolean r16, boolean r17) {
            android.content.res.Resources r2 = r11.getResources()
            r0 = 1
            r2.getValue(r12, r13, r0)
            java.lang.CharSequence r0 = r13.string
            if (r0 == 0) goto Lbd
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "res/"
            boolean r0 = r4.startsWith(r0)
            r9 = 0
            r10 = -3
            if (r0 != 0) goto L21
            if (r15 == 0) goto L98
            r15.a(r10)
            goto L98
        L21:
            int r0 = r13.assetCookie
            F.w<java.lang.String, android.graphics.Typeface> r1 = p272n2.e.f65678b
            java.lang.String r0 = p272n2.e.d(r2, r12, r4, r0, r14)
            java.lang.Object r0 = r1.c(r0)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L46
            if (r15 == 0) goto L44
            android.os.Handler r11 = new android.os.Handler
            android.os.Looper r13 = android.os.Looper.getMainLooper()
            r11.<init>(r13)
            m2.h r13 = new m2.h
            r13.<init>(r15, r0)
            r11.post(r13)
        L44:
            r9 = r0
            goto L98
        L46:
            if (r17 == 0) goto L49
            goto L98
        L49:
            java.lang.String r0 = r4.toLowerCase()     // Catch: java.lang.Throwable -> L93
            java.lang.String r1 = ".xml"
            boolean r0 = r0.endsWith(r1)     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L72
            android.content.res.XmlResourceParser r0 = r2.getXml(r12)     // Catch: java.lang.Throwable -> L93
            m2.e$a r1 = p253m2.e.a(r0, r2)     // Catch: java.lang.Throwable -> L93
            if (r1 != 0) goto L65
            if (r15 == 0) goto L98
            r15.a(r10)     // Catch: java.lang.Throwable -> L93
            goto L98
        L65:
            int r5 = r13.assetCookie     // Catch: java.lang.Throwable -> L93
            r0 = r11
            r3 = r12
            r6 = r14
            r7 = r15
            r8 = r16
            android.graphics.Typeface r9 = p272n2.e.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L93
            goto L98
        L72:
            int r11 = r13.assetCookie     // Catch: java.lang.Throwable -> L93
            android.graphics.Typeface r11 = p272n2.e.c(r2, r12, r4, r11, r14)     // Catch: java.lang.Throwable -> L93
            if (r15 == 0) goto L8d
            if (r11 == 0) goto L8f
            android.os.Handler r13 = new android.os.Handler     // Catch: java.lang.Throwable -> L93
            android.os.Looper r14 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L93
            r13.<init>(r14)     // Catch: java.lang.Throwable -> L93
            m2.h r14 = new m2.h     // Catch: java.lang.Throwable -> L93
            r14.<init>(r15, r11)     // Catch: java.lang.Throwable -> L93
            r13.post(r14)     // Catch: java.lang.Throwable -> L93
        L8d:
            r9 = r11
            goto L98
        L8f:
            r15.a(r10)     // Catch: java.lang.Throwable -> L93
            goto L8d
        L93:
            if (r15 == 0) goto L98
            r15.a(r10)
        L98:
            if (r9 != 0) goto Lbc
            if (r15 != 0) goto Lbc
            if (r17 == 0) goto L9f
            goto Lbc
        L9f:
            android.content.res.Resources$NotFoundException r11 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Font resource ID #0x"
            r13.<init>(r14)
            java.lang.String r12 = java.lang.Integer.toHexString(r12)
            r13.append(r12)
            java.lang.String r12 = " could not be retrieved."
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r11.<init>(r12)
            throw r11
        Lbc:
            return r9
        Lbd:
            android.content.res.Resources$NotFoundException r11 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Resource \""
            r14.<init>(r15)
            java.lang.String r15 = r2.getResourceName(r12)
            r14.append(r15)
            java.lang.String r15 = "\" ("
            r14.append(r15)
            java.lang.String r12 = java.lang.Integer.toHexString(r12)
            r14.append(r12)
            java.lang.String r12 = ") is not a Font: "
            r14.append(r12)
            r14.append(r13)
            java.lang.String r12 = r14.toString()
            r11.<init>(r12)
            throw r11
    }
}
