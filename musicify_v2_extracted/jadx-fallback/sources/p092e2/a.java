package p092e2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0664a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57080a = null;

        static {
                androidx.constraintlayout.widget.a$b[] r0 = androidx.constraintlayout.widget.a.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p092e2.a.C0664a.f57080a = r0
                androidx.constraintlayout.widget.a$b r1 = androidx.constraintlayout.widget.a.b.INT_TYPE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = p092e2.a.C0664a.f57080a     // Catch: java.lang.NoSuchFieldError -> L1d
                androidx.constraintlayout.widget.a$b r1 = androidx.constraintlayout.widget.a.b.FLOAT_TYPE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = p092e2.a.C0664a.f57080a     // Catch: java.lang.NoSuchFieldError -> L28
                androidx.constraintlayout.widget.a$b r1 = androidx.constraintlayout.widget.a.b.COLOR_DRAWABLE_TYPE     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = p092e2.a.C0664a.f57080a     // Catch: java.lang.NoSuchFieldError -> L33
                androidx.constraintlayout.widget.a$b r1 = androidx.constraintlayout.widget.a.b.COLOR_TYPE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = p092e2.a.C0664a.f57080a     // Catch: java.lang.NoSuchFieldError -> L3e
                androidx.constraintlayout.widget.a$b r1 = androidx.constraintlayout.widget.a.b.STRING_TYPE     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = p092e2.a.C0664a.f57080a     // Catch: java.lang.NoSuchFieldError -> L49
                androidx.constraintlayout.widget.a$b r1 = androidx.constraintlayout.widget.a.b.BOOLEAN_TYPE     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = p092e2.a.C0664a.f57080a     // Catch: java.lang.NoSuchFieldError -> L54
                androidx.constraintlayout.widget.a$b r1 = androidx.constraintlayout.widget.a.b.DIMENSION_TYPE     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    public static int a(int r1) {
            int r0 = r1 >> 31
            int r0 = ~r0
            r1 = r1 & r0
            int r1 = r1 + (-255)
            int r0 = r1 >> 31
            r1 = r1 & r0
            int r1 = r1 + 255
            return r1
    }

    public static void b(androidx.constraintlayout.widget.a r13, android.view.View r14, float[] r15) {
            java.lang.String r0 = "unable to interpolate strings "
            java.lang.Class r1 = r14.getClass()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "set"
            r2.<init>(r3)
            java.lang.String r3 = r13.f30274b
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            int[] r3 = p092e2.a.C0664a.f57080a     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            androidx.constraintlayout.widget.a$b r4 = r13.f30275c     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r4 = r4.ordinal()     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r3 = r3[r4]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r4 = 3
            r5 = 2
            java.lang.Class r6 = java.lang.Integer.TYPE
            java.lang.Class r7 = java.lang.Float.TYPE
            r8 = 1
            r9 = 4601859982876761367(0x3fdd1745d1745d17, double:0.45454545454545453)
            r11 = 0
            r12 = 1132396544(0x437f0000, float:255.0)
            switch(r3) {
                case 1: goto L13e;
                case 2: goto L128;
                case 3: goto Ld3;
                case 4: goto L84;
                case 5: goto L70;
                case 6: goto L50;
                case 7: goto L34;
                default: goto L32;
            }
        L32:
            goto L167
        L34:
            java.lang.Class[] r13 = new java.lang.Class[]{r7}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.reflect.Method r13 = r1.getMethod(r2, r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r15 = r15[r11]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Float r15 = java.lang.Float.valueOf(r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r13.invoke(r14, r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            return
        L4a:
            r13 = move-exception
            goto L15a
        L4d:
            r13 = move-exception
            goto L161
        L50:
            java.lang.Class r13 = java.lang.Boolean.TYPE     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Class[] r13 = new java.lang.Class[]{r13}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.reflect.Method r13 = r1.getMethod(r2, r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r15 = r15[r11]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r0 = 1056964608(0x3f000000, float:0.5)
            int r15 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r15 <= 0) goto L63
            goto L64
        L63:
            r8 = r11
        L64:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r13.invoke(r14, r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            return
        L70:
            java.lang.RuntimeException r15 = new java.lang.RuntimeException     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r1.<init>(r0)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.String r13 = r13.f30274b     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r1.append(r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.String r13 = r1.toString()     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r15.<init>(r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            throw r15     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
        L84:
            java.lang.Class[] r13 = new java.lang.Class[]{r6}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.reflect.Method r13 = r1.getMethod(r2, r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r0 = r15[r11]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r0 = (double) r0     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r0 = java.lang.Math.pow(r0, r9)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r0 = (float) r0     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r0 = r0 * r12
            int r0 = (int) r0     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r0 = a(r0)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r1 = r15[r8]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r1 = (double) r1     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r1 = java.lang.Math.pow(r1, r9)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r1 = (float) r1     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r1 = r1 * r12
            int r1 = (int) r1     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r1 = a(r1)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r2 = r15[r5]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r2 = (double) r2     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r2 = java.lang.Math.pow(r2, r9)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r2 = (float) r2     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r2 = r2 * r12
            int r2 = (int) r2     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r2 = a(r2)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r15 = r15[r4]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r15 = r15 * r12
            int r15 = (int) r15     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r15 = a(r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r15 = r15 << 24
            int r0 = r0 << 16
            r15 = r15 | r0
            int r0 = r1 << 8
            r15 = r15 | r0
            r15 = r15 | r2
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r13.invoke(r14, r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            return
        Ld3:
            java.lang.Class<android.graphics.drawable.Drawable> r13 = android.graphics.drawable.Drawable.class
            java.lang.Class[] r13 = new java.lang.Class[]{r13}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.reflect.Method r13 = r1.getMethod(r2, r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r0 = r15[r11]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r0 = (double) r0     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r0 = java.lang.Math.pow(r0, r9)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r0 = (float) r0     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r0 = r0 * r12
            int r0 = (int) r0     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r0 = a(r0)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r1 = r15[r8]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r1 = (double) r1     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r1 = java.lang.Math.pow(r1, r9)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r1 = (float) r1     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r1 = r1 * r12
            int r1 = (int) r1     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r1 = a(r1)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r2 = r15[r5]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r2 = (double) r2     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            double r2 = java.lang.Math.pow(r2, r9)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r2 = (float) r2     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r2 = r2 * r12
            int r2 = (int) r2     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r2 = a(r2)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r15 = r15[r4]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            float r15 = r15 * r12
            int r15 = (int) r15     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r15 = a(r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r15 = r15 << 24
            int r0 = r0 << 16
            r15 = r15 | r0
            int r0 = r1 << 8
            r15 = r15 | r0
            r15 = r15 | r2
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r0.<init>()     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r0.setColor(r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Object[] r15 = new java.lang.Object[]{r0}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r13.invoke(r14, r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            return
        L128:
            java.lang.Class[] r13 = new java.lang.Class[]{r7}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.reflect.Method r13 = r1.getMethod(r2, r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r15 = r15[r11]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Float r15 = java.lang.Float.valueOf(r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r13.invoke(r14, r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            return
        L13e:
            java.lang.Class[] r13 = new java.lang.Class[]{r6}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.reflect.Method r13 = r1.getMethod(r2, r13)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r15 = r15[r11]     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            int r15 = (int) r15     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            java.lang.Object[] r15 = new java.lang.Object[]{r15}     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            r13.invoke(r14, r15)     // Catch: java.lang.IllegalAccessException -> L4a java.lang.NoSuchMethodException -> L4d java.lang.reflect.InvocationTargetException -> L155
            return
        L155:
            r13 = move-exception
            r13.printStackTrace()
            goto L167
        L15a:
            p113f2.a.c(r14)
            r13.printStackTrace()
            goto L167
        L161:
            p113f2.a.c(r14)
            r13.printStackTrace()
        L167:
            return
    }
}
