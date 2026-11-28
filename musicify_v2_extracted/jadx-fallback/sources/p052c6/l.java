package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements p052c6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.Uri f36597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f36598b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c6.h.a<android.net.Uri> {
        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r2, p178i6.k r3) {
                r1 = this;
                android.net.Uri r2 = (android.net.Uri) r2
                java.lang.String r1 = r2.getScheme()
                java.lang.String r0 = "android.resource"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 != 0) goto L10
                r1 = 0
                return r1
            L10:
                c6.l r1 = new c6.l
                r1.<init>(r2, r3)
                return r1
        }
    }

    public l(android.net.Uri r1, p178i6.k r2) {
            r0 = this;
            r0.<init>()
            r0.f36597a = r1
            r0.f36598b = r2
            return
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r9) {
            r8 = this;
            android.net.Uri r9 = r8.f36597a
            java.lang.String r0 = r9.getAuthority()
            java.lang.String r1 = "Invalid android.resource URI: "
            if (r0 == 0) goto L129
            boolean r2 = Gj.A.Q(r0)
            if (r2 != 0) goto L11
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L129
            java.util.List r2 = r9.getPathSegments()
            java.lang.Object r2 = p042bi.v.m0(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L11f
            java.lang.Integer r2 = Gj.v.q(r2)
            if (r2 == 0) goto L11f
            int r9 = r2.intValue()
            i6.k r8 = r8.f36598b
            android.content.Context r1 = r8.f59636a
            java.lang.String r2 = r1.getPackageName()
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L3d
            android.content.res.Resources r2 = r1.getResources()
            goto L45
        L3d:
            android.content.pm.PackageManager r2 = r1.getPackageManager()
            android.content.res.Resources r2 = r2.getResourcesForApplication(r0)
        L45:
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r4 = 1
            r2.getValue(r9, r3, r4)
            java.lang.CharSequence r3 = r3.string
            r5 = 6
            r6 = 47
            r7 = 0
            int r5 = Gj.A.R(r3, r6, r7, r5)
            int r6 = r3.length()
            java.lang.CharSequence r3 = r3.subSequence(r5, r6)
            java.lang.String r3 = r3.toString()
            android.webkit.MimeTypeMap r5 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r3 = p276n6.g.b(r5, r3)
            java.lang.String r5 = "text/xml"
            boolean r5 = kotlin.jvm.internal.l.c(r3, r5)
            if (r5 == 0) goto Lf5
            java.lang.String r3 = r1.getPackageName()
            boolean r0 = r0.equals(r3)
            java.lang.String r3 = "Invalid resource ID: "
            if (r0 == 0) goto L95
            android.graphics.drawable.Drawable r0 = Bj.a.f(r1, r9)
            if (r0 == 0) goto L87
            goto Lb5
        L87:
            java.lang.String r8 = F9.c.a(r9, r3)
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L95:
            android.content.res.XmlResourceParser r0 = r2.getXml(r9)
            int r5 = r0.next()
        L9d:
            r6 = 2
            if (r5 == r6) goto La7
            if (r5 == r4) goto La7
            int r5 = r0.next()
            goto L9d
        La7:
            if (r5 != r6) goto Led
            android.content.res.Resources$Theme r0 = r1.getTheme()
            java.lang.ThreadLocal<android.util.TypedValue> r5 = p253m2.g.f65057a
            android.graphics.drawable.Drawable r0 = r2.getDrawable(r9, r0)
            if (r0 == 0) goto Ldf
        Lb5:
            boolean r9 = r0 instanceof android.graphics.drawable.VectorDrawable
            if (r9 != 0) goto Lbf
            boolean r9 = r0 instanceof p451w5.f
            if (r9 == 0) goto Lbe
            goto Lbf
        Lbe:
            r4 = r7
        Lbf:
            c6.f r9 = new c6.f
            if (r4 == 0) goto Ld9
            android.graphics.Bitmap$Config r2 = r8.f59637b
            j6.g r3 = r8.f59639d
            j6.f r5 = r8.f59640e
            boolean r8 = r8.f59641f
            android.graphics.Bitmap r8 = p276n6.i.a(r0, r2, r3, r5, r8)
            android.content.res.Resources r0 = r1.getResources()
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            r1.<init>(r0, r8)
            r0 = r1
        Ld9:
            Z5.f r8 = Z5.f.DISK
            r9.<init>(r0, r4, r8)
            return r9
        Ldf:
            java.lang.String r8 = F9.c.a(r9, r3)
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        Led:
            org.xmlpull.v1.XmlPullParserException r8 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r9 = "No start tag found."
            r8.<init>(r9)
            throw r8
        Lf5:
            android.util.TypedValue r8 = new android.util.TypedValue
            r8.<init>()
            java.io.InputStream r9 = r2.openRawResource(r9, r8)
            c6.m r0 = new c6.m
            wk.r r9 = wk.v.f(r9)
            wk.C r9 = wk.v.b(r9)
            Z5.s r2 = new Z5.s
            int r8 = r8.density
            r2.<init>(r8)
            Z5.t r8 = new Z5.t
            Z5.r r4 = new Z5.r
            r4.<init>(r1)
            r8.<init>(r9, r4, r2)
            Z5.f r9 = Z5.f.DISK
            r0.<init>(r8, r3, r9)
            return r0
        L11f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = J3.C.e(r9, r1)
            r8.<init>(r9)
            throw r8
        L129:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = J3.C.e(r9, r1)
            r8.<init>(r9)
            throw r8
    }
}
