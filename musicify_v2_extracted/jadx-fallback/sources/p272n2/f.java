package p272n2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p272n2.g {
    public static android.graphics.fonts.Font b(android.graphics.fonts.FontFamily r5, int r6) {
            android.graphics.fonts.FontStyle r0 = new android.graphics.fonts.FontStyle
            r1 = r6 & 1
            if (r1 == 0) goto L9
            r1 = 700(0x2bc, float:9.81E-43)
            goto Lb
        L9:
            r1 = 400(0x190, float:5.6E-43)
        Lb:
            r6 = r6 & 2
            r2 = 1
            r3 = 0
            if (r6 == 0) goto L13
            r6 = r2
            goto L14
        L13:
            r6 = r3
        L14:
            r0.<init>(r1, r6)
            android.graphics.fonts.Font r6 = r5.getFont(r3)
            android.graphics.fonts.FontStyle r1 = r6.getStyle()
            int r1 = d(r0, r1)
        L23:
            int r3 = r5.getSize()
            if (r2 >= r3) goto L3c
            android.graphics.fonts.Font r3 = r5.getFont(r2)
            android.graphics.fonts.FontStyle r4 = r3.getStyle()
            int r4 = d(r0, r4)
            if (r4 >= r1) goto L39
            r6 = r3
            r1 = r4
        L39:
            int r2 = r2 + 1
            goto L23
        L3c:
            return r6
    }

    public static android.graphics.fonts.FontFamily c(p392t2.m[] r8, android.content.ContentResolver r9) {
            int r0 = r8.length
            r1 = 0
            r2 = 0
            r3 = r1
        L4:
            if (r2 >= r0) goto L4e
            r4 = r8[r2]
            android.net.Uri r5 = r4.f75858a     // Catch: java.io.IOException -> L4b
            java.lang.String r6 = "r"
            android.os.ParcelFileDescriptor r5 = r9.openFileDescriptor(r5, r6, r1)     // Catch: java.io.IOException -> L4b
            if (r5 != 0) goto L18
            if (r5 == 0) goto L4b
        L14:
            r5.close()     // Catch: java.io.IOException -> L4b
            goto L4b
        L18:
            android.graphics.fonts.Font$Builder r6 = new android.graphics.fonts.Font$Builder     // Catch: java.lang.Throwable -> L3c
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L3c
            int r7 = r4.f75860c     // Catch: java.lang.Throwable -> L3c
            android.graphics.fonts.Font$Builder r6 = r6.setWeight(r7)     // Catch: java.lang.Throwable -> L3c
            boolean r7 = r4.f75861d     // Catch: java.lang.Throwable -> L3c
            android.graphics.fonts.Font$Builder r6 = r6.setSlant(r7)     // Catch: java.lang.Throwable -> L3c
            int r4 = r4.f75859b     // Catch: java.lang.Throwable -> L3c
            android.graphics.fonts.Font$Builder r4 = r6.setTtcIndex(r4)     // Catch: java.lang.Throwable -> L3c
            android.graphics.fonts.Font r4 = r4.build()     // Catch: java.lang.Throwable -> L3c
            if (r3 != 0) goto L3e
            android.graphics.fonts.FontFamily$Builder r6 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.lang.Throwable -> L3c
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L3c
            r3 = r6
            goto L14
        L3c:
            r4 = move-exception
            goto L42
        L3e:
            r3.addFont(r4)     // Catch: java.lang.Throwable -> L3c
            goto L14
        L42:
            r5.close()     // Catch: java.lang.Throwable -> L46
            goto L4a
        L46:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch: java.io.IOException -> L4b
        L4a:
            throw r4     // Catch: java.io.IOException -> L4b
        L4b:
            int r2 = r2 + 1
            goto L4
        L4e:
            if (r3 != 0) goto L51
            return r1
        L51:
            android.graphics.fonts.FontFamily r8 = r3.build()
            return r8
    }

    public static int d(android.graphics.fonts.FontStyle r2, android.graphics.fonts.FontStyle r3) {
            int r0 = r2.getWeight()
            int r1 = r3.getWeight()
            int r0 = r0 - r1
            int r0 = java.lang.Math.abs(r0)
            int r0 = r0 / 100
            int r2 = r2.getSlant()
            int r3 = r3.getSlant()
            if (r2 != r3) goto L1b
            r2 = 0
            goto L1c
        L1b:
            r2 = 2
        L1c:
            int r0 = r0 + r2
            return r0
    }

    public final android.graphics.Typeface a(android.content.Context r4, java.util.List r5, int r6) {
            r3 = this;
            android.content.ContentResolver r3 = r4.getContentResolver()
            r4 = 0
            java.lang.Object r4 = r5.get(r4)     // Catch: java.lang.Exception -> L41
            t2.m[] r4 = (p392t2.m[]) r4     // Catch: java.lang.Exception -> L41
            android.graphics.fonts.FontFamily r4 = c(r4, r3)     // Catch: java.lang.Exception -> L41
            if (r4 != 0) goto L12
            goto L41
        L12:
            android.graphics.Typeface$CustomFallbackBuilder r0 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.lang.Exception -> L41
            r0.<init>(r4)     // Catch: java.lang.Exception -> L41
            r1 = 1
        L18:
            int r2 = r5.size()     // Catch: java.lang.Exception -> L41
            if (r1 >= r2) goto L30
            java.lang.Object r2 = r5.get(r1)     // Catch: java.lang.Exception -> L41
            t2.m[] r2 = (p392t2.m[]) r2     // Catch: java.lang.Exception -> L41
            android.graphics.fonts.FontFamily r2 = c(r2, r3)     // Catch: java.lang.Exception -> L41
            if (r2 == 0) goto L2d
            r0.addCustomFallback(r2)     // Catch: java.lang.Exception -> L41
        L2d:
            int r1 = r1 + 1
            goto L18
        L30:
            android.graphics.fonts.Font r3 = b(r4, r6)     // Catch: java.lang.Exception -> L41
            android.graphics.fonts.FontStyle r3 = r3.getStyle()     // Catch: java.lang.Exception -> L41
            android.graphics.Typeface$CustomFallbackBuilder r3 = r0.setStyle(r3)     // Catch: java.lang.Exception -> L41
            android.graphics.Typeface r3 = r3.build()     // Catch: java.lang.Exception -> L41
            return r3
        L41:
            r3 = 0
            return r3
    }
}
