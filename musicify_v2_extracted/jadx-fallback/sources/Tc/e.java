package Tc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Ic.k<android.net.Uri, android.graphics.drawable.Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ic.h<android.content.res.Resources.Theme> f21452b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f21453a;

    static {
            Ic.h r0 = new Ic.h
            Ic.h$a r1 = Ic.h.f7589e
            r2 = 0
            java.lang.String r3 = "com.bumptech.glide.load.resource.bitmap.Downsampler.Theme"
            r0.<init>(r3, r2, r1)
            Tc.e.f21452b = r0
            return
    }

    public e(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f21453a = r1
            return
    }

    @Override // Ic.k
    public final boolean a(android.net.Uri r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.String r0 = r1.getScheme()
            if (r0 == 0) goto L12
            java.lang.String r1 = "android.resource"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ Kc.v<android.graphics.drawable.Drawable> b(android.net.Uri r1, int r2, int r3, Ic.i r4) throws java.io.IOException {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            Kc.v r0 = r0.c(r1, r4)
            return r0
    }

    public final Kc.v c(android.net.Uri r8, Ic.i r9) {
            r7 = this;
            java.lang.String r0 = r8.getAuthority()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Lcc
            android.content.Context r7 = r7.f21453a
            java.lang.String r1 = r7.getPackageName()
            boolean r1 = r0.equals(r1)
            r2 = 0
            if (r1 == 0) goto L19
        L17:
            r1 = r7
            goto L2a
        L19:
            android.content.Context r1 = r7.createPackageContext(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            goto L2a
        L1e:
            r1 = move-exception
            java.lang.String r3 = r7.getPackageName()
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto Lc0
            goto L17
        L2a:
            java.util.List r3 = r8.getPathSegments()
            int r4 = r3.size()
            r5 = 2
            r6 = 1
            if (r4 != r5) goto L6d
            java.util.List r3 = r8.getPathSegments()
            java.lang.String r4 = r8.getAuthority()
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r3.get(r6)
            java.lang.String r3 = (java.lang.String) r3
            android.content.res.Resources r5 = r1.getResources()
            int r4 = r5.getIdentifier(r3, r2, r4)
            if (r4 != 0) goto L5e
            android.content.res.Resources r4 = android.content.res.Resources.getSystem()
            java.lang.String r5 = "android"
            int r4 = r4.getIdentifier(r3, r2, r5)
        L5e:
            if (r4 == 0) goto L61
            goto L83
        L61:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Failed to find resource id for: "
            java.lang.String r8 = J3.C.e(r8, r9)
            r7.<init>(r8)
            throw r7
        L6d:
            int r3 = r3.size()
            java.lang.String r4 = "Unrecognized Uri format: "
            if (r3 != r6) goto Lb6
            java.util.List r3 = r8.getPathSegments()
            java.lang.Object r2 = r3.get(r2)     // Catch: java.lang.NumberFormatException -> Lab
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.NumberFormatException -> Lab
            int r4 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> Lab
        L83:
            java.lang.String r8 = r7.getPackageName()
            boolean r8 = r0.equals(r8)
            r0 = 0
            if (r8 == 0) goto L97
            Ic.h<android.content.res.Resources$Theme> r8 = Tc.e.f21452b
            java.lang.Object r8 = r9.c(r8)
            android.content.res.Resources$Theme r8 = (android.content.res.Resources.Theme) r8
            goto L98
        L97:
            r8 = r0
        L98:
            if (r8 != 0) goto L9f
            android.graphics.drawable.Drawable r7 = Tc.b.a(r7, r1, r4, r0)
            goto La3
        L9f:
            android.graphics.drawable.Drawable r7 = Tc.b.a(r7, r7, r4, r8)
        La3:
            if (r7 == 0) goto Laa
            Tc.d r0 = new Tc.d
            r0.<init>(r7)
        Laa:
            return r0
        Lab:
            r7 = move-exception
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = J3.C.e(r8, r4)
            r9.<init>(r8, r7)
            throw r9
        Lb6:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = J3.C.e(r8, r4)
            r7.<init>(r8)
            throw r7
        Lc0:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Failed to obtain context or unrecognized Uri format for: "
            java.lang.String r8 = J3.C.e(r8, r9)
            r7.<init>(r8, r1)
            throw r7
        Lcc:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Package name for "
            r9.<init>(r0)
            r9.append(r8)
            java.lang.String r8 = " is null or empty"
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r7.<init>(r8)
            throw r7
    }
}
