package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X5.n f59655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p276n6.l f59656b;

    public n(X5.n r1, p276n6.l r2) {
            r0 = this;
            r0.<init>()
            r0.f59655a = r1
            r0.f59656b = r2
            return
    }

    public static p178i6.e a(p178i6.g r3, java.lang.Throwable r4) {
            i6.e r0 = new i6.e
            boolean r1 = r4 instanceof p178i6.j
            if (r1 == 0) goto L1b
            i6.c r1 = r3.f59589E
            r1.getClass()
            i6.c r1 = p276n6.f.f65739a
            i6.c r1 = r3.f59589E
            r1.getClass()
            android.graphics.drawable.ColorDrawable r1 = r3.f59587C
            java.lang.Integer r2 = r3.f59586B
            android.graphics.drawable.Drawable r1 = p276n6.f.b(r3, r1, r2)
            goto L28
        L1b:
            i6.c r1 = r3.f59589E
            r1.getClass()
            android.graphics.drawable.ColorDrawable r1 = r3.f59587C
            java.lang.Integer r2 = r3.f59586B
            android.graphics.drawable.Drawable r1 = p276n6.f.b(r3, r1, r2)
        L28:
            r0.<init>(r1, r3, r4)
            return r0
    }

    public static boolean b(p178i6.g r3, android.graphics.Bitmap.Config r4) {
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.HARDWARE
            r1 = 0
            r2 = 1
            if (r4 != r0) goto L8
            r4 = r2
            goto L9
        L8:
            r4 = r1
        L9:
            if (r4 != 0) goto Lc
            goto L2a
        Lc:
            boolean r4 = r3.l
            if (r4 != 0) goto L11
            goto L29
        L11:
            k6.a r3 = r3.f59592c
            boolean r4 = r3 instanceof p219k6.b
            if (r4 == 0) goto L2a
            k6.b r3 = (p219k6.b) r3
            android.view.View r3 = r3.getView()
            boolean r4 = r3.isAttachedToWindow()
            if (r4 == 0) goto L2a
            boolean r3 = r3.isHardwareAccelerated()
            if (r3 != 0) goto L2a
        L29:
            return r1
        L2a:
            return r2
    }

    public final p178i6.k c(p178i6.g r18, p198j6.g r19) {
            r17 = this;
            r0 = r18
            r4 = r19
            java.util.List<l6.c> r1 = r0.f59596g
            boolean r2 = r1.isEmpty()
            android.graphics.Bitmap$Config r3 = r0.f59594e
            if (r2 != 0) goto L16
            android.graphics.Bitmap$Config[] r2 = p276n6.g.f65741a
            boolean r2 = p042bi.n.N(r2, r3)
            if (r2 == 0) goto L21
        L16:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            if (r3 != r2) goto L23
            boolean r2 = b(r0, r3)
            if (r2 == 0) goto L21
            goto L23
        L21:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
        L23:
            r2 = r3
            j6.a r3 = r4.f60225a
            j6.a$b r5 = j6.a.b.f60220a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 != 0) goto L3b
            j6.a r3 = r4.f60226b
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 == 0) goto L37
            goto L3b
        L37:
            j6.f r3 = r0.f59611x
        L39:
            r5 = r3
            goto L3e
        L3b:
            j6.f r3 = p198j6.f.FIT
            goto L39
        L3e:
            boolean r3 = r0.f59601m
            if (r3 == 0) goto L4f
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L4f
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8
            if (r2 == r1) goto L4f
            r1 = 1
        L4d:
            r7 = r1
            goto L51
        L4f:
            r1 = 0
            goto L4d
        L51:
            i6.k r1 = new i6.k
            boolean r6 = p276n6.f.a(r0)
            i6.b r14 = r0.f59604p
            i6.b r15 = r0.f59605q
            r3 = r1
            android.content.Context r1 = r0.f59590a
            r8 = r3
            r3 = 0
            r9 = r8
            boolean r8 = r0.f59602n
            r10 = r9
            java.lang.String r9 = r0.f59593d
            r11 = r10
            jk.t r10 = r0.f59598i
            r12 = r11
            i6.p r11 = r0.f59599j
            r13 = r12
            i6.l r12 = r0.f59612y
            i6.b r0 = r0.f59603o
            r16 = r13
            r13 = r0
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r13 = r0
            return r13
    }

    public final p178i6.k d(p178i6.k r17) {
            r16 = this;
            r0 = r17
            android.graphics.Bitmap$Config r2 = r0.f59637b
            i6.b r1 = r0.f59649o
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.HARDWARE
            boolean r3 = r1.a()
            if (r3 == 0) goto L23
            r3 = r16
            n6.l r3 = r3.f59656b
            monitor-enter(r3)
            r3.a()     // Catch: java.lang.Throwable -> L20
            boolean r4 = r3.f65760e     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)
            if (r4 != 0) goto L23
            i6.b r1 = p178i6.b.DISABLED
            r3 = 1
        L1e:
            r15 = r1
            goto L25
        L20:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r0
        L23:
            r3 = 0
            goto L1e
        L25:
            if (r3 == 0) goto L46
            android.content.Context r1 = r0.f59636a
            android.graphics.ColorSpace r3 = r0.f59638c
            j6.g r4 = r0.f59639d
            j6.f r5 = r0.f59640e
            boolean r6 = r0.f59641f
            boolean r7 = r0.f59642g
            boolean r8 = r0.f59643h
            java.lang.String r9 = r0.f59644i
            jk.t r10 = r0.f59645j
            i6.p r11 = r0.f59646k
            i6.l r12 = r0.l
            i6.b r13 = r0.f59647m
            i6.b r14 = r0.f59648n
            i6.k r0 = new i6.k
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L46:
            return r0
    }
}
