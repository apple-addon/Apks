package p411u1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final Z0.c a(int r9, p506z0.InterfaceC6988n r10, int r11) {
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r10.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            z0.J r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r1 = r10.y(r1)
            android.content.res.Resources r1 = (android.content.res.Resources) r1
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29975e
            java.lang.Object r2 = r10.y(r2)
            u1.d r2 = (p411u1.d) r2
            monitor-enter(r2)
            F.B<android.util.TypedValue> r3 = r2.f76396a     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r3 = r3.b(r9)     // Catch: java.lang.Throwable -> L3d
            android.util.TypedValue r3 = (android.util.TypedValue) r3     // Catch: java.lang.Throwable -> L3d
            r4 = 1
            if (r3 != 0) goto L40
            android.util.TypedValue r3 = new android.util.TypedValue     // Catch: java.lang.Throwable -> L3d
            r3.<init>()     // Catch: java.lang.Throwable -> L3d
            r1.getValue(r9, r3, r4)     // Catch: java.lang.Throwable -> L3d
            F.B<android.util.TypedValue> r5 = r2.f76396a     // Catch: java.lang.Throwable -> L3d
            int r6 = r5.d(r9)     // Catch: java.lang.Throwable -> L3d
            java.lang.Object[] r7 = r5.f3641c     // Catch: java.lang.Throwable -> L3d
            r8 = r7[r6]     // Catch: java.lang.Throwable -> L3d
            int[] r5 = r5.f3640b     // Catch: java.lang.Throwable -> L3d
            r5[r6] = r9     // Catch: java.lang.Throwable -> L3d
            r7[r6] = r3     // Catch: java.lang.Throwable -> L3d
            goto L40
        L3d:
            r9 = move-exception
            goto L12b
        L40:
            monitor-exit(r2)
            java.lang.CharSequence r2 = r3.string
            r5 = 0
            if (r2 == 0) goto Lc2
            java.lang.String r6 = ".xml"
            boolean r6 = Gj.A.H(r2, r6)
            if (r6 != r4) goto Lc2
            r11 = -1771798434(0xffffffff9664805e, float:-1.8458199E-25)
            r10.P(r11)
            android.content.res.Resources$Theme r11 = r0.getTheme()
            int r0 = r3.changingConfigurations
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29974d
            java.lang.Object r2 = r10.y(r2)
            u1.b r2 = (p411u1.b) r2
            u1.b$b r3 = new u1.b$b
            r3.<init>(r11, r9)
            java.util.HashMap<u1.b$b, java.lang.ref.WeakReference<u1.b$a>> r6 = r2.f76391a
            java.lang.Object r6 = r6.get(r3)
            java.lang.ref.WeakReference r6 = (java.lang.ref.WeakReference) r6
            if (r6 == 0) goto L77
            java.lang.Object r5 = r6.get()
            u1.b$a r5 = (u1.b.a) r5
        L77:
            if (r5 != 0) goto Lb8
            android.content.res.XmlResourceParser r9 = r1.getXml(r9)
            int r5 = r9.next()
        L81:
            r6 = 2
            if (r5 == r6) goto L8b
            if (r5 == r4) goto L8b
            int r5 = r9.next()
            goto L81
        L8b:
            if (r5 != r6) goto Lb0
            java.lang.String r4 = r9.getName()
            java.lang.String r5 = "vector"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto La8
            u1.b$a r5 = p411u1.f.a(r11, r1, r9, r0)
            java.util.HashMap<u1.b$b, java.lang.ref.WeakReference<u1.b$a>> r9 = r2.f76391a
            java.lang.ref.WeakReference r11 = new java.lang.ref.WeakReference
            r11.<init>(r5)
            r9.put(r3, r11)
            goto Lb8
        La8:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP"
            r9.<init>(r10)
            throw r9
        Lb0:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r10 = "No start tag found"
            r9.<init>(r10)
            throw r9
        Lb8:
            b1.d r9 = r5.f76392a
            b1.n r9 = p025b1.o.b(r9, r10)
            r10.J()
            return r9
        Lc2:
            r3 = -1771643000(0xffffffff9666df88, float:-1.8649786E-25)
            r10.P(r3)
            android.content.res.Resources$Theme r0 = r0.getTheme()
            boolean r3 = r10.O(r2)
            r6 = r11 & 14
            r6 = r6 ^ 6
            r7 = 4
            if (r6 <= r7) goto Ldd
            boolean r6 = r10.e(r9)
            if (r6 != 0) goto Le3
        Ldd:
            r11 = r11 & 6
            if (r11 != r7) goto Le2
            goto Le3
        Le2:
            r4 = 0
        Le3:
            r11 = r3 | r4
            boolean r0 = r10.O(r0)
            r11 = r11 | r0
            java.lang.Object r0 = r10.A()
            if (r11 != 0) goto Lf4
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r11) goto L10b
        Lf4:
            android.graphics.drawable.Drawable r9 = r1.getDrawable(r9, r5)     // Catch: java.lang.Exception -> L116
            java.lang.String r11 = "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable"
            kotlin.jvm.internal.l.e(r9, r11)     // Catch: java.lang.Exception -> L116
            android.graphics.drawable.BitmapDrawable r9 = (android.graphics.drawable.BitmapDrawable) r9     // Catch: java.lang.Exception -> L116
            android.graphics.Bitmap r9 = r9.getBitmap()     // Catch: java.lang.Exception -> L116
            V0.g r0 = new V0.g     // Catch: java.lang.Exception -> L116
            r0.<init>(r9)     // Catch: java.lang.Exception -> L116
            r10.t(r0)
        L10b:
            V0.O r0 = (V0.O) r0
            Z0.a r9 = new Z0.a
            r9.<init>(r0)
            r10.J()
            return r9
        L116:
            r9 = move-exception
            u1.e r10 = new u1.e
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Error attempting to load resource: "
            r11.<init>(r0)
            r11.append(r2)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11, r9)
            throw r10
        L12b:
            monitor-exit(r2)
            throw r9
    }
}
