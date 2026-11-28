package Sf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: Sf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0205a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20625a = null;

        static {
                android.graphics.Bitmap$Config[] r0 = android.graphics.Bitmap.Config.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sf.a.C0205a.f20625a = r0
                return
        }
    }

    public static void a(java.lang.String r5, android.graphics.Bitmap r6) {
            java.lang.String r0 = "inputBitmap"
            kotlin.jvm.internal.l.g(r6, r0)
            android.graphics.Bitmap$Config r0 = r6.getConfig()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            if (r0 == r1) goto L3f
            android.graphics.Bitmap$Config r0 = r6.getConfig()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8
            if (r0 != r1) goto L16
            goto L3f
        L16:
            android.graphics.Bitmap$Config r6 = r6.getConfig()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RenderScript Toolkit. "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " supports only ARGB_8888 and ALPHA_8 bitmaps. "
            r0.append(r5)
            r0.append(r6)
            java.lang.String r5 = " provided."
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L3f:
            int r0 = r6.getWidth()
            int r1 = b(r6)
            int r1 = r1 * r0
            int r0 = r6.getRowBytes()
            if (r1 != r0) goto L4f
            return
        L4f:
            int r0 = r6.getRowBytes()
            int r1 = r6.getWidth()
            int r6 = b(r6)
            java.lang.String r2 = "RenderScript Toolkit "
            java.lang.String r3 = ". Only bitmaps with rowSize equal to the width * vectorSize are currently supported. Provided were rowBytes="
            java.lang.String r4 = ", width={"
            java.lang.StringBuilder r5 = J3.G.c(r2, r0, r5, r3, r4)
            r5.append(r1)
            java.lang.String r0 = ", and vectorSize="
            r5.append(r0)
            r5.append(r6)
            java.lang.String r6 = "."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public static final int b(android.graphics.Bitmap r2) {
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.l.g(r2, r0)
            android.graphics.Bitmap$Config r2 = r2.getConfig()
            if (r2 != 0) goto Ld
            r2 = -1
            goto L15
        Ld:
            int[] r0 = Sf.a.C0205a.f20625a
            int r2 = r2.ordinal()
            r2 = r0[r2]
        L15:
            r0 = 1
            if (r2 == r0) goto L24
            r1 = 2
            if (r2 != r1) goto L1c
            return r0
        L1c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "RenderScript Toolkit. Only ARGB_8888 and ALPHA_8 Bitmap are supported."
            r2.<init>(r0)
            throw r2
        L24:
            r2 = 4
            return r2
    }
}
