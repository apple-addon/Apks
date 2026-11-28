package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Class<?>[] f61663b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f61664c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String[] f61665d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F.b0<java.lang.String, java.lang.reflect.Constructor<? extends android.view.View>> f61666e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f61667a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f61668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f61669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.reflect.Method f61670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.content.Context f61671d;

        public a(android.view.View r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f61668a = r1
                r0.f61669b = r2
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r6) {
                r5 = this;
                java.lang.reflect.Method r0 = r5.f61670c
                if (r0 != 0) goto L7b
                android.view.View r0 = r5.f61668a
                android.content.Context r1 = r0.getContext()
            La:
                java.lang.String r2 = r5.f61669b
                if (r1 == 0) goto L36
                boolean r3 = r1.isRestricted()     // Catch: java.lang.NoSuchMethodException -> L29
                if (r3 != 0) goto L29
                java.lang.Class r3 = r1.getClass()     // Catch: java.lang.NoSuchMethodException -> L29
                java.lang.Class<android.view.View> r4 = android.view.View.class
                java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.NoSuchMethodException -> L29
                java.lang.reflect.Method r2 = r3.getMethod(r2, r4)     // Catch: java.lang.NoSuchMethodException -> L29
                if (r2 == 0) goto L29
                r5.f61670c = r2     // Catch: java.lang.NoSuchMethodException -> L29
                r5.f61671d = r1     // Catch: java.lang.NoSuchMethodException -> L29
                goto L7b
            L29:
                boolean r2 = r1 instanceof android.content.ContextWrapper
                if (r2 == 0) goto L34
                android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
                android.content.Context r1 = r1.getBaseContext()
                goto La
            L34:
                r1 = 0
                goto La
            L36:
                int r5 = r0.getId()
                r6 = -1
                if (r5 != r6) goto L40
                java.lang.String r5 = ""
                goto L5f
            L40:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r1 = " with id '"
                r6.<init>(r1)
                android.content.Context r1 = r0.getContext()
                android.content.res.Resources r1 = r1.getResources()
                java.lang.String r5 = r1.getResourceEntryName(r5)
                r6.append(r5)
                java.lang.String r5 = "'"
                r6.append(r5)
                java.lang.String r5 = r6.toString()
            L5f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r1 = "Could not find method "
                java.lang.String r3 = "(View) in a parent or ancestor Context for android:onClick attribute defined on view "
                java.lang.StringBuilder r1 = H.C1151a.h(r1, r2, r3)
                java.lang.Class r0 = r0.getClass()
                r1.append(r0)
                r1.append(r5)
                java.lang.String r5 = r1.toString()
                r6.<init>(r5)
                throw r6
            L7b:
                java.lang.reflect.Method r0 = r5.f61670c     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L90
                android.content.Context r5 = r5.f61671d     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L90
                java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L90
                r0.invoke(r5, r6)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L90
                return
            L87:
                r5 = move-exception
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Could not execute method for android:onClick"
                r6.<init>(r0, r5)
                throw r6
            L90:
                r5 = move-exception
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Could not execute non-public method for android:onClick"
                r6.<init>(r0, r5)
                throw r6
        }
    }

    static {
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Class<android.util.AttributeSet> r1 = android.util.AttributeSet.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1}
            p212k.t.f61663b = r0
            r0 = 16843375(0x101026f, float:2.3695304E-38)
            int[] r0 = new int[]{r0}
            p212k.t.f61664c = r0
            java.lang.String r0 = "android.webkit."
            java.lang.String r1 = "android.widget."
            java.lang.String r2 = "android.view."
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r0}
            p212k.t.f61665d = r0
            F.b0 r0 = new F.b0
            r0.<init>()
            p212k.t.f61666e = r0
            return
    }

    public t() {
            r1 = this;
            r1.<init>()
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1.f61667a = r0
            return
    }

    public p330q.C5724c a(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            q.c r0 = new q.c
            r0.<init>(r1, r2)
            return r0
    }

    public p330q.C5726e b(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            q.e r0 = new q.e
            r0.<init>(r1, r2)
            return r0
    }

    public p330q.C5727f c(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            q.f r0 = new q.f
            r0.<init>(r1, r2)
            return r0
    }

    public androidx.appcompat.widget.AppCompatRadioButton d(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            androidx.appcompat.widget.AppCompatRadioButton r0 = new androidx.appcompat.widget.AppCompatRadioButton
            r0.<init>(r1, r2)
            return r0
    }

    public p330q.A e(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            q.A r0 = new q.A
            r0.<init>(r1, r2)
            return r0
    }

    public final android.view.View f(android.content.Context r3, java.lang.String r4, java.lang.String r5) throws java.lang.ClassNotFoundException, android.view.InflateException {
            r2 = this;
            F.b0<java.lang.String, java.lang.reflect.Constructor<? extends android.view.View>> r0 = p212k.t.f61666e
            java.lang.Object r1 = r0.get(r4)
            java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1
            if (r1 != 0) goto L2a
            if (r5 == 0) goto L11
            java.lang.String r5 = r5.concat(r4)     // Catch: java.lang.Exception -> L37
            goto L12
        L11:
            r5 = r4
        L12:
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch: java.lang.Exception -> L37
            r1 = 0
            java.lang.Class r3 = java.lang.Class.forName(r5, r1, r3)     // Catch: java.lang.Exception -> L37
            java.lang.Class<android.view.View> r5 = android.view.View.class
            java.lang.Class r3 = r3.asSubclass(r5)     // Catch: java.lang.Exception -> L37
            java.lang.Class<?>[] r5 = p212k.t.f61663b     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Constructor r1 = r3.getConstructor(r5)     // Catch: java.lang.Exception -> L37
            r0.put(r4, r1)     // Catch: java.lang.Exception -> L37
        L2a:
            r3 = 1
            r1.setAccessible(r3)     // Catch: java.lang.Exception -> L37
            java.lang.Object[] r2 = r2.f61667a     // Catch: java.lang.Exception -> L37
            java.lang.Object r2 = r1.newInstance(r2)     // Catch: java.lang.Exception -> L37
            android.view.View r2 = (android.view.View) r2     // Catch: java.lang.Exception -> L37
            return r2
        L37:
            r2 = 0
            return r2
    }
}
