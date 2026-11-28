package com.google.android.material.textfield;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class TextInputLayout extends android.widget.LinearLayout implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final int[][] f55192e1 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final android.graphics.Rect f55193A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final android.graphics.Rect f55194B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final android.graphics.RectF f55195C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public android.graphics.Typeface f55196D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public android.graphics.drawable.ColorDrawable f55197E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f55198F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final java.util.LinkedHashSet<com.google.android.material.textfield.TextInputLayout.f> f55199G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.google.android.material.textfield.TextInputLayout.e f55200H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public android.graphics.drawable.ColorDrawable f55201H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f55202I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f55203J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public android.content.res.ColorStateList f55204K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p330q.A f55205L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public android.content.res.ColorStateList f55206L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f55207M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f55208M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f55209N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f55210O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public android.content.res.ColorStateList f55211P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f55212Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f55213Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f55214R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f55215S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.CharSequence f55216T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f55217T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f55218U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f55219U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p330q.A f55220V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f55221V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public android.content.res.ColorStateList f55222W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f55223W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final p365rf.C6255c f55224X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public boolean f55225Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public boolean f55226Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.FrameLayout f55227a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f55228a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public android.animation.ValueAnimator f55229a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Gf.z f55230b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p433v5.f f55231b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f55232b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.textfield.a f55233c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p433v5.f f55234c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f55235c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.widget.EditText f55236d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public android.content.res.ColorStateList f55237d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f55238d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.CharSequence f55239e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public android.content.res.ColorStateList f55240e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f55241f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public android.content.res.ColorStateList f55242f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f55243g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public android.content.res.ColorStateList f55244g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f55245h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f55246h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public java.lang.CharSequence f55247i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f55248j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f55249j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Gf.t f55250k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Bf.g f55251k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Bf.g f55252l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public android.graphics.drawable.StateListDrawable f55253m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f55254n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Bf.g f55255o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Bf.g f55256p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Bf.j f55257q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f55258r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f55259s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f55260t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f55261u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f55262v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f55263w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f55264x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f55265x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f55266y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f55267y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f55268z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.text.TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.widget.EditText f55270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.TextInputLayout f55271c;

        public a(com.google.android.material.textfield.TextInputLayout r1, android.widget.EditText r2) {
                r0 = this;
                r0.<init>()
                r0.f55271c = r1
                r0.f55270b = r2
                int r1 = r2.getLineCount()
                r0.f55269a = r1
                return
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(android.text.Editable r4) {
                r3 = this;
                com.google.android.material.textfield.TextInputLayout r0 = r3.f55271c
                boolean r1 = r0.f55235c1
                r1 = r1 ^ 1
                r2 = 0
                r0.u(r1, r2)
                boolean r1 = r0.l
                if (r1 == 0) goto L11
                r0.n(r4)
            L11:
                boolean r1 = r0.f55218U
                if (r1 == 0) goto L18
                r0.v(r4)
            L18:
                android.widget.EditText r4 = r3.f55270b
                int r1 = r4.getLineCount()
                int r2 = r3.f55269a
                if (r1 == r2) goto L33
                if (r1 >= r2) goto L31
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                int r2 = r4.getMinimumHeight()
                int r0 = r0.f55221V0
                if (r2 == r0) goto L31
                r4.setMinimumHeight(r0)
            L31:
                r3.f55269a = r1
            L33:
                return
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.TextInputLayout f55272a;

        public b(com.google.android.material.textfield.TextInputLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f55272a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                com.google.android.material.textfield.TextInputLayout r0 = r0.f55272a
                com.google.android.material.textfield.a r0 = r0.f55233c
                com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
                r0.performClick()
                r0.jumpDrawablesToCurrentState()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.TextInputLayout f55273a;

        public c(com.google.android.material.textfield.TextInputLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f55273a = r1
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r1) {
                r0 = this;
                com.google.android.material.textfield.TextInputLayout r0 = r0.f55273a
                rf.c r0 = r0.f55224X0
                java.lang.Object r1 = r1.getAnimatedValue()
                java.lang.Float r1 = (java.lang.Float) r1
                float r1 = r1.floatValue()
                r0.p(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.android.material.textfield.TextInputLayout f55274d;

        public d(com.google.android.material.textfield.TextInputLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f55274d = r1
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r14, p488y2.j r15) {
                r13 = this;
                android.view.View$AccessibilityDelegate r0 = r13.f82839a
                android.view.accessibility.AccessibilityNodeInfo r1 = r15.f84798a
                r0.onInitializeAccessibilityNodeInfo(r14, r1)
                com.google.android.material.textfield.TextInputLayout r13 = r13.f55274d
                android.widget.EditText r14 = r13.getEditText()
                if (r14 == 0) goto L14
                android.text.Editable r14 = r14.getText()
                goto L15
            L14:
                r14 = 0
            L15:
                java.lang.CharSequence r0 = r13.getHint()
                java.lang.CharSequence r2 = r13.getError()
                java.lang.CharSequence r3 = r13.getPlaceholderText()
                int r4 = r13.getCounterMaxLength()
                java.lang.CharSequence r5 = r13.getCounterOverflowDescription()
                boolean r6 = android.text.TextUtils.isEmpty(r14)
                boolean r7 = android.text.TextUtils.isEmpty(r0)
                boolean r8 = r13.f55223W0
                boolean r9 = android.text.TextUtils.isEmpty(r2)
                if (r9 == 0) goto L42
                boolean r10 = android.text.TextUtils.isEmpty(r5)
                if (r10 != 0) goto L40
                goto L42
            L40:
                r10 = 0
                goto L43
            L42:
                r10 = 1
            L43:
                if (r7 != 0) goto L4a
                java.lang.String r0 = r0.toString()
                goto L4c
            L4a:
                java.lang.String r0 = ""
            L4c:
                Gf.z r7 = r13.f55230b
                q.A r11 = r7.f5498b
                int r12 = r11.getVisibility()
                if (r12 != 0) goto L5d
                r1.setLabelFor(r11)
                r1.setTraversalAfter(r11)
                goto L62
            L5d:
                com.google.android.material.internal.CheckableImageButton r7 = r7.f5500d
                r1.setTraversalAfter(r7)
            L62:
                if (r6 != 0) goto L68
                r15.l(r14)
                goto L92
            L68:
                boolean r7 = android.text.TextUtils.isEmpty(r0)
                if (r7 != 0) goto L8d
                r15.l(r0)
                if (r8 != 0) goto L92
                if (r3 == 0) goto L92
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                r7.append(r0)
                java.lang.String r8 = ", "
                r7.append(r8)
                r7.append(r3)
                java.lang.String r3 = r7.toString()
                r15.l(r3)
                goto L92
            L8d:
                if (r3 == 0) goto L92
                r15.l(r3)
            L92:
                boolean r3 = android.text.TextUtils.isEmpty(r0)
                if (r3 != 0) goto L9e
                r1.setHintText(r0)
                r1.setShowingHintText(r6)
            L9e:
                if (r14 == 0) goto La7
                int r14 = r14.length()
                if (r14 != r4) goto La7
                goto La8
            La7:
                r4 = -1
            La8:
                r1.setMaxTextLength(r4)
                if (r10 == 0) goto Lb4
                if (r9 != 0) goto Lb0
                goto Lb1
            Lb0:
                r2 = r5
            Lb1:
                r1.setError(r2)
            Lb4:
                Gf.t r14 = r13.f55250k
                q.A r14 = r14.f5473y
                if (r14 == 0) goto Lbd
                r1.setLabelFor(r14)
            Lbd:
                com.google.android.material.textfield.a r13 = r13.f55233c
                Gf.r r13 = r13.b()
                r13.n(r15)
                return
        }

        @Override // p468x2.C6757a
        public final void e(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                super.e(r1, r2)
                com.google.android.material.textfield.TextInputLayout r0 = r0.f55274d
                com.google.android.material.textfield.a r0 = r0.f55233c
                Gf.r r0 = r0.b()
                r0.o(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a(com.google.android.material.textfield.TextInputLayout r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.textfield.TextInputLayout.h> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.CharSequence f55275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f55276d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.textfield.TextInputLayout.h> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.textfield.TextInputLayout$h r1 = new com.google.android.material.textfield.TextInputLayout$h
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.textfield.TextInputLayout.h createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.textfield.TextInputLayout$h r0 = new com.google.android.material.textfield.TextInputLayout$h
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.textfield.TextInputLayout$h[] r0 = new com.google.android.material.textfield.TextInputLayout.h[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.textfield.TextInputLayout$h$a r0 = new com.google.android.material.textfield.TextInputLayout$h$a
                r0.<init>()
                com.google.android.material.textfield.TextInputLayout.h.CREATOR = r0
                return
        }

        public h(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                android.os.Parcelable$Creator r2 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
                java.lang.Object r2 = r2.createFromParcel(r1)
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                r0.f55275c = r2
                int r1 = r1.readInt()
                r2 = 1
                if (r1 != r2) goto L15
                goto L16
            L15:
                r2 = 0
            L16:
                r0.f55276d = r2
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TextInputLayout.SavedState{"
                r0.<init>(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " error="
                r0.append(r1)
                java.lang.CharSequence r2 = r2.f55275c
                r0.append(r2)
                java.lang.String r2 = "}"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                super.writeToParcel(r2, r3)
                java.lang.CharSequence r0 = r1.f55275c
                android.text.TextUtils.writeToParcel(r0, r2, r3)
                boolean r1 = r1.f55276d
                r2.writeInt(r1)
                return
        }
    }

    static {
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            int[] r0 = new int[]{r0}
            r1 = 0
            int[] r1 = new int[r1]
            int[][] r0 = new int[][]{r0, r1}
            com.google.android.material.textfield.TextInputLayout.f55192e1 = r0
            return
    }

    public TextInputLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public TextInputLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130970039(0x7f0405b7, float:1.7548777E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public TextInputLayout(android.content.Context r21, android.util.AttributeSet r22, int r23) {
            r20 = this;
            r0 = r20
            r2 = r22
            r4 = r23
            r7 = 2132083927(0x7f1504d7, float:1.980801E38)
            r1 = r21
            android.content.Context r1 = If.a.a(r1, r2, r4, r7)
            r0.<init>(r1, r2, r4)
            r8 = -1
            r0.f55241f = r8
            r0.f55243g = r8
            r0.f55245h = r8
            r0.f55248j = r8
            Gf.t r1 = new Gf.t
            r1.<init>(r0)
            r0.f55250k = r1
            F9.f r1 = new F9.f
            r1.<init>()
            r0.f55200H = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f55193A0 = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f55194B0 = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f55195C0 = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f55199G0 = r1
            rf.c r1 = new rf.c
            r1.<init>(r0)
            r0.f55224X0 = r1
            r9 = 0
            r0.f55238d1 = r9
            android.content.Context r3 = r0.getContext()
            r10 = 1
            r0.setOrientation(r10)
            r0.setWillNotDraw(r9)
            r0.setAddStatesFromChildren(r10)
            android.widget.FrameLayout r11 = new android.widget.FrameLayout
            r11.<init>(r3)
            r0.f55227a = r11
            r11.setAddStatesFromChildren(r10)
            android.view.animation.LinearInterpolator r5 = Xe.b.f26355a
            r1.f74985W = r5
            r1.i(r9)
            r1.f74984V = r5
            r1.i(r9)
            r5 = 8388659(0x800033, float:1.1755015E-38)
            r1.l(r5)
            r1 = r3
            int[] r3 = We.a.f25030Z
            r12 = 22
            r13 = 20
            r14 = 40
            r15 = 45
            r5 = 49
            int[] r6 = new int[]{r12, r13, r14, r15, r5}
            r16 = r5
            r5 = 2132083927(0x7f1504d7, float:1.980801E38)
            r13 = r16
            q.X r3 = p365rf.x.e(r1, r2, r3, r4, r5, r6)
            Gf.z r5 = new Gf.z
            r5.<init>(r0, r3)
            r0.f55230b = r5
            r6 = 48
            android.content.res.TypedArray r12 = r3.f68786b
            boolean r6 = r12.getBoolean(r6, r10)
            r0.f55246h0 = r6
            r6 = 4
            java.lang.CharSequence r6 = r12.getText(r6)
            r0.setHint(r6)
            r6 = 47
            boolean r6 = r12.getBoolean(r6, r10)
            r0.f55226Z0 = r6
            r6 = 42
            boolean r6 = r12.getBoolean(r6, r10)
            r0.f55225Y0 = r6
            r6 = 6
            boolean r17 = r12.hasValue(r6)
            if (r17 == 0) goto Lcd
            int r6 = r12.getInt(r6, r8)
            r0.setMinEms(r6)
            goto Ldb
        Lcd:
            r6 = 3
            boolean r17 = r12.hasValue(r6)
            if (r17 == 0) goto Ldb
            int r6 = r12.getDimensionPixelSize(r6, r8)
            r0.setMinWidth(r6)
        Ldb:
            r6 = 5
            boolean r17 = r12.hasValue(r6)
            r15 = 2
            if (r17 == 0) goto Leb
            int r6 = r12.getInt(r6, r8)
            r0.setMaxEms(r6)
            goto Lf8
        Leb:
            boolean r6 = r12.hasValue(r15)
            if (r6 == 0) goto Lf8
            int r6 = r12.getDimensionPixelSize(r15, r8)
            r0.setMaxWidth(r6)
        Lf8:
            Bf.j$a r2 = Bf.j.c(r1, r2, r4, r7)
            Bf.j r2 = r2.a()
            r0.f55257q0 = r2
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131166419(0x7f0704d3, float:1.7947083E38)
            int r2 = r2.getDimensionPixelOffset(r4)
            r0.f55259s0 = r2
            r2 = 9
            int r2 = r12.getDimensionPixelOffset(r2, r9)
            r0.f55261u0 = r2
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131166420(0x7f0704d4, float:1.7947085E38)
            int r2 = r2.getDimensionPixelSize(r4)
            r4 = 16
            int r2 = r12.getDimensionPixelSize(r4, r2)
            r0.f55263w0 = r2
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131166421(0x7f0704d5, float:1.7947087E38)
            int r2 = r2.getDimensionPixelSize(r4)
            r4 = 17
            int r2 = r12.getDimensionPixelSize(r4, r2)
            r0.f55265x0 = r2
            int r2 = r0.f55263w0
            r0.f55262v0 = r2
            r2 = 13
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r12.getDimension(r2, r4)
            r6 = 12
            float r6 = r12.getDimension(r6, r4)
            r7 = 10
            float r7 = r12.getDimension(r7, r4)
            r15 = 11
            float r4 = r12.getDimension(r15, r4)
            Bf.j r15 = r0.f55257q0
            Bf.j$a r15 = r15.g()
            r18 = 0
            int r19 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r19 < 0) goto L16a
            r15.f(r2)
        L16a:
            int r2 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r2 < 0) goto L171
            r15.g(r6)
        L171:
            int r2 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r2 < 0) goto L178
            r15.e(r7)
        L178:
            int r2 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r2 < 0) goto L17f
            r15.d(r4)
        L17f:
            Bf.j r2 = r15.a()
            r0.f55257q0 = r2
            r2 = 7
            android.content.res.ColorStateList r2 = p480xf.c.b(r1, r3, r2)
            if (r2 == 0) goto L1e5
            int r4 = r2.getDefaultColor()
            r0.f55213Q0 = r4
            r0.f55268z0 = r4
            boolean r4 = r2.isStateful()
            r6 = 16843623(0x1010367, float:2.3696E-38)
            r7 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            if (r4 == 0) goto L1c5
            int[] r4 = new int[]{r7}
            int r4 = r2.getColorForState(r4, r8)
            r0.f55214R0 = r4
            r4 = 16842908(0x101009c, float:2.3693995E-38)
            r7 = 16842910(0x101009e, float:2.3694E-38)
            int[] r4 = new int[]{r4, r7}
            int r4 = r2.getColorForState(r4, r8)
            r0.f55215S0 = r4
            int[] r4 = new int[]{r6, r7}
            int r2 = r2.getColorForState(r4, r8)
            r0.f55217T0 = r2
            goto L1ef
        L1c5:
            int r2 = r0.f55213Q0
            r0.f55215S0 = r2
            r2 = 2131100570(0x7f06039a, float:1.7813525E38)
            android.content.res.ColorStateList r2 = p235l2.a.b(r1, r2)
            int[] r4 = new int[]{r7}
            int r4 = r2.getColorForState(r4, r8)
            r0.f55214R0 = r4
            int[] r4 = new int[]{r6}
            int r2 = r2.getColorForState(r4, r8)
            r0.f55217T0 = r2
            goto L1ef
        L1e5:
            r0.f55268z0 = r9
            r0.f55213Q0 = r9
            r0.f55214R0 = r9
            r0.f55215S0 = r9
            r0.f55217T0 = r9
        L1ef:
            boolean r2 = r12.hasValue(r10)
            if (r2 == 0) goto L1fd
            android.content.res.ColorStateList r2 = r3.a(r10)
            r0.f55206L0 = r2
            r0.f55204K0 = r2
        L1fd:
            r2 = 14
            android.content.res.ColorStateList r4 = p480xf.c.b(r1, r3, r2)
            int r2 = r12.getColor(r2, r9)
            r0.f55210O0 = r2
            r2 = 2131100597(0x7f0603b5, float:1.781358E38)
            int r2 = r1.getColor(r2)
            r0.f55208M0 = r2
            r2 = 2131100598(0x7f0603b6, float:1.7813582E38)
            int r2 = r1.getColor(r2)
            r0.f55219U0 = r2
            r2 = 2131100601(0x7f0603b9, float:1.7813588E38)
            int r2 = r1.getColor(r2)
            r0.f55209N0 = r2
            if (r4 == 0) goto L229
            r0.setBoxStrokeColorStateList(r4)
        L229:
            r2 = 15
            boolean r4 = r12.hasValue(r2)
            if (r4 == 0) goto L238
            android.content.res.ColorStateList r1 = p480xf.c.b(r1, r3, r2)
            r0.setBoxStrokeErrorColor(r1)
        L238:
            int r1 = r12.getResourceId(r13, r8)
            if (r1 == r8) goto L245
            int r1 = r12.getResourceId(r13, r9)
            r0.setHintTextAppearance(r1)
        L245:
            r1 = 24
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.f55242f0 = r1
            r1 = 25
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.f55244g0 = r1
            int r1 = r12.getResourceId(r14, r9)
            r2 = 35
            java.lang.CharSequence r2 = r12.getText(r2)
            r4 = 34
            int r4 = r12.getInt(r4, r10)
            r6 = 36
            boolean r6 = r12.getBoolean(r6, r9)
            r7 = 45
            int r7 = r12.getResourceId(r7, r9)
            r13 = 44
            boolean r13 = r12.getBoolean(r13, r9)
            r14 = 43
            java.lang.CharSequence r14 = r12.getText(r14)
            r15 = 57
            int r15 = r12.getResourceId(r15, r9)
            r10 = 56
            java.lang.CharSequence r10 = r12.getText(r10)
            r8 = 18
            boolean r8 = r12.getBoolean(r8, r9)
            r9 = 19
            r22 = r14
            r14 = -1
            int r9 = r12.getInt(r9, r14)
            r0.setCounterMaxLength(r9)
            r9 = 0
            r14 = 22
            int r14 = r12.getResourceId(r14, r9)
            r0.f55212Q = r14
            r14 = 20
            int r14 = r12.getResourceId(r14, r9)
            r0.f55207M = r14
            r14 = 8
            int r14 = r12.getInt(r14, r9)
            r0.setBoxBackgroundMode(r14)
            r0.setErrorContentDescription(r2)
            r0.setErrorAccessibilityLiveRegion(r4)
            int r2 = r0.f55207M
            r0.setCounterOverflowTextAppearance(r2)
            r0.setHelperTextTextAppearance(r7)
            r0.setErrorTextAppearance(r1)
            int r1 = r0.f55212Q
            r0.setCounterTextAppearance(r1)
            r0.setPlaceholderText(r10)
            r0.setPlaceholderTextAppearance(r15)
            r1 = 41
            boolean r2 = r12.hasValue(r1)
            if (r2 == 0) goto L2e0
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.setErrorTextColor(r1)
        L2e0:
            r1 = 46
            boolean r2 = r12.hasValue(r1)
            if (r2 == 0) goto L2ef
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.setHelperTextColor(r1)
        L2ef:
            r1 = 50
            boolean r2 = r12.hasValue(r1)
            if (r2 == 0) goto L2fe
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.setHintTextColor(r1)
        L2fe:
            r1 = 23
            boolean r2 = r12.hasValue(r1)
            if (r2 == 0) goto L30d
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.setCounterTextColor(r1)
        L30d:
            r1 = 21
            boolean r2 = r12.hasValue(r1)
            if (r2 == 0) goto L31c
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.setCounterOverflowTextColor(r1)
        L31c:
            r1 = 58
            boolean r2 = r12.hasValue(r1)
            if (r2 == 0) goto L32b
            android.content.res.ColorStateList r1 = r3.a(r1)
            r0.setPlaceholderTextColor(r1)
        L32b:
            com.google.android.material.textfield.a r1 = new com.google.android.material.textfield.a
            r1.<init>(r0, r3)
            r0.f55233c = r1
            r2 = 1
            r9 = 0
            boolean r4 = r12.getBoolean(r9, r2)
            r3.g()
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r3 = 2
            r0.setImportantForAccessibility(r3)
            x2.E.g.b(r0, r2)
            r11.addView(r5)
            r11.addView(r1)
            r0.addView(r11)
            r0.setEnabled(r4)
            r0.setHelperTextEnabled(r13)
            r0.setErrorEnabled(r6)
            r0.setCounterEnabled(r8)
            r1 = r22
            r0.setHelperText(r1)
            return
    }

    private android.graphics.drawable.Drawable getEditTextBoxBackground() {
            r9 = this;
            r0 = 1
            r1 = 0
            r2 = 2
            android.widget.EditText r3 = r9.f55236d
            boolean r4 = r3 instanceof android.widget.AutoCompleteTextView
            if (r4 == 0) goto L9b
            boolean r3 = com.apple.android.music.library3.X0.f(r3)
            if (r3 == 0) goto L11
            goto L9b
        L11:
            android.widget.EditText r3 = r9.f55236d
            r4 = 2130968914(0x7f040152, float:1.7546495E38)
            int r3 = F2.a.g(r3, r4)
            int r4 = r9.f55260t0
            int[][] r5 = com.google.android.material.textfield.TextInputLayout.f55192e1
            r6 = 1036831949(0x3dcccccd, float:0.1)
            if (r4 != r2) goto L80
            android.content.Context r4 = r9.getContext()
            Bf.g r9 = r9.f55251k0
            r7 = 2130968955(0x7f04017b, float:1.7546578E38)
            java.lang.String r8 = "TextInputLayout"
            android.util.TypedValue r7 = p480xf.b.c(r7, r4, r8)
            int r8 = r7.resourceId
            if (r8 == 0) goto L3b
            int r4 = r4.getColor(r8)
            goto L3d
        L3b:
            int r4 = r7.data
        L3d:
            Bf.g r7 = new Bf.g
            Bf.g$b r8 = r9.f1316a
            Bf.j r8 = r8.f1329a
            r7.<init>(r8)
            int r3 = F2.a.j(r6, r3, r4)
            int[] r6 = new int[]{r3, r1}
            android.content.res.ColorStateList r8 = new android.content.res.ColorStateList
            r8.<init>(r5, r6)
            r7.m(r8)
            r7.setTint(r4)
            int[] r3 = new int[]{r3, r4}
            android.content.res.ColorStateList r4 = new android.content.res.ColorStateList
            r4.<init>(r5, r3)
            Bf.g r3 = new Bf.g
            Bf.g$b r5 = r9.f1316a
            Bf.j r5 = r5.f1329a
            r3.<init>(r5)
            r5 = -1
            r3.setTint(r5)
            android.graphics.drawable.RippleDrawable r5 = new android.graphics.drawable.RippleDrawable
            r5.<init>(r4, r7, r3)
            android.graphics.drawable.Drawable[] r2 = new android.graphics.drawable.Drawable[r2]
            r2[r1] = r5
            r2[r0] = r9
            android.graphics.drawable.LayerDrawable r9 = new android.graphics.drawable.LayerDrawable
            r9.<init>(r2)
            return r9
        L80:
            if (r4 != r0) goto L99
            Bf.g r0 = r9.f55251k0
            int r9 = r9.f55268z0
            int r1 = F2.a.j(r6, r3, r9)
            int[] r9 = new int[]{r1, r9}
            android.content.res.ColorStateList r1 = new android.content.res.ColorStateList
            r1.<init>(r5, r9)
            android.graphics.drawable.RippleDrawable r9 = new android.graphics.drawable.RippleDrawable
            r9.<init>(r1, r0, r0)
            return r9
        L99:
            r9 = 0
            return r9
        L9b:
            Bf.g r9 = r9.f55251k0
            return r9
    }

    private android.graphics.drawable.Drawable getOrCreateFilledDropDownMenuBackground() {
            r3 = this;
            android.graphics.drawable.StateListDrawable r0 = r3.f55253m0
            if (r0 != 0) goto L25
            android.graphics.drawable.StateListDrawable r0 = new android.graphics.drawable.StateListDrawable
            r0.<init>()
            r3.f55253m0 = r0
            r1 = 16842922(0x10100aa, float:2.3694034E-38)
            int[] r1 = new int[]{r1}
            android.graphics.drawable.Drawable r2 = r3.getOrCreateOutlinedDropDownMenuBackground()
            r0.addState(r1, r2)
            android.graphics.drawable.StateListDrawable r0 = r3.f55253m0
            r1 = 0
            int[] r2 = new int[r1]
            Bf.g r1 = r3.f(r1)
            r0.addState(r2, r1)
        L25:
            android.graphics.drawable.StateListDrawable r3 = r3.f55253m0
            return r3
    }

    private android.graphics.drawable.Drawable getOrCreateOutlinedDropDownMenuBackground() {
            r1 = this;
            Bf.g r0 = r1.f55252l0
            if (r0 != 0) goto Lb
            r0 = 1
            Bf.g r0 = r1.f(r0)
            r1.f55252l0 = r0
        Lb:
            Bf.g r1 = r1.f55252l0
            return r1
    }

    public static void k(android.view.ViewGroup r4, boolean r5) {
            int r0 = r4.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1a
            android.view.View r2 = r4.getChildAt(r1)
            r2.setEnabled(r5)
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L17
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            k(r2, r5)
        L17:
            int r1 = r1 + 1
            goto L5
        L1a:
            return
    }

    private void setEditText(android.widget.EditText r6) {
            r5 = this;
            android.widget.EditText r0 = r5.f55236d
            if (r0 != 0) goto L10d
            int r0 = r5.getEndIconMode()
            r1 = 3
            if (r0 == r1) goto Ld
            boolean r0 = r6 instanceof com.google.android.material.textfield.TextInputEditText
        Ld:
            r5.f55236d = r6
            int r0 = r5.f55241f
            r1 = -1
            if (r0 == r1) goto L18
            r5.setMinEms(r0)
            goto L1d
        L18:
            int r0 = r5.f55245h
            r5.setMinWidth(r0)
        L1d:
            int r0 = r5.f55243g
            if (r0 == r1) goto L25
            r5.setMaxEms(r0)
            goto L2a
        L25:
            int r0 = r5.f55248j
            r5.setMaxWidth(r0)
        L2a:
            r0 = 0
            r5.f55254n0 = r0
            r5.i()
            com.google.android.material.textfield.TextInputLayout$d r1 = new com.google.android.material.textfield.TextInputLayout$d
            r1.<init>(r5)
            r5.setTextInputAccessibilityDelegate(r1)
            android.widget.EditText r1 = r5.f55236d
            android.graphics.Typeface r1 = r1.getTypeface()
            rf.c r2 = r5.f55224X0
            boolean r3 = r2.m(r1)
            boolean r1 = r2.o(r1)
            if (r3 != 0) goto L4c
            if (r1 == 0) goto L4f
        L4c:
            r2.i(r0)
        L4f:
            android.widget.EditText r1 = r5.f55236d
            float r1 = r1.getTextSize()
            float r3 = r2.l
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L60
            r2.l = r1
            r2.i(r0)
        L60:
            android.widget.EditText r1 = r5.f55236d
            float r1 = r1.getLetterSpacing()
            float r3 = r2.f75002g0
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L71
            r2.f75002g0 = r1
            r2.i(r0)
        L71:
            android.widget.EditText r1 = r5.f55236d
            int r1 = r1.getGravity()
            r3 = r1 & (-113(0xffffffffffffff8f, float:NaN))
            r3 = r3 | 48
            r2.l(r3)
            int r3 = r2.f75007j
            if (r3 == r1) goto L87
            r2.f75007j = r1
            r2.i(r0)
        L87:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r6.getMinimumHeight()
            r5.f55221V0 = r1
            android.widget.EditText r1 = r5.f55236d
            com.google.android.material.textfield.TextInputLayout$a r2 = new com.google.android.material.textfield.TextInputLayout$a
            r2.<init>(r5, r6)
            r1.addTextChangedListener(r2)
            android.content.res.ColorStateList r1 = r5.f55204K0
            if (r1 != 0) goto La5
            android.widget.EditText r1 = r5.f55236d
            android.content.res.ColorStateList r1 = r1.getHintTextColors()
            r5.f55204K0 = r1
        La5:
            boolean r1 = r5.f55246h0
            r2 = 1
            if (r1 == 0) goto Lc5
            java.lang.CharSequence r1 = r5.f55247i0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto Lc3
            android.widget.EditText r1 = r5.f55236d
            java.lang.CharSequence r1 = r1.getHint()
            r5.f55239e = r1
            r5.setHint(r1)
            android.widget.EditText r1 = r5.f55236d
            r3 = 0
            r1.setHint(r3)
        Lc3:
            r5.f55249j0 = r2
        Lc5:
            r5.p()
            q.A r1 = r5.f55205L
            if (r1 == 0) goto Ld5
            android.widget.EditText r1 = r5.f55236d
            android.text.Editable r1 = r1.getText()
            r5.n(r1)
        Ld5:
            r5.r()
            Gf.t r1 = r5.f55250k
            r1.b()
            Gf.z r1 = r5.f55230b
            r1.bringToFront()
            com.google.android.material.textfield.a r1 = r5.f55233c
            r1.bringToFront()
            java.util.LinkedHashSet<com.google.android.material.textfield.TextInputLayout$f> r3 = r5.f55199G0
            java.util.Iterator r3 = r3.iterator()
        Led:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lfd
            java.lang.Object r4 = r3.next()
            com.google.android.material.textfield.TextInputLayout$f r4 = (com.google.android.material.textfield.TextInputLayout.f) r4
            r4.a(r5)
            goto Led
        Lfd:
            r1.m()
            boolean r1 = r5.isEnabled()
            if (r1 != 0) goto L109
            r6.setEnabled(r0)
        L109:
            r5.u(r0, r2)
            return
        L10d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "We already have an EditText, can only have one"
            r5.<init>(r6)
            throw r5
    }

    private void setHintInternal(java.lang.CharSequence r3) {
            r2 = this;
            java.lang.CharSequence r0 = r2.f55247i0
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 != 0) goto L2f
            r2.f55247i0 = r3
            rf.c r0 = r2.f55224X0
            if (r3 == 0) goto L16
            java.lang.CharSequence r1 = r0.f74969G
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 != 0) goto L28
        L16:
            r0.f74969G = r3
            r3 = 0
            r0.f74970H = r3
            android.graphics.Bitmap r1 = r0.f74973K
            if (r1 == 0) goto L24
            r1.recycle()
            r0.f74973K = r3
        L24:
            r3 = 0
            r0.i(r3)
        L28:
            boolean r3 = r2.f55223W0
            if (r3 != 0) goto L2f
            r2.j()
        L2f:
            return
    }

    private void setPlaceholderTextEnabled(boolean r3) {
            r2 = this;
            boolean r0 = r2.f55218U
            if (r0 != r3) goto L5
            return
        L5:
            if (r3 == 0) goto L17
            q.A r0 = r2.f55220V
            if (r0 == 0) goto L23
            android.widget.FrameLayout r1 = r2.f55227a
            r1.addView(r0)
            q.A r0 = r2.f55220V
            r1 = 0
            r0.setVisibility(r1)
            goto L23
        L17:
            q.A r0 = r2.f55220V
            if (r0 == 0) goto L20
            r1 = 8
            r0.setVisibility(r1)
        L20:
            r0 = 0
            r2.f55220V = r0
        L23:
            r2.f55218U = r3
            return
    }

    public final void a(float r6) {
            r5 = this;
            rf.c r0 = r5.f55224X0
            float r1 = r0.f74991b
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 != 0) goto L9
            return
        L9:
            android.animation.ValueAnimator r1 = r5.f55229a1
            if (r1 != 0) goto L41
            android.animation.ValueAnimator r1 = new android.animation.ValueAnimator
            r1.<init>()
            r5.f55229a1 = r1
            android.content.Context r2 = r5.getContext()
            o3.b r3 = Xe.b.f26356b
            r4 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r2 = p404tf.k.d(r2, r4, r3)
            r1.setInterpolator(r2)
            android.animation.ValueAnimator r1 = r5.f55229a1
            android.content.Context r2 = r5.getContext()
            r3 = 2130969610(0x7f04040a, float:1.7547907E38)
            r4 = 167(0xa7, float:2.34E-43)
            int r2 = p404tf.k.c(r2, r3, r4)
            long r2 = (long) r2
            r1.setDuration(r2)
            android.animation.ValueAnimator r1 = r5.f55229a1
            com.google.android.material.textfield.TextInputLayout$c r2 = new com.google.android.material.textfield.TextInputLayout$c
            r2.<init>(r5)
            r1.addUpdateListener(r2)
        L41:
            android.animation.ValueAnimator r1 = r5.f55229a1
            float r0 = r0.f74991b
            r2 = 2
            float[] r2 = new float[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r6
            r1.setFloatValues(r2)
            android.animation.ValueAnimator r5 = r5.f55229a1
            r5.start()
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2, int r3, android.view.ViewGroup.LayoutParams r4) {
            r1 = this;
            boolean r0 = r2 instanceof android.widget.EditText
            if (r0 == 0) goto L22
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r3.<init>(r4)
            int r0 = r3.gravity
            r0 = r0 & (-113(0xffffffffffffff8f, float:NaN))
            r0 = r0 | 16
            r3.gravity = r0
            android.widget.FrameLayout r0 = r1.f55227a
            r0.addView(r2, r3)
            r0.setLayoutParams(r4)
            r1.t()
            android.widget.EditText r2 = (android.widget.EditText) r2
            r1.setEditText(r2)
            return
        L22:
            super.addView(r2, r3, r4)
            return
    }

    public final void b() {
            r5 = this;
            Bf.g r0 = r5.f55251k0
            if (r0 != 0) goto L5
            return
        L5:
            Bf.g$b r1 = r0.f1316a
            Bf.j r1 = r1.f1329a
            Bf.j r2 = r5.f55257q0
            if (r1 == r2) goto L10
            r0.setShapeAppearanceModel(r2)
        L10:
            int r0 = r5.f55260t0
            r1 = 2
            r2 = -1
            if (r0 != r1) goto L2f
            int r0 = r5.f55262v0
            if (r0 <= r2) goto L2f
            int r1 = r5.f55267y0
            if (r1 == 0) goto L2f
            Bf.g r3 = r5.f55251k0
            float r0 = (float) r0
            Bf.g$b r4 = r3.f1316a
            r4.f1338j = r0
            r3.invalidateSelf()
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r1)
            r3.r(r0)
        L2f:
            int r0 = r5.f55268z0
            int r1 = r5.f55260t0
            r3 = 1
            if (r1 != r3) goto L48
            android.content.Context r0 = r5.getContext()
            r1 = 2130968955(0x7f04017b, float:1.7546578E38)
            r3 = 0
            int r0 = F2.a.f(r0, r1, r3)
            int r1 = r5.f55268z0
            int r0 = p272n2.a.g(r1, r0)
        L48:
            r5.f55268z0 = r0
            Bf.g r1 = r5.f55251k0
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.m(r0)
            Bf.g r0 = r5.f55255o0
            if (r0 == 0) goto L8a
            Bf.g r1 = r5.f55256p0
            if (r1 != 0) goto L5c
            goto L8a
        L5c:
            int r1 = r5.f55262v0
            if (r1 <= r2) goto L87
            int r1 = r5.f55267y0
            if (r1 == 0) goto L87
            android.widget.EditText r1 = r5.f55236d
            boolean r1 = r1.isFocused()
            if (r1 == 0) goto L73
            int r1 = r5.f55208M0
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            goto L79
        L73:
            int r1 = r5.f55267y0
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
        L79:
            r0.m(r1)
            Bf.g r0 = r5.f55256p0
            int r1 = r5.f55267y0
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.m(r1)
        L87:
            r5.invalidate()
        L8a:
            r5.s()
            return
    }

    public final int c() {
            r3 = this;
            boolean r0 = r3.f55246h0
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r3.f55260t0
            rf.c r3 = r3.f55224X0
            if (r0 == 0) goto L19
            r2 = 2
            if (r0 == r2) goto L10
            return r1
        L10:
            float r3 = r3.e()
            r0 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r0
        L17:
            int r3 = (int) r3
            return r3
        L19:
            float r3 = r3.e()
            goto L17
    }

    public final p433v5.f d() {
            r4 = this;
            v5.f r0 = new v5.f
            r0.<init>()
            android.content.Context r1 = r4.getContext()
            r2 = 2130969612(0x7f04040c, float:1.754791E38)
            r3 = 87
            int r1 = p404tf.k.c(r1, r2, r3)
            long r1 = (long) r1
            r0.f77346c = r1
            android.content.Context r4 = r4.getContext()
            android.view.animation.LinearInterpolator r1 = Xe.b.f26355a
            r2 = 2130969622(0x7f040416, float:1.7547931E38)
            android.animation.TimeInterpolator r4 = p404tf.k.d(r4, r2, r1)
            r0.f77347d = r4
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    @android.annotation.TargetApi(26)
    public final void dispatchProvideAutofillStructure(android.view.ViewStructure r6, int r7) {
            r5 = this;
            android.widget.EditText r0 = r5.f55236d
            if (r0 != 0) goto L8
            super.dispatchProvideAutofillStructure(r6, r7)
            return
        L8:
            java.lang.CharSequence r1 = r5.f55239e
            r2 = 0
            if (r1 == 0) goto L30
            boolean r1 = r5.f55249j0
            r5.f55249j0 = r2
            java.lang.CharSequence r0 = r0.getHint()
            android.widget.EditText r2 = r5.f55236d
            java.lang.CharSequence r3 = r5.f55239e
            r2.setHint(r3)
            super.dispatchProvideAutofillStructure(r6, r7)     // Catch: java.lang.Throwable -> L27
            android.widget.EditText r6 = r5.f55236d
            r6.setHint(r0)
            r5.f55249j0 = r1
            return
        L27:
            r6 = move-exception
            android.widget.EditText r7 = r5.f55236d
            r7.setHint(r0)
            r5.f55249j0 = r1
            throw r6
        L30:
            android.view.autofill.AutofillId r0 = r5.getAutofillId()
            r6.setAutofillId(r0)
            r5.onProvideAutofillStructure(r6, r7)
            r5.onProvideAutofillVirtualStructure(r6, r7)
            android.widget.FrameLayout r0 = r5.f55227a
            int r1 = r0.getChildCount()
            r6.setChildCount(r1)
        L46:
            int r1 = r0.getChildCount()
            if (r2 >= r1) goto L65
            android.view.View r1 = r0.getChildAt(r2)
            android.view.ViewStructure r3 = r6.newChild(r2)
            r1.dispatchProvideAutofillStructure(r3, r7)
            android.widget.EditText r4 = r5.f55236d
            if (r1 != r4) goto L62
            java.lang.CharSequence r1 = r5.getHint()
            r3.setHint(r1)
        L62:
            int r2 = r2 + 1
            goto L46
        L65:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(android.util.SparseArray<android.os.Parcelable> r2) {
            r1 = this;
            r0 = 1
            r1.f55235c1 = r0
            super.dispatchRestoreInstanceState(r2)
            r2 = 0
            r1.f55235c1 = r2
            return
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r6) {
            r5 = this;
            super.draw(r6)
            boolean r0 = r5.f55246h0
            rf.c r1 = r5.f55224X0
            if (r0 == 0) goto Lc
            r1.d(r6)
        Lc:
            Bf.g r0 = r5.f55256p0
            if (r0 == 0) goto L46
            Bf.g r0 = r5.f55255o0
            if (r0 == 0) goto L46
            r0.draw(r6)
            android.widget.EditText r0 = r5.f55236d
            boolean r0 = r0.isFocused()
            if (r0 == 0) goto L46
            Bf.g r0 = r5.f55256p0
            android.graphics.Rect r0 = r0.getBounds()
            Bf.g r2 = r5.f55255o0
            android.graphics.Rect r2 = r2.getBounds()
            float r1 = r1.f74991b
            int r3 = r2.centerX()
            int r4 = r2.left
            int r4 = Xe.b.c(r1, r3, r4)
            r0.left = r4
            int r2 = r2.right
            int r1 = Xe.b.c(r1, r3, r2)
            r0.right = r1
            Bf.g r5 = r5.f55256p0
            r5.draw(r6)
        L46:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r4 = this;
            boolean r0 = r4.f55232b1
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f55232b1 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            rf.c r3 = r4.f55224X0
            if (r3 == 0) goto L2f
            r3.f74980R = r1
            android.content.res.ColorStateList r1 = r3.f75016o
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.f75014n
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.i(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.f55236d
            if (r3 == 0) goto L47
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.u(r0, r2)
        L47:
            r4.r()
            r4.x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.f55232b1 = r2
            return
    }

    public final boolean e() {
            r1 = this;
            boolean r0 = r1.f55246h0
            if (r0 == 0) goto L14
            java.lang.CharSequence r0 = r1.f55247i0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L14
            Bf.g r1 = r1.f55251k0
            boolean r1 = r1 instanceof Gf.i
            if (r1 == 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final Bf.g f(boolean r15) {
            r14 = this;
            android.content.res.Resources r0 = r14.getResources()
            r1 = 2131166393(0x7f0704b9, float:1.794703E38)
            int r0 = r0.getDimensionPixelOffset(r1)
            float r0 = (float) r0
            if (r15 == 0) goto L10
            r15 = r0
            goto L11
        L10:
            r15 = 0
        L11:
            android.widget.EditText r1 = r14.f55236d
            boolean r2 = r1 instanceof Gf.v
            if (r2 == 0) goto L1e
            Gf.v r1 = (Gf.v) r1
            float r1 = r1.getPopupElevation()
            goto L2a
        L1e:
            android.content.res.Resources r1 = r14.getResources()
            r2 = 2131165932(0x7f0702ec, float:1.7946095E38)
            int r1 = r1.getDimensionPixelOffset(r2)
            float r1 = (float) r1
        L2a:
            android.content.res.Resources r2 = r14.getResources()
            r3 = 2131166330(0x7f07047a, float:1.7946902E38)
            int r2 = r2.getDimensionPixelOffset(r3)
            Bf.i r3 = new Bf.i
            r3.<init>()
            Bf.i r4 = new Bf.i
            r4.<init>()
            Bf.i r5 = new Bf.i
            r5.<init>()
            Bf.i r6 = new Bf.i
            r6.<init>()
            Bf.f r7 = new Bf.f
            r7.<init>()
            Bf.f r8 = new Bf.f
            r8.<init>()
            Bf.f r9 = new Bf.f
            r9.<init>()
            Bf.f r10 = new Bf.f
            r10.<init>()
            Bf.a r11 = new Bf.a
            r11.<init>(r15)
            Bf.a r12 = new Bf.a
            r12.<init>(r15)
            Bf.a r15 = new Bf.a
            r15.<init>(r0)
            Bf.a r13 = new Bf.a
            r13.<init>(r0)
            Bf.j r0 = new Bf.j
            r0.<init>()
            r0.f1348a = r3
            r0.f1349b = r4
            r0.f1350c = r5
            r0.f1351d = r6
            r0.f1352e = r11
            r0.f1353f = r12
            r0.f1354g = r13
            r0.f1355h = r15
            r0.f1356i = r7
            r0.f1357j = r8
            r0.f1358k = r9
            r0.l = r10
            android.widget.EditText r15 = r14.f55236d
            boolean r3 = r15 instanceof Gf.v
            if (r3 == 0) goto L9b
            Gf.v r15 = (Gf.v) r15
            android.content.res.ColorStateList r15 = r15.getDropDownBackgroundTintList()
            goto L9c
        L9b:
            r15 = 0
        L9c:
            android.content.Context r14 = r14.getContext()
            if (r15 != 0) goto Lc0
            android.graphics.Paint r15 = Bf.g.f1305Z
            java.lang.Class<Bf.g> r15 = Bf.g.class
            java.lang.String r15 = r15.getSimpleName()
            r3 = 2130968955(0x7f04017b, float:1.7546578E38)
            android.util.TypedValue r15 = p480xf.b.c(r3, r14, r15)
            int r3 = r15.resourceId
            if (r3 == 0) goto Lba
            int r15 = r14.getColor(r3)
            goto Lbc
        Lba:
            int r15 = r15.data
        Lbc:
            android.content.res.ColorStateList r15 = android.content.res.ColorStateList.valueOf(r15)
        Lc0:
            Bf.g r3 = new Bf.g
            r3.<init>()
            r3.k(r14)
            r3.m(r15)
            r3.l(r1)
            r3.setShapeAppearanceModel(r0)
            Bf.g$b r14 = r3.f1316a
            android.graphics.Rect r15 = r14.f1335g
            if (r15 != 0) goto Lde
            android.graphics.Rect r15 = new android.graphics.Rect
            r15.<init>()
            r14.f1335g = r15
        Lde:
            Bf.g$b r14 = r3.f1316a
            android.graphics.Rect r14 = r14.f1335g
            r15 = 0
            r14.set(r15, r2, r15, r2)
            r3.invalidateSelf()
            return r3
    }

    public final int g(int r2, boolean r3) {
            r1 = this;
            if (r3 != 0) goto L10
            java.lang.CharSequence r0 = r1.getPrefixText()
            if (r0 == 0) goto L10
            Gf.z r1 = r1.f55230b
            int r1 = r1.a()
        Le:
            int r1 = r1 + r2
            return r1
        L10:
            if (r3 == 0) goto L1f
            java.lang.CharSequence r3 = r1.getSuffixText()
            if (r3 == 0) goto L1f
            com.google.android.material.textfield.a r1 = r1.f55233c
            int r1 = r1.c()
            goto Le
        L1f:
            android.widget.EditText r1 = r1.f55236d
            int r1 = r1.getCompoundPaddingLeft()
            goto Le
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
            r2 = this;
            android.widget.EditText r0 = r2.f55236d
            if (r0 == 0) goto L13
            int r0 = r0.getBaseline()
            int r1 = r2.getPaddingTop()
            int r1 = r1 + r0
            int r2 = r2.c()
            int r2 = r2 + r1
            return r2
        L13:
            int r2 = super.getBaseline()
            return r2
    }

    public Bf.g getBoxBackground() {
            r2 = this;
            int r0 = r2.f55260t0
            r1 = 1
            if (r0 == r1) goto Lf
            r1 = 2
            if (r0 != r1) goto L9
            goto Lf
        L9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        Lf:
            Bf.g r2 = r2.f55251k0
            return r2
    }

    public int getBoxBackgroundColor() {
            r0 = this;
            int r0 = r0.f55268z0
            return r0
    }

    public int getBoxBackgroundMode() {
            r0 = this;
            int r0 = r0.f55260t0
            return r0
    }

    public int getBoxCollapsedPaddingTop() {
            r0 = this;
            int r0 = r0.f55261u0
            return r0
    }

    public float getBoxCornerRadiusBottomEnd() {
            r2 = this;
            boolean r0 = p365rf.A.d(r2)
            android.graphics.RectF r1 = r2.f55195C0
            if (r0 == 0) goto L11
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1355h
            float r2 = r2.a(r1)
            return r2
        L11:
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1354g
            float r2 = r2.a(r1)
            return r2
    }

    public float getBoxCornerRadiusBottomStart() {
            r2 = this;
            boolean r0 = p365rf.A.d(r2)
            android.graphics.RectF r1 = r2.f55195C0
            if (r0 == 0) goto L11
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1354g
            float r2 = r2.a(r1)
            return r2
        L11:
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1355h
            float r2 = r2.a(r1)
            return r2
    }

    public float getBoxCornerRadiusTopEnd() {
            r2 = this;
            boolean r0 = p365rf.A.d(r2)
            android.graphics.RectF r1 = r2.f55195C0
            if (r0 == 0) goto L11
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1352e
            float r2 = r2.a(r1)
            return r2
        L11:
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1353f
            float r2 = r2.a(r1)
            return r2
    }

    public float getBoxCornerRadiusTopStart() {
            r2 = this;
            boolean r0 = p365rf.A.d(r2)
            android.graphics.RectF r1 = r2.f55195C0
            if (r0 == 0) goto L11
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1353f
            float r2 = r2.a(r1)
            return r2
        L11:
            Bf.j r2 = r2.f55257q0
            Bf.c r2 = r2.f1352e
            float r2 = r2.a(r1)
            return r2
    }

    public int getBoxStrokeColor() {
            r0 = this;
            int r0 = r0.f55210O0
            return r0
    }

    public android.content.res.ColorStateList getBoxStrokeErrorColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55211P0
            return r0
    }

    public int getBoxStrokeWidth() {
            r0 = this;
            int r0 = r0.f55263w0
            return r0
    }

    public int getBoxStrokeWidthFocused() {
            r0 = this;
            int r0 = r0.f55265x0
            return r0
    }

    public int getCounterMaxLength() {
            r0 = this;
            int r0 = r0.f55264x
            return r0
    }

    public java.lang.CharSequence getCounterOverflowDescription() {
            r1 = this;
            boolean r0 = r1.l
            if (r0 == 0) goto L11
            boolean r0 = r1.f55266y
            if (r0 == 0) goto L11
            q.A r1 = r1.f55205L
            if (r1 == 0) goto L11
            java.lang.CharSequence r1 = r1.getContentDescription()
            return r1
        L11:
            r1 = 0
            return r1
    }

    public android.content.res.ColorStateList getCounterOverflowTextColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55240e0
            return r0
    }

    public android.content.res.ColorStateList getCounterTextColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55237d0
            return r0
    }

    public android.content.res.ColorStateList getCursorColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55242f0
            return r0
    }

    public android.content.res.ColorStateList getCursorErrorColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55244g0
            return r0
    }

    public android.content.res.ColorStateList getDefaultHintTextColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55204K0
            return r0
    }

    public android.widget.EditText getEditText() {
            r0 = this;
            android.widget.EditText r0 = r0.f55236d
            return r0
    }

    public java.lang.CharSequence getEndIconContentDescription() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            java.lang.CharSequence r0 = r0.getContentDescription()
            return r0
    }

    public android.graphics.drawable.Drawable getEndIconDrawable() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            return r0
    }

    public int getEndIconMinSize() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            int r0 = r0.f55297y
            return r0
    }

    public int getEndIconMode() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            int r0 = r0.f55294j
            return r0
    }

    public android.widget.ImageView.ScaleType getEndIconScaleType() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            android.widget.ImageView$ScaleType r0 = r0.f55277H
            return r0
    }

    public com.google.android.material.internal.CheckableImageButton getEndIconView() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            return r0
    }

    public java.lang.CharSequence getError() {
            r1 = this;
            Gf.t r1 = r1.f55250k
            boolean r0 = r1.f5466q
            if (r0 == 0) goto L9
            java.lang.CharSequence r1 = r1.f5465p
            return r1
        L9:
            r1 = 0
            return r1
    }

    public int getErrorAccessibilityLiveRegion() {
            r0 = this;
            Gf.t r0 = r0.f55250k
            int r0 = r0.f5469t
            return r0
    }

    public java.lang.CharSequence getErrorContentDescription() {
            r0 = this;
            Gf.t r0 = r0.f55250k
            java.lang.CharSequence r0 = r0.f5468s
            return r0
    }

    public int getErrorCurrentTextColors() {
            r0 = this;
            Gf.t r0 = r0.f55250k
            q.A r0 = r0.f5467r
            if (r0 == 0) goto Lb
            int r0 = r0.getCurrentTextColor()
            return r0
        Lb:
            r0 = -1
            return r0
    }

    public android.graphics.drawable.Drawable getErrorIconDrawable() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55288c
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            return r0
    }

    public java.lang.CharSequence getHelperText() {
            r1 = this;
            Gf.t r1 = r1.f55250k
            boolean r0 = r1.f5472x
            if (r0 == 0) goto L9
            java.lang.CharSequence r1 = r1.w
            return r1
        L9:
            r1 = 0
            return r1
    }

    public int getHelperTextCurrentTextColor() {
            r0 = this;
            Gf.t r0 = r0.f55250k
            q.A r0 = r0.f5473y
            if (r0 == 0) goto Lb
            int r0 = r0.getCurrentTextColor()
            return r0
        Lb:
            r0 = -1
            return r0
    }

    public java.lang.CharSequence getHint() {
            r1 = this;
            boolean r0 = r1.f55246h0
            if (r0 == 0) goto L7
            java.lang.CharSequence r1 = r1.f55247i0
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final float getHintCollapsedTextHeight() {
            r0 = this;
            rf.c r0 = r0.f55224X0
            float r0 = r0.e()
            return r0
    }

    public final int getHintCurrentCollapsedTextColor() {
            r1 = this;
            rf.c r1 = r1.f55224X0
            android.content.res.ColorStateList r0 = r1.f75016o
            int r1 = r1.f(r0)
            return r1
    }

    public android.content.res.ColorStateList getHintTextColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55206L0
            return r0
    }

    public com.google.android.material.textfield.TextInputLayout.e getLengthCounter() {
            r0 = this;
            com.google.android.material.textfield.TextInputLayout$e r0 = r0.f55200H
            return r0
    }

    public int getMaxEms() {
            r0 = this;
            int r0 = r0.f55243g
            return r0
    }

    public int getMaxWidth() {
            r0 = this;
            int r0 = r0.f55248j
            return r0
    }

    public int getMinEms() {
            r0 = this;
            int r0 = r0.f55241f
            return r0
    }

    public int getMinWidth() {
            r0 = this;
            int r0 = r0.f55245h
            return r0
    }

    @java.lang.Deprecated
    public java.lang.CharSequence getPasswordVisibilityToggleContentDescription() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            java.lang.CharSequence r0 = r0.getContentDescription()
            return r0
    }

    @java.lang.Deprecated
    public android.graphics.drawable.Drawable getPasswordVisibilityToggleDrawable() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            return r0
    }

    public java.lang.CharSequence getPlaceholderText() {
            r1 = this;
            boolean r0 = r1.f55218U
            if (r0 == 0) goto L7
            java.lang.CharSequence r1 = r1.f55216T
            return r1
        L7:
            r1 = 0
            return r1
    }

    public int getPlaceholderTextAppearance() {
            r0 = this;
            int r0 = r0.f55228a0
            return r0
    }

    public android.content.res.ColorStateList getPlaceholderTextColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55222W
            return r0
    }

    public java.lang.CharSequence getPrefixText() {
            r0 = this;
            Gf.z r0 = r0.f55230b
            java.lang.CharSequence r0 = r0.f5499c
            return r0
    }

    public android.content.res.ColorStateList getPrefixTextColor() {
            r0 = this;
            Gf.z r0 = r0.f55230b
            q.A r0 = r0.f5498b
            android.content.res.ColorStateList r0 = r0.getTextColors()
            return r0
    }

    public android.widget.TextView getPrefixTextView() {
            r0 = this;
            Gf.z r0 = r0.f55230b
            q.A r0 = r0.f5498b
            return r0
    }

    public Bf.j getShapeAppearanceModel() {
            r0 = this;
            Bf.j r0 = r0.f55257q0
            return r0
    }

    public java.lang.CharSequence getStartIconContentDescription() {
            r0 = this;
            Gf.z r0 = r0.f55230b
            com.google.android.material.internal.CheckableImageButton r0 = r0.f5500d
            java.lang.CharSequence r0 = r0.getContentDescription()
            return r0
    }

    public android.graphics.drawable.Drawable getStartIconDrawable() {
            r0 = this;
            Gf.z r0 = r0.f55230b
            com.google.android.material.internal.CheckableImageButton r0 = r0.f5500d
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            return r0
    }

    public int getStartIconMinSize() {
            r0 = this;
            Gf.z r0 = r0.f55230b
            int r0 = r0.f5503g
            return r0
    }

    public android.widget.ImageView.ScaleType getStartIconScaleType() {
            r0 = this;
            Gf.z r0 = r0.f55230b
            android.widget.ImageView$ScaleType r0 = r0.f5504h
            return r0
    }

    public java.lang.CharSequence getSuffixText() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            java.lang.CharSequence r0 = r0.f55279M
            return r0
    }

    public android.content.res.ColorStateList getSuffixTextColor() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            q.A r0 = r0.f55280Q
            android.content.res.ColorStateList r0 = r0.getTextColors()
            return r0
    }

    public android.widget.TextView getSuffixTextView() {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            q.A r0 = r0.f55280Q
            return r0
    }

    public android.graphics.Typeface getTypeface() {
            r0 = this;
            android.graphics.Typeface r0 = r0.f55196D0
            return r0
    }

    public final int h(int r2, boolean r3) {
            r1 = this;
            if (r3 != 0) goto L10
            java.lang.CharSequence r0 = r1.getSuffixText()
            if (r0 == 0) goto L10
            com.google.android.material.textfield.a r1 = r1.f55233c
            int r1 = r1.c()
        Le:
            int r2 = r2 - r1
            return r2
        L10:
            if (r3 == 0) goto L1f
            java.lang.CharSequence r3 = r1.getPrefixText()
            if (r3 == 0) goto L1f
            Gf.z r1 = r1.f55230b
            int r1 = r1.a()
            goto Le
        L1f:
            android.widget.EditText r1 = r1.f55236d
            int r1 = r1.getCompoundPaddingRight()
            goto Le
    }

    public final void i() {
            r8 = this;
            int r0 = r8.f55260t0
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L6e
            if (r0 == r2) goto L56
            if (r0 != r1) goto L43
            boolean r0 = r8.f55246h0
            if (r0 == 0) goto L35
            Bf.g r0 = r8.f55251k0
            boolean r0 = r0 instanceof Gf.i
            if (r0 != 0) goto L35
            Bf.j r0 = r8.f55257q0
            int r4 = Gf.i.f5420b0
            Gf.i$a r4 = new Gf.i$a
            if (r0 == 0) goto L1e
            goto L23
        L1e:
            Bf.j r0 = new Bf.j
            r0.<init>()
        L23:
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>()
            r4.<init>(r0, r5)
            Gf.i$b r0 = new Gf.i$b
            r0.<init>(r4)
            r0.f5421a0 = r4
            r8.f55251k0 = r0
            goto L3e
        L35:
            Bf.g r0 = new Bf.g
            Bf.j r4 = r8.f55257q0
            r0.<init>(r4)
            r8.f55251k0 = r0
        L3e:
            r8.f55255o0 = r3
            r8.f55256p0 = r3
            goto L74
        L43:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r8 = r8.f55260t0
            java.lang.String r2 = " is illegal; only @BoxBackgroundMode constants are supported."
            java.lang.String r8 = G8.m.b(r8, r2, r1)
            r0.<init>(r8)
            throw r0
        L56:
            Bf.g r0 = new Bf.g
            Bf.j r3 = r8.f55257q0
            r0.<init>(r3)
            r8.f55251k0 = r0
            Bf.g r0 = new Bf.g
            r0.<init>()
            r8.f55255o0 = r0
            Bf.g r0 = new Bf.g
            r0.<init>()
            r8.f55256p0 = r0
            goto L74
        L6e:
            r8.f55251k0 = r3
            r8.f55255o0 = r3
            r8.f55256p0 = r3
        L74:
            r8.s()
            r8.x()
            int r0 = r8.f55260t0
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 != r2) goto Lb7
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto La0
            android.content.res.Resources r0 = r8.getResources()
            r4 = 2131166179(0x7f0703e3, float:1.7946596E38)
            int r0 = r0.getDimensionPixelSize(r4)
            r8.f55261u0 = r0
            goto Lb7
        La0:
            android.content.Context r0 = r8.getContext()
            boolean r0 = p480xf.c.e(r0)
            if (r0 == 0) goto Lb7
            android.content.res.Resources r0 = r8.getResources()
            r4 = 2131166178(0x7f0703e2, float:1.7946594E38)
            int r0 = r0.getDimensionPixelSize(r4)
            r8.f55261u0 = r0
        Lb7:
            android.widget.EditText r0 = r8.f55236d
            if (r0 == 0) goto L12b
            int r0 = r8.f55260t0
            if (r0 == r2) goto Lc0
            goto L12b
        Lc0:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto Lfa
            android.widget.EditText r0 = r8.f55236d
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r0.getPaddingStart()
            android.content.res.Resources r4 = r8.getResources()
            r5 = 2131166177(0x7f0703e1, float:1.7946592E38)
            int r4 = r4.getDimensionPixelSize(r5)
            android.widget.EditText r5 = r8.f55236d
            int r5 = r5.getPaddingEnd()
            android.content.res.Resources r6 = r8.getResources()
            r7 = 2131166176(0x7f0703e0, float:1.794659E38)
            int r6 = r6.getDimensionPixelSize(r7)
            r0.setPaddingRelative(r3, r4, r5, r6)
            goto L12b
        Lfa:
            android.content.Context r0 = r8.getContext()
            boolean r0 = p480xf.c.e(r0)
            if (r0 == 0) goto L12b
            android.widget.EditText r0 = r8.f55236d
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r0.getPaddingStart()
            android.content.res.Resources r4 = r8.getResources()
            r5 = 2131166175(0x7f0703df, float:1.7946588E38)
            int r4 = r4.getDimensionPixelSize(r5)
            android.widget.EditText r5 = r8.f55236d
            int r5 = r5.getPaddingEnd()
            android.content.res.Resources r6 = r8.getResources()
            r7 = 2131166174(0x7f0703de, float:1.7946586E38)
            int r6 = r6.getDimensionPixelSize(r7)
            r0.setPaddingRelative(r3, r4, r5, r6)
        L12b:
            int r0 = r8.f55260t0
            if (r0 == 0) goto L132
            r8.t()
        L132:
            android.widget.EditText r0 = r8.f55236d
            boolean r3 = r0 instanceof android.widget.AutoCompleteTextView
            if (r3 != 0) goto L139
            goto L156
        L139:
            android.widget.AutoCompleteTextView r0 = (android.widget.AutoCompleteTextView) r0
            android.graphics.drawable.Drawable r3 = r0.getDropDownBackground()
            if (r3 != 0) goto L156
            int r3 = r8.f55260t0
            if (r3 != r1) goto L14d
            android.graphics.drawable.Drawable r8 = r8.getOrCreateOutlinedDropDownMenuBackground()
            r0.setDropDownBackgroundDrawable(r8)
            return
        L14d:
            if (r3 != r2) goto L156
            android.graphics.drawable.Drawable r8 = r8.getOrCreateFilledDropDownMenuBackground()
            r0.setDropDownBackgroundDrawable(r8)
        L156:
            return
    }

    public final void j() {
            r12 = this;
            boolean r0 = r12.e()
            if (r0 != 0) goto L8
            goto Lf0
        L8:
            android.widget.EditText r0 = r12.f55236d
            int r0 = r0.getWidth()
            android.widget.EditText r1 = r12.f55236d
            int r1 = r1.getGravity()
            rf.c r2 = r12.f55224X0
            java.lang.CharSequence r3 = r2.f74969G
            boolean r3 = r2.b(r3)
            r2.f74971I = r3
            r4 = 5
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = 8388613(0x800005, float:1.175495E-38)
            r7 = 1
            r8 = 17
            android.graphics.Rect r9 = r2.f75003h
            if (r1 == r8) goto L51
            r10 = r1 & 7
            if (r10 != r7) goto L30
            goto L51
        L30:
            r10 = r1 & r6
            if (r10 == r6) goto L46
            r10 = r1 & 5
            if (r10 != r4) goto L39
            goto L46
        L39:
            if (r3 == 0) goto L42
            int r3 = r9.right
            float r3 = (float) r3
            float r10 = r2.f75008j0
        L40:
            float r3 = r3 - r10
            goto L57
        L42:
            int r3 = r9.left
        L44:
            float r3 = (float) r3
            goto L57
        L46:
            if (r3 == 0) goto L4b
            int r3 = r9.left
            goto L44
        L4b:
            int r3 = r9.right
            float r3 = (float) r3
            float r10 = r2.f75008j0
            goto L40
        L51:
            float r3 = (float) r0
            float r3 = r3 / r5
            float r10 = r2.f75008j0
            float r10 = r10 / r5
            goto L40
        L57:
            int r10 = r9.left
            float r10 = (float) r10
            float r3 = java.lang.Math.max(r3, r10)
            android.graphics.RectF r10 = r12.f55195C0
            r10.left = r3
            int r11 = r9.top
            float r11 = (float) r11
            r10.top = r11
            if (r1 == r8) goto L8d
            r8 = r1 & 7
            if (r8 != r7) goto L6e
            goto L8d
        L6e:
            r0 = r1 & r6
            if (r0 == r6) goto L83
            r0 = r1 & 5
            if (r0 != r4) goto L77
            goto L83
        L77:
            boolean r0 = r2.f74971I
            if (r0 == 0) goto L7f
            int r0 = r9.right
        L7d:
            float r0 = (float) r0
            goto L93
        L7f:
            float r0 = r2.f75008j0
        L81:
            float r0 = r0 + r3
            goto L93
        L83:
            boolean r0 = r2.f74971I
            if (r0 == 0) goto L8a
            float r0 = r2.f75008j0
            goto L81
        L8a:
            int r0 = r9.right
            goto L7d
        L8d:
            float r0 = (float) r0
            float r0 = r0 / r5
            float r1 = r2.f75008j0
            float r1 = r1 / r5
            float r0 = r0 + r1
        L93:
            int r1 = r9.right
            float r1 = (float) r1
            float r0 = java.lang.Math.min(r0, r1)
            r10.right = r0
            int r0 = r9.top
            float r0 = (float) r0
            float r1 = r2.e()
            float r1 = r1 + r0
            r10.bottom = r1
            float r0 = r10.width()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lf0
            float r0 = r10.height()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb8
            goto Lf0
        Lb8:
            float r0 = r10.left
            int r1 = r12.f55259s0
            float r1 = (float) r1
            float r0 = r0 - r1
            r10.left = r0
            float r0 = r10.right
            float r0 = r0 + r1
            r10.right = r0
            int r0 = r12.getPaddingLeft()
            int r0 = -r0
            float r0 = (float) r0
            int r1 = r12.getPaddingTop()
            int r1 = -r1
            float r1 = (float) r1
            float r2 = r10.height()
            float r2 = r2 / r5
            float r1 = r1 - r2
            int r2 = r12.f55262v0
            float r2 = (float) r2
            float r1 = r1 + r2
            r10.offset(r0, r1)
            Bf.g r12 = r12.f55251k0
            Gf.i r12 = (Gf.i) r12
            r12.getClass()
            float r0 = r10.left
            float r1 = r10.top
            float r2 = r10.right
            float r3 = r10.bottom
            r12.v(r0, r1, r2, r3)
        Lf0:
            return
    }

    public final void l(p330q.A r2, int r3) {
            r1 = this;
            r2.setTextAppearance(r3)     // Catch: java.lang.Exception -> L10
            android.content.res.ColorStateList r3 = r2.getTextColors()     // Catch: java.lang.Exception -> L10
            int r3 = r3.getDefaultColor()     // Catch: java.lang.Exception -> L10
            r0 = -65281(0xffffffffffff00ff, float:NaN)
            if (r3 != r0) goto L24
        L10:
            r3 = 2132083441(0x7f1502f1, float:1.9807024E38)
            r2.setTextAppearance(r3)
            android.content.Context r1 = r1.getContext()
            r3 = 2131099829(0x7f0600b5, float:1.7812022E38)
            int r1 = r1.getColor(r3)
            r2.setTextColor(r1)
        L24:
            return
    }

    public final boolean m() {
            r2 = this;
            Gf.t r2 = r2.f55250k
            int r0 = r2.f5464o
            r1 = 1
            if (r0 != r1) goto L14
            q.A r0 = r2.f5467r
            if (r0 == 0) goto L14
            java.lang.CharSequence r2 = r2.f5465p
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L14
            return r1
        L14:
            r2 = 0
            return r2
    }

    public final void n(android.text.Editable r10) {
            r9 = this;
            com.google.android.material.textfield.TextInputLayout$e r0 = r9.f55200H
            F9.f r0 = (F9.f) r0
            r0.getClass()
            r0 = 0
            if (r10 == 0) goto Lf
            int r10 = r10.length()
            goto L10
        Lf:
            r10 = r0
        L10:
            boolean r1 = r9.f55266y
            int r2 = r9.f55264x
            r3 = -1
            r4 = 0
            if (r2 != r3) goto L2a
            q.A r2 = r9.f55205L
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r2.setText(r10)
            q.A r10 = r9.f55205L
            r10.setContentDescription(r4)
            r9.f55266y = r0
            goto La1
        L2a:
            r3 = 1
            if (r10 <= r2) goto L2f
            r2 = r3
            goto L30
        L2f:
            r2 = r0
        L30:
            r9.f55266y = r2
            android.content.Context r2 = r9.getContext()
            q.A r5 = r9.f55205L
            int r6 = r9.f55264x
            boolean r7 = r9.f55266y
            if (r7 == 0) goto L42
            r7 = 2132017901(0x7f1402ed, float:1.9674093E38)
            goto L45
        L42:
            r7 = 2132017900(0x7f1402ec, float:1.9674091E38)
        L45:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r8, r6}
            java.lang.String r2 = r2.getString(r7, r6)
            r5.setContentDescription(r2)
            boolean r2 = r9.f55266y
            if (r1 == r2) goto L5f
            r9.o()
        L5f:
            java.lang.String r2 = p430v2.a.f77185b
            java.util.Locale r2 = java.util.Locale.getDefault()
            int r2 = android.text.TextUtils.getLayoutDirectionFromLocale(r2)
            if (r2 != r3) goto L6e
            v2.a r2 = p430v2.a.f77188e
            goto L70
        L6e:
            v2.a r2 = p430v2.a.f77187d
        L70:
            q.A r3 = r9.f55205L
            android.content.Context r5 = r9.getContext()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            int r6 = r9.f55264x
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r6}
            r6 = 2132017902(0x7f1402ee, float:1.9674096E38)
            java.lang.String r10 = r5.getString(r6, r10)
            if (r10 != 0) goto L91
            r2.getClass()
            goto L9e
        L91:
            r2.getClass()
            v2.c$c r4 = p430v2.c.f77206a
            android.text.SpannableStringBuilder r10 = r2.c(r10)
            java.lang.String r4 = r10.toString()
        L9e:
            r3.setText(r4)
        La1:
            android.widget.EditText r10 = r9.f55236d
            if (r10 == 0) goto Lb2
            boolean r10 = r9.f55266y
            if (r1 == r10) goto Lb2
            r9.u(r0, r0)
            r9.x()
            r9.r()
        Lb2:
            return
    }

    public final void o() {
            r2 = this;
            q.A r0 = r2.f55205L
            if (r0 == 0) goto L2a
            boolean r1 = r2.f55266y
            if (r1 == 0) goto Lb
            int r1 = r2.f55207M
            goto Ld
        Lb:
            int r1 = r2.f55212Q
        Ld:
            r2.l(r0, r1)
            boolean r0 = r2.f55266y
            if (r0 != 0) goto L1d
            android.content.res.ColorStateList r0 = r2.f55237d0
            if (r0 == 0) goto L1d
            q.A r1 = r2.f55205L
            r1.setTextColor(r0)
        L1d:
            boolean r0 = r2.f55266y
            if (r0 == 0) goto L2a
            android.content.res.ColorStateList r0 = r2.f55240e0
            if (r0 == 0) goto L2a
            q.A r2 = r2.f55205L
            r2.setTextColor(r0)
        L2a:
            return
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            super.onConfigurationChanged(r1)
            rf.c r0 = r0.f55224X0
            r0.h(r1)
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r3 = this;
            com.google.android.material.textfield.a r0 = r3.f55233c
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            r1.removeOnGlobalLayoutListener(r3)
            r1 = 0
            r3.f55238d1 = r1
            android.widget.EditText r2 = r3.f55236d
            if (r2 != 0) goto L11
            goto L2d
        L11:
            int r0 = r0.getMeasuredHeight()
            Gf.z r2 = r3.f55230b
            int r2 = r2.getMeasuredHeight()
            int r0 = java.lang.Math.max(r0, r2)
            android.widget.EditText r2 = r3.f55236d
            int r2 = r2.getMeasuredHeight()
            if (r2 >= r0) goto L2d
            android.widget.EditText r1 = r3.f55236d
            r1.setMinimumHeight(r0)
            r1 = 1
        L2d:
            boolean r0 = r3.q()
            if (r1 != 0) goto L37
            if (r0 == 0) goto L36
            goto L37
        L36:
            return
        L37:
            android.widget.EditText r0 = r3.f55236d
            Gf.A r1 = new Gf.A
            r2 = 0
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
            r6 = this;
            super.onLayout(r7, r8, r9, r10, r11)
            android.widget.EditText r7 = r6.f55236d
            if (r7 == 0) goto L18b
            android.graphics.Rect r8 = r6.f55193A0
            p365rf.C6256d.a(r6, r7, r8)
            Bf.g r7 = r6.f55255o0
            if (r7 == 0) goto L1d
            int r9 = r8.bottom
            int r10 = r6.f55263w0
            int r10 = r9 - r10
            int r11 = r8.left
            int r0 = r8.right
            r7.setBounds(r11, r10, r0, r9)
        L1d:
            Bf.g r7 = r6.f55256p0
            if (r7 == 0) goto L2e
            int r9 = r8.bottom
            int r10 = r6.f55265x0
            int r10 = r9 - r10
            int r11 = r8.left
            int r0 = r8.right
            r7.setBounds(r11, r10, r0, r9)
        L2e:
            boolean r7 = r6.f55246h0
            if (r7 == 0) goto L18b
            android.widget.EditText r7 = r6.f55236d
            float r7 = r7.getTextSize()
            rf.c r9 = r6.f55224X0
            float r10 = r9.l
            int r10 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L46
            r9.l = r7
            r9.i(r11)
        L46:
            android.widget.EditText r7 = r6.f55236d
            int r7 = r7.getGravity()
            r10 = r7 & (-113(0xffffffffffffff8f, float:NaN))
            r10 = r10 | 48
            r9.l(r10)
            int r10 = r9.f75007j
            if (r10 == r7) goto L5c
            r9.f75007j = r7
            r9.i(r11)
        L5c:
            android.widget.EditText r7 = r6.f55236d
            if (r7 == 0) goto L185
            boolean r7 = p365rf.A.d(r6)
            int r10 = r8.bottom
            android.graphics.Rect r0 = r6.f55194B0
            r0.bottom = r10
            int r10 = r6.f55260t0
            r1 = 1
            if (r10 == r1) goto La9
            r2 = 2
            if (r10 == r2) goto L89
            int r10 = r8.left
            int r10 = r6.g(r10, r7)
            r0.left = r10
            int r10 = r6.getPaddingTop()
            r0.top = r10
            int r10 = r8.right
            int r7 = r6.h(r10, r7)
            r0.right = r7
            goto Lc0
        L89:
            int r7 = r8.left
            android.widget.EditText r10 = r6.f55236d
            int r10 = r10.getPaddingLeft()
            int r10 = r10 + r7
            r0.left = r10
            int r7 = r8.top
            int r10 = r6.c()
            int r7 = r7 - r10
            r0.top = r7
            int r7 = r8.right
            android.widget.EditText r10 = r6.f55236d
            int r10 = r10.getPaddingRight()
            int r7 = r7 - r10
            r0.right = r7
            goto Lc0
        La9:
            int r10 = r8.left
            int r10 = r6.g(r10, r7)
            r0.left = r10
            int r10 = r8.top
            int r2 = r6.f55261u0
            int r10 = r10 + r2
            r0.top = r10
            int r10 = r8.right
            int r7 = r6.h(r10, r7)
            r0.right = r7
        Lc0:
            int r7 = r0.left
            int r10 = r0.top
            int r2 = r0.right
            int r3 = r0.bottom
            android.graphics.Rect r4 = r9.f75003h
            int r5 = r4.left
            if (r5 != r7) goto Ldb
            int r5 = r4.top
            if (r5 != r10) goto Ldb
            int r5 = r4.right
            if (r5 != r2) goto Ldb
            int r5 = r4.bottom
            if (r5 != r3) goto Ldb
            goto Le0
        Ldb:
            r4.set(r7, r10, r2, r3)
            r9.f74981S = r1
        Le0:
            android.widget.EditText r7 = r6.f55236d
            if (r7 == 0) goto L17f
            android.text.TextPaint r7 = r9.f74983U
            float r10 = r9.l
            r7.setTextSize(r10)
            android.graphics.Typeface r10 = r9.f75029z
            r7.setTypeface(r10)
            float r10 = r9.f75002g0
            r7.setLetterSpacing(r10)
            float r7 = r7.ascent()
            float r7 = -r7
            int r10 = r8.left
            android.widget.EditText r2 = r6.f55236d
            int r2 = r2.getCompoundPaddingLeft()
            int r2 = r2 + r10
            r0.left = r2
            int r10 = r6.f55260t0
            if (r10 != r1) goto L11d
            android.widget.EditText r10 = r6.f55236d
            int r10 = r10.getMinLines()
            if (r10 > r1) goto L11d
            int r10 = r8.centerY()
            float r10 = (float) r10
            r2 = 1073741824(0x40000000, float:2.0)
            float r2 = r7 / r2
            float r10 = r10 - r2
            int r10 = (int) r10
            goto L126
        L11d:
            int r10 = r8.top
            android.widget.EditText r2 = r6.f55236d
            int r2 = r2.getCompoundPaddingTop()
            int r10 = r10 + r2
        L126:
            r0.top = r10
            int r10 = r8.right
            android.widget.EditText r2 = r6.f55236d
            int r2 = r2.getCompoundPaddingRight()
            int r10 = r10 - r2
            r0.right = r10
            int r10 = r6.f55260t0
            if (r10 != r1) goto L145
            android.widget.EditText r10 = r6.f55236d
            int r10 = r10.getMinLines()
            if (r10 > r1) goto L145
            int r8 = r0.top
            float r8 = (float) r8
            float r8 = r8 + r7
            int r7 = (int) r8
            goto L14e
        L145:
            int r7 = r8.bottom
            android.widget.EditText r8 = r6.f55236d
            int r8 = r8.getCompoundPaddingBottom()
            int r7 = r7 - r8
        L14e:
            r0.bottom = r7
            int r8 = r0.left
            int r10 = r0.top
            int r0 = r0.right
            android.graphics.Rect r2 = r9.f75001g
            int r3 = r2.left
            if (r3 != r8) goto L169
            int r3 = r2.top
            if (r3 != r10) goto L169
            int r3 = r2.right
            if (r3 != r0) goto L169
            int r3 = r2.bottom
            if (r3 != r7) goto L169
            goto L16e
        L169:
            r2.set(r8, r10, r0, r7)
            r9.f74981S = r1
        L16e:
            r9.i(r11)
            boolean r7 = r6.e()
            if (r7 == 0) goto L18b
            boolean r7 = r6.f55223W0
            if (r7 != 0) goto L18b
            r6.j()
            return
        L17f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L185:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L18b:
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            super.onMeasure(r4, r5)
            boolean r4 = r3.f55238d1
            com.google.android.material.textfield.a r5 = r3.f55233c
            if (r4 != 0) goto L13
            android.view.ViewTreeObserver r4 = r5.getViewTreeObserver()
            r4.addOnGlobalLayoutListener(r3)
            r4 = 1
            r3.f55238d1 = r4
        L13:
            q.A r4 = r3.f55220V
            if (r4 == 0) goto L41
            android.widget.EditText r4 = r3.f55236d
            if (r4 == 0) goto L41
            int r4 = r4.getGravity()
            q.A r0 = r3.f55220V
            r0.setGravity(r4)
            q.A r4 = r3.f55220V
            android.widget.EditText r0 = r3.f55236d
            int r0 = r0.getCompoundPaddingLeft()
            android.widget.EditText r1 = r3.f55236d
            int r1 = r1.getCompoundPaddingTop()
            android.widget.EditText r2 = r3.f55236d
            int r2 = r2.getCompoundPaddingRight()
            android.widget.EditText r3 = r3.f55236d
            int r3 = r3.getCompoundPaddingBottom()
            r4.setPadding(r0, r1, r2, r3)
        L41:
            r5.m()
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.textfield.TextInputLayout.h
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            com.google.android.material.textfield.TextInputLayout$h r2 = (com.google.android.material.textfield.TextInputLayout.h) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            java.lang.CharSequence r0 = r2.f55275c
            r1.setError(r0)
            boolean r2 = r2.f55276d
            if (r2 == 0) goto L20
            com.google.android.material.textfield.TextInputLayout$b r2 = new com.google.android.material.textfield.TextInputLayout$b
            r2.<init>(r1)
            r1.post(r2)
        L20:
            r1.requestLayout()
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int r14) {
            r13 = this;
            super.onRtlPropertiesChanged(r14)
            r0 = 1
            if (r14 != r0) goto L7
            goto L8
        L7:
            r0 = 0
        L8:
            boolean r14 = r13.f55258r0
            if (r0 == r14) goto La2
            Bf.j r14 = r13.f55257q0
            Bf.c r14 = r14.f1352e
            android.graphics.RectF r1 = r13.f55195C0
            float r14 = r14.a(r1)
            Bf.j r2 = r13.f55257q0
            Bf.c r2 = r2.f1353f
            float r2 = r2.a(r1)
            Bf.j r3 = r13.f55257q0
            Bf.c r3 = r3.f1355h
            float r3 = r3.a(r1)
            Bf.j r4 = r13.f55257q0
            Bf.c r4 = r4.f1354g
            float r1 = r4.a(r1)
            Bf.j r4 = r13.f55257q0
            Bf.d r5 = r4.f1348a
            Bf.d r6 = r4.f1349b
            Bf.d r7 = r4.f1351d
            Bf.d r4 = r4.f1350c
            Bf.i r8 = new Bf.i
            r8.<init>()
            Bf.i r8 = new Bf.i
            r8.<init>()
            Bf.i r8 = new Bf.i
            r8.<init>()
            Bf.i r8 = new Bf.i
            r8.<init>()
            Bf.f r8 = new Bf.f
            r8.<init>()
            Bf.f r9 = new Bf.f
            r9.<init>()
            Bf.f r10 = new Bf.f
            r10.<init>()
            Bf.f r11 = new Bf.f
            r11.<init>()
            Bf.j.a.b(r6)
            Bf.j.a.b(r5)
            Bf.j.a.b(r4)
            Bf.j.a.b(r7)
            Bf.a r12 = new Bf.a
            r12.<init>(r2)
            Bf.a r2 = new Bf.a
            r2.<init>(r14)
            Bf.a r14 = new Bf.a
            r14.<init>(r1)
            Bf.a r1 = new Bf.a
            r1.<init>(r3)
            Bf.j r3 = new Bf.j
            r3.<init>()
            r3.f1348a = r6
            r3.f1349b = r5
            r3.f1350c = r7
            r3.f1351d = r4
            r3.f1352e = r12
            r3.f1353f = r2
            r3.f1354g = r1
            r3.f1355h = r14
            r3.f1356i = r8
            r3.f1357j = r9
            r3.f1358k = r10
            r3.l = r11
            r13.f55258r0 = r0
            r13.setShapeAppearanceModel(r3)
        La2:
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            com.google.android.material.textfield.TextInputLayout$h r1 = new com.google.android.material.textfield.TextInputLayout$h
            r1.<init>(r0)
            boolean r0 = r2.m()
            if (r0 == 0) goto L15
            java.lang.CharSequence r0 = r2.getError()
            r1.f55275c = r0
        L15:
            com.google.android.material.textfield.a r2 = r2.f55233c
            int r0 = r2.f55294j
            if (r0 == 0) goto L23
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55292g
            boolean r2 = r2.f54887d
            if (r2 == 0) goto L23
            r2 = 1
            goto L24
        L23:
            r2 = 0
        L24:
            r1.f55276d = r2
            return r1
    }

    public final void p() {
            r3 = this;
            android.content.res.ColorStateList r0 = r3.f55242f0
            if (r0 == 0) goto L5
            goto L26
        L5:
            android.content.Context r0 = r3.getContext()
            r1 = 2130968913(0x7f040151, float:1.7546493E38)
            android.util.TypedValue r1 = p480xf.b.a(r0, r1)
            if (r1 != 0) goto L13
            goto L25
        L13:
            int r2 = r1.resourceId
            if (r2 == 0) goto L1c
            android.content.res.ColorStateList r0 = p235l2.a.b(r0, r2)
            goto L26
        L1c:
            int r0 = r1.data
            if (r0 == 0) goto L25
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            goto L26
        L25:
            r0 = 0
        L26:
            android.widget.EditText r1 = r3.f55236d
            if (r1 == 0) goto L51
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            if (r1 != 0) goto L31
            goto L51
        L31:
            android.widget.EditText r1 = r3.f55236d
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r3.m()
            if (r2 != 0) goto L49
            q.A r2 = r3.f55205L
            if (r2 == 0) goto L4e
            boolean r2 = r3.f55266y
            if (r2 == 0) goto L4e
        L49:
            android.content.res.ColorStateList r3 = r3.f55244g0
            if (r3 == 0) goto L4e
            r0 = r3
        L4e:
            r1.setTintList(r0)
        L51:
            return
    }

    public final boolean q() {
            r10 = this;
            android.widget.EditText r0 = r10.f55236d
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            android.graphics.drawable.Drawable r0 = r10.getStartIconDrawable()
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 1
            if (r0 != 0) goto L20
            java.lang.CharSequence r0 = r10.getPrefixText()
            if (r0 == 0) goto L5f
            android.widget.TextView r0 = r10.getPrefixTextView()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L5f
        L20:
            Gf.z r0 = r10.f55230b
            int r6 = r0.getMeasuredWidth()
            if (r6 <= 0) goto L5f
            int r0 = r0.getMeasuredWidth()
            android.widget.EditText r6 = r10.f55236d
            int r6 = r6.getPaddingLeft()
            int r0 = r0 - r6
            android.graphics.drawable.ColorDrawable r6 = r10.f55197E0
            if (r6 == 0) goto L3b
            int r6 = r10.f55198F0
            if (r6 == r0) goto L47
        L3b:
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.f55197E0 = r6
            r10.f55198F0 = r0
            r6.setBounds(r1, r1, r0, r5)
        L47:
            android.widget.EditText r0 = r10.f55236d
            android.graphics.drawable.Drawable[] r0 = r0.getCompoundDrawablesRelative()
            r6 = r0[r1]
            android.graphics.drawable.ColorDrawable r7 = r10.f55197E0
            if (r6 == r7) goto L78
            android.widget.EditText r6 = r10.f55236d
            r8 = r0[r5]
            r9 = r0[r3]
            r0 = r0[r4]
            r6.setCompoundDrawablesRelative(r7, r8, r9, r0)
            goto L76
        L5f:
            android.graphics.drawable.ColorDrawable r0 = r10.f55197E0
            if (r0 == 0) goto L78
            android.widget.EditText r0 = r10.f55236d
            android.graphics.drawable.Drawable[] r0 = r0.getCompoundDrawablesRelative()
            android.widget.EditText r6 = r10.f55236d
            r7 = r0[r5]
            r8 = r0[r3]
            r0 = r0[r4]
            r6.setCompoundDrawablesRelative(r2, r7, r8, r0)
            r10.f55197E0 = r2
        L76:
            r0 = r5
            goto L79
        L78:
            r0 = r1
        L79:
            com.google.android.material.textfield.a r6 = r10.f55233c
            boolean r7 = r6.e()
            if (r7 != 0) goto L8f
            int r7 = r6.f55294j
            if (r7 == 0) goto L8b
            boolean r7 = r6.d()
            if (r7 != 0) goto L8f
        L8b:
            java.lang.CharSequence r7 = r6.f55279M
            if (r7 == 0) goto L10d
        L8f:
            int r7 = r6.getMeasuredWidth()
            if (r7 <= 0) goto L10d
            q.A r7 = r6.f55280Q
            int r7 = r7.getMeasuredWidth()
            android.widget.EditText r8 = r10.f55236d
            int r8 = r8.getPaddingRight()
            int r7 = r7 - r8
            boolean r8 = r6.e()
            if (r8 == 0) goto Lab
            com.google.android.material.internal.CheckableImageButton r2 = r6.f55288c
            goto Lb7
        Lab:
            int r8 = r6.f55294j
            if (r8 == 0) goto Lb7
            boolean r8 = r6.d()
            if (r8 == 0) goto Lb7
            com.google.android.material.internal.CheckableImageButton r2 = r6.f55292g
        Lb7:
            if (r2 == 0) goto Lca
            int r6 = r2.getMeasuredWidth()
            int r6 = r6 + r7
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.getMarginStart()
            int r7 = r2 + r6
        Lca:
            android.widget.EditText r2 = r10.f55236d
            android.graphics.drawable.Drawable[] r2 = r2.getCompoundDrawablesRelative()
            android.graphics.drawable.ColorDrawable r6 = r10.f55201H0
            if (r6 == 0) goto Leb
            int r8 = r10.f55202I0
            if (r8 == r7) goto Leb
            r10.f55202I0 = r7
            r6.setBounds(r1, r1, r7, r5)
            android.widget.EditText r0 = r10.f55236d
            r1 = r2[r1]
            r3 = r2[r5]
            android.graphics.drawable.ColorDrawable r10 = r10.f55201H0
            r2 = r2[r4]
            r0.setCompoundDrawablesRelative(r1, r3, r10, r2)
            return r5
        Leb:
            if (r6 != 0) goto Lf9
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.f55201H0 = r6
            r10.f55202I0 = r7
            r6.setBounds(r1, r1, r7, r5)
        Lf9:
            r3 = r2[r3]
            android.graphics.drawable.ColorDrawable r6 = r10.f55201H0
            if (r3 == r6) goto L12f
            r10.f55203J0 = r3
            android.widget.EditText r10 = r10.f55236d
            r0 = r2[r1]
            r1 = r2[r5]
            r2 = r2[r4]
            r10.setCompoundDrawablesRelative(r0, r1, r6, r2)
            return r5
        L10d:
            android.graphics.drawable.ColorDrawable r6 = r10.f55201H0
            if (r6 == 0) goto L12f
            android.widget.EditText r6 = r10.f55236d
            android.graphics.drawable.Drawable[] r6 = r6.getCompoundDrawablesRelative()
            r3 = r6[r3]
            android.graphics.drawable.ColorDrawable r7 = r10.f55201H0
            if (r3 != r7) goto L12b
            android.widget.EditText r0 = r10.f55236d
            r1 = r6[r1]
            r3 = r6[r5]
            android.graphics.drawable.Drawable r7 = r10.f55203J0
            r4 = r6[r4]
            r0.setCompoundDrawablesRelative(r1, r3, r7, r4)
            goto L12c
        L12b:
            r5 = r0
        L12c:
            r10.f55201H0 = r2
            return r5
        L12f:
            return r0
    }

    public final void r() {
            r2 = this;
            android.widget.EditText r0 = r2.f55236d
            if (r0 == 0) goto L48
            int r1 = r2.f55260t0
            if (r1 == 0) goto L9
            goto L48
        L9:
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            if (r0 != 0) goto L10
            goto L48
        L10:
            int[] r1 = p330q.F.f68671a
            android.graphics.drawable.Drawable r0 = r0.mutate()
            boolean r1 = r2.m()
            if (r1 == 0) goto L2a
            int r2 = r2.getErrorCurrentTextColors()
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuffColorFilter r2 = p330q.C5731j.c(r2, r1)
            r0.setColorFilter(r2)
            return
        L2a:
            boolean r1 = r2.f55266y
            if (r1 == 0) goto L40
            q.A r1 = r2.f55205L
            if (r1 == 0) goto L40
            int r2 = r1.getCurrentTextColor()
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuffColorFilter r2 = p330q.C5731j.c(r2, r1)
            r0.setColorFilter(r2)
            return
        L40:
            r0.clearColorFilter()
            android.widget.EditText r2 = r2.f55236d
            r2.refreshDrawableState()
        L48:
            return
    }

    public final void s() {
            r3 = this;
            android.widget.EditText r0 = r3.f55236d
            if (r0 == 0) goto L25
            Bf.g r1 = r3.f55251k0
            if (r1 == 0) goto L25
            boolean r1 = r3.f55254n0
            if (r1 != 0) goto L12
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            if (r0 != 0) goto L25
        L12:
            int r0 = r3.f55260t0
            if (r0 != 0) goto L17
            goto L25
        L17:
            android.graphics.drawable.Drawable r0 = r3.getEditTextBoxBackground()
            android.widget.EditText r1 = r3.f55236d
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r1.setBackground(r0)
            r0 = 1
            r3.f55254n0 = r0
        L25:
            return
    }

    public void setBoxBackgroundColor(int r2) {
            r1 = this;
            int r0 = r1.f55268z0
            if (r0 == r2) goto Lf
            r1.f55268z0 = r2
            r1.f55213Q0 = r2
            r1.f55215S0 = r2
            r1.f55217T0 = r2
            r1.b()
        Lf:
            return
    }

    public void setBoxBackgroundColorResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            int r2 = r0.getColor(r2)
            r1.setBoxBackgroundColor(r2)
            return
    }

    public void setBoxBackgroundColorStateList(android.content.res.ColorStateList r4) {
            r3 = this;
            int r0 = r4.getDefaultColor()
            r3.f55213Q0 = r0
            r3.f55268z0 = r0
            r0 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r0 = new int[]{r0}
            r1 = -1
            int r0 = r4.getColorForState(r0, r1)
            r3.f55214R0 = r0
            r0 = 16842908(0x101009c, float:2.3693995E-38)
            r2 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r0, r2}
            int r0 = r4.getColorForState(r0, r1)
            r3.f55215S0 = r0
            r0 = 16843623(0x1010367, float:2.3696E-38)
            int[] r0 = new int[]{r0, r2}
            int r4 = r4.getColorForState(r0, r1)
            r3.f55217T0 = r4
            r3.b()
            return
    }

    public void setBoxBackgroundMode(int r2) {
            r1 = this;
            int r0 = r1.f55260t0
            if (r2 != r0) goto L5
            goto Le
        L5:
            r1.f55260t0 = r2
            android.widget.EditText r2 = r1.f55236d
            if (r2 == 0) goto Le
            r1.i()
        Le:
            return
    }

    public void setBoxCollapsedPaddingTop(int r1) {
            r0 = this;
            r0.f55261u0 = r1
            return
    }

    public void setBoxCornerFamily(int r4) {
            r3 = this;
            Bf.j r0 = r3.f55257q0
            Bf.j$a r0 = r0.g()
            Bf.j r1 = r3.f55257q0
            Bf.c r1 = r1.f1352e
            Bf.d r2 = N5.b0.c(r4)
            r0.f1359a = r2
            Bf.j.a.b(r2)
            r0.f1363e = r1
            Bf.j r1 = r3.f55257q0
            Bf.c r1 = r1.f1353f
            Bf.d r2 = N5.b0.c(r4)
            r0.f1360b = r2
            Bf.j.a.b(r2)
            r0.f1364f = r1
            Bf.j r1 = r3.f55257q0
            Bf.c r1 = r1.f1355h
            Bf.d r2 = N5.b0.c(r4)
            r0.f1362d = r2
            Bf.j.a.b(r2)
            r0.f1366h = r1
            Bf.j r1 = r3.f55257q0
            Bf.c r1 = r1.f1354g
            Bf.d r4 = N5.b0.c(r4)
            r0.f1361c = r4
            Bf.j.a.b(r4)
            r0.f1365g = r1
            Bf.j r4 = r0.a()
            r3.f55257q0 = r4
            r3.b()
            return
    }

    public void setBoxStrokeColor(int r2) {
            r1 = this;
            int r0 = r1.f55210O0
            if (r0 == r2) goto L9
            r1.f55210O0 = r2
            r1.x()
        L9:
            return
    }

    public void setBoxStrokeColorStateList(android.content.res.ColorStateList r4) {
            r3 = this;
            boolean r0 = r4.isStateful()
            if (r0 == 0) goto L38
            int r0 = r4.getDefaultColor()
            r3.f55208M0 = r0
            r0 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r0 = new int[]{r0}
            r1 = -1
            int r0 = r4.getColorForState(r0, r1)
            r3.f55219U0 = r0
            r0 = 16843623(0x1010367, float:2.3696E-38)
            r2 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r0, r2}
            int r0 = r4.getColorForState(r0, r1)
            r3.f55209N0 = r0
            r0 = 16842908(0x101009c, float:2.3693995E-38)
            int[] r0 = new int[]{r0, r2}
            int r4 = r4.getColorForState(r0, r1)
            r3.f55210O0 = r4
            goto L46
        L38:
            int r0 = r3.f55210O0
            int r1 = r4.getDefaultColor()
            if (r0 == r1) goto L46
            int r4 = r4.getDefaultColor()
            r3.f55210O0 = r4
        L46:
            r3.x()
            return
    }

    public void setBoxStrokeErrorColor(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f55211P0
            if (r0 == r2) goto L9
            r1.f55211P0 = r2
            r1.x()
        L9:
            return
    }

    public void setBoxStrokeWidth(int r1) {
            r0 = this;
            r0.f55263w0 = r1
            r0.x()
            return
    }

    public void setBoxStrokeWidthFocused(int r1) {
            r0 = this;
            r0.f55265x0 = r1
            r0.x()
            return
    }

    public void setBoxStrokeWidthFocusedResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            r1.setBoxStrokeWidthFocused(r2)
            return
    }

    public void setBoxStrokeWidthResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            r1.setBoxStrokeWidth(r2)
            return
    }

    public void setCounterEnabled(boolean r6) {
            r5 = this;
            boolean r0 = r5.l
            if (r0 == r6) goto L62
            r0 = 0
            r1 = 2
            Gf.t r2 = r5.f55250k
            if (r6 == 0) goto L59
            q.A r3 = new q.A
            android.content.Context r4 = r5.getContext()
            r3.<init>(r4)
            r5.f55205L = r3
            r4 = 2131364553(0x7f0a0ac9, float:1.8348946E38)
            r3.setId(r4)
            android.graphics.Typeface r3 = r5.f55196D0
            if (r3 == 0) goto L24
            q.A r4 = r5.f55205L
            r4.setTypeface(r3)
        L24:
            q.A r3 = r5.f55205L
            r4 = 1
            r3.setMaxLines(r4)
            q.A r3 = r5.f55205L
            r2.a(r3, r1)
            q.A r1 = r5.f55205L
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            android.content.res.Resources r2 = r5.getResources()
            r3 = 2131166422(0x7f0704d6, float:1.7947089E38)
            int r2 = r2.getDimensionPixelOffset(r3)
            r1.setMarginStart(r2)
            r5.o()
            q.A r1 = r5.f55205L
            if (r1 == 0) goto L60
            android.widget.EditText r1 = r5.f55236d
            if (r1 != 0) goto L51
            goto L55
        L51:
            android.text.Editable r0 = r1.getText()
        L55:
            r5.n(r0)
            goto L60
        L59:
            q.A r3 = r5.f55205L
            r2.g(r3, r1)
            r5.f55205L = r0
        L60:
            r5.l = r6
        L62:
            return
    }

    public void setCounterMaxLength(int r2) {
            r1 = this;
            int r0 = r1.f55264x
            if (r0 == r2) goto L21
            if (r2 <= 0) goto L9
            r1.f55264x = r2
            goto Lc
        L9:
            r2 = -1
            r1.f55264x = r2
        Lc:
            boolean r2 = r1.l
            if (r2 == 0) goto L21
            q.A r2 = r1.f55205L
            if (r2 == 0) goto L21
            android.widget.EditText r2 = r1.f55236d
            if (r2 != 0) goto L1a
            r2 = 0
            goto L1e
        L1a:
            android.text.Editable r2 = r2.getText()
        L1e:
            r1.n(r2)
        L21:
            return
    }

    public void setCounterOverflowTextAppearance(int r2) {
            r1 = this;
            int r0 = r1.f55207M
            if (r0 == r2) goto L9
            r1.f55207M = r2
            r1.o()
        L9:
            return
    }

    public void setCounterOverflowTextColor(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f55240e0
            if (r0 == r2) goto L9
            r1.f55240e0 = r2
            r1.o()
        L9:
            return
    }

    public void setCounterTextAppearance(int r2) {
            r1 = this;
            int r0 = r1.f55212Q
            if (r0 == r2) goto L9
            r1.f55212Q = r2
            r1.o()
        L9:
            return
    }

    public void setCounterTextColor(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f55237d0
            if (r0 == r2) goto L9
            r1.f55237d0 = r2
            r1.o()
        L9:
            return
    }

    public void setCursorColor(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f55242f0
            if (r0 == r2) goto L9
            r1.f55242f0 = r2
            r1.p()
        L9:
            return
    }

    public void setCursorErrorColor(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f55244g0
            if (r0 == r2) goto L19
            r1.f55244g0 = r2
            boolean r2 = r1.m()
            if (r2 != 0) goto L16
            q.A r2 = r1.f55205L
            if (r2 == 0) goto L15
            boolean r2 = r1.f55266y
            if (r2 == 0) goto L15
            goto L16
        L15:
            return
        L16:
            r1.p()
        L19:
            return
    }

    public void setDefaultHintTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f55204K0 = r1
            r0.f55206L0 = r1
            android.widget.EditText r1 = r0.f55236d
            if (r1 == 0) goto Lc
            r1 = 0
            r0.u(r1, r1)
        Lc:
            return
    }

    @Override // android.view.View
    public void setEnabled(boolean r1) {
            r0 = this;
            k(r0, r1)
            super.setEnabled(r1)
            return
    }

    public void setEndIconActivated(boolean r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            r0.setActivated(r1)
            return
    }

    public void setEndIconCheckable(boolean r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            r0.setCheckable(r1)
            return
    }

    public void setEndIconContentDescription(int r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            if (r2 == 0) goto Ld
            android.content.res.Resources r0 = r1.getResources()
            java.lang.CharSequence r2 = r0.getText(r2)
            goto Le
        Ld:
            r2 = 0
        Le:
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55292g
            java.lang.CharSequence r0 = r1.getContentDescription()
            if (r0 == r2) goto L19
            r1.setContentDescription(r2)
        L19:
            return
    }

    public void setEndIconContentDescription(java.lang.CharSequence r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55292g
            java.lang.CharSequence r0 = r1.getContentDescription()
            if (r0 == r2) goto Ld
            r1.setContentDescription(r2)
        Ld:
            return
    }

    public void setEndIconDrawable(int r4) {
            r3 = this;
            com.google.android.material.textfield.a r3 = r3.f55233c
            if (r4 == 0) goto Ld
            android.content.Context r0 = r3.getContext()
            android.graphics.drawable.Drawable r4 = Bj.a.f(r0, r4)
            goto Le
        Ld:
            r4 = 0
        Le:
            com.google.android.material.internal.CheckableImageButton r0 = r3.f55292g
            r0.setImageDrawable(r4)
            if (r4 == 0) goto L23
            android.content.res.ColorStateList r4 = r3.l
            android.graphics.PorterDuff$Mode r1 = r3.f55296x
            com.google.android.material.textfield.TextInputLayout r2 = r3.f55285a
            Gf.s.a(r2, r0, r4, r1)
            android.content.res.ColorStateList r3 = r3.l
            Gf.s.c(r2, r0, r3)
        L23:
            return
    }

    public void setEndIconDrawable(android.graphics.drawable.Drawable r4) {
            r3 = this;
            com.google.android.material.textfield.a r3 = r3.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r3.f55292g
            r0.setImageDrawable(r4)
            if (r4 == 0) goto L17
            android.content.res.ColorStateList r4 = r3.l
            android.graphics.PorterDuff$Mode r1 = r3.f55296x
            com.google.android.material.textfield.TextInputLayout r2 = r3.f55285a
            Gf.s.a(r2, r0, r4, r1)
            android.content.res.ColorStateList r3 = r3.l
            Gf.s.c(r2, r0, r3)
        L17:
            return
    }

    public void setEndIconMinSize(int r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            if (r2 < 0) goto L1b
            int r0 = r1.f55297y
            if (r2 == r0) goto L1a
            r1.f55297y = r2
            com.google.android.material.internal.CheckableImageButton r0 = r1.f55292g
            r0.setMinimumWidth(r2)
            r0.setMinimumHeight(r2)
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55288c
            r1.setMinimumWidth(r2)
            r1.setMinimumHeight(r2)
        L1a:
            return
        L1b:
            r1.getClass()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "endIconSize cannot be less than 0"
            r1.<init>(r2)
            throw r1
    }

    public void setEndIconMode(int r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            r0.g(r1)
            return
    }

    public void setEndIconOnClickListener(android.view.View.OnClickListener r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            android.view.View$OnLongClickListener r0 = r1.f55278L
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55292g
            r1.setOnClickListener(r2)
            Gf.s.d(r1, r0)
            return
    }

    public void setEndIconOnLongClickListener(android.view.View.OnLongClickListener r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            r0.f55278L = r1
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            r0.setOnLongClickListener(r1)
            Gf.s.d(r0, r1)
            return
    }

    public void setEndIconScaleType(android.widget.ImageView.ScaleType r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            r1.f55277H = r2
            com.google.android.material.internal.CheckableImageButton r0 = r1.f55292g
            r0.setScaleType(r2)
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55288c
            r1.setScaleType(r2)
            return
    }

    public void setEndIconTintList(android.content.res.ColorStateList r3) {
            r2 = this;
            com.google.android.material.textfield.a r2 = r2.f55233c
            android.content.res.ColorStateList r0 = r2.l
            if (r0 == r3) goto L11
            r2.l = r3
            android.graphics.PorterDuff$Mode r0 = r2.f55296x
            com.google.android.material.textfield.TextInputLayout r1 = r2.f55285a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55292g
            Gf.s.a(r1, r2, r3, r0)
        L11:
            return
    }

    public void setEndIconTintMode(android.graphics.PorterDuff.Mode r3) {
            r2 = this;
            com.google.android.material.textfield.a r2 = r2.f55233c
            android.graphics.PorterDuff$Mode r0 = r2.f55296x
            if (r0 == r3) goto L11
            r2.f55296x = r3
            android.content.res.ColorStateList r0 = r2.l
            com.google.android.material.textfield.TextInputLayout r1 = r2.f55285a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55292g
            Gf.s.a(r1, r2, r0, r3)
        L11:
            return
    }

    public void setEndIconVisible(boolean r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            r0.h(r1)
            return
    }

    public void setError(java.lang.CharSequence r4) {
            r3 = this;
            Gf.t r0 = r3.f55250k
            boolean r1 = r0.f5466q
            r2 = 1
            if (r1 != 0) goto L11
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 == 0) goto Le
            return
        Le:
            r3.setErrorEnabled(r2)
        L11:
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 != 0) goto L33
            r0.c()
            r0.f5465p = r4
            q.A r3 = r0.f5467r
            r3.setText(r4)
            int r3 = r0.f5463n
            if (r3 == r2) goto L27
            r0.f5464o = r2
        L27:
            int r1 = r0.f5464o
            q.A r2 = r0.f5467r
            boolean r4 = r0.h(r2, r4)
            r0.i(r3, r1, r4)
            return
        L33:
            r0.f()
            return
    }

    public void setErrorAccessibilityLiveRegion(int r2) {
            r1 = this;
            Gf.t r1 = r1.f55250k
            r1.f5469t = r2
            q.A r1 = r1.f5467r
            if (r1 == 0) goto Ld
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r1.setAccessibilityLiveRegion(r2)
        Ld:
            return
    }

    public void setErrorContentDescription(java.lang.CharSequence r1) {
            r0 = this;
            Gf.t r0 = r0.f55250k
            r0.f5468s = r1
            q.A r0 = r0.f5467r
            if (r0 == 0) goto Lb
            r0.setContentDescription(r1)
        Lb:
            return
    }

    public void setErrorEnabled(boolean r5) {
            r4 = this;
            Gf.t r4 = r4.f55250k
            boolean r0 = r4.f5466q
            if (r0 != r5) goto L7
            return
        L7:
            r4.c()
            com.google.android.material.textfield.TextInputLayout r0 = r4.f5458h
            r1 = 0
            if (r5 == 0) goto L69
            q.A r2 = new q.A
            android.content.Context r3 = r4.f5457g
            r2.<init>(r3)
            r4.f5467r = r2
            r3 = 2131364554(0x7f0a0aca, float:1.8348948E38)
            r2.setId(r3)
            q.A r2 = r4.f5467r
            r3 = 5
            r2.setTextAlignment(r3)
            android.graphics.Typeface r2 = r4.f5450B
            if (r2 == 0) goto L2d
            q.A r3 = r4.f5467r
            r3.setTypeface(r2)
        L2d:
            int r2 = r4.f5470u
            r4.f5470u = r2
            q.A r3 = r4.f5467r
            if (r3 == 0) goto L38
            r0.l(r3, r2)
        L38:
            android.content.res.ColorStateList r0 = r4.f5471v
            r4.f5471v = r0
            q.A r2 = r4.f5467r
            if (r2 == 0) goto L45
            if (r0 == 0) goto L45
            r2.setTextColor(r0)
        L45:
            java.lang.CharSequence r0 = r4.f5468s
            r4.f5468s = r0
            q.A r2 = r4.f5467r
            if (r2 == 0) goto L50
            r2.setContentDescription(r0)
        L50:
            int r0 = r4.f5469t
            r4.f5469t = r0
            q.A r2 = r4.f5467r
            if (r2 == 0) goto L5d
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r2.setAccessibilityLiveRegion(r0)
        L5d:
            q.A r0 = r4.f5467r
            r2 = 4
            r0.setVisibility(r2)
            q.A r0 = r4.f5467r
            r4.a(r0, r1)
            goto L7a
        L69:
            r4.f()
            q.A r2 = r4.f5467r
            r4.g(r2, r1)
            r1 = 0
            r4.f5467r = r1
            r0.r()
            r0.x()
        L7a:
            r4.f5466q = r5
            return
    }

    public void setErrorIconDrawable(int r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            if (r2 == 0) goto Ld
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            goto Le
        Ld:
            r2 = 0
        Le:
            r1.i(r2)
            android.content.res.ColorStateList r2 = r1.f55289d
            com.google.android.material.textfield.TextInputLayout r0 = r1.f55285a
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55288c
            Gf.s.c(r0, r1, r2)
            return
    }

    public void setErrorIconDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            r0.i(r1)
            return
    }

    public void setErrorIconOnClickListener(android.view.View.OnClickListener r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r1.f55288c
            android.view.View$OnLongClickListener r1 = r1.f55291f
            r0.setOnClickListener(r2)
            Gf.s.d(r0, r1)
            return
    }

    public void setErrorIconOnLongClickListener(android.view.View.OnLongClickListener r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            r0.f55291f = r1
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55288c
            r0.setOnLongClickListener(r1)
            Gf.s.d(r0, r1)
            return
    }

    public void setErrorIconTintList(android.content.res.ColorStateList r3) {
            r2 = this;
            com.google.android.material.textfield.a r2 = r2.f55233c
            android.content.res.ColorStateList r0 = r2.f55289d
            if (r0 == r3) goto L11
            r2.f55289d = r3
            android.graphics.PorterDuff$Mode r0 = r2.f55290e
            com.google.android.material.textfield.TextInputLayout r1 = r2.f55285a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55288c
            Gf.s.a(r1, r2, r3, r0)
        L11:
            return
    }

    public void setErrorIconTintMode(android.graphics.PorterDuff.Mode r3) {
            r2 = this;
            com.google.android.material.textfield.a r2 = r2.f55233c
            android.graphics.PorterDuff$Mode r0 = r2.f55290e
            if (r0 == r3) goto L11
            r2.f55290e = r3
            android.content.res.ColorStateList r0 = r2.f55289d
            com.google.android.material.textfield.TextInputLayout r1 = r2.f55285a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55288c
            Gf.s.a(r1, r2, r0, r3)
        L11:
            return
    }

    public void setErrorTextAppearance(int r2) {
            r1 = this;
            Gf.t r1 = r1.f55250k
            r1.f5470u = r2
            q.A r0 = r1.f5467r
            if (r0 == 0) goto Ld
            com.google.android.material.textfield.TextInputLayout r1 = r1.f5458h
            r1.l(r0, r2)
        Ld:
            return
    }

    public void setErrorTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            Gf.t r0 = r0.f55250k
            r0.f5471v = r1
            q.A r0 = r0.f5467r
            if (r0 == 0) goto Ld
            if (r1 == 0) goto Ld
            r0.setTextColor(r1)
        Ld:
            return
    }

    public void setExpandedHintEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.f55225Y0
            if (r0 == r2) goto La
            r1.f55225Y0 = r2
            r2 = 0
            r1.u(r2, r2)
        La:
            return
    }

    public void setHelperText(java.lang.CharSequence r4) {
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            Gf.t r1 = r3.f55250k
            if (r0 == 0) goto L11
            boolean r4 = r1.f5472x
            if (r4 == 0) goto L10
            r4 = 0
            r3.setHelperTextEnabled(r4)
        L10:
            return
        L11:
            boolean r0 = r1.f5472x
            if (r0 != 0) goto L19
            r0 = 1
            r3.setHelperTextEnabled(r0)
        L19:
            r1.c()
            r1.w = r4
            q.A r3 = r1.f5473y
            r3.setText(r4)
            int r3 = r1.f5463n
            r0 = 2
            if (r3 == r0) goto L2a
            r1.f5464o = r0
        L2a:
            int r0 = r1.f5464o
            q.A r2 = r1.f5473y
            boolean r4 = r1.h(r2, r4)
            r1.i(r3, r0, r4)
            return
    }

    public void setHelperTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            Gf.t r0 = r0.f55250k
            r0.f5449A = r1
            q.A r0 = r0.f5473y
            if (r0 == 0) goto Ld
            if (r1 == 0) goto Ld
            r0.setTextColor(r1)
        Ld:
            return
    }

    public void setHelperTextEnabled(boolean r6) {
            r5 = this;
            Gf.t r5 = r5.f55250k
            boolean r0 = r5.f5472x
            if (r0 != r6) goto L7
            return
        L7:
            r5.c()
            r0 = 1
            if (r6 == 0) goto L60
            q.A r1 = new q.A
            android.content.Context r2 = r5.f5457g
            r1.<init>(r2)
            r5.f5473y = r1
            r2 = 2131364555(0x7f0a0acb, float:1.834895E38)
            r1.setId(r2)
            q.A r1 = r5.f5473y
            r2 = 5
            r1.setTextAlignment(r2)
            android.graphics.Typeface r1 = r5.f5450B
            if (r1 == 0) goto L2b
            q.A r2 = r5.f5473y
            r2.setTypeface(r1)
        L2b:
            q.A r1 = r5.f5473y
            r2 = 4
            r1.setVisibility(r2)
            q.A r1 = r5.f5473y
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r1.setAccessibilityLiveRegion(r0)
            int r1 = r5.f5474z
            r5.f5474z = r1
            q.A r2 = r5.f5473y
            if (r2 == 0) goto L43
            r2.setTextAppearance(r1)
        L43:
            android.content.res.ColorStateList r1 = r5.f5449A
            r5.f5449A = r1
            q.A r2 = r5.f5473y
            if (r2 == 0) goto L50
            if (r1 == 0) goto L50
            r2.setTextColor(r1)
        L50:
            q.A r1 = r5.f5473y
            r5.a(r1, r0)
            q.A r0 = r5.f5473y
            Gf.u r1 = new Gf.u
            r1.<init>(r5)
            r0.setAccessibilityDelegate(r1)
            goto L88
        L60:
            r5.c()
            int r1 = r5.f5463n
            r2 = 2
            if (r1 != r2) goto L6b
            r2 = 0
            r5.f5464o = r2
        L6b:
            int r2 = r5.f5464o
            q.A r3 = r5.f5473y
            java.lang.String r4 = ""
            boolean r3 = r5.h(r3, r4)
            r5.i(r1, r2, r3)
            q.A r1 = r5.f5473y
            r5.g(r1, r0)
            r0 = 0
            r5.f5473y = r0
            com.google.android.material.textfield.TextInputLayout r0 = r5.f5458h
            r0.r()
            r0.x()
        L88:
            r5.f5472x = r6
            return
    }

    public void setHelperTextTextAppearance(int r1) {
            r0 = this;
            Gf.t r0 = r0.f55250k
            r0.f5474z = r1
            q.A r0 = r0.f5473y
            if (r0 == 0) goto Lb
            r0.setTextAppearance(r1)
        Lb:
            return
    }

    public void setHint(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.res.Resources r0 = r1.getResources()
            java.lang.CharSequence r2 = r0.getText(r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.setHint(r2)
            return
    }

    public void setHint(java.lang.CharSequence r2) {
            r1 = this;
            boolean r0 = r1.f55246h0
            if (r0 == 0) goto Lc
            r1.setHintInternal(r2)
            r2 = 2048(0x800, float:2.87E-42)
            r1.sendAccessibilityEvent(r2)
        Lc:
            return
    }

    public void setHintAnimationEnabled(boolean r1) {
            r0 = this;
            r0.f55226Z0 = r1
            return
    }

    public void setHintEnabled(boolean r3) {
            r2 = this;
            boolean r0 = r2.f55246h0
            if (r3 == r0) goto L51
            r2.f55246h0 = r3
            r0 = 0
            if (r3 != 0) goto L2b
            r3 = 0
            r2.f55249j0 = r3
            java.lang.CharSequence r3 = r2.f55247i0
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L27
            android.widget.EditText r3 = r2.f55236d
            java.lang.CharSequence r3 = r3.getHint()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L27
            android.widget.EditText r3 = r2.f55236d
            java.lang.CharSequence r1 = r2.f55247i0
            r3.setHint(r1)
        L27:
            r2.setHintInternal(r0)
            goto L4a
        L2b:
            android.widget.EditText r3 = r2.f55236d
            java.lang.CharSequence r3 = r3.getHint()
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L47
            java.lang.CharSequence r1 = r2.f55247i0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L42
            r2.setHint(r3)
        L42:
            android.widget.EditText r3 = r2.f55236d
            r3.setHint(r0)
        L47:
            r3 = 1
            r2.f55249j0 = r3
        L4a:
            android.widget.EditText r3 = r2.f55236d
            if (r3 == 0) goto L51
            r2.t()
        L51:
            return
    }

    public void setHintTextAppearance(int r2) {
            r1 = this;
            rf.c r0 = r1.f55224X0
            r0.k(r2)
            android.content.res.ColorStateList r2 = r0.f75016o
            r1.f55206L0 = r2
            android.widget.EditText r2 = r1.f55236d
            if (r2 == 0) goto L14
            r2 = 0
            r1.u(r2, r2)
            r1.t()
        L14:
            return
    }

    public void setHintTextColor(android.content.res.ColorStateList r4) {
            r3 = this;
            android.content.res.ColorStateList r0 = r3.f55206L0
            if (r0 == r4) goto L1d
            android.content.res.ColorStateList r0 = r3.f55204K0
            r1 = 0
            if (r0 != 0) goto L14
            rf.c r0 = r3.f55224X0
            android.content.res.ColorStateList r2 = r0.f75016o
            if (r2 == r4) goto L14
            r0.f75016o = r4
            r0.i(r1)
        L14:
            r3.f55206L0 = r4
            android.widget.EditText r4 = r3.f55236d
            if (r4 == 0) goto L1d
            r3.u(r1, r1)
        L1d:
            return
    }

    public void setLengthCounter(com.google.android.material.textfield.TextInputLayout.e r1) {
            r0 = this;
            r0.f55200H = r1
            return
    }

    public void setMaxEms(int r2) {
            r1 = this;
            r1.f55243g = r2
            android.widget.EditText r1 = r1.f55236d
            if (r1 == 0) goto Lc
            r0 = -1
            if (r2 == r0) goto Lc
            r1.setMaxEms(r2)
        Lc:
            return
    }

    public void setMaxWidth(int r2) {
            r1 = this;
            r1.f55248j = r2
            android.widget.EditText r1 = r1.f55236d
            if (r1 == 0) goto Lc
            r0 = -1
            if (r2 == r0) goto Lc
            r1.setMaxWidth(r2)
        Lc:
            return
    }

    public void setMaxWidthResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            r1.setMaxWidth(r2)
            return
    }

    public void setMinEms(int r2) {
            r1 = this;
            r1.f55241f = r2
            android.widget.EditText r1 = r1.f55236d
            if (r1 == 0) goto Lc
            r0 = -1
            if (r2 == r0) goto Lc
            r1.setMinEms(r2)
        Lc:
            return
    }

    public void setMinWidth(int r2) {
            r1 = this;
            r1.f55245h = r2
            android.widget.EditText r1 = r1.f55236d
            if (r1 == 0) goto Lc
            r0 = -1
            if (r2 == r0) goto Lc
            r1.setMinWidth(r2)
        Lc:
            return
    }

    public void setMinWidthResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            r1.setMinWidth(r2)
            return
    }

    @java.lang.Deprecated
    public void setPasswordVisibilityToggleContentDescription(int r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            if (r2 == 0) goto Ld
            android.content.res.Resources r0 = r1.getResources()
            java.lang.CharSequence r2 = r0.getText(r2)
            goto Le
        Ld:
            r2 = 0
        Le:
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55292g
            r1.setContentDescription(r2)
            return
    }

    @java.lang.Deprecated
    public void setPasswordVisibilityToggleContentDescription(java.lang.CharSequence r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            r0.setContentDescription(r1)
            return
    }

    @java.lang.Deprecated
    public void setPasswordVisibilityToggleDrawable(int r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            if (r2 == 0) goto Ld
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            goto Le
        Ld:
            r2 = 0
        Le:
            com.google.android.material.internal.CheckableImageButton r1 = r1.f55292g
            r1.setImageDrawable(r2)
            return
    }

    @java.lang.Deprecated
    public void setPasswordVisibilityToggleDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            com.google.android.material.internal.CheckableImageButton r0 = r0.f55292g
            r0.setImageDrawable(r1)
            return
    }

    @java.lang.Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean r3) {
            r2 = this;
            com.google.android.material.textfield.a r2 = r2.f55233c
            if (r3 == 0) goto Ld
            int r0 = r2.f55294j
            r1 = 1
            if (r0 == r1) goto Ld
            r2.g(r1)
            return
        Ld:
            if (r3 != 0) goto L14
            r3 = 0
            r2.g(r3)
            return
        L14:
            r2.getClass()
            return
    }

    @java.lang.Deprecated
    public void setPasswordVisibilityToggleTintList(android.content.res.ColorStateList r3) {
            r2 = this;
            com.google.android.material.textfield.a r2 = r2.f55233c
            r2.l = r3
            android.graphics.PorterDuff$Mode r0 = r2.f55296x
            com.google.android.material.textfield.TextInputLayout r1 = r2.f55285a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55292g
            Gf.s.a(r1, r2, r3, r0)
            return
    }

    @java.lang.Deprecated
    public void setPasswordVisibilityToggleTintMode(android.graphics.PorterDuff.Mode r3) {
            r2 = this;
            com.google.android.material.textfield.a r2 = r2.f55233c
            r2.f55296x = r3
            android.content.res.ColorStateList r0 = r2.l
            com.google.android.material.textfield.TextInputLayout r1 = r2.f55285a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f55292g
            Gf.s.a(r1, r2, r0, r3)
            return
    }

    public void setPlaceholderText(java.lang.CharSequence r4) {
            r3 = this;
            q.A r0 = r3.f55220V
            if (r0 != 0) goto L37
            q.A r0 = new q.A
            android.content.Context r1 = r3.getContext()
            r0.<init>(r1)
            r3.f55220V = r0
            r1 = 2131364558(0x7f0a0ace, float:1.8348956E38)
            r0.setId(r1)
            q.A r0 = r3.f55220V
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r1 = 2
            r0.setImportantForAccessibility(r1)
            v5.f r0 = r3.d()
            r3.f55231b0 = r0
            r1 = 67
            r0.f77345b = r1
            v5.f r0 = r3.d()
            r3.f55234c0 = r0
            int r0 = r3.f55228a0
            r3.setPlaceholderTextAppearance(r0)
            android.content.res.ColorStateList r0 = r3.f55222W
            r3.setPlaceholderTextColor(r0)
        L37:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L42
            r4 = 0
            r3.setPlaceholderTextEnabled(r4)
            goto L4c
        L42:
            boolean r0 = r3.f55218U
            if (r0 != 0) goto L4a
            r0 = 1
            r3.setPlaceholderTextEnabled(r0)
        L4a:
            r3.f55216T = r4
        L4c:
            android.widget.EditText r4 = r3.f55236d
            if (r4 != 0) goto L52
            r4 = 0
            goto L56
        L52:
            android.text.Editable r4 = r4.getText()
        L56:
            r3.v(r4)
            return
    }

    public void setPlaceholderTextAppearance(int r1) {
            r0 = this;
            r0.f55228a0 = r1
            q.A r0 = r0.f55220V
            if (r0 == 0) goto L9
            r0.setTextAppearance(r1)
        L9:
            return
    }

    public void setPlaceholderTextColor(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f55222W
            if (r0 == r2) goto Lf
            r1.f55222W = r2
            q.A r1 = r1.f55220V
            if (r1 == 0) goto Lf
            if (r2 == 0) goto Lf
            r1.setTextColor(r2)
        Lf:
            return
    }

    public void setPrefixText(java.lang.CharSequence r2) {
            r1 = this;
            Gf.z r1 = r1.f55230b
            r1.getClass()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Ld
            r0 = 0
            goto Le
        Ld:
            r0 = r2
        Le:
            r1.f5499c = r0
            q.A r0 = r1.f5498b
            r0.setText(r2)
            r1.e()
            return
    }

    public void setPrefixTextAppearance(int r1) {
            r0 = this;
            Gf.z r0 = r0.f55230b
            q.A r0 = r0.f5498b
            r0.setTextAppearance(r1)
            return
    }

    public void setPrefixTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            Gf.z r0 = r0.f55230b
            q.A r0 = r0.f5498b
            r0.setTextColor(r1)
            return
    }

    public void setShapeAppearanceModel(Bf.j r2) {
            r1 = this;
            Bf.g r0 = r1.f55251k0
            if (r0 == 0) goto Lf
            Bf.g$b r0 = r0.f1316a
            Bf.j r0 = r0.f1329a
            if (r0 == r2) goto Lf
            r1.f55257q0 = r2
            r1.b()
        Lf:
            return
    }

    public void setStartIconCheckable(boolean r1) {
            r0 = this;
            Gf.z r0 = r0.f55230b
            com.google.android.material.internal.CheckableImageButton r0 = r0.f5500d
            r0.setCheckable(r1)
            return
    }

    public void setStartIconContentDescription(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.res.Resources r0 = r1.getResources()
            java.lang.CharSequence r2 = r0.getText(r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.setStartIconContentDescription(r2)
            return
    }

    public void setStartIconContentDescription(java.lang.CharSequence r2) {
            r1 = this;
            Gf.z r1 = r1.f55230b
            com.google.android.material.internal.CheckableImageButton r1 = r1.f5500d
            java.lang.CharSequence r0 = r1.getContentDescription()
            if (r0 == r2) goto Ld
            r1.setContentDescription(r2)
        Ld:
            return
    }

    public void setStartIconDrawable(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.setStartIconDrawable(r2)
            return
    }

    public void setStartIconDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            Gf.z r0 = r0.f55230b
            r0.b(r1)
            return
    }

    public void setStartIconMinSize(int r2) {
            r1 = this;
            Gf.z r1 = r1.f55230b
            if (r2 < 0) goto L13
            int r0 = r1.f5503g
            if (r2 == r0) goto L12
            r1.f5503g = r2
            com.google.android.material.internal.CheckableImageButton r1 = r1.f5500d
            r1.setMinimumWidth(r2)
            r1.setMinimumHeight(r2)
        L12:
            return
        L13:
            r1.getClass()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "startIconSize cannot be less than 0"
            r1.<init>(r2)
            throw r1
    }

    public void setStartIconOnClickListener(android.view.View.OnClickListener r2) {
            r1 = this;
            Gf.z r1 = r1.f55230b
            android.view.View$OnLongClickListener r0 = r1.f5505j
            com.google.android.material.internal.CheckableImageButton r1 = r1.f5500d
            r1.setOnClickListener(r2)
            Gf.s.d(r1, r0)
            return
    }

    public void setStartIconOnLongClickListener(android.view.View.OnLongClickListener r1) {
            r0 = this;
            Gf.z r0 = r0.f55230b
            r0.f5505j = r1
            com.google.android.material.internal.CheckableImageButton r0 = r0.f5500d
            r0.setOnLongClickListener(r1)
            Gf.s.d(r0, r1)
            return
    }

    public void setStartIconScaleType(android.widget.ImageView.ScaleType r1) {
            r0 = this;
            Gf.z r0 = r0.f55230b
            r0.f5504h = r1
            com.google.android.material.internal.CheckableImageButton r0 = r0.f5500d
            r0.setScaleType(r1)
            return
    }

    public void setStartIconTintList(android.content.res.ColorStateList r3) {
            r2 = this;
            Gf.z r2 = r2.f55230b
            android.content.res.ColorStateList r0 = r2.f5501e
            if (r0 == r3) goto L11
            r2.f5501e = r3
            android.graphics.PorterDuff$Mode r0 = r2.f5502f
            com.google.android.material.textfield.TextInputLayout r1 = r2.f5497a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f5500d
            Gf.s.a(r1, r2, r3, r0)
        L11:
            return
    }

    public void setStartIconTintMode(android.graphics.PorterDuff.Mode r3) {
            r2 = this;
            Gf.z r2 = r2.f55230b
            android.graphics.PorterDuff$Mode r0 = r2.f5502f
            if (r0 == r3) goto L11
            r2.f5502f = r3
            android.content.res.ColorStateList r0 = r2.f5501e
            com.google.android.material.textfield.TextInputLayout r1 = r2.f5497a
            com.google.android.material.internal.CheckableImageButton r2 = r2.f5500d
            Gf.s.a(r1, r2, r0, r3)
        L11:
            return
    }

    public void setStartIconVisible(boolean r1) {
            r0 = this;
            Gf.z r0 = r0.f55230b
            r0.c(r1)
            return
    }

    public void setSuffixText(java.lang.CharSequence r2) {
            r1 = this;
            com.google.android.material.textfield.a r1 = r1.f55233c
            r1.getClass()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Ld
            r0 = 0
            goto Le
        Ld:
            r0 = r2
        Le:
            r1.f55279M = r0
            q.A r0 = r1.f55280Q
            r0.setText(r2)
            r1.n()
            return
    }

    public void setSuffixTextAppearance(int r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            q.A r0 = r0.f55280Q
            r0.setTextAppearance(r1)
            return
    }

    public void setSuffixTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            com.google.android.material.textfield.a r0 = r0.f55233c
            q.A r0 = r0.f55280Q
            r0.setTextColor(r1)
            return
    }

    public void setTextInputAccessibilityDelegate(com.google.android.material.textfield.TextInputLayout.d r1) {
            r0 = this;
            android.widget.EditText r0 = r0.f55236d
            if (r0 == 0) goto L7
            p468x2.E.k(r0, r1)
        L7:
            return
    }

    public void setTypeface(android.graphics.Typeface r4) {
            r3 = this;
            android.graphics.Typeface r0 = r3.f55196D0
            if (r4 == r0) goto L35
            r3.f55196D0 = r4
            rf.c r0 = r3.f55224X0
            boolean r1 = r0.m(r4)
            boolean r2 = r0.o(r4)
            if (r1 != 0) goto L14
            if (r2 == 0) goto L18
        L14:
            r1 = 0
            r0.i(r1)
        L18:
            Gf.t r0 = r3.f55250k
            android.graphics.Typeface r1 = r0.f5450B
            if (r4 == r1) goto L2e
            r0.f5450B = r4
            q.A r1 = r0.f5467r
            if (r1 == 0) goto L27
            r1.setTypeface(r4)
        L27:
            q.A r0 = r0.f5473y
            if (r0 == 0) goto L2e
            r0.setTypeface(r4)
        L2e:
            q.A r3 = r3.f55205L
            if (r3 == 0) goto L35
            r3.setTypeface(r4)
        L35:
            return
    }

    public final void t() {
            r3 = this;
            int r0 = r3.f55260t0
            r1 = 1
            if (r0 == r1) goto L1a
            android.widget.FrameLayout r0 = r3.f55227a
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            int r3 = r3.c()
            int r2 = r1.topMargin
            if (r3 == r2) goto L1a
            r1.topMargin = r3
            r0.requestLayout()
        L1a:
            return
    }

    public final void u(boolean r10, boolean r11) {
            r9 = this;
            boolean r0 = r9.isEnabled()
            android.widget.EditText r1 = r9.f55236d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            android.text.Editable r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L16
            r1 = r3
            goto L17
        L16:
            r1 = r2
        L17:
            android.widget.EditText r4 = r9.f55236d
            if (r4 == 0) goto L23
            boolean r4 = r4.hasFocus()
            if (r4 == 0) goto L23
            r4 = r3
            goto L24
        L23:
            r4 = r2
        L24:
            android.content.res.ColorStateList r5 = r9.f55204K0
            rf.c r6 = r9.f55224X0
            if (r5 == 0) goto L2d
            r6.j(r5)
        L2d:
            r5 = 0
            if (r0 != 0) goto L4c
            android.content.res.ColorStateList r0 = r9.f55204K0
            if (r0 == 0) goto L42
            r7 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r7 = new int[]{r7}
            int r8 = r9.f55219U0
            int r0 = r0.getColorForState(r7, r8)
            goto L44
        L42:
            int r0 = r9.f55219U0
        L44:
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r6.j(r0)
            goto L81
        L4c:
            boolean r0 = r9.m()
            if (r0 == 0) goto L62
            Gf.t r0 = r9.f55250k
            q.A r0 = r0.f5467r
            if (r0 == 0) goto L5d
            android.content.res.ColorStateList r0 = r0.getTextColors()
            goto L5e
        L5d:
            r0 = r5
        L5e:
            r6.j(r0)
            goto L81
        L62:
            boolean r0 = r9.f55266y
            if (r0 == 0) goto L72
            q.A r0 = r9.f55205L
            if (r0 == 0) goto L72
            android.content.res.ColorStateList r0 = r0.getTextColors()
            r6.j(r0)
            goto L81
        L72:
            if (r4 == 0) goto L81
            android.content.res.ColorStateList r0 = r9.f55206L0
            if (r0 == 0) goto L81
            android.content.res.ColorStateList r7 = r6.f75016o
            if (r7 == r0) goto L81
            r6.f75016o = r0
            r6.i(r2)
        L81:
            com.google.android.material.textfield.a r0 = r9.f55233c
            Gf.z r7 = r9.f55230b
            if (r1 != 0) goto Lfd
            boolean r1 = r9.f55225Y0
            if (r1 == 0) goto Lfd
            boolean r1 = r9.isEnabled()
            if (r1 == 0) goto L94
            if (r4 == 0) goto L94
            goto Lfd
        L94:
            if (r11 != 0) goto L9a
            boolean r11 = r9.f55223W0
            if (r11 != 0) goto L104
        L9a:
            android.animation.ValueAnimator r11 = r9.f55229a1
            if (r11 == 0) goto La9
            boolean r11 = r11.isRunning()
            if (r11 == 0) goto La9
            android.animation.ValueAnimator r11 = r9.f55229a1
            r11.cancel()
        La9:
            r11 = 0
            if (r10 == 0) goto Lb4
            boolean r10 = r9.f55226Z0
            if (r10 == 0) goto Lb4
            r9.a(r11)
            goto Lb7
        Lb4:
            r6.p(r11)
        Lb7:
            boolean r10 = r9.e()
            if (r10 == 0) goto Ld8
            Bf.g r10 = r9.f55251k0
            Gf.i r10 = (Gf.i) r10
            Gf.i$a r10 = r10.f5421a0
            android.graphics.RectF r10 = r10.f5422s
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto Ld8
            boolean r10 = r9.e()
            if (r10 == 0) goto Ld8
            Bf.g r10 = r9.f55251k0
            Gf.i r10 = (Gf.i) r10
            r10.v(r11, r11, r11, r11)
        Ld8:
            r9.f55223W0 = r3
            q.A r10 = r9.f55220V
            if (r10 == 0) goto Lf2
            boolean r11 = r9.f55218U
            if (r11 == 0) goto Lf2
            r10.setText(r5)
            android.widget.FrameLayout r10 = r9.f55227a
            v5.f r11 = r9.f55234c0
            p433v5.t.a(r10, r11)
            q.A r9 = r9.f55220V
            r10 = 4
            r9.setVisibility(r10)
        Lf2:
            r7.f5506k = r3
            r7.e()
            r0.f55281T = r3
            r0.n()
            return
        Lfd:
            if (r11 != 0) goto L105
            boolean r11 = r9.f55223W0
            if (r11 == 0) goto L104
            goto L105
        L104:
            return
        L105:
            android.animation.ValueAnimator r11 = r9.f55229a1
            if (r11 == 0) goto L114
            boolean r11 = r11.isRunning()
            if (r11 == 0) goto L114
            android.animation.ValueAnimator r11 = r9.f55229a1
            r11.cancel()
        L114:
            r11 = 1065353216(0x3f800000, float:1.0)
            if (r10 == 0) goto L120
            boolean r10 = r9.f55226Z0
            if (r10 == 0) goto L120
            r9.a(r11)
            goto L123
        L120:
            r6.p(r11)
        L123:
            r9.f55223W0 = r2
            boolean r10 = r9.e()
            if (r10 == 0) goto L12e
            r9.j()
        L12e:
            android.widget.EditText r10 = r9.f55236d
            if (r10 != 0) goto L133
            goto L137
        L133:
            android.text.Editable r5 = r10.getText()
        L137:
            r9.v(r5)
            r7.f5506k = r2
            r7.e()
            r0.f55281T = r2
            r0.n()
            return
    }

    public final void v(android.text.Editable r4) {
            r3 = this;
            com.google.android.material.textfield.TextInputLayout$e r0 = r3.f55200H
            F9.f r0 = (F9.f) r0
            r0.getClass()
            r0 = 0
            if (r4 == 0) goto Lf
            int r4 = r4.length()
            goto L10
        Lf:
            r4 = r0
        L10:
            android.widget.FrameLayout r1 = r3.f55227a
            if (r4 != 0) goto L44
            boolean r4 = r3.f55223W0
            if (r4 != 0) goto L44
            q.A r4 = r3.f55220V
            if (r4 == 0) goto L5b
            boolean r4 = r3.f55218U
            if (r4 == 0) goto L5b
            java.lang.CharSequence r4 = r3.f55216T
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L5b
            q.A r4 = r3.f55220V
            java.lang.CharSequence r2 = r3.f55216T
            r4.setText(r2)
            v5.f r4 = r3.f55231b0
            p433v5.t.a(r1, r4)
            q.A r4 = r3.f55220V
            r4.setVisibility(r0)
            q.A r4 = r3.f55220V
            r4.bringToFront()
            java.lang.CharSequence r4 = r3.f55216T
            r3.announceForAccessibility(r4)
            return
        L44:
            q.A r4 = r3.f55220V
            if (r4 == 0) goto L5b
            boolean r0 = r3.f55218U
            if (r0 == 0) goto L5b
            r0 = 0
            r4.setText(r0)
            v5.f r4 = r3.f55234c0
            p433v5.t.a(r1, r4)
            q.A r3 = r3.f55220V
            r4 = 4
            r3.setVisibility(r4)
        L5b:
            return
    }

    public final void w(boolean r6, boolean r7) {
            r5 = this;
            android.content.res.ColorStateList r0 = r5.f55211P0
            int r0 = r0.getDefaultColor()
            android.content.res.ColorStateList r1 = r5.f55211P0
            r2 = 16843623(0x1010367, float:2.3696E-38)
            r3 = 16842910(0x101009e, float:2.3694E-38)
            int[] r2 = new int[]{r2, r3}
            int r1 = r1.getColorForState(r2, r0)
            android.content.res.ColorStateList r2 = r5.f55211P0
            r4 = 16843518(0x10102fe, float:2.3695705E-38)
            int[] r3 = new int[]{r4, r3}
            int r2 = r2.getColorForState(r3, r0)
            if (r6 == 0) goto L28
            r5.f55267y0 = r2
            return
        L28:
            if (r7 == 0) goto L2d
            r5.f55267y0 = r1
            return
        L2d:
            r5.f55267y0 = r0
            return
    }

    public final void x() {
            r7 = this;
            Bf.g r0 = r7.f55251k0
            if (r0 == 0) goto L128
            int r0 = r7.f55260t0
            if (r0 != 0) goto La
            goto L128
        La:
            boolean r0 = r7.isFocused()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L1f
            android.widget.EditText r0 = r7.f55236d
            if (r0 == 0) goto L1d
            boolean r0 = r0.hasFocus()
            if (r0 == 0) goto L1d
            goto L1f
        L1d:
            r0 = r1
            goto L20
        L1f:
            r0 = r2
        L20:
            boolean r3 = r7.isHovered()
            if (r3 != 0) goto L30
            android.widget.EditText r3 = r7.f55236d
            if (r3 == 0) goto L31
            boolean r3 = r3.isHovered()
            if (r3 == 0) goto L31
        L30:
            r1 = r2
        L31:
            boolean r3 = r7.isEnabled()
            if (r3 != 0) goto L3c
            int r3 = r7.f55219U0
            r7.f55267y0 = r3
            goto L7a
        L3c:
            boolean r3 = r7.m()
            if (r3 == 0) goto L51
            android.content.res.ColorStateList r3 = r7.f55211P0
            if (r3 == 0) goto L4a
            r7.w(r0, r1)
            goto L7a
        L4a:
            int r3 = r7.getErrorCurrentTextColors()
            r7.f55267y0 = r3
            goto L7a
        L51:
            boolean r3 = r7.f55266y
            if (r3 == 0) goto L68
            q.A r3 = r7.f55205L
            if (r3 == 0) goto L68
            android.content.res.ColorStateList r4 = r7.f55211P0
            if (r4 == 0) goto L61
            r7.w(r0, r1)
            goto L7a
        L61:
            int r3 = r3.getCurrentTextColor()
            r7.f55267y0 = r3
            goto L7a
        L68:
            if (r0 == 0) goto L6f
            int r3 = r7.f55210O0
            r7.f55267y0 = r3
            goto L7a
        L6f:
            if (r1 == 0) goto L76
            int r3 = r7.f55209N0
            r7.f55267y0 = r3
            goto L7a
        L76:
            int r3 = r7.f55208M0
            r7.f55267y0 = r3
        L7a:
            r7.p()
            com.google.android.material.textfield.a r3 = r7.f55233c
            r3.l()
            com.google.android.material.internal.CheckableImageButton r4 = r3.f55288c
            android.content.res.ColorStateList r5 = r3.f55289d
            com.google.android.material.textfield.TextInputLayout r6 = r3.f55285a
            Gf.s.c(r6, r4, r5)
            android.content.res.ColorStateList r4 = r3.l
            com.google.android.material.internal.CheckableImageButton r5 = r3.f55292g
            Gf.s.c(r6, r5, r4)
            Gf.r r4 = r3.b()
            boolean r4 = r4 instanceof Gf.q
            if (r4 == 0) goto Lc0
            boolean r4 = r6.m()
            if (r4 == 0) goto Lb9
            android.graphics.drawable.Drawable r4 = r5.getDrawable()
            if (r4 == 0) goto Lb9
            android.graphics.drawable.Drawable r3 = r5.getDrawable()
            android.graphics.drawable.Drawable r3 = r3.mutate()
            int r4 = r6.getErrorCurrentTextColors()
            r3.setTint(r4)
            r5.setImageDrawable(r3)
            goto Lc0
        Lb9:
            android.content.res.ColorStateList r4 = r3.l
            android.graphics.PorterDuff$Mode r3 = r3.f55296x
            Gf.s.a(r6, r5, r4, r3)
        Lc0:
            Gf.z r3 = r7.f55230b
            com.google.android.material.internal.CheckableImageButton r4 = r3.f5500d
            android.content.res.ColorStateList r5 = r3.f5501e
            com.google.android.material.textfield.TextInputLayout r3 = r3.f5497a
            Gf.s.c(r3, r4, r5)
            int r3 = r7.f55260t0
            r4 = 2
            if (r3 != r4) goto L102
            int r3 = r7.f55262v0
            if (r0 == 0) goto Ldf
            boolean r4 = r7.isEnabled()
            if (r4 == 0) goto Ldf
            int r4 = r7.f55265x0
            r7.f55262v0 = r4
            goto Le3
        Ldf:
            int r4 = r7.f55263w0
            r7.f55262v0 = r4
        Le3:
            int r4 = r7.f55262v0
            if (r4 == r3) goto L102
            boolean r3 = r7.e()
            if (r3 == 0) goto L102
            boolean r3 = r7.f55223W0
            if (r3 != 0) goto L102
            boolean r3 = r7.e()
            if (r3 == 0) goto Lff
            Bf.g r3 = r7.f55251k0
            Gf.i r3 = (Gf.i) r3
            r4 = 0
            r3.v(r4, r4, r4, r4)
        Lff:
            r7.j()
        L102:
            int r3 = r7.f55260t0
            if (r3 != r2) goto L125
            boolean r2 = r7.isEnabled()
            if (r2 != 0) goto L111
            int r0 = r7.f55214R0
            r7.f55268z0 = r0
            goto L125
        L111:
            if (r1 == 0) goto L11a
            if (r0 != 0) goto L11a
            int r0 = r7.f55217T0
            r7.f55268z0 = r0
            goto L125
        L11a:
            if (r0 == 0) goto L121
            int r0 = r7.f55215S0
            r7.f55268z0 = r0
            goto L125
        L121:
            int r0 = r7.f55213Q0
            r7.f55268z0 = r0
        L125:
            r7.b()
        L128:
            return
    }
}
