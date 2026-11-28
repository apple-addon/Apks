package p330q;

/* JADX INFO: renamed from: q.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5731j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final android.graphics.PorterDuff.Mode f68838b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p330q.C5731j f68839c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p330q.N f68840a;

    /* JADX INFO: renamed from: q.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f68841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f68842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f68843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f68844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f68845e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f68846f;

        public a() {
                r4 = this;
                r4.<init>()
                r0 = 2131231489(0x7f080301, float:1.807906E38)
                r1 = 2131231415(0x7f0802b7, float:1.807891E38)
                r2 = 2131231491(0x7f080303, float:1.8079065E38)
                int[] r0 = new int[]{r2, r0, r1}
                r4.f68841a = r0
                r0 = 7
                int[] r1 = new int[r0]
                r1 = {x0050: FILL_ARRAY_DATA , data: [2131231439, 2131231474, 2131231446, 2131231441, 2131231442, 2131231445, 2131231444} // fill-array
                r4.f68842b = r1
                int[] r0 = new int[r0]
                r0 = {x0062: FILL_ARRAY_DATA , data: [2131231488, 2131231490, 2131231432, 2131231484, 2131231485, 2131231486, 2131231487} // fill-array
                r4.f68843c = r0
                r0 = 2131231430(0x7f0802c6, float:1.807894E38)
                r1 = 2131231463(0x7f0802e7, float:1.8079008E38)
                r2 = 2131231464(0x7f0802e8, float:1.807901E38)
                int[] r0 = new int[]{r2, r0, r1}
                r4.f68844d = r0
                r0 = 2131231482(0x7f0802fa, float:1.8079046E38)
                r1 = 2131231492(0x7f080304, float:1.8079067E38)
                int[] r0 = new int[]{r0, r1}
                r4.f68845e = r0
                r0 = 2131231419(0x7f0802bb, float:1.8078918E38)
                r1 = 2131231425(0x7f0802c1, float:1.807893E38)
                r2 = 2131231418(0x7f0802ba, float:1.8078916E38)
                r3 = 2131231424(0x7f0802c0, float:1.8078929E38)
                int[] r0 = new int[]{r2, r3, r0, r1}
                r4.f68846f = r0
                return
        }

        public static boolean a(int r4, int[] r5) {
                int r0 = r5.length
                r1 = 0
                r2 = r1
            L3:
                if (r2 >= r0) goto Le
                r3 = r5[r2]
                if (r3 != r4) goto Lb
                r4 = 1
                return r4
            Lb:
                int r2 = r2 + 1
                goto L3
            Le:
                return r1
        }

        public static android.content.res.ColorStateList b(android.content.Context r6, int r7) {
                r0 = 2130968914(0x7f040152, float:1.7546495E38)
                int r0 = p330q.S.c(r6, r0)
                r1 = 2130968911(0x7f04014f, float:1.754649E38)
                int r6 = p330q.S.b(r6, r1)
                int[] r1 = p330q.S.f68774b
                int[] r2 = p330q.S.f68776d
                int r3 = p272n2.a.g(r0, r7)
                int[] r4 = p330q.S.f68775c
                int r0 = p272n2.a.g(r0, r7)
                int[] r5 = p330q.S.f68778f
                int[][] r1 = new int[][]{r1, r2, r4, r5}
                int[] r6 = new int[]{r6, r3, r0, r7}
                android.content.res.ColorStateList r7 = new android.content.res.ColorStateList
                r7.<init>(r1, r6)
                return r7
        }

        public static android.graphics.drawable.LayerDrawable c(p330q.N r6, android.content.Context r7, int r8) {
                r0 = 2
                r1 = 1
                android.content.res.Resources r2 = r7.getResources()
                int r8 = r2.getDimensionPixelSize(r8)
                r2 = 2131231478(0x7f0802f6, float:1.8079038E38)
                android.graphics.drawable.Drawable r2 = r6.d(r7, r2)
                r3 = 2131231479(0x7f0802f7, float:1.807904E38)
                android.graphics.drawable.Drawable r6 = r6.d(r7, r3)
                boolean r7 = r2 instanceof android.graphics.drawable.BitmapDrawable
                r3 = 0
                if (r7 == 0) goto L35
                int r7 = r2.getIntrinsicWidth()
                if (r7 != r8) goto L35
                int r7 = r2.getIntrinsicHeight()
                if (r7 != r8) goto L35
                android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
                android.graphics.drawable.BitmapDrawable r7 = new android.graphics.drawable.BitmapDrawable
                android.graphics.Bitmap r4 = r2.getBitmap()
                r7.<init>(r4)
                goto L51
            L35:
                android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r8, r8, r7)
                android.graphics.Canvas r4 = new android.graphics.Canvas
                r4.<init>(r7)
                r2.setBounds(r3, r3, r8, r8)
                r2.draw(r4)
                android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
                r2.<init>(r7)
                android.graphics.drawable.BitmapDrawable r4 = new android.graphics.drawable.BitmapDrawable
                r4.<init>(r7)
                r7 = r4
            L51:
                android.graphics.Shader$TileMode r4 = android.graphics.Shader.TileMode.REPEAT
                r7.setTileModeX(r4)
                boolean r4 = r6 instanceof android.graphics.drawable.BitmapDrawable
                if (r4 == 0) goto L69
                int r4 = r6.getIntrinsicWidth()
                if (r4 != r8) goto L69
                int r4 = r6.getIntrinsicHeight()
                if (r4 != r8) goto L69
                android.graphics.drawable.BitmapDrawable r6 = (android.graphics.drawable.BitmapDrawable) r6
                goto L7f
            L69:
                android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r8, r8, r4)
                android.graphics.Canvas r5 = new android.graphics.Canvas
                r5.<init>(r4)
                r6.setBounds(r3, r3, r8, r8)
                r6.draw(r5)
                android.graphics.drawable.BitmapDrawable r6 = new android.graphics.drawable.BitmapDrawable
                r6.<init>(r4)
            L7f:
                android.graphics.drawable.LayerDrawable r8 = new android.graphics.drawable.LayerDrawable
                r4 = 3
                android.graphics.drawable.Drawable[] r4 = new android.graphics.drawable.Drawable[r4]
                r4[r3] = r2
                r4[r1] = r6
                r4[r0] = r7
                r8.<init>(r4)
                r6 = 16908288(0x1020000, float:2.387723E-38)
                r8.setId(r3, r6)
                r6 = 16908303(0x102000f, float:2.387727E-38)
                r8.setId(r1, r6)
                r6 = 16908301(0x102000d, float:2.3877265E-38)
                r8.setId(r0, r6)
                return r8
        }

        public static void e(android.graphics.drawable.Drawable r0, int r1, android.graphics.PorterDuff.Mode r2) {
                android.graphics.drawable.Drawable r0 = r0.mutate()
                if (r2 != 0) goto L8
                android.graphics.PorterDuff$Mode r2 = p330q.C5731j.f68838b
            L8:
                android.graphics.PorterDuffColorFilter r1 = p330q.C5731j.c(r1, r2)
                r0.setColorFilter(r1)
                return
        }

        public final android.content.res.ColorStateList d(android.content.Context r8, int r9) {
                r7 = this;
                r0 = 2131231435(0x7f0802cb, float:1.807895E38)
                if (r9 != r0) goto Ld
                r7 = 2131099669(0x7f060015, float:1.7811698E38)
                android.content.res.ColorStateList r7 = p235l2.a.b(r8, r7)
                return r7
            Ld:
                r0 = 2131231481(0x7f0802f9, float:1.8079044E38)
                if (r9 != r0) goto L1a
                r7 = 2131099672(0x7f060018, float:1.7811704E38)
                android.content.res.ColorStateList r7 = p235l2.a.b(r8, r7)
                return r7
            L1a:
                r0 = 2131231480(0x7f0802f8, float:1.8079042E38)
                r1 = 0
                if (r9 != r0) goto L7c
                r7 = 3
                int[][] r9 = new int[r7][]
                int[] r7 = new int[r7]
                r0 = 2130968965(0x7f040185, float:1.7546599E38)
                android.content.res.ColorStateList r2 = p330q.S.d(r8, r0)
                r3 = 2
                r4 = 2130968913(0x7f040151, float:1.7546493E38)
                r5 = 1
                if (r2 == 0) goto L58
                boolean r6 = r2.isStateful()
                if (r6 == 0) goto L58
                int[] r0 = p330q.S.f68774b
                r9[r1] = r0
                int r0 = r2.getColorForState(r0, r1)
                r7[r1] = r0
                int[] r0 = p330q.S.f68777e
                r9[r5] = r0
                int r8 = p330q.S.c(r8, r4)
                r7[r5] = r8
                int[] r8 = p330q.S.f68778f
                r9[r3] = r8
                int r8 = r2.getDefaultColor()
                r7[r3] = r8
                goto L76
            L58:
                int[] r2 = p330q.S.f68774b
                r9[r1] = r2
                int r2 = p330q.S.b(r8, r0)
                r7[r1] = r2
                int[] r1 = p330q.S.f68777e
                r9[r5] = r1
                int r1 = p330q.S.c(r8, r4)
                r7[r5] = r1
                int[] r1 = p330q.S.f68778f
                r9[r3] = r1
                int r8 = p330q.S.c(r8, r0)
                r7[r3] = r8
            L76:
                android.content.res.ColorStateList r8 = new android.content.res.ColorStateList
                r8.<init>(r9, r7)
                return r8
            L7c:
                r0 = 2131231423(0x7f0802bf, float:1.8078927E38)
                if (r9 != r0) goto L8d
                r7 = 2130968911(0x7f04014f, float:1.754649E38)
                int r7 = p330q.S.c(r8, r7)
                android.content.res.ColorStateList r7 = b(r8, r7)
                return r7
            L8d:
                r0 = 2131231417(0x7f0802b9, float:1.8078914E38)
                if (r9 != r0) goto L97
                android.content.res.ColorStateList r7 = b(r8, r1)
                return r7
            L97:
                r0 = 2131231422(0x7f0802be, float:1.8078925E38)
                if (r9 != r0) goto La8
                r7 = 2130968909(0x7f04014d, float:1.7546485E38)
                int r7 = p330q.S.c(r8, r7)
                android.content.res.ColorStateList r7 = b(r8, r7)
                return r7
            La8:
                r0 = 2131231476(0x7f0802f4, float:1.8079034E38)
                if (r9 == r0) goto Lf2
                r0 = 2131231477(0x7f0802f5, float:1.8079036E38)
                if (r9 != r0) goto Lb3
                goto Lf2
            Lb3:
                int[] r0 = r7.f68842b
                boolean r0 = a(r9, r0)
                if (r0 == 0) goto Lc3
                r7 = 2130968915(0x7f040153, float:1.7546497E38)
                android.content.res.ColorStateList r7 = p330q.S.d(r8, r7)
                return r7
            Lc3:
                int[] r0 = r7.f68845e
                boolean r0 = a(r9, r0)
                if (r0 == 0) goto Ld3
                r7 = 2131099668(0x7f060014, float:1.7811696E38)
                android.content.res.ColorStateList r7 = p235l2.a.b(r8, r7)
                return r7
            Ld3:
                int[] r7 = r7.f68846f
                boolean r7 = a(r9, r7)
                if (r7 == 0) goto Le3
                r7 = 2131099667(0x7f060013, float:1.7811694E38)
                android.content.res.ColorStateList r7 = p235l2.a.b(r8, r7)
                return r7
            Le3:
                r7 = 2131231473(0x7f0802f1, float:1.8079028E38)
                if (r9 != r7) goto Lf0
                r7 = 2131099670(0x7f060016, float:1.78117E38)
                android.content.res.ColorStateList r7 = p235l2.a.b(r8, r7)
                return r7
            Lf0:
                r7 = 0
                return r7
            Lf2:
                r7 = 2131099671(0x7f060017, float:1.7811702E38)
                android.content.res.ColorStateList r7 = p235l2.a.b(r8, r7)
                return r7
        }
    }

    static {
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            p330q.C5731j.f68838b = r0
            return
    }

    public static synchronized p330q.C5731j a() {
            java.lang.Class<q.j> r0 = p330q.C5731j.class
            monitor-enter(r0)
            q.j r1 = p330q.C5731j.f68839c     // Catch: java.lang.Throwable -> Lb
            if (r1 != 0) goto Ld
            d()     // Catch: java.lang.Throwable -> Lb
            goto Ld
        Lb:
            r1 = move-exception
            goto L11
        Ld:
            q.j r1 = p330q.C5731j.f68839c     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return r1
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    public static synchronized android.graphics.PorterDuffColorFilter c(int r1, android.graphics.PorterDuff.Mode r2) {
            java.lang.Class<q.j> r0 = p330q.C5731j.class
            monitor-enter(r0)
            android.graphics.PorterDuffColorFilter r1 = p330q.N.e(r1, r2)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r1
    }

    public static synchronized void d() {
            java.lang.Class<q.j> r0 = p330q.C5731j.class
            monitor-enter(r0)
            q.j r1 = p330q.C5731j.f68839c     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L28
            q.j r1 = new q.j     // Catch: java.lang.Throwable -> L26
            r1.<init>()     // Catch: java.lang.Throwable -> L26
            p330q.C5731j.f68839c = r1     // Catch: java.lang.Throwable -> L26
            q.N r2 = p330q.N.b()     // Catch: java.lang.Throwable -> L26
            r1.f68840a = r2     // Catch: java.lang.Throwable -> L26
            q.j r1 = p330q.C5731j.f68839c     // Catch: java.lang.Throwable -> L26
            q.N r1 = r1.f68840a     // Catch: java.lang.Throwable -> L26
            q.j$a r2 = new q.j$a     // Catch: java.lang.Throwable -> L26
            r2.<init>()     // Catch: java.lang.Throwable -> L26
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L26
            r1.f68746e = r2     // Catch: java.lang.Throwable -> L24
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L26
            goto L28
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            throw r2     // Catch: java.lang.Throwable -> L26
        L24:
            r2 = move-exception
            goto L22
        L26:
            r1 = move-exception
            goto L2a
        L28:
            monitor-exit(r0)
            return
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            throw r1
    }

    public static void e(android.graphics.drawable.Drawable r4, p330q.V r5, int[] r6) {
            android.graphics.PorterDuff$Mode r0 = p330q.N.f68739f
            int[] r0 = r4.getState()
            android.graphics.drawable.Drawable r1 = r4.mutate()
            if (r1 != r4) goto L4c
            boolean r1 = r4 instanceof android.graphics.drawable.LayerDrawable
            r2 = 0
            if (r1 == 0) goto L1f
            boolean r1 = r4.isStateful()
            if (r1 == 0) goto L1f
            int[] r1 = new int[r2]
            r4.setState(r1)
            r4.setState(r0)
        L1f:
            boolean r0 = r5.f68784d
            if (r0 != 0) goto L2c
            boolean r1 = r5.f68783c
            if (r1 == 0) goto L28
            goto L2c
        L28:
            r4.clearColorFilter()
            return
        L2c:
            r1 = 0
            if (r0 == 0) goto L32
            android.content.res.ColorStateList r0 = r5.f68781a
            goto L33
        L32:
            r0 = r1
        L33:
            boolean r3 = r5.f68783c
            if (r3 == 0) goto L3a
            android.graphics.PorterDuff$Mode r5 = r5.f68782b
            goto L3c
        L3a:
            android.graphics.PorterDuff$Mode r5 = p330q.N.f68739f
        L3c:
            if (r0 == 0) goto L49
            if (r5 != 0) goto L41
            goto L49
        L41:
            int r6 = r0.getColorForState(r6, r2)
            android.graphics.PorterDuffColorFilter r1 = p330q.N.e(r6, r5)
        L49:
            r4.setColorFilter(r1)
        L4c:
            return
    }

    public final synchronized android.graphics.drawable.Drawable b(android.content.Context r2, int r3) {
            r1 = this;
            monitor-enter(r1)
            q.N r0 = r1.f68840a     // Catch: java.lang.Throwable -> L9
            android.graphics.drawable.Drawable r2 = r0.d(r2, r3)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r2
        L9:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r2
    }
}
