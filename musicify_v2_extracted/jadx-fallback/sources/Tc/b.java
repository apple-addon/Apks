package Tc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f21450a = true;

    public static android.graphics.drawable.Drawable a(android.content.Context r1, android.content.Context r2, int r3, android.content.res.Resources.Theme r4) {
            boolean r0 = Tc.b.f21450a     // Catch: java.lang.IllegalStateException -> L9 java.lang.NoClassDefFoundError -> L1e android.content.res.Resources.NotFoundException -> L21
            if (r0 == 0) goto L21
            android.graphics.drawable.Drawable r1 = b(r2, r3, r4)     // Catch: java.lang.IllegalStateException -> L9 java.lang.NoClassDefFoundError -> L1e android.content.res.Resources.NotFoundException -> L21
            return r1
        L9:
            r4 = move-exception
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r0 = r2.getPackageName()
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1d
            android.graphics.drawable.Drawable r1 = r2.getDrawable(r3)
            return r1
        L1d:
            throw r4
        L1e:
            r1 = 0
            Tc.b.f21450a = r1
        L21:
            if (r4 == 0) goto L24
            goto L28
        L24:
            android.content.res.Resources$Theme r4 = r2.getTheme()
        L28:
            android.content.res.Resources r1 = r2.getResources()
            java.lang.ThreadLocal<android.util.TypedValue> r2 = p253m2.g.f65057a
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r3, r4)
            return r1
    }

    public static android.graphics.drawable.Drawable b(android.content.Context r1, int r2, android.content.res.Resources.Theme r3) {
            if (r3 == 0) goto L15
            o.d r0 = new o.d
            r0.<init>(r1)
            r0.f66247b = r3
            android.content.res.Resources r1 = r3.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            r0.a(r1)
            r1 = r0
        L15:
            android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r2)
            return r1
    }
}
