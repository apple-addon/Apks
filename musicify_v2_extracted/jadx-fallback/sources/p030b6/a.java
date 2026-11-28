package p030b6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.graphics.drawable.Drawable implements android.graphics.drawable.Drawable.Callback, android.graphics.drawable.Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p198j6.f f35100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f35103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f35106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35107h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.graphics.drawable.Drawable f35109k;
    public final android.graphics.drawable.Drawable l;

    public a(android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, p198j6.f r4, int r5, boolean r6) {
            r1 = this;
            r1.<init>()
            r1.f35100a = r4
            r1.f35101b = r5
            r1.f35102c = r6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1.f35103d = r4
            r4 = 0
            if (r2 == 0) goto L1c
            int r6 = r2.getIntrinsicWidth()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L1d
        L1c:
            r6 = r4
        L1d:
            if (r3 == 0) goto L28
            int r0 = r3.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L29
        L28:
            r0 = r4
        L29:
            int r6 = r1.a(r6, r0)
            r1.f35104e = r6
            if (r2 == 0) goto L3a
            int r6 = r2.getIntrinsicHeight()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L3b
        L3a:
            r6 = r4
        L3b:
            if (r3 == 0) goto L46
            int r0 = r3.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L47
        L46:
            r0 = r4
        L47:
            int r6 = r1.a(r6, r0)
            r1.f35105f = r6
            r6 = 255(0xff, float:3.57E-43)
            r1.f35107h = r6
            if (r2 == 0) goto L58
            android.graphics.drawable.Drawable r2 = r2.mutate()
            goto L59
        L58:
            r2 = r4
        L59:
            r1.f35109k = r2
            if (r3 == 0) goto L61
            android.graphics.drawable.Drawable r4 = r3.mutate()
        L61:
            r1.l = r4
            if (r5 <= 0) goto L74
            android.graphics.drawable.Drawable r2 = r1.f35109k
            if (r2 != 0) goto L6a
            goto L6d
        L6a:
            r2.setCallback(r1)
        L6d:
            if (r4 != 0) goto L70
            return
        L70:
            r4.setCallback(r1)
            return
        L74:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "durationMillis must be > 0."
            r1.<init>(r2)
            throw r1
    }

    public final int a(java.lang.Integer r2, java.lang.Integer r3) {
            r1 = this;
            r1 = -1
            if (r2 != 0) goto L4
            goto La
        L4:
            int r0 = r2.intValue()
            if (r0 == r1) goto L26
        La:
            if (r3 != 0) goto Ld
            goto L14
        Ld:
            int r0 = r3.intValue()
            if (r0 != r1) goto L14
            goto L26
        L14:
            if (r2 == 0) goto L1b
            int r2 = r2.intValue()
            goto L1c
        L1b:
            r2 = r1
        L1c:
            if (r3 == 0) goto L22
            int r1 = r3.intValue()
        L22:
            int r1 = java.lang.Math.max(r2, r1)
        L26:
            return r1
    }

    public final void b() {
            r4 = this;
            r0 = 2
            r4.f35108j = r0
            r0 = 0
            r4.f35109k = r0
            java.util.ArrayList r0 = r4.f35103d
            int r1 = r0.size()
            r2 = 0
        Ld:
            if (r2 >= r1) goto L1b
            java.lang.Object r3 = r0.get(r2)
            w5.c r3 = (p451w5.c) r3
            r3.a(r4)
            int r2 = r2 + 1
            goto Ld
        L1b:
            return
    }

    public final void c(android.graphics.drawable.Drawable r11, android.graphics.Rect r12) {
            r10 = this;
            int r0 = r11.getIntrinsicWidth()
            int r1 = r11.getIntrinsicHeight()
            if (r0 <= 0) goto L3f
            if (r1 > 0) goto Ld
            goto L3f
        Ld:
            int r2 = r12.width()
            int r3 = r12.height()
            j6.f r10 = r10.f35100a
            double r4 = Z5.h.a(r0, r1, r2, r3, r10)
            double r6 = (double) r2
            double r8 = (double) r0
            double r8 = r8 * r4
            double r6 = r6 - r8
            r10 = 2
            double r8 = (double) r10
            double r6 = r6 / r8
            int r10 = p347qi.a.a(r6)
            double r2 = (double) r3
            double r0 = (double) r1
            double r4 = r4 * r0
            double r2 = r2 - r4
            double r2 = r2 / r8
            int r0 = p347qi.a.a(r2)
            int r1 = r12.left
            int r1 = r1 + r10
            int r2 = r12.top
            int r2 = r2 + r0
            int r3 = r12.right
            int r3 = r3 - r10
            int r10 = r12.bottom
            int r10 = r10 - r0
            r11.setBounds(r1, r2, r3, r10)
            return
        L3f:
            r11.setBounds(r12)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r12) {
            r11 = this;
            int r0 = r11.f35108j
            if (r0 != 0) goto L1d
            android.graphics.drawable.Drawable r0 = r11.f35109k
            if (r0 == 0) goto L39
            int r11 = r11.f35107h
            r0.setAlpha(r11)
            int r11 = r12.save()
            r0.draw(r12)     // Catch: java.lang.Throwable -> L18
            r12.restoreToCount(r11)
            return
        L18:
            r0 = move-exception
            r12.restoreToCount(r11)
            throw r0
        L1d:
            r1 = 2
            android.graphics.drawable.Drawable r2 = r11.l
            if (r0 != r1) goto L3a
            if (r2 == 0) goto L39
            int r11 = r11.f35107h
            r2.setAlpha(r11)
            int r11 = r12.save()
            r2.draw(r12)     // Catch: java.lang.Throwable -> L34
            r12.restoreToCount(r11)
            return
        L34:
            r0 = move-exception
            r12.restoreToCount(r11)
            throw r0
        L39:
            return
        L3a:
            long r0 = android.os.SystemClock.uptimeMillis()
            long r3 = r11.f35106g
            long r0 = r0 - r3
            double r0 = (double) r0
            int r3 = r11.f35101b
            double r3 = (double) r3
            double r5 = r0 / r3
            r7 = 0
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = p425ui.j.f(r5, r7, r9)
            int r3 = r11.f35107h
            double r7 = (double) r3
            double r0 = r0 * r7
            int r0 = (int) r0
            boolean r1 = r11.f35102c
            if (r1 == 0) goto L59
            int r3 = r3 - r0
        L59:
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 < 0) goto L61
            r1 = 1
            goto L62
        L61:
            r1 = 0
        L62:
            if (r1 != 0) goto L7c
            android.graphics.drawable.Drawable r4 = r11.f35109k
            if (r4 == 0) goto L7c
            r4.setAlpha(r3)
            int r3 = r12.save()
            r4.draw(r12)     // Catch: java.lang.Throwable -> L76
            r12.restoreToCount(r3)
            goto L7c
        L76:
            r0 = move-exception
            r11 = r0
            r12.restoreToCount(r3)
            throw r11
        L7c:
            if (r2 == 0) goto L92
            r2.setAlpha(r0)
            int r3 = r12.save()
            r2.draw(r12)     // Catch: java.lang.Throwable -> L8c
            r12.restoreToCount(r3)
            goto L92
        L8c:
            r0 = move-exception
            r11 = r0
            r12.restoreToCount(r3)
            throw r11
        L92:
            if (r1 == 0) goto L98
            r11.b()
            return
        L98:
            r11.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r0 = this;
            int r0 = r0.f35107h
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.ColorFilter getColorFilter() {
            r3 = this;
            int r0 = r3.f35108j
            if (r0 == 0) goto L27
            r1 = 1
            android.graphics.drawable.Drawable r2 = r3.l
            if (r0 == r1) goto L14
            r3 = 2
            if (r0 == r3) goto Ld
            goto L30
        Ld:
            if (r2 == 0) goto L30
            android.graphics.ColorFilter r3 = r2.getColorFilter()
            return r3
        L14:
            if (r2 == 0) goto L1e
            android.graphics.ColorFilter r0 = r2.getColorFilter()
            if (r0 != 0) goto L1d
            goto L1e
        L1d:
            return r0
        L1e:
            android.graphics.drawable.Drawable r3 = r3.f35109k
            if (r3 == 0) goto L30
            android.graphics.ColorFilter r3 = r3.getColorFilter()
            return r3
        L27:
            android.graphics.drawable.Drawable r3 = r3.f35109k
            if (r3 == 0) goto L30
            android.graphics.ColorFilter r3 = r3.getColorFilter()
            return r3
        L30:
            r3 = 0
            return r3
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            int r0 = r0.f35105f
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            int r0 = r0.f35104e
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    @p020ai.InterfaceC2824d
    public final int getOpacity() {
            r3 = this;
            android.graphics.drawable.Drawable r0 = r3.f35109k
            int r1 = r3.f35108j
            if (r1 != 0) goto Ld
            if (r0 == 0) goto L38
            int r3 = r0.getOpacity()
            return r3
        Ld:
            r2 = 2
            android.graphics.drawable.Drawable r3 = r3.l
            if (r1 != r2) goto L19
            if (r3 == 0) goto L38
            int r3 = r3.getOpacity()
            return r3
        L19:
            if (r0 == 0) goto L2a
            if (r3 == 0) goto L2a
            int r0 = r0.getOpacity()
            int r3 = r3.getOpacity()
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r0, r3)
            return r3
        L2a:
            if (r0 == 0) goto L31
            int r3 = r0.getOpacity()
            return r3
        L31:
            if (r3 == 0) goto L38
            int r3 = r3.getOpacity()
            return r3
        L38:
            r3 = -2
            return r3
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
            r1 = this;
            int r1 = r1.f35108j
            r0 = 1
            if (r1 != r0) goto L6
            return r0
        L6:
            r1 = 0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f35109k
            if (r0 == 0) goto L7
            r1.c(r0, r2)
        L7:
            android.graphics.drawable.Drawable r0 = r1.l
            if (r0 == 0) goto Le
            r1.c(r0, r2)
        Le:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f35109k
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r0.setLevel(r3)
            goto Lb
        La:
            r0 = r1
        Lb:
            android.graphics.drawable.Drawable r2 = r2.l
            if (r2 == 0) goto L14
            boolean r2 = r2.setLevel(r3)
            goto L15
        L14:
            r2 = r1
        L15:
            if (r0 != 0) goto L1b
            if (r2 == 0) goto L1a
            goto L1b
        L1a:
            return r1
        L1b:
            r2 = 1
            return r2
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f35109k
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r0.setState(r3)
            goto Lb
        La:
            r0 = r1
        Lb:
            android.graphics.drawable.Drawable r2 = r2.l
            if (r2 == 0) goto L14
            boolean r2 = r2.setState(r3)
            goto L15
        L14:
            r2 = r1
        L15:
            if (r0 != 0) goto L1b
            if (r2 == 0) goto L1a
            goto L1b
        L1a:
            return r1
        L1b:
            r2 = 1
            return r2
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2, long r3) {
            r0 = this;
            r0.scheduleSelf(r2, r3)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
            r1 = this;
            if (r2 < 0) goto L9
            r0 = 256(0x100, float:3.59E-43)
            if (r2 >= r0) goto L9
            r1.f35107h = r2
            return
        L9:
            java.lang.String r1 = "Invalid alpha: "
            java.lang.String r1 = F9.c.a(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f35109k
            if (r0 != 0) goto L5
            goto L8
        L5:
            r0.setColorFilter(r2)
        L8:
            android.graphics.drawable.Drawable r1 = r1.l
            if (r1 != 0) goto Ld
            return
        Ld:
            r1.setColorFilter(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f35109k
            if (r0 == 0) goto L7
            r0.setTint(r2)
        L7:
            android.graphics.drawable.Drawable r1 = r1.l
            if (r1 == 0) goto Le
            r1.setTint(r2)
        Le:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintBlendMode(android.graphics.BlendMode r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f35109k
            if (r0 == 0) goto L7
            r0.setTintBlendMode(r2)
        L7:
            android.graphics.drawable.Drawable r1 = r1.l
            if (r1 == 0) goto Le
            r1.setTintBlendMode(r2)
        Le:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f35109k
            if (r0 == 0) goto L7
            r0.setTintList(r2)
        L7:
            android.graphics.drawable.Drawable r1 = r1.l
            if (r1 == 0) goto Le
            r1.setTintList(r2)
        Le:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f35109k
            if (r0 == 0) goto L7
            r0.setTintMode(r2)
        L7:
            android.graphics.drawable.Drawable r1 = r1.l
            if (r1 == 0) goto Le
            r1.setTintMode(r2)
        Le:
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
            r4 = this;
            android.graphics.drawable.Drawable r0 = r4.f35109k
            boolean r1 = r0 instanceof android.graphics.drawable.Animatable
            r2 = 0
            if (r1 == 0) goto La
            android.graphics.drawable.Animatable r0 = (android.graphics.drawable.Animatable) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L10
            r0.start()
        L10:
            android.graphics.drawable.Drawable r0 = r4.l
            boolean r1 = r0 instanceof android.graphics.drawable.Animatable
            if (r1 == 0) goto L19
            r2 = r0
            android.graphics.drawable.Animatable r2 = (android.graphics.drawable.Animatable) r2
        L19:
            if (r2 == 0) goto L1e
            r2.start()
        L1e:
            int r0 = r4.f35108j
            if (r0 == 0) goto L23
            return
        L23:
            r0 = 1
            r4.f35108j = r0
            long r0 = android.os.SystemClock.uptimeMillis()
            r4.f35106g = r0
            java.util.ArrayList r0 = r4.f35103d
            int r1 = r0.size()
            r2 = 0
        L33:
            if (r2 >= r1) goto L41
            java.lang.Object r3 = r0.get(r2)
            w5.c r3 = (p451w5.c) r3
            r3.b(r4)
            int r2 = r2 + 1
            goto L33
        L41:
            r4.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
            r3 = this;
            android.graphics.drawable.Drawable r0 = r3.f35109k
            boolean r1 = r0 instanceof android.graphics.drawable.Animatable
            r2 = 0
            if (r1 == 0) goto La
            android.graphics.drawable.Animatable r0 = (android.graphics.drawable.Animatable) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L10
            r0.stop()
        L10:
            android.graphics.drawable.Drawable r0 = r3.l
            boolean r1 = r0 instanceof android.graphics.drawable.Animatable
            if (r1 == 0) goto L19
            r2 = r0
            android.graphics.drawable.Animatable r2 = (android.graphics.drawable.Animatable) r2
        L19:
            if (r2 == 0) goto L1e
            r2.stop()
        L1e:
            int r0 = r3.f35108j
            r1 = 2
            if (r0 == r1) goto L26
            r3.b()
        L26:
            return
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2) {
            r0 = this;
            r0.unscheduleSelf(r2)
            return
    }
}
