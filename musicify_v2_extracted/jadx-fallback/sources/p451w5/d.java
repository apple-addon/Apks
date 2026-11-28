package p451w5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p451w5.e implements android.graphics.drawable.Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w5.d.c f80261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f80262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w5.d.b f80263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.ArrayList<p451w5.c> f80264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w5.d.a f80265f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.graphics.drawable.Drawable.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p451w5.d f80266a;

        public a(p451w5.d r1) {
                r0 = this;
                r0.<init>()
                r0.f80266a = r1
                return
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(android.graphics.drawable.Drawable r1) {
                r0 = this;
                w5.d r0 = r0.f80266a
                r0.invalidateSelf()
                return
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2, long r3) {
                r0 = this;
                w5.d r0 = r0.f80266a
                r0.scheduleSelf(r2, r3)
                return
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2) {
                r0 = this;
                w5.d r0 = r0.f80266a
                r0.unscheduleSelf(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p451w5.d f80267a;

        public b(p451w5.d r1) {
                r0 = this;
                r0.f80267a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r4) {
                r3 = this;
                java.util.ArrayList r4 = new java.util.ArrayList
                w5.d r3 = r3.f80267a
                java.util.ArrayList<w5.c> r0 = r3.f80264e
                r4.<init>(r0)
                int r0 = r4.size()
                r1 = 0
            Le:
                if (r1 >= r0) goto L1c
                java.lang.Object r2 = r4.get(r1)
                w5.c r2 = (p451w5.c) r2
                r2.a(r3)
                int r1 = r1 + 1
                goto Le
            L1c:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r4) {
                r3 = this;
                java.util.ArrayList r4 = new java.util.ArrayList
                w5.d r3 = r3.f80267a
                java.util.ArrayList<w5.c> r0 = r3.f80264e
                r4.<init>(r0)
                int r0 = r4.size()
                r1 = 0
            Le:
                if (r1 >= r0) goto L1c
                java.lang.Object r2 = r4.get(r1)
                w5.c r2 = (p451w5.c) r2
                r2.b(r3)
                int r1 = r1 + 1
                goto Le
            L1c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends android.graphics.drawable.Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p451w5.f f80268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.animation.AnimatorSet f80269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.ArrayList<android.animation.Animator> f80270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public F.C1093a<android.animation.Animator, java.lang.String> f80271d;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "No constant state support for SDK < 24."
                r1.<init>(r0)
                throw r1
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable(android.content.res.Resources r1) {
                r0 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "No constant state support for SDK < 24."
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: w5.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0862d extends android.graphics.drawable.Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.drawable.Drawable.ConstantState f80272a;

        public C0862d(android.graphics.drawable.Drawable.ConstantState r1) {
                r0 = this;
                r0.<init>()
                r0.f80272a = r1
                return
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
                r0 = this;
                android.graphics.drawable.Drawable$ConstantState r0 = r0.f80272a
                boolean r0 = r0.canApplyTheme()
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
                r0 = this;
                android.graphics.drawable.Drawable$ConstantState r0 = r0.f80272a
                int r0 = r0.getChangingConfigurations()
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable() {
                r2 = this;
                w5.d r0 = new w5.d
                r0.<init>()
                android.graphics.drawable.Drawable$ConstantState r2 = r2.f80272a
                android.graphics.drawable.Drawable r2 = r2.newDrawable()
                r0.f80273a = r2
                w5.d$a r1 = r0.f80265f
                r2.setCallback(r1)
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable(android.content.res.Resources r2) {
                r1 = this;
                w5.d r0 = new w5.d
                r0.<init>()
                android.graphics.drawable.Drawable$ConstantState r1 = r1.f80272a
                android.graphics.drawable.Drawable r1 = r1.newDrawable(r2)
                r0.f80273a = r1
                w5.d$a r2 = r0.f80265f
                r1.setCallback(r2)
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable(android.content.res.Resources r2, android.content.res.Resources.Theme r3) {
                r1 = this;
                w5.d r0 = new w5.d
                r0.<init>()
                android.graphics.drawable.Drawable$ConstantState r1 = r1.f80272a
                android.graphics.drawable.Drawable r1 = r1.newDrawable(r2, r3)
                r0.f80273a = r1
                w5.d$a r2 = r0.f80265f
                r1.setCallback(r2)
                return r0
        }
    }

    public d() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public d(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f80263d = r0
            r1.f80264e = r0
            w5.d$a r0 = new w5.d$a
            r0.<init>(r1)
            r1.f80265f = r0
            r1.f80262c = r2
            w5.d$c r2 = new w5.d$c
            r2.<init>()
            r1.f80261b = r2
            return
    }

    public static p451w5.d a(android.content.Context r3, int r4) {
            w5.d r0 = new w5.d
            r0.<init>(r3)
            android.content.res.Resources r1 = r3.getResources()
            android.content.res.Resources$Theme r3 = r3.getTheme()
            java.lang.ThreadLocal<android.util.TypedValue> r2 = p253m2.g.f65057a
            android.graphics.drawable.Drawable r3 = r1.getDrawable(r4, r3)
            r0.f80273a = r3
            w5.d$a r4 = r0.f80265f
            r3.setCallback(r4)
            w5.d$d r3 = new w5.d$d
            android.graphics.drawable.Drawable r4 = r0.f80273a
            android.graphics.drawable.Drawable$ConstantState r4 = r4.getConstantState()
            r3.<init>(r4)
            return r0
    }

    @Override // p451w5.e, android.graphics.drawable.Drawable
    public final void applyTheme(android.content.res.Resources.Theme r1) {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f80273a
            if (r0 == 0) goto L7
            r0.applyTheme(r1)
        L7:
            return
    }

    public final void b(p451w5.c r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L17
            android.graphics.drawable.AnimatedVectorDrawable r0 = (android.graphics.drawable.AnimatedVectorDrawable) r0
            w5.b r1 = r2.f80260a
            if (r1 != 0) goto L11
            w5.b r1 = new w5.b
            r1.<init>(r2)
            r2.f80260a = r1
        L11:
            w5.b r1 = r2.f80260a
            r0.registerAnimationCallback(r1)
            return
        L17:
            if (r2 != 0) goto L1a
            goto L2d
        L1a:
            java.util.ArrayList<w5.c> r0 = r1.f80264e
            if (r0 != 0) goto L25
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f80264e = r0
        L25:
            java.util.ArrayList<w5.c> r0 = r1.f80264e
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L2e
        L2d:
            return
        L2e:
            java.util.ArrayList<w5.c> r0 = r1.f80264e
            r0.add(r2)
            w5.d$b r2 = r1.f80263d
            if (r2 != 0) goto L3e
            w5.d$b r2 = new w5.d$b
            r2.<init>(r1)
            r1.f80263d = r2
        L3e:
            w5.d$c r2 = r1.f80261b
            android.animation.AnimatorSet r2 = r2.f80269b
            w5.d$b r1 = r1.f80263d
            r2.addListener(r1)
            return
    }

    public final void c(p451w5.c r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f80273a
            if (r0 == 0) goto L16
            android.graphics.drawable.AnimatedVectorDrawable r0 = (android.graphics.drawable.AnimatedVectorDrawable) r0
            w5.b r1 = r3.f80260a
            if (r1 != 0) goto L11
            w5.b r1 = new w5.b
            r1.<init>(r3)
            r3.f80260a = r1
        L11:
            w5.b r1 = r3.f80260a
            r0.unregisterAnimationCallback(r1)
        L16:
            java.util.ArrayList<w5.c> r0 = r2.f80264e
            if (r0 == 0) goto L36
            if (r3 != 0) goto L1d
            goto L36
        L1d:
            r0.remove(r3)
            java.util.ArrayList<w5.c> r3 = r2.f80264e
            int r3 = r3.size()
            if (r3 != 0) goto L36
            w5.d$b r3 = r2.f80263d
            if (r3 == 0) goto L36
            w5.d$c r0 = r2.f80261b
            android.animation.AnimatorSet r0 = r0.f80269b
            r0.removeListener(r3)
            r3 = 0
            r2.f80263d = r3
        L36:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f80273a
            if (r0 == 0) goto L9
            boolean r0 = r0.canApplyTheme()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f80273a
            if (r0 == 0) goto L8
            r0.draw(r3)
            return
        L8:
            w5.d$c r0 = r2.f80261b
            w5.f r1 = r0.f80268a
            r1.draw(r3)
            android.animation.AnimatorSet r3 = r0.f80269b
            boolean r3 = r3.isStarted()
            if (r3 == 0) goto L1a
            r2.invalidateSelf()
        L1a:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getAlpha()
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            int r1 = r1.getAlpha()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getChangingConfigurations()
            return r1
        L9:
            int r0 = super.getChangingConfigurations()
            w5.d$c r1 = r1.f80261b
            r1.getClass()
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.ColorFilter getColorFilter() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            android.graphics.ColorFilter r1 = r0.getColorFilter()
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            android.graphics.ColorFilter r1 = r1.getColorFilter()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable.ConstantState getConstantState() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L10
            w5.d$d r0 = new w5.d$d
            android.graphics.drawable.Drawable r1 = r1.f80273a
            android.graphics.drawable.Drawable$ConstantState r1 = r1.getConstantState()
            r0.<init>(r1)
            return r0
        L10:
            r1 = 0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getIntrinsicHeight()
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            int r1 = r1.getIntrinsicHeight()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getIntrinsicWidth()
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            int r1 = r1.getIntrinsicWidth()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            int r1 = r0.getOpacity()
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            int r1 = r1.getOpacity()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(android.content.res.Resources r2, org.xmlpull.v1.XmlPullParser r3, android.util.AttributeSet r4) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r1 = this;
            r0 = 0
            r1.inflate(r2, r3, r4, r0)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r8 = this;
            android.graphics.drawable.Drawable r0 = r8.f80273a
            if (r0 == 0) goto L8
            r0.inflate(r9, r10, r11, r12)
            return
        L8:
            int r0 = r10.getEventType()
            int r1 = r10.getDepth()
            r2 = 1
            int r1 = r1 + r2
        L12:
            w5.d$c r3 = r8.f80261b
            if (r0 == r2) goto Lc8
            int r4 = r10.getDepth()
            if (r4 >= r1) goto L1f
            r4 = 3
            if (r0 == r4) goto Lc8
        L1f:
            r4 = 2
            if (r0 != r4) goto Lc2
            java.lang.String r0 = r10.getName()
            java.lang.String r4 = "animated-vector"
            boolean r4 = r4.equals(r0)
            r5 = 0
            if (r4 == 0) goto L68
            int[] r0 = p451w5.a.f80257e
            android.content.res.TypedArray r0 = p253m2.i.e(r9, r12, r11, r0)
            int r4 = r0.getResourceId(r5, r5)
            if (r4 == 0) goto L64
            w5.f r6 = new w5.f
            r6.<init>()
            java.lang.ThreadLocal<android.util.TypedValue> r7 = p253m2.g.f65057a
            android.graphics.drawable.Drawable r4 = r9.getDrawable(r4, r12)
            r6.f80273a = r4
            w5.f$h r4 = new w5.f$h
            android.graphics.drawable.Drawable r7 = r6.f80273a
            android.graphics.drawable.Drawable$ConstantState r7 = r7.getConstantState()
            r4.<init>(r7)
            r6.f80279f = r5
            w5.d$a r4 = r8.f80265f
            r6.setCallback(r4)
            w5.f r4 = r3.f80268a
            if (r4 == 0) goto L62
            r5 = 0
            r4.setCallback(r5)
        L62:
            r3.f80268a = r6
        L64:
            r0.recycle()
            goto Lc2
        L68:
            java.lang.String r4 = "target"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lc2
            int[] r0 = p451w5.a.f80258f
            android.content.res.TypedArray r0 = r9.obtainAttributes(r11, r0)
            java.lang.String r4 = r0.getString(r5)
            int r5 = r0.getResourceId(r2, r5)
            if (r5 == 0) goto Lbf
            android.content.Context r6 = r8.f80262c
            if (r6 == 0) goto Lb4
            android.animation.Animator r5 = android.animation.AnimatorInflater.loadAnimator(r6, r5)
            w5.f r6 = r3.f80268a
            w5.f$g r6 = r6.f80275b
            w5.f$f r6 = r6.f80323b
            F.a<java.lang.String, java.lang.Object> r6 = r6.f80321o
            java.lang.Object r6 = r6.get(r4)
            r5.setTarget(r6)
            java.util.ArrayList<android.animation.Animator> r6 = r3.f80270c
            if (r6 != 0) goto La9
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3.f80270c = r6
            F.a r6 = new F.a
            r6.<init>()
            r3.f80271d = r6
        La9:
            java.util.ArrayList<android.animation.Animator> r6 = r3.f80270c
            r6.add(r5)
            F.a<android.animation.Animator, java.lang.String> r3 = r3.f80271d
            r3.put(r5, r4)
            goto Lbf
        Lb4:
            r0.recycle()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Context can't be null when inflating animators"
            r8.<init>(r9)
            throw r8
        Lbf:
            r0.recycle()
        Lc2:
            int r0 = r10.next()
            goto L12
        Lc8:
            android.animation.AnimatorSet r8 = r3.f80269b
            if (r8 != 0) goto Ld3
            android.animation.AnimatorSet r8 = new android.animation.AnimatorSet
            r8.<init>()
            r3.f80269b = r8
        Ld3:
            android.animation.AnimatorSet r8 = r3.f80269b
            java.util.ArrayList<android.animation.Animator> r9 = r3.f80270c
            r8.playTogether(r9)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            boolean r1 = r0.isAutoMirrored()
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            boolean r1 = r1.isAutoMirrored()
            return r1
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto Lb
            android.graphics.drawable.AnimatedVectorDrawable r0 = (android.graphics.drawable.AnimatedVectorDrawable) r0
            boolean r1 = r0.isRunning()
            return r1
        Lb:
            w5.d$c r1 = r1.f80261b
            android.animation.AnimatorSet r1 = r1.f80269b
            boolean r1 = r1.isRunning()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            boolean r1 = r0.isStateful()
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            boolean r1 = r1.isStateful()
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable mutate() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L7
            r0.mutate()
        L7:
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setBounds(r2)
            return
        L8:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            r1.setBounds(r2)
            return
    }

    @Override // p451w5.e, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            boolean r1 = r0.setLevel(r2)
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            boolean r1 = r1.setLevel(r2)
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            boolean r1 = r0.setState(r2)
            return r1
        L9:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            boolean r1 = r1.setState(r2)
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setAlpha(r2)
            return
        L8:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            r1.setAlpha(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setAutoMirrored(r2)
            return
        L8:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            r1.setAutoMirrored(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setColorFilter(r2)
            return
        L8:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            r1.setColorFilter(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            p292o2.a.a(r0, r2)
            return
        L8:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            r1.setTint(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setTintList(r2)
            return
        L8:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            r1.setTintList(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L8
            r0.setTintMode(r2)
            return
        L8:
            w5.d$c r1 = r1.f80261b
            w5.f r1 = r1.f80268a
            r1.setTintMode(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r2, boolean r3) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto L9
            boolean r1 = r0.setVisible(r2, r3)
            return r1
        L9:
            w5.d$c r0 = r1.f80261b
            w5.f r0 = r0.f80268a
            r0.setVisible(r2, r3)
            boolean r1 = super.setVisible(r2, r3)
            return r1
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f80273a
            if (r0 == 0) goto La
            android.graphics.drawable.AnimatedVectorDrawable r0 = (android.graphics.drawable.AnimatedVectorDrawable) r0
            r0.start()
            return
        La:
            w5.d$c r0 = r2.f80261b
            android.animation.AnimatorSet r1 = r0.f80269b
            boolean r1 = r1.isStarted()
            if (r1 == 0) goto L15
            return
        L15:
            android.animation.AnimatorSet r0 = r0.f80269b
            r0.start()
            r2.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f80273a
            if (r0 == 0) goto La
            android.graphics.drawable.AnimatedVectorDrawable r0 = (android.graphics.drawable.AnimatedVectorDrawable) r0
            r0.stop()
            return
        La:
            w5.d$c r1 = r1.f80261b
            android.animation.AnimatorSet r1 = r1.f80269b
            r1.end()
            return
    }
}
