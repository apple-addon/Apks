package p166hf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends p330q.C5727f {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f59227d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int[] f59228e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int[][] f59229f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    @android.annotation.SuppressLint({"DiscouragedApi"})
    public static final int f59230g0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f59231H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.content.res.ColorStateList f59232L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.content.res.ColorStateList f59233M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f59234Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f59235T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int[] f59236U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f59237V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public java.lang.CharSequence f59238W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public android.widget.CompoundButton.OnCheckedChangeListener f59239a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p451w5.d f59240b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p166hf.a.C0699a f59241c0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashSet<hf.a.c> f59242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashSet<hf.a.b> f59243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.content.res.ColorStateList f59244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f59245h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f59247k;
    public java.lang.CharSequence l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.graphics.drawable.Drawable f59248x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.graphics.drawable.Drawable f59249y;

    /* JADX INFO: renamed from: hf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0699a extends p451w5.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p166hf.a f59250b;

        public C0699a(p166hf.a r1) {
                r0 = this;
                r0.f59250b = r1
                r0.<init>()
                return
        }

        @Override // p451w5.c
        public final void a(android.graphics.drawable.Drawable r1) {
                r0 = this;
                hf.a r0 = r0.f59250b
                android.content.res.ColorStateList r0 = r0.f59232L
                if (r0 == 0) goto L9
                r1.setTintList(r0)
            L9:
                return
        }

        @Override // p451w5.c
        public final void b(android.graphics.drawable.Drawable r3) {
                r2 = this;
                hf.a r2 = r2.f59250b
                android.content.res.ColorStateList r0 = r2.f59232L
                if (r0 == 0) goto L13
                int[] r2 = r2.f59236U
                int r1 = r0.getDefaultColor()
                int r2 = r0.getColorForState(r2, r1)
                r3.setTint(r2)
            L13:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends android.view.View.BaseSavedState {
        public static final android.os.Parcelable.Creator<hf.a.d> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f59251a;

        /* JADX INFO: renamed from: hf.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0700a implements android.os.Parcelable.Creator<hf.a.d> {
            @Override // android.os.Parcelable.Creator
            public final hf.a.d createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    hf.a$d r1 = new hf.a$d
                    r1.<init>(r2)
                    java.lang.Class<hf.a$d> r0 = hf.a.d.class
                    java.lang.ClassLoader r0 = r0.getClassLoader()
                    java.lang.Object r2 = r2.readValue(r0)
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    int r2 = r2.intValue()
                    r1.f59251a = r2
                    return r1
            }

            @Override // android.os.Parcelable.Creator
            public final hf.a.d[] newArray(int r1) {
                    r0 = this;
                    hf.a$d[] r0 = new hf.a.d[r1]
                    return r0
            }
        }

        static {
                hf.a$d$a r0 = new hf.a$d$a
                r0.<init>()
                hf.a.d.CREATOR = r0
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MaterialCheckBox.SavedState{"
                r0.<init>(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " CheckedState="
                r0.append(r1)
                int r2 = r2.f59251a
                r1 = 1
                if (r2 == r1) goto L25
                r1 = 2
                if (r2 == r1) goto L22
                java.lang.String r2 = "unchecked"
                goto L27
            L22:
                java.lang.String r2 = "indeterminate"
                goto L27
            L25:
                java.lang.String r2 = "checked"
            L27:
                java.lang.String r1 = "}"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r0 = r0.f59251a
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.writeValue(r0)
                return
        }
    }

    static {
            r0 = 2130969909(0x7f040535, float:1.7548513E38)
            int[] r0 = new int[]{r0}
            p166hf.a.f59227d0 = r0
            r0 = 2130969908(0x7f040534, float:1.7548511E38)
            int[] r1 = new int[]{r0}
            p166hf.a.f59228e0 = r1
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r1, r0}
            r2 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r3 = new int[]{r1, r2}
            r4 = -16842912(0xfffffffffefeff60, float:-1.6947495E38)
            int[] r1 = new int[]{r1, r4}
            r5 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r2 = new int[]{r5, r2}
            int[] r4 = new int[]{r5, r4}
            int[][] r0 = new int[][]{r0, r3, r1, r2, r4}
            p166hf.a.f59229f0 = r0
            android.content.res.Resources r0 = android.content.res.Resources.getSystem()
            java.lang.String r1 = "drawable"
            java.lang.String r2 = "android"
            java.lang.String r3 = "btn_check_material_anim"
            int r0 = r0.getIdentifier(r3, r1, r2)
            p166hf.a.f59230g0 = r0
            return
    }

    public a(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public a(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968839(0x7f040107, float:1.7546343E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public a(android.content.Context r8, android.util.AttributeSet r9, int r10) {
            r7 = this;
            r0 = 2132084145(0x7f1505b1, float:1.9808452E38)
            android.content.Context r8 = If.a.a(r8, r9, r10, r0)
            r7.<init>(r8, r9, r10)
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.f59242e = r8
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.f59243f = r8
            android.content.Context r8 = r7.getContext()
            r0 = 2131232552(0x7f080728, float:1.8081216E38)
            w5.d r8 = p451w5.d.a(r8, r0)
            r7.f59240b0 = r8
            hf.a$a r8 = new hf.a$a
            r8.<init>(r7)
            r7.f59241c0 = r8
            android.content.Context r0 = r7.getContext()
            android.graphics.drawable.Drawable r8 = r7.getButtonDrawable()
            r7.f59248x = r8
            android.content.res.ColorStateList r8 = r7.getSuperButtonTintList()
            r7.f59232L = r8
            r8 = 0
            r7.setSupportButtonTintList(r8)
            int[] r2 = We.a.f25008D
            r4 = 2132084145(0x7f1505b1, float:1.9808452E38)
            r6 = 0
            int[] r5 = new int[r6]
            r1 = r9
            r3 = r10
            q.X r9 = p365rf.x.e(r0, r1, r2, r3, r4, r5)
            r10 = 2
            android.graphics.drawable.Drawable r10 = r9.b(r10)
            r7.f59249y = r10
            android.graphics.drawable.Drawable r10 = r7.f59248x
            r1 = 1
            android.content.res.TypedArray r2 = r9.f68786b
            if (r10 == 0) goto L8e
            r10 = 2130969323(0x7f0402eb, float:1.7547325E38)
            boolean r10 = p480xf.b.b(r10, r0, r6)
            if (r10 == 0) goto L8e
            int r10 = r2.getResourceId(r6, r6)
            int r3 = r2.getResourceId(r1, r6)
            int r4 = p166hf.a.f59230g0
            if (r10 != r4) goto L8e
            if (r3 != 0) goto L8e
            super.setButtonDrawable(r8)
            r8 = 2131232551(0x7f080727, float:1.8081214E38)
            android.graphics.drawable.Drawable r8 = Bj.a.f(r0, r8)
            r7.f59248x = r8
            r7.f59231H = r1
            android.graphics.drawable.Drawable r8 = r7.f59249y
            if (r8 != 0) goto L8e
            r8 = 2131232553(0x7f080729, float:1.8081219E38)
            android.graphics.drawable.Drawable r8 = Bj.a.f(r0, r8)
            r7.f59249y = r8
        L8e:
            r8 = 3
            android.content.res.ColorStateList r8 = p480xf.c.b(r0, r9, r8)
            r7.f59233M = r8
            r8 = 4
            r10 = -1
            int r8 = r2.getInt(r8, r10)
            android.graphics.PorterDuff$Mode r10 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r8 = p365rf.A.e(r8, r10)
            r7.f59234Q = r8
            r8 = 10
            boolean r8 = r2.getBoolean(r8, r6)
            r7.f59245h = r8
            r8 = 6
            boolean r8 = r2.getBoolean(r8, r1)
            r7.f59246j = r8
            r8 = 9
            boolean r8 = r2.getBoolean(r8, r6)
            r7.f59247k = r8
            r8 = 8
            java.lang.CharSequence r8 = r2.getText(r8)
            r7.l = r8
            r8 = 7
            boolean r10 = r2.hasValue(r8)
            if (r10 == 0) goto Ld0
            int r8 = r2.getInt(r8, r6)
            r7.setCheckedState(r8)
        Ld0:
            r9.g()
            r7.b()
            return
    }

    private java.lang.String getButtonStateDescription() {
            r2 = this;
            int r0 = r2.f59235T
            r1 = 1
            if (r0 != r1) goto L11
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2132018997(0x7f140735, float:1.9676316E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L11:
            if (r0 != 0) goto L1f
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2132018999(0x7f140737, float:1.967632E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L1f:
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2132018998(0x7f140736, float:1.9676318E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
    }

    private android.content.res.ColorStateList getMaterialThemeColorsTintList() {
            r7 = this;
            android.content.res.ColorStateList r0 = r7.f59244g
            if (r0 != 0) goto L49
            r0 = 2130968913(0x7f040151, float:1.7546493E38)
            int r0 = F2.a.g(r7, r0)
            r1 = 2130968916(0x7f040154, float:1.75465E38)
            int r1 = F2.a.g(r7, r1)
            r2 = 2130968955(0x7f04017b, float:1.7546578E38)
            int r2 = F2.a.g(r7, r2)
            r3 = 2130968932(0x7f040164, float:1.7546532E38)
            int r3 = F2.a.g(r7, r3)
            r4 = 1065353216(0x3f800000, float:1.0)
            int r1 = F2.a.j(r4, r2, r1)
            int r0 = F2.a.j(r4, r2, r0)
            r4 = 1057635697(0x3f0a3d71, float:0.54)
            int r4 = F2.a.j(r4, r2, r3)
            r5 = 1052938076(0x3ec28f5c, float:0.38)
            int r6 = F2.a.j(r5, r2, r3)
            int r2 = F2.a.j(r5, r2, r3)
            int[] r0 = new int[]{r1, r0, r4, r6, r2}
            android.content.res.ColorStateList r1 = new android.content.res.ColorStateList
            int[][] r2 = p166hf.a.f59229f0
            r1.<init>(r2, r0)
            r7.f59244g = r1
        L49:
            android.content.res.ColorStateList r7 = r7.f59244g
            return r7
    }

    private android.content.res.ColorStateList getSuperButtonTintList() {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f59232L
            if (r0 == 0) goto L5
            return r0
        L5:
            android.content.res.ColorStateList r0 = super.getButtonTintList()
            if (r0 == 0) goto L10
            android.content.res.ColorStateList r1 = super.getButtonTintList()
            return r1
        L10:
            android.content.res.ColorStateList r1 = r1.getSupportButtonTintList()
            return r1
    }

    public final void b() {
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.f59248x
            android.content.res.ColorStateList r1 = r5.f59232L
            android.graphics.PorterDuff$Mode r2 = r5.getButtonTintMode()
            r3 = 0
            if (r0 != 0) goto Ld
            r0 = r3
            goto L18
        Ld:
            if (r1 == 0) goto L18
            android.graphics.drawable.Drawable r0 = r0.mutate()
            if (r2 == 0) goto L18
            r0.setTintMode(r2)
        L18:
            r5.f59248x = r0
            android.graphics.drawable.Drawable r0 = r5.f59249y
            android.content.res.ColorStateList r1 = r5.f59233M
            android.graphics.PorterDuff$Mode r2 = r5.f59234Q
            if (r0 != 0) goto L23
            goto L30
        L23:
            if (r1 == 0) goto L2f
            android.graphics.drawable.Drawable r3 = r0.mutate()
            if (r2 == 0) goto L30
            r3.setTintMode(r2)
            goto L30
        L2f:
            r3 = r0
        L30:
            r5.f59249y = r3
            boolean r0 = r5.f59231H
            if (r0 != 0) goto L37
            goto L61
        L37:
            w5.d r0 = r5.f59240b0
            if (r0 == 0) goto L43
            hf.a$a r1 = r5.f59241c0
            r0.c(r1)
            r0.b(r1)
        L43:
            android.graphics.drawable.Drawable r1 = r5.f59248x
            boolean r2 = r1 instanceof android.graphics.drawable.AnimatedStateListDrawable
            if (r2 == 0) goto L61
            if (r0 == 0) goto L61
            android.graphics.drawable.AnimatedStateListDrawable r1 = (android.graphics.drawable.AnimatedStateListDrawable) r1
            r2 = 2131362290(0x7f0a01f2, float:1.8344356E38)
            r3 = 2131364649(0x7f0a0b29, float:1.8349141E38)
            r4 = 0
            r1.addTransition(r2, r3, r0, r4)
            android.graphics.drawable.Drawable r1 = r5.f59248x
            android.graphics.drawable.AnimatedStateListDrawable r1 = (android.graphics.drawable.AnimatedStateListDrawable) r1
            r2 = 2131363470(0x7f0a068e, float:1.834675E38)
            r1.addTransition(r2, r3, r0, r4)
        L61:
            android.graphics.drawable.Drawable r0 = r5.f59248x
            if (r0 == 0) goto L6c
            android.content.res.ColorStateList r1 = r5.f59232L
            if (r1 == 0) goto L6c
            r0.setTintList(r1)
        L6c:
            android.graphics.drawable.Drawable r0 = r5.f59249y
            if (r0 == 0) goto L77
            android.content.res.ColorStateList r1 = r5.f59233M
            if (r1 == 0) goto L77
            r0.setTintList(r1)
        L77:
            android.graphics.drawable.Drawable r0 = r5.f59248x
            android.graphics.drawable.Drawable r1 = r5.f59249y
            if (r0 != 0) goto L7f
            r0 = r1
            goto Ldb
        L7f:
            if (r1 != 0) goto L82
            goto Ldb
        L82:
            int r2 = r1.getIntrinsicWidth()
            r3 = -1
            if (r2 == r3) goto L8a
            goto L8e
        L8a:
            int r2 = r0.getIntrinsicWidth()
        L8e:
            int r4 = r1.getIntrinsicHeight()
            if (r4 == r3) goto L95
            goto L99
        L95:
            int r4 = r0.getIntrinsicHeight()
        L99:
            int r3 = r0.getIntrinsicWidth()
            if (r2 > r3) goto La6
            int r3 = r0.getIntrinsicHeight()
            if (r4 > r3) goto La6
            goto Lc8
        La6:
            float r2 = (float) r2
            float r3 = (float) r4
            float r2 = r2 / r3
            int r3 = r0.getIntrinsicWidth()
            float r3 = (float) r3
            int r4 = r0.getIntrinsicHeight()
            float r4 = (float) r4
            float r3 = r3 / r4
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto Lc1
            int r3 = r0.getIntrinsicWidth()
            float r4 = (float) r3
            float r4 = r4 / r2
            int r4 = (int) r4
            r2 = r3
            goto Lc8
        Lc1:
            int r4 = r0.getIntrinsicHeight()
            float r3 = (float) r4
            float r2 = r2 * r3
            int r2 = (int) r2
        Lc8:
            android.graphics.drawable.LayerDrawable r3 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[]{r0, r1}
            r3.<init>(r0)
            r0 = 1
            r3.setLayerSize(r0, r2, r4)
            r1 = 17
            r3.setLayerGravity(r0, r1)
            r0 = r3
        Ldb:
            super.setButtonDrawable(r0)
            r5.refreshDrawableState()
            return
    }

    @Override // android.widget.CompoundButton
    public android.graphics.drawable.Drawable getButtonDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f59248x
            return r0
    }

    public android.graphics.drawable.Drawable getButtonIconDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f59249y
            return r0
    }

    public android.content.res.ColorStateList getButtonIconTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f59233M
            return r0
    }

    public android.graphics.PorterDuff.Mode getButtonIconTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.f59234Q
            return r0
    }

    @Override // android.widget.CompoundButton
    public android.content.res.ColorStateList getButtonTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f59232L
            return r0
    }

    public int getCheckedState() {
            r0 = this;
            int r0 = r0.f59235T
            return r0
    }

    public java.lang.CharSequence getErrorAccessibilityLabel() {
            r0 = this;
            java.lang.CharSequence r0 = r0.l
            return r0
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
            r1 = this;
            int r1 = r1.f59235T
            r0 = 1
            if (r1 != r0) goto L6
            return r0
        L6:
            r1 = 0
            return r1
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            boolean r0 = r1.f59245h
            if (r0 == 0) goto L13
            android.content.res.ColorStateList r0 = r1.f59232L
            if (r0 != 0) goto L13
            android.content.res.ColorStateList r0 = r1.f59233M
            if (r0 != 0) goto L13
            r0 = 1
            r1.setUseMaterialThemeColors(r0)
        L13:
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int r4) {
            r3 = this;
            r0 = 2
            int r4 = r4 + r0
            int[] r4 = super.onCreateDrawableState(r4)
            int r1 = r3.getCheckedState()
            if (r1 != r0) goto L11
            int[] r0 = p166hf.a.f59227d0
            android.view.View.mergeDrawableStates(r4, r0)
        L11:
            boolean r0 = r3.f59247k
            if (r0 == 0) goto L1a
            int[] r0 = p166hf.a.f59228e0
            android.view.View.mergeDrawableStates(r4, r0)
        L1a:
            r0 = 0
        L1b:
            int r1 = r4.length
            r2 = 16842912(0x10100a0, float:2.3694006E-38)
            if (r0 >= r1) goto L35
            r1 = r4[r0]
            if (r1 != r2) goto L27
            r1 = r4
            goto L3f
        L27:
            if (r1 != 0) goto L32
            java.lang.Object r1 = r4.clone()
            int[] r1 = (int[]) r1
            r1[r0] = r2
            goto L3f
        L32:
            int r0 = r0 + 1
            goto L1b
        L35:
            int r0 = r4.length
            int r0 = r0 + 1
            int[] r1 = java.util.Arrays.copyOf(r4, r0)
            int r0 = r4.length
            r1[r0] = r2
        L3f:
            r3.f59236U = r1
            return r4
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(android.graphics.Canvas r6) {
            r5 = this;
            boolean r0 = r5.f59246j
            if (r0 == 0) goto L54
            java.lang.CharSequence r0 = r5.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L54
            android.graphics.drawable.Drawable r0 = r5.getButtonDrawable()
            if (r0 == 0) goto L54
            boolean r1 = p365rf.A.d(r5)
            if (r1 == 0) goto L1c
            r1 = -1
            goto L1d
        L1c:
            r1 = 1
        L1d:
            int r2 = r5.getWidth()
            int r3 = r0.getIntrinsicWidth()
            int r2 = r2 - r3
            int r2 = r2 / 2
            int r2 = r2 * r1
            int r1 = r6.save()
            float r3 = (float) r2
            r4 = 0
            r6.translate(r3, r4)
            super.onDraw(r6)
            r6.restoreToCount(r1)
            android.graphics.drawable.Drawable r6 = r5.getBackground()
            if (r6 == 0) goto L53
            android.graphics.Rect r6 = r0.getBounds()
            android.graphics.drawable.Drawable r5 = r5.getBackground()
            int r0 = r6.left
            int r0 = r0 + r2
            int r1 = r6.top
            int r3 = r6.right
            int r3 = r3 + r2
            int r6 = r6.bottom
            r5.setHotspotBounds(r0, r1, r3, r6)
        L53:
            return
        L54:
            super.onDraw(r6)
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r3) {
            r2 = this;
            super.onInitializeAccessibilityNodeInfo(r3)
            if (r3 != 0) goto L6
            goto L27
        L6:
            boolean r0 = r2.f59247k
            if (r0 == 0) goto L27
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.CharSequence r1 = r3.getText()
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.CharSequence r2 = r2.l
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.setText(r2)
        L27:
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof hf.a.d
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            hf.a$d r2 = (hf.a.d) r2
            android.os.Parcelable r0 = r2.getSuperState()
            super.onRestoreInstanceState(r0)
            int r2 = r2.f59251a
            r1.setCheckedState(r2)
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            hf.a$d r1 = new hf.a$d
            r1.<init>(r0)
            int r2 = r2.getCheckedState()
            r1.f59251a = r2
            return r1
    }

    @Override // p330q.C5727f, android.widget.CompoundButton
    public void setButtonDrawable(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setButtonDrawable(r2)
            return
    }

    @Override // p330q.C5727f, android.widget.CompoundButton
    public void setButtonDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f59248x = r1
            r1 = 0
            r0.f59231H = r1
            r0.b()
            return
    }

    public void setButtonIconDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f59249y = r1
            r0.b()
            return
    }

    public void setButtonIconDrawableResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setButtonIconDrawable(r2)
            return
    }

    public void setButtonIconTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f59233M
            if (r0 != r2) goto L5
            return
        L5:
            r1.f59233M = r2
            r1.b()
            return
    }

    public void setButtonIconTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            android.graphics.PorterDuff$Mode r0 = r1.f59234Q
            if (r0 != r2) goto L5
            return
        L5:
            r1.f59234Q = r2
            r1.b()
            return
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f59232L
            if (r0 != r2) goto L5
            return
        L5:
            r1.f59232L = r2
            r1.b()
            return
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            r0.setSupportButtonTintMode(r1)
            r0.b()
            return
    }

    public void setCenterIfNoTextEnabled(boolean r1) {
            r0 = this;
            r0.f59246j = r1
            return
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean r1) {
            r0 = this;
            r0.setCheckedState(r1)
            return
    }

    public void setCheckedState(int r3) {
            r2 = this;
            int r0 = r2.f59235T
            if (r0 == r3) goto L60
            r2.f59235T = r3
            r0 = 0
            r1 = 1
            if (r3 != r1) goto Lc
            r3 = r1
            goto Ld
        Lc:
            r3 = r0
        Ld:
            super.setChecked(r3)
            r2.refreshDrawableState()
            java.lang.CharSequence r3 = r2.f59238W
            if (r3 != 0) goto L1e
            java.lang.String r3 = r2.getButtonStateDescription()
            super.setStateDescription(r3)
        L1e:
            boolean r3 = r2.f59237V
            if (r3 == 0) goto L23
            goto L60
        L23:
            r2.f59237V = r1
            java.util.LinkedHashSet<hf.a$b> r3 = r2.f59243f
            if (r3 == 0) goto L3d
            java.util.Iterator r3 = r3.iterator()
        L2d:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r3.next()
            hf.a$b r1 = (hf.a.b) r1
            r1.a()
            goto L2d
        L3d:
            int r3 = r2.f59235T
            r1 = 2
            if (r3 == r1) goto L4d
            android.widget.CompoundButton$OnCheckedChangeListener r3 = r2.f59239a0
            if (r3 == 0) goto L4d
            boolean r1 = r2.isChecked()
            r3.onCheckedChanged(r2, r1)
        L4d:
            android.content.Context r3 = r2.getContext()
            java.lang.Class<android.view.autofill.AutofillManager> r1 = android.view.autofill.AutofillManager.class
            java.lang.Object r3 = r3.getSystemService(r1)
            android.view.autofill.AutofillManager r3 = (android.view.autofill.AutofillManager) r3
            if (r3 == 0) goto L5e
            r3.notifyValueChanged(r2)
        L5e:
            r2.f59237V = r0
        L60:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean r1) {
            r0 = this;
            super.setEnabled(r1)
            return
    }

    public void setErrorAccessibilityLabel(java.lang.CharSequence r1) {
            r0 = this;
            r0.l = r1
            return
    }

    public void setErrorAccessibilityLabelResource(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.res.Resources r0 = r1.getResources()
            java.lang.CharSequence r2 = r0.getText(r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.setErrorAccessibilityLabel(r2)
            return
    }

    public void setErrorShown(boolean r2) {
            r1 = this;
            boolean r0 = r1.f59247k
            if (r0 != r2) goto L5
            goto L20
        L5:
            r1.f59247k = r2
            r1.refreshDrawableState()
            java.util.LinkedHashSet<hf.a$c> r1 = r1.f59242e
            java.util.Iterator r1 = r1.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            hf.a$c r2 = (hf.a.c) r2
            r2.a()
            goto L10
        L20:
            return
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(android.widget.CompoundButton.OnCheckedChangeListener r1) {
            r0 = this;
            r0.f59239a0 = r1
            return
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(java.lang.CharSequence r1) {
            r0 = this;
            r0.f59238W = r1
            if (r1 != 0) goto Le
            if (r1 != 0) goto Ld
            java.lang.String r1 = r0.getButtonStateDescription()
            super.setStateDescription(r1)
        Ld:
            return
        Le:
            super.setStateDescription(r1)
            return
    }

    public void setUseMaterialThemeColors(boolean r1) {
            r0 = this;
            r0.f59245h = r1
            if (r1 == 0) goto Lc
            android.content.res.ColorStateList r1 = r0.getMaterialThemeColorsTintList()
            r0.setButtonTintList(r1)
            return
        Lc:
            r1 = 0
            r0.setButtonTintList(r1)
            return
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
            r1 = this;
            boolean r0 = r1.isChecked()
            r0 = r0 ^ 1
            r1.setChecked(r0)
            return
    }
}
