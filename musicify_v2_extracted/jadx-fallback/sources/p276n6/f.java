package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p178i6.c f65739a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65740a = null;

        static {
                j6.c[] r0 = p198j6.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                j6.c r1 = p198j6.c.EXACT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                j6.c r1 = p198j6.c.INEXACT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                j6.c r1 = p198j6.c.AUTOMATIC     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                n6.f.a.f65740a = r0
                return
        }
    }

    static {
            i6.c r0 = new i6.c
            r1 = 0
            r0.<init>(r1)
            p276n6.f.f65739a = r0
            return
    }

    public static final boolean a(p178i6.g r3) {
            int[] r0 = n6.f.a.f65740a
            j6.c r1 = r3.f59595f
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L48
            r2 = 2
            if (r0 == r2) goto L47
            r2 = 3
            if (r0 != r2) goto L41
            i6.d r0 = r3.f59588D
            j6.h r0 = r0.f59575a
            j6.h r2 = r3.w
            if (r0 != 0) goto L20
            boolean r0 = r2 instanceof p198j6.b
            if (r0 == 0) goto L20
            goto L47
        L20:
            k6.a r3 = r3.f59592c
            boolean r0 = r3 instanceof p219k6.b
            if (r0 == 0) goto L48
            boolean r0 = r2 instanceof p198j6.k
            if (r0 == 0) goto L48
            k6.b r3 = (p219k6.b) r3
            android.view.View r0 = r3.getView()
            boolean r0 = r0 instanceof android.widget.ImageView
            if (r0 == 0) goto L48
            android.view.View r3 = r3.getView()
            j6.k r2 = (p198j6.k) r2
            android.view.View r0 = r2.getView()
            if (r3 != r0) goto L48
            goto L47
        L41:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L47:
            return r1
        L48:
            r3 = 0
            return r3
    }

    public static final android.graphics.drawable.Drawable b(p178i6.g r1, android.graphics.drawable.ColorDrawable r2, java.lang.Integer r3) {
            if (r2 != 0) goto L29
            r2 = 0
            if (r3 == 0) goto L29
            int r0 = r3.intValue()
            if (r0 != 0) goto Lc
            return r2
        Lc:
            android.content.Context r1 = r1.f59590a
            int r2 = r3.intValue()
            android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r2)
            if (r1 == 0) goto L19
            return r1
        L19:
            java.lang.String r1 = "Invalid resource ID: "
            java.lang.String r1 = F9.c.a(r2, r1)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L29:
            return r2
    }
}
