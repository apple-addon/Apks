package com.google.android.flexbox;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayout extends android.view.ViewGroup implements Ud.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.util.SparseIntArray f52609H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final com.google.android.flexbox.a f52610L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.util.List<Ud.c> f52611M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final com.google.android.flexbox.a.C0628a f52612Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f52617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f52618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.drawable.Drawable f52619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.graphics.drawable.Drawable f52620h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f52621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f52622k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f52623x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f52624y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends android.view.ViewGroup.MarginLayoutParams implements Ud.b {
        public static final android.os.Parcelable.Creator<com.google.android.flexbox.FlexboxLayout.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f52626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f52627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f52628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f52629e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f52630f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f52631g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f52632h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f52633j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f52634k;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0627a implements android.os.Parcelable.Creator<com.google.android.flexbox.FlexboxLayout.a> {
            @Override // android.os.Parcelable.Creator
            public final com.google.android.flexbox.FlexboxLayout.a createFromParcel(android.os.Parcel r5) {
                    r4 = this;
                    com.google.android.flexbox.FlexboxLayout$a r4 = new com.google.android.flexbox.FlexboxLayout$a
                    r0 = 0
                    r4.<init>(r0, r0)
                    r1 = 1
                    r4.f52625a = r1
                    r2 = 0
                    r4.f52626b = r2
                    r2 = 1065353216(0x3f800000, float:1.0)
                    r4.f52627c = r2
                    r2 = -1
                    r4.f52628d = r2
                    r3 = -1082130432(0xffffffffbf800000, float:-1.0)
                    r4.f52629e = r3
                    r4.f52630f = r2
                    r4.f52631g = r2
                    r2 = 16777215(0xffffff, float:2.3509886E-38)
                    r4.f52632h = r2
                    r4.f52633j = r2
                    int r2 = r5.readInt()
                    r4.f52625a = r2
                    float r2 = r5.readFloat()
                    r4.f52626b = r2
                    float r2 = r5.readFloat()
                    r4.f52627c = r2
                    int r2 = r5.readInt()
                    r4.f52628d = r2
                    float r2 = r5.readFloat()
                    r4.f52629e = r2
                    int r2 = r5.readInt()
                    r4.f52630f = r2
                    int r2 = r5.readInt()
                    r4.f52631g = r2
                    int r2 = r5.readInt()
                    r4.f52632h = r2
                    int r2 = r5.readInt()
                    r4.f52633j = r2
                    byte r2 = r5.readByte()
                    if (r2 == 0) goto L5f
                    r0 = r1
                L5f:
                    r4.f52634k = r0
                    int r0 = r5.readInt()
                    r4.bottomMargin = r0
                    int r0 = r5.readInt()
                    r4.leftMargin = r0
                    int r0 = r5.readInt()
                    r4.rightMargin = r0
                    int r0 = r5.readInt()
                    r4.topMargin = r0
                    int r0 = r5.readInt()
                    r4.height = r0
                    int r5 = r5.readInt()
                    r4.width = r5
                    return r4
            }

            @Override // android.os.Parcelable.Creator
            public final com.google.android.flexbox.FlexboxLayout.a[] newArray(int r1) {
                    r0 = this;
                    com.google.android.flexbox.FlexboxLayout$a[] r0 = new com.google.android.flexbox.FlexboxLayout.a[r1]
                    return r0
            }
        }

        static {
                com.google.android.flexbox.FlexboxLayout$a$a r0 = new com.google.android.flexbox.FlexboxLayout$a$a
                r0.<init>()
                com.google.android.flexbox.FlexboxLayout.a.CREATOR = r0
                return
        }

        @Override // Ud.b
        public final int A() {
                r0 = this;
                int r0 = r0.f52630f
                return r0
        }

        @Override // Ud.b
        public final int B() {
                r0 = this;
                int r0 = r0.topMargin
                return r0
        }

        @Override // Ud.b
        public final void D(int r1) {
                r0 = this;
                r0.f52631g = r1
                return
        }

        @Override // Ud.b
        public final float E() {
                r0 = this;
                float r0 = r0.f52626b
                return r0
        }

        @Override // Ud.b
        public final float I() {
                r0 = this;
                float r0 = r0.f52629e
                return r0
        }

        @Override // Ud.b
        public final boolean K() {
                r0 = this;
                boolean r0 = r0.f52634k
                return r0
        }

        @Override // Ud.b
        public final int N() {
                r0 = this;
                int r0 = r0.f52632h
                return r0
        }

        @Override // Ud.b
        public final void Q(int r1) {
                r0 = this;
                r0.f52630f = r1
                return
        }

        @Override // Ud.b
        public final int R() {
                r0 = this;
                int r0 = r0.bottomMargin
                return r0
        }

        @Override // Ud.b
        public final int T() {
                r0 = this;
                int r0 = r0.leftMargin
                return r0
        }

        @Override // Ud.b
        public final int W() {
                r0 = this;
                int r0 = r0.rightMargin
                return r0
        }

        @Override // Ud.b
        public final int Y() {
                r0 = this;
                int r0 = r0.f52631g
                return r0
        }

        @Override // Ud.b
        public final int Z() {
                r0 = this;
                int r0 = r0.f52633j
                return r0
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Ud.b
        public final int e() {
                r0 = this;
                int r0 = r0.height
                return r0
        }

        @Override // Ud.b
        public final int g() {
                r0 = this;
                int r0 = r0.width
                return r0
        }

        @Override // Ud.b
        public final int getOrder() {
                r0 = this;
                int r0 = r0.f52625a
                return r0
        }

        @Override // Ud.b
        public final int s() {
                r0 = this;
                int r0 = r0.f52628d
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                int r2 = r0.f52625a
                r1.writeInt(r2)
                float r2 = r0.f52626b
                r1.writeFloat(r2)
                float r2 = r0.f52627c
                r1.writeFloat(r2)
                int r2 = r0.f52628d
                r1.writeInt(r2)
                float r2 = r0.f52629e
                r1.writeFloat(r2)
                int r2 = r0.f52630f
                r1.writeInt(r2)
                int r2 = r0.f52631g
                r1.writeInt(r2)
                int r2 = r0.f52632h
                r1.writeInt(r2)
                int r2 = r0.f52633j
                r1.writeInt(r2)
                boolean r2 = r0.f52634k
                r1.writeByte(r2)
                int r2 = r0.bottomMargin
                r1.writeInt(r2)
                int r2 = r0.leftMargin
                r1.writeInt(r2)
                int r2 = r0.rightMargin
                r1.writeInt(r2)
                int r2 = r0.topMargin
                r1.writeInt(r2)
                int r2 = r0.height
                r1.writeInt(r2)
                int r0 = r0.width
                r1.writeInt(r0)
                return
        }

        @Override // Ud.b
        public final float y() {
                r0 = this;
                float r0 = r0.f52627c
                return r0
        }
    }

    public FlexboxLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public FlexboxLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public FlexboxLayout(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            r0 = -1
            r3.f52618f = r0
            com.google.android.flexbox.a r1 = new com.google.android.flexbox.a
            r1.<init>(r3)
            r3.f52610L = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.f52611M = r1
            com.google.android.flexbox.a$a r1 = new com.google.android.flexbox.a$a
            r1.<init>()
            r3.f52612Q = r1
            int[] r1 = Ud.d.f22644a
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r6, r2)
            r5 = 5
            int r5 = r4.getInt(r5, r2)
            r3.f52613a = r5
            r5 = 6
            int r5 = r4.getInt(r5, r2)
            r3.f52614b = r5
            r5 = 7
            int r5 = r4.getInt(r5, r2)
            r3.f52615c = r5
            r5 = 1
            int r5 = r4.getInt(r5, r2)
            r3.f52616d = r5
            int r5 = r4.getInt(r2, r2)
            r3.f52617e = r5
            r5 = 8
            int r5 = r4.getInt(r5, r0)
            r3.f52618f = r5
            r5 = 2
            android.graphics.drawable.Drawable r5 = r4.getDrawable(r5)
            if (r5 == 0) goto L59
            r3.setDividerDrawableHorizontal(r5)
            r3.setDividerDrawableVertical(r5)
        L59:
            r5 = 3
            android.graphics.drawable.Drawable r5 = r4.getDrawable(r5)
            if (r5 == 0) goto L63
            r3.setDividerDrawableHorizontal(r5)
        L63:
            r5 = 4
            android.graphics.drawable.Drawable r5 = r4.getDrawable(r5)
            if (r5 == 0) goto L6d
            r3.setDividerDrawableVertical(r5)
        L6d:
            r5 = 9
            int r5 = r4.getInt(r5, r2)
            if (r5 == 0) goto L79
            r3.f52622k = r5
            r3.f52621j = r5
        L79:
            r5 = 11
            int r5 = r4.getInt(r5, r2)
            if (r5 == 0) goto L83
            r3.f52622k = r5
        L83:
            r5 = 10
            int r5 = r4.getInt(r5, r2)
            if (r5 == 0) goto L8d
            r3.f52621j = r5
        L8d:
            r4.recycle()
            return
    }

    public final void a(android.graphics.Canvas r13, boolean r14, boolean r15) {
            r12 = this;
            int r0 = r12.getPaddingLeft()
            int r1 = r12.getPaddingRight()
            int r2 = r12.getWidth()
            int r2 = r2 - r1
            int r2 = r2 - r0
            r1 = 0
            int r2 = java.lang.Math.max(r1, r2)
            java.util.List<Ud.c> r3 = r12.f52611M
            int r3 = r3.size()
            r4 = r1
        L1a:
            if (r4 >= r3) goto Lbc
            java.util.List<Ud.c> r5 = r12.f52611M
            java.lang.Object r5 = r5.get(r4)
            Ud.c r5 = (Ud.c) r5
            r6 = r1
        L25:
            int r7 = r5.f22634h
            if (r6 >= r7) goto L8c
            int r7 = r5.f22640o
            int r7 = r7 + r6
            android.view.View r8 = r12.o(r7)
            if (r8 == 0) goto L89
            int r9 = r8.getVisibility()
            r10 = 8
            if (r9 != r10) goto L3b
            goto L89
        L3b:
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.google.android.flexbox.FlexboxLayout$a r9 = (com.google.android.flexbox.FlexboxLayout.a) r9
            boolean r7 = r12.p(r7, r6)
            if (r7 == 0) goto L62
            if (r14 == 0) goto L51
            int r7 = r8.getRight()
            int r10 = r9.rightMargin
            int r7 = r7 + r10
            goto L5b
        L51:
            int r7 = r8.getLeft()
            int r10 = r9.leftMargin
            int r7 = r7 - r10
            int r10 = r12.f52623x
            int r7 = r7 - r10
        L5b:
            int r10 = r5.f22628b
            int r11 = r5.f22633g
            r12.n(r13, r7, r10, r11)
        L62:
            int r7 = r5.f22634h
            int r7 = r7 + (-1)
            if (r6 != r7) goto L89
            int r7 = r12.f52622k
            r7 = r7 & 4
            if (r7 <= 0) goto L89
            if (r14 == 0) goto L7b
            int r7 = r8.getLeft()
            int r8 = r9.leftMargin
            int r7 = r7 - r8
            int r8 = r12.f52623x
            int r7 = r7 - r8
            goto L82
        L7b:
            int r7 = r8.getRight()
            int r8 = r9.rightMargin
            int r7 = r7 + r8
        L82:
            int r8 = r5.f22628b
            int r9 = r5.f22633g
            r12.n(r13, r7, r8, r9)
        L89:
            int r6 = r6 + 1
            goto L25
        L8c:
            boolean r6 = r12.q(r4)
            if (r6 == 0) goto L9f
            if (r15 == 0) goto L97
            int r6 = r5.f22630d
            goto L9c
        L97:
            int r6 = r5.f22628b
            int r7 = r12.l
            int r6 = r6 - r7
        L9c:
            r12.m(r13, r0, r6, r2)
        L9f:
            boolean r6 = r12.r(r4)
            if (r6 == 0) goto Lb8
            int r6 = r12.f52621j
            r6 = r6 & 4
            if (r6 <= 0) goto Lb8
            if (r15 == 0) goto Lb3
            int r5 = r5.f22628b
            int r6 = r12.l
            int r5 = r5 - r6
            goto Lb5
        Lb3:
            int r5 = r5.f22630d
        Lb5:
            r12.m(r13, r0, r5, r2)
        Lb8:
            int r4 = r4 + 1
            goto L1a
        Lbc:
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r9, int r10, android.view.ViewGroup.LayoutParams r11) {
            r8 = this;
            android.util.SparseIntArray r0 = r8.f52609H
            if (r0 != 0) goto Lf
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            int r1 = r8.getChildCount()
            r0.<init>(r1)
            r8.f52609H = r0
        Lf:
            android.util.SparseIntArray r0 = r8.f52609H
            com.google.android.flexbox.a r1 = r8.f52610L
            Ud.a r2 = r1.f52687a
            int r3 = r2.getFlexItemCount()
            java.util.ArrayList r1 = r1.f(r3)
            com.google.android.flexbox.a$b r4 = new com.google.android.flexbox.a$b
            r4.<init>()
            r5 = 1
            if (r9 == 0) goto L33
            boolean r6 = r11 instanceof Ud.b
            if (r6 == 0) goto L33
            r6 = r11
            Ud.b r6 = (Ud.b) r6
            int r6 = r6.getOrder()
            r4.f52695b = r6
            goto L35
        L33:
            r4.f52695b = r5
        L35:
            r6 = -1
            if (r10 == r6) goto L57
            if (r10 != r3) goto L3b
            goto L57
        L3b:
            int r2 = r2.getFlexItemCount()
            if (r10 >= r2) goto L54
            r4.f52694a = r10
            r2 = r10
        L44:
            if (r2 >= r3) goto L59
            java.lang.Object r6 = r1.get(r2)
            com.google.android.flexbox.a$b r6 = (com.google.android.flexbox.a.b) r6
            int r7 = r6.f52694a
            int r7 = r7 + r5
            r6.f52694a = r7
            int r2 = r2 + 1
            goto L44
        L54:
            r4.f52694a = r3
            goto L59
        L57:
            r4.f52694a = r3
        L59:
            r1.add(r4)
            int r3 = r3 + r5
            int[] r0 = com.google.android.flexbox.a.r(r3, r1, r0)
            r8.f52624y = r0
            super.addView(r9, r10, r11)
            return
    }

    @Override // Ud.a
    public final void b(android.view.View r1, int r2, int r3, Ud.c r4) {
            r0 = this;
            boolean r1 = r0.p(r2, r3)
            if (r1 == 0) goto L25
            boolean r1 = r0.l()
            if (r1 == 0) goto L19
            int r1 = r4.f22631e
            int r0 = r0.f52623x
            int r1 = r1 + r0
            r4.f22631e = r1
            int r1 = r4.f22632f
            int r1 = r1 + r0
            r4.f22632f = r1
            return
        L19:
            int r1 = r4.f22631e
            int r0 = r0.l
            int r1 = r1 + r0
            r4.f22631e = r1
            int r1 = r4.f22632f
            int r1 = r1 + r0
            r4.f22632f = r1
        L25:
            return
    }

    @Override // Ud.a
    public final int c(int r1, int r2, int r3) {
            r0 = this;
            int r0 = android.view.ViewGroup.getChildMeasureSpec(r1, r2, r3)
            return r0
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.google.android.flexbox.FlexboxLayout.a
            return r0
    }

    @Override // Ud.a
    public final android.view.View d(int r1) {
            r0 = this;
            android.view.View r0 = r0.getChildAt(r1)
            return r0
    }

    @Override // Ud.a
    public final int e(int r1, int r2, int r3) {
            r0 = this;
            int r0 = android.view.ViewGroup.getChildMeasureSpec(r1, r2, r3)
            return r0
    }

    public final void f(android.graphics.Canvas r13, boolean r14, boolean r15) {
            r12 = this;
            int r0 = r12.getPaddingTop()
            int r1 = r12.getPaddingBottom()
            int r2 = r12.getHeight()
            int r2 = r2 - r1
            int r2 = r2 - r0
            r1 = 0
            int r2 = java.lang.Math.max(r1, r2)
            java.util.List<Ud.c> r3 = r12.f52611M
            int r3 = r3.size()
            r4 = r1
        L1a:
            if (r4 >= r3) goto Lbc
            java.util.List<Ud.c> r5 = r12.f52611M
            java.lang.Object r5 = r5.get(r4)
            Ud.c r5 = (Ud.c) r5
            r6 = r1
        L25:
            int r7 = r5.f22634h
            if (r6 >= r7) goto L8c
            int r7 = r5.f22640o
            int r7 = r7 + r6
            android.view.View r8 = r12.o(r7)
            if (r8 == 0) goto L89
            int r9 = r8.getVisibility()
            r10 = 8
            if (r9 != r10) goto L3b
            goto L89
        L3b:
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.google.android.flexbox.FlexboxLayout$a r9 = (com.google.android.flexbox.FlexboxLayout.a) r9
            boolean r7 = r12.p(r7, r6)
            if (r7 == 0) goto L62
            if (r15 == 0) goto L51
            int r7 = r8.getBottom()
            int r10 = r9.bottomMargin
            int r7 = r7 + r10
            goto L5b
        L51:
            int r7 = r8.getTop()
            int r10 = r9.topMargin
            int r7 = r7 - r10
            int r10 = r12.l
            int r7 = r7 - r10
        L5b:
            int r10 = r5.f22627a
            int r11 = r5.f22633g
            r12.m(r13, r10, r7, r11)
        L62:
            int r7 = r5.f22634h
            int r7 = r7 + (-1)
            if (r6 != r7) goto L89
            int r7 = r12.f52621j
            r7 = r7 & 4
            if (r7 <= 0) goto L89
            if (r15 == 0) goto L7b
            int r7 = r8.getTop()
            int r8 = r9.topMargin
            int r7 = r7 - r8
            int r8 = r12.l
            int r7 = r7 - r8
            goto L82
        L7b:
            int r7 = r8.getBottom()
            int r8 = r9.bottomMargin
            int r7 = r7 + r8
        L82:
            int r8 = r5.f22627a
            int r9 = r5.f22633g
            r12.m(r13, r8, r7, r9)
        L89:
            int r6 = r6 + 1
            goto L25
        L8c:
            boolean r6 = r12.q(r4)
            if (r6 == 0) goto L9f
            if (r14 == 0) goto L97
            int r6 = r5.f22629c
            goto L9c
        L97:
            int r6 = r5.f22627a
            int r7 = r12.f52623x
            int r6 = r6 - r7
        L9c:
            r12.n(r13, r6, r0, r2)
        L9f:
            boolean r6 = r12.r(r4)
            if (r6 == 0) goto Lb8
            int r6 = r12.f52622k
            r6 = r6 & 4
            if (r6 <= 0) goto Lb8
            if (r14 == 0) goto Lb3
            int r5 = r5.f22627a
            int r6 = r12.f52623x
            int r5 = r5 - r6
            goto Lb5
        Lb3:
            int r5 = r5.f22629c
        Lb5:
            r12.n(r13, r5, r0, r2)
        Lb8:
            int r4 = r4 + 1
            goto L1a
        Lbc:
            return
    }

    @Override // Ud.a
    public final void g(android.view.View r1, int r2) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r9) {
            r8 = this;
            com.google.android.flexbox.FlexboxLayout$a r0 = new com.google.android.flexbox.FlexboxLayout$a
            android.content.Context r8 = r8.getContext()
            r0.<init>(r8, r9)
            r1 = 1
            r0.f52625a = r1
            r2 = 0
            r0.f52626b = r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.f52627c = r3
            r4 = -1
            r0.f52628d = r4
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.f52629e = r5
            r0.f52630f = r4
            r0.f52631g = r4
            r6 = 16777215(0xffffff, float:2.3509886E-38)
            r0.f52632h = r6
            r0.f52633j = r6
            int[] r7 = Ud.d.f22645b
            android.content.res.TypedArray r8 = r8.obtainStyledAttributes(r9, r7)
            r9 = 8
            int r9 = r8.getInt(r9, r1)
            r0.f52625a = r9
            r9 = 2
            float r9 = r8.getFloat(r9, r2)
            r0.f52626b = r9
            r9 = 3
            float r9 = r8.getFloat(r9, r3)
            r0.f52627c = r9
            r9 = 0
            int r2 = r8.getInt(r9, r4)
            r0.f52628d = r2
            float r1 = r8.getFraction(r1, r1, r1, r5)
            r0.f52629e = r1
            r1 = 7
            int r1 = r8.getDimensionPixelSize(r1, r4)
            r0.f52630f = r1
            r1 = 6
            int r1 = r8.getDimensionPixelSize(r1, r4)
            r0.f52631g = r1
            r1 = 5
            int r1 = r8.getDimensionPixelSize(r1, r6)
            r0.f52632h = r1
            r1 = 4
            int r1 = r8.getDimensionPixelSize(r1, r6)
            r0.f52633j = r1
            r1 = 9
            boolean r9 = r8.getBoolean(r1, r9)
            r0.f52634k = r9
            r8.recycle()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r7) {
            r6 = this;
            boolean r6 = r7 instanceof com.google.android.flexbox.FlexboxLayout.a
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r5 = 1
            if (r6 == 0) goto L50
            com.google.android.flexbox.FlexboxLayout$a r6 = new com.google.android.flexbox.FlexboxLayout$a
            com.google.android.flexbox.FlexboxLayout$a r7 = (com.google.android.flexbox.FlexboxLayout.a) r7
            r6.<init>(r7)
            r6.f52625a = r5
            r6.f52626b = r4
            r6.f52627c = r3
            r6.f52628d = r2
            r6.f52629e = r1
            r6.f52630f = r2
            r6.f52631g = r2
            r6.f52632h = r0
            r6.f52633j = r0
            int r0 = r7.f52625a
            r6.f52625a = r0
            float r0 = r7.f52626b
            r6.f52626b = r0
            float r0 = r7.f52627c
            r6.f52627c = r0
            int r0 = r7.f52628d
            r6.f52628d = r0
            float r0 = r7.f52629e
            r6.f52629e = r0
            int r0 = r7.f52630f
            r6.f52630f = r0
            int r0 = r7.f52631g
            r6.f52631g = r0
            int r0 = r7.f52632h
            r6.f52632h = r0
            int r0 = r7.f52633j
            r6.f52633j = r0
            boolean r7 = r7.f52634k
            r6.f52634k = r7
            return r6
        L50:
            boolean r6 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L6e
            com.google.android.flexbox.FlexboxLayout$a r6 = new com.google.android.flexbox.FlexboxLayout$a
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            r6.<init>(r7)
            r6.f52625a = r5
            r6.f52626b = r4
            r6.f52627c = r3
            r6.f52628d = r2
            r6.f52629e = r1
            r6.f52630f = r2
            r6.f52631g = r2
            r6.f52632h = r0
            r6.f52633j = r0
            return r6
        L6e:
            com.google.android.flexbox.FlexboxLayout$a r6 = new com.google.android.flexbox.FlexboxLayout$a
            r6.<init>(r7)
            r6.f52625a = r5
            r6.f52626b = r4
            r6.f52627c = r3
            r6.f52628d = r2
            r6.f52629e = r1
            r6.f52630f = r2
            r6.f52631g = r2
            r6.f52632h = r0
            r6.f52633j = r0
            return r6
    }

    @Override // Ud.a
    public int getAlignContent() {
            r0 = this;
            int r0 = r0.f52617e
            return r0
    }

    @Override // Ud.a
    public int getAlignItems() {
            r0 = this;
            int r0 = r0.f52616d
            return r0
    }

    public android.graphics.drawable.Drawable getDividerDrawableHorizontal() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f52619g
            return r0
    }

    public android.graphics.drawable.Drawable getDividerDrawableVertical() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f52620h
            return r0
    }

    @Override // Ud.a
    public int getFlexDirection() {
            r0 = this;
            int r0 = r0.f52613a
            return r0
    }

    @Override // Ud.a
    public int getFlexItemCount() {
            r0 = this;
            int r0 = r0.getChildCount()
            return r0
    }

    public java.util.List<Ud.c> getFlexLines() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<Ud.c> r1 = r3.f52611M
            int r1 = r1.size()
            r0.<init>(r1)
            java.util.List<Ud.c> r3 = r3.f52611M
            java.util.Iterator r3 = r3.iterator()
        L11:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r3.next()
            Ud.c r1 = (Ud.c) r1
            int r2 = r1.a()
            if (r2 != 0) goto L24
            goto L11
        L24:
            r0.add(r1)
            goto L11
        L28:
            return r0
    }

    @Override // Ud.a
    public java.util.List<Ud.c> getFlexLinesInternal() {
            r0 = this;
            java.util.List<Ud.c> r0 = r0.f52611M
            return r0
    }

    @Override // Ud.a
    public int getFlexWrap() {
            r0 = this;
            int r0 = r0.f52614b
            return r0
    }

    public int getJustifyContent() {
            r0 = this;
            int r0 = r0.f52615c
            return r0
    }

    @Override // Ud.a
    public int getLargestMainSize() {
            r2 = this;
            java.util.List<Ud.c> r2 = r2.f52611M
            java.util.Iterator r2 = r2.iterator()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
        L8:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r2.next()
            Ud.c r1 = (Ud.c) r1
            int r1 = r1.f22631e
            int r0 = java.lang.Math.max(r0, r1)
            goto L8
        L1b:
            return r0
    }

    @Override // Ud.a
    public int getMaxLine() {
            r0 = this;
            int r0 = r0.f52618f
            return r0
    }

    public int getShowDividerHorizontal() {
            r0 = this;
            int r0 = r0.f52621j
            return r0
    }

    public int getShowDividerVertical() {
            r0 = this;
            int r0 = r0.f52622k
            return r0
    }

    @Override // Ud.a
    public int getSumOfCrossSize() {
            r5 = this;
            java.util.List<Ud.c> r0 = r5.f52611M
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L8:
            if (r1 >= r0) goto L3e
            java.util.List<Ud.c> r3 = r5.f52611M
            java.lang.Object r3 = r3.get(r1)
            Ud.c r3 = (Ud.c) r3
            boolean r4 = r5.q(r1)
            if (r4 == 0) goto L25
            boolean r4 = r5.l()
            if (r4 == 0) goto L22
            int r4 = r5.l
        L20:
            int r2 = r2 + r4
            goto L25
        L22:
            int r4 = r5.f52623x
            goto L20
        L25:
            boolean r4 = r5.r(r1)
            if (r4 == 0) goto L38
            boolean r4 = r5.l()
            if (r4 == 0) goto L35
            int r4 = r5.l
        L33:
            int r2 = r2 + r4
            goto L38
        L35:
            int r4 = r5.f52623x
            goto L33
        L38:
            int r3 = r3.f22633g
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L8
        L3e:
            return r2
    }

    @Override // Ud.a
    public final int h(android.view.View r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ud.a
    public final void i(Ud.c r2) {
            r1 = this;
            boolean r0 = r1.l()
            if (r0 == 0) goto L19
            int r0 = r1.f52622k
            r0 = r0 & 4
            if (r0 <= 0) goto L2b
            int r0 = r2.f22631e
            int r1 = r1.f52623x
            int r0 = r0 + r1
            r2.f22631e = r0
            int r0 = r2.f22632f
            int r0 = r0 + r1
            r2.f22632f = r0
            return
        L19:
            int r0 = r1.f52621j
            r0 = r0 & 4
            if (r0 <= 0) goto L2b
            int r0 = r2.f22631e
            int r1 = r1.l
            int r0 = r0 + r1
            r2.f22631e = r0
            int r0 = r2.f22632f
            int r0 = r0 + r1
            r2.f22632f = r0
        L2b:
            return
    }

    @Override // Ud.a
    public final android.view.View j(int r1) {
            r0 = this;
            android.view.View r0 = r0.o(r1)
            return r0
    }

    @Override // Ud.a
    public final int k(android.view.View r2, int r3, int r4) {
            r1 = this;
            boolean r2 = r1.l()
            r0 = 0
            if (r2 == 0) goto L19
            boolean r2 = r1.p(r3, r4)
            if (r2 == 0) goto Lf
            int r0 = r1.f52623x
        Lf:
            int r2 = r1.f52622k
            r2 = r2 & 4
            if (r2 <= 0) goto L18
            int r1 = r1.f52623x
        L17:
            int r0 = r0 + r1
        L18:
            return r0
        L19:
            boolean r2 = r1.p(r3, r4)
            if (r2 == 0) goto L21
            int r0 = r1.l
        L21:
            int r2 = r1.f52621j
            r2 = r2 & 4
            if (r2 <= 0) goto L2a
            int r1 = r1.l
            goto L17
        L2a:
            return r0
    }

    @Override // Ud.a
    public final boolean l() {
            r1 = this;
            int r1 = r1.f52613a
            r0 = 1
            if (r1 == 0) goto La
            if (r1 != r0) goto L8
            goto La
        L8:
            r1 = 0
            return r1
        La:
            return r0
    }

    public final void m(android.graphics.Canvas r3, int r4, int r5, int r6) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f52619g
            if (r0 != 0) goto L5
            return
        L5:
            int r6 = r6 + r4
            int r1 = r2.l
            int r1 = r1 + r5
            r0.setBounds(r4, r5, r6, r1)
            android.graphics.drawable.Drawable r2 = r2.f52619g
            r2.draw(r3)
            return
    }

    public final void n(android.graphics.Canvas r3, int r4, int r5, int r6) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f52620h
            if (r0 != 0) goto L5
            return
        L5:
            int r1 = r2.f52623x
            int r1 = r1 + r4
            int r6 = r6 + r5
            r0.setBounds(r4, r5, r1, r6)
            android.graphics.drawable.Drawable r2 = r2.f52620h
            r2.draw(r3)
            return
    }

    public final android.view.View o(int r3) {
            r2 = this;
            if (r3 < 0) goto Lf
            int[] r0 = r2.f52624y
            int r1 = r0.length
            if (r3 < r1) goto L8
            goto Lf
        L8:
            r3 = r0[r3]
            android.view.View r2 = r2.getChildAt(r3)
            return r2
        Lf:
            r2 = 0
            return r2
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r7) {
            r6 = this;
            r0 = 1
            android.graphics.drawable.Drawable r1 = r6.f52620h
            if (r1 != 0) goto La
            android.graphics.drawable.Drawable r1 = r6.f52619g
            if (r1 != 0) goto La
            goto L26
        La:
            int r1 = r6.f52621j
            if (r1 != 0) goto L13
            int r1 = r6.f52622k
            if (r1 != 0) goto L13
            goto L26
        L13:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r6.getLayoutDirection()
            int r2 = r6.f52613a
            r3 = 2
            r4 = 0
            if (r2 == 0) goto L50
            if (r2 == r0) goto L41
            if (r2 == r3) goto L33
            r5 = 3
            if (r2 == r5) goto L27
        L26:
            return
        L27:
            if (r1 != r0) goto L2a
            r4 = r0
        L2a:
            int r1 = r6.f52614b
            if (r1 != r3) goto L2f
            r4 = r4 ^ r0
        L2f:
            r6.f(r7, r4, r0)
            return
        L33:
            if (r1 != r0) goto L37
            r1 = r0
            goto L38
        L37:
            r1 = r4
        L38:
            int r2 = r6.f52614b
            if (r2 != r3) goto L3d
            r1 = r1 ^ r0
        L3d:
            r6.f(r7, r1, r4)
            return
        L41:
            if (r1 == r0) goto L45
            r1 = r0
            goto L46
        L45:
            r1 = r4
        L46:
            int r2 = r6.f52614b
            if (r2 != r3) goto L4b
            goto L4c
        L4b:
            r0 = r4
        L4c:
            r6.a(r7, r1, r0)
            return
        L50:
            if (r1 != r0) goto L54
            r1 = r0
            goto L55
        L54:
            r1 = r4
        L55:
            int r2 = r6.f52614b
            if (r2 != r3) goto L5a
            goto L5b
        L5a:
            r0 = r4
        L5b:
            r6.a(r7, r1, r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
            r10 = this;
            r11 = 1
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r10.getLayoutDirection()
            int r1 = r10.f52613a
            r2 = 0
            if (r1 == 0) goto L58
            if (r1 == r11) goto L50
            r3 = 2
            if (r1 == r3) goto L3d
            r4 = 3
            if (r1 != r4) goto L27
            if (r0 != r11) goto L17
            r2 = r11
        L17:
            int r0 = r10.f52614b
            if (r0 != r3) goto L1c
            r2 = r2 ^ r11
        L1c:
            r8 = r2
            r9 = 1
            r3 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r3.t(r4, r5, r6, r7, r8, r9)
            return
        L27:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Invalid flex direction is set: "
            r12.<init>(r13)
            int r10 = r10.f52613a
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r11.<init>(r10)
            throw r11
        L3d:
            if (r0 != r11) goto L40
            r2 = r11
        L40:
            int r0 = r10.f52614b
            if (r0 != r3) goto L45
            r2 = r2 ^ r11
        L45:
            r5 = r2
            r6 = 0
            r0 = r10
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0.t(r1, r2, r3, r4, r5, r6)
            return
        L50:
            if (r0 == r11) goto L53
            goto L54
        L53:
            r11 = r2
        L54:
            r10.s(r11, r12, r13, r14, r15)
            return
        L58:
            if (r0 != r11) goto L5b
            goto L5c
        L5b:
            r11 = r2
        L5c:
            r10.s(r11, r12, r13, r14, r15)
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r17, int r18) {
            r16 = this;
            r0 = r16
            android.util.SparseIntArray r1 = r0.f52609H
            if (r1 != 0) goto L11
            android.util.SparseIntArray r1 = new android.util.SparseIntArray
            int r2 = r0.getChildCount()
            r1.<init>(r2)
            r0.f52609H = r1
        L11:
            android.util.SparseIntArray r1 = r0.f52609H
            com.google.android.flexbox.a r9 = r0.f52610L
            Ud.a r2 = r9.f52687a
            int r3 = r2.getFlexItemCount()
            int r4 = r1.size()
            r10 = 0
            if (r4 == r3) goto L23
            goto L3d
        L23:
            r4 = r10
        L24:
            if (r4 >= r3) goto L53
            android.view.View r5 = r2.d(r4)
            if (r5 != 0) goto L2d
            goto L50
        L2d:
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            Ud.b r5 = (Ud.b) r5
            int r5 = r5.getOrder()
            int r6 = r1.get(r4)
            if (r5 == r6) goto L50
        L3d:
            android.util.SparseIntArray r1 = r0.f52609H
            Ud.a r2 = r9.f52687a
            int r2 = r2.getFlexItemCount()
            java.util.ArrayList r3 = r9.f(r2)
            int[] r1 = com.google.android.flexbox.a.r(r2, r3, r1)
            r0.f52624y = r1
            goto L53
        L50:
            int r4 = r4 + 1
            goto L24
        L53:
            int r1 = r0.f52613a
            com.google.android.flexbox.a$a r11 = r0.f52612Q
            r2 = 0
            r12 = 3
            r13 = 2
            if (r1 == 0) goto Lb5
            r3 = 1
            if (r1 == r3) goto Lb5
            if (r1 == r13) goto L7a
            if (r1 != r12) goto L64
            goto L7a
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid value for the flex direction is set: "
            r2.<init>(r3)
            int r0 = r0.f52613a
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L7a:
            java.util.List<Ud.c> r1 = r0.f52611M
            r1.clear()
            r11.f52692a = r2
            r11.f52693b = r10
            com.google.android.flexbox.a r1 = r0.f52610L
            com.google.android.flexbox.a$a r2 = r0.f52612Q
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 0
            r7 = -1
            r8 = 0
            r4 = r17
            r3 = r18
            r1.b(r2, r3, r4, r5, r6, r7, r8)
            r15 = r4
            r4 = r3
            r3 = r15
            java.util.List<Ud.c> r1 = r11.f52692a
            r0.f52611M = r1
            r9.h(r3, r4, r10)
            int r1 = r0.getPaddingLeft()
            int r2 = r0.getPaddingRight()
            int r2 = r2 + r1
            r9.g(r3, r4, r2)
            r9.u(r10)
            int r1 = r0.f52613a
            int r2 = r11.f52693b
            r0.u(r1, r3, r4, r2)
            return
        Lb5:
            r3 = r17
            r4 = r18
            java.util.List<Ud.c> r1 = r0.f52611M
            r1.clear()
            r11.f52692a = r2
            r11.f52693b = r10
            com.google.android.flexbox.a r1 = r0.f52610L
            com.google.android.flexbox.a$a r2 = r0.f52612Q
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 0
            r7 = -1
            r8 = 0
            r1.b(r2, r3, r4, r5, r6, r7, r8)
            java.util.List<Ud.c> r1 = r11.f52692a
            r0.f52611M = r1
            r9.h(r3, r4, r10)
            int r1 = r0.f52616d
            if (r1 != r12) goto L14d
            java.util.List<Ud.c> r1 = r0.f52611M
            java.util.Iterator r1 = r1.iterator()
        Le0:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L14d
            java.lang.Object r2 = r1.next()
            Ud.c r2 = (Ud.c) r2
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r10
        Lef:
            int r7 = r2.f22634h
            if (r6 >= r7) goto L14a
            int r7 = r2.f22640o
            int r7 = r7 + r6
            android.view.View r7 = r0.o(r7)
            if (r7 == 0) goto L147
            int r8 = r7.getVisibility()
            r12 = 8
            if (r8 != r12) goto L105
            goto L147
        L105:
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            com.google.android.flexbox.FlexboxLayout$a r8 = (com.google.android.flexbox.FlexboxLayout.a) r8
            int r12 = r0.f52614b
            if (r12 == r13) goto L129
            int r12 = r2.l
            int r14 = r7.getBaseline()
            int r12 = r12 - r14
            int r14 = r8.topMargin
            int r12 = java.lang.Math.max(r12, r14)
            int r7 = r7.getMeasuredHeight()
            int r7 = r7 + r12
            int r8 = r8.bottomMargin
            int r7 = r7 + r8
            int r5 = java.lang.Math.max(r5, r7)
            goto L147
        L129:
            int r12 = r2.l
            int r14 = r7.getMeasuredHeight()
            int r12 = r12 - r14
            int r14 = r7.getBaseline()
            int r14 = r14 + r12
            int r12 = r8.bottomMargin
            int r12 = java.lang.Math.max(r14, r12)
            int r7 = r7.getMeasuredHeight()
            int r8 = r8.topMargin
            int r7 = r7 + r8
            int r7 = r7 + r12
            int r5 = java.lang.Math.max(r5, r7)
        L147:
            int r6 = r6 + 1
            goto Lef
        L14a:
            r2.f22633g = r5
            goto Le0
        L14d:
            int r1 = r0.getPaddingTop()
            int r2 = r0.getPaddingBottom()
            int r2 = r2 + r1
            r9.g(r3, r4, r2)
            r9.u(r10)
            int r1 = r0.f52613a
            int r2 = r11.f52693b
            r0.u(r1, r3, r4, r2)
            return
    }

    public final boolean p(int r6, int r7) {
            r5 = this;
            r0 = 1
            r1 = r0
        L2:
            r2 = 0
            if (r1 > r7) goto L2e
            int r3 = r6 - r1
            android.view.View r3 = r5.o(r3)
            if (r3 == 0) goto L2b
            int r3 = r3.getVisibility()
            r4 = 8
            if (r3 == r4) goto L2b
            boolean r6 = r5.l()
            if (r6 == 0) goto L23
            int r5 = r5.f52622k
            r5 = r5 & 2
            if (r5 == 0) goto L22
            return r0
        L22:
            return r2
        L23:
            int r5 = r5.f52621j
            r5 = r5 & 2
            if (r5 == 0) goto L2a
            return r0
        L2a:
            return r2
        L2b:
            int r1 = r1 + 1
            goto L2
        L2e:
            boolean r6 = r5.l()
            if (r6 == 0) goto L3b
            int r5 = r5.f52622k
            r5 = r5 & r0
            if (r5 == 0) goto L3a
            return r0
        L3a:
            return r2
        L3b:
            int r5 = r5.f52621j
            r5 = r5 & r0
            if (r5 == 0) goto L41
            return r0
        L41:
            return r2
    }

    public final boolean q(int r5) {
            r4 = this;
            r0 = 0
            if (r5 < 0) goto L4a
            java.util.List<Ud.c> r1 = r4.f52611M
            int r1 = r1.size()
            if (r5 < r1) goto Lc
            goto L4a
        Lc:
            r1 = r0
        Ld:
            r2 = 1
            if (r1 >= r5) goto L37
            java.util.List<Ud.c> r3 = r4.f52611M
            java.lang.Object r3 = r3.get(r1)
            Ud.c r3 = (Ud.c) r3
            int r3 = r3.a()
            if (r3 <= 0) goto L34
            boolean r5 = r4.l()
            if (r5 == 0) goto L2c
            int r4 = r4.f52621j
            r4 = r4 & 2
            if (r4 == 0) goto L2b
            return r2
        L2b:
            return r0
        L2c:
            int r4 = r4.f52622k
            r4 = r4 & 2
            if (r4 == 0) goto L33
            return r2
        L33:
            return r0
        L34:
            int r1 = r1 + 1
            goto Ld
        L37:
            boolean r5 = r4.l()
            if (r5 == 0) goto L44
            int r4 = r4.f52621j
            r4 = r4 & r2
            if (r4 == 0) goto L43
            return r2
        L43:
            return r0
        L44:
            int r4 = r4.f52622k
            r4 = r4 & r2
            if (r4 == 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final boolean r(int r4) {
            r3 = this;
            r0 = 0
            if (r4 < 0) goto L3d
            java.util.List<Ud.c> r1 = r3.f52611M
            int r1 = r1.size()
            if (r4 < r1) goto Lc
            goto L3d
        Lc:
            r1 = 1
            int r4 = r4 + r1
        Le:
            java.util.List<Ud.c> r2 = r3.f52611M
            int r2 = r2.size()
            if (r4 >= r2) goto L28
            java.util.List<Ud.c> r2 = r3.f52611M
            java.lang.Object r2 = r2.get(r4)
            Ud.c r2 = (Ud.c) r2
            int r2 = r2.a()
            if (r2 <= 0) goto L25
            return r0
        L25:
            int r4 = r4 + 1
            goto Le
        L28:
            boolean r4 = r3.l()
            if (r4 == 0) goto L36
            int r3 = r3.f52621j
            r3 = r3 & 4
            if (r3 == 0) goto L35
            return r1
        L35:
            return r0
        L36:
            int r3 = r3.f52622k
            r3 = r3 & 4
            if (r3 == 0) goto L3d
            return r1
        L3d:
            return r0
    }

    public final void s(boolean r25, int r26, int r27, int r28, int r29) {
            r24 = this;
            r0 = r24
            int r1 = r0.getPaddingLeft()
            int r2 = r0.getPaddingRight()
            int r3 = r29 - r27
            int r4 = r28 - r26
            int r5 = r0.getPaddingBottom()
            int r3 = r3 - r5
            int r5 = r0.getPaddingTop()
            java.util.List<Ud.c> r6 = r0.f52611M
            int r6 = r6.size()
            r8 = 0
        L1e:
            if (r8 >= r6) goto L205
            java.util.List<Ud.c> r9 = r0.f52611M
            java.lang.Object r9 = r9.get(r8)
            r12 = r9
            Ud.c r12 = (Ud.c) r12
            boolean r9 = r0.q(r8)
            if (r9 == 0) goto L33
            int r9 = r0.l
            int r3 = r3 - r9
            int r5 = r5 + r9
        L33:
            r16 = r3
            int r3 = r0.f52615c
            r9 = 4
            r10 = 2
            r11 = 0
            r13 = 1
            if (r3 == 0) goto Lc7
            if (r3 == r13) goto Lbd
            r14 = 1073741824(0x40000000, float:2.0)
            if (r3 == r10) goto Lab
            r15 = 3
            if (r3 == r15) goto L94
            if (r3 == r9) goto L7a
            r14 = 5
            if (r3 != r14) goto L64
            int r3 = r12.a()
            if (r3 == 0) goto L5b
            int r14 = r12.f22631e
            int r14 = r4 - r14
            float r14 = (float) r14
            int r3 = r3 + 1
            float r3 = (float) r3
            float r14 = r14 / r3
            goto L5c
        L5b:
            r14 = r11
        L5c:
            float r3 = (float) r1
            float r3 = r3 + r14
            int r15 = r4 - r2
            float r15 = (float) r15
            float r15 = r15 - r14
            goto Lcc
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.<init>(r3)
            int r0 = r0.f52615c
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L7a:
            int r3 = r12.a()
            if (r3 == 0) goto L88
            int r15 = r12.f22631e
            int r15 = r4 - r15
            float r15 = (float) r15
            float r3 = (float) r3
            float r15 = r15 / r3
            goto L89
        L88:
            r15 = r11
        L89:
            float r3 = (float) r1
            float r14 = r15 / r14
            float r3 = r3 + r14
            int r7 = r4 - r2
            float r7 = (float) r7
            float r7 = r7 - r14
            r14 = r15
            r15 = r7
            goto Lcc
        L94:
            float r3 = (float) r1
            int r7 = r12.a()
            if (r7 == r13) goto L9f
            int r7 = r7 + (-1)
            float r7 = (float) r7
            goto La1
        L9f:
            r7 = 1065353216(0x3f800000, float:1.0)
        La1:
            int r14 = r12.f22631e
            int r14 = r4 - r14
            float r14 = (float) r14
            float r14 = r14 / r7
            int r7 = r4 - r2
            float r15 = (float) r7
            goto Lcc
        Lab:
            float r3 = (float) r1
            int r7 = r12.f22631e
            int r15 = r4 - r7
            float r15 = (float) r15
            float r15 = r15 / r14
            float r3 = r3 + r15
            int r15 = r4 - r2
            float r15 = (float) r15
            int r7 = r4 - r7
            float r7 = (float) r7
            float r7 = r7 / r14
            float r15 = r15 - r7
        Lbb:
            r14 = r11
            goto Lcc
        Lbd:
            int r3 = r12.f22631e
            int r7 = r4 - r3
            int r7 = r7 + r2
            float r7 = (float) r7
            int r3 = r3 - r1
            float r15 = (float) r3
            r3 = r7
            goto Lbb
        Lc7:
            float r3 = (float) r1
            int r7 = r4 - r2
            float r15 = (float) r7
            goto Lbb
        Lcc:
            float r7 = java.lang.Math.max(r14, r11)
            r11 = 0
        Ld1:
            int r14 = r12.f22634h
            if (r11 >= r14) goto L1fa
            int r14 = r12.f22640o
            int r14 = r14 + r11
            android.view.View r17 = r0.o(r14)
            r27 = r9
            if (r17 == 0) goto L1ea
            int r9 = r17.getVisibility()
            r28 = r13
            r13 = 8
            if (r9 != r13) goto Lf4
            r17 = r28
        Lec:
            r21 = r10
            r22 = r11
            r23 = r16
            goto L1ee
        Lf4:
            android.view.ViewGroup$LayoutParams r9 = r17.getLayoutParams()
            com.google.android.flexbox.FlexboxLayout$a r9 = (com.google.android.flexbox.FlexboxLayout.a) r9
            int r13 = r9.leftMargin
            float r13 = (float) r13
            float r3 = r3 + r13
            int r13 = r9.rightMargin
            float r13 = (float) r13
            float r15 = r15 - r13
            boolean r13 = r0.p(r14, r11)
            if (r13 == 0) goto L112
            int r13 = r0.f52623x
            float r14 = (float) r13
            float r3 = r3 + r14
            float r15 = r15 - r14
            r18 = r13
        L10f:
            r19 = r15
            goto L115
        L112:
            r18 = 0
            goto L10f
        L115:
            int r13 = r12.f22634h
            int r13 = r13 + (-1)
            if (r11 != r13) goto L126
            int r13 = r0.f52622k
            r13 = r13 & 4
            if (r13 <= 0) goto L126
            int r13 = r0.f52623x
            r20 = r13
            goto L128
        L126:
            r20 = 0
        L128:
            int r13 = r0.f52614b
            if (r13 != r10) goto L172
            if (r25 == 0) goto L151
            int r13 = java.lang.Math.round(r19)
            int r14 = r17.getMeasuredWidth()
            int r13 = r13 - r14
            int r14 = r17.getMeasuredHeight()
            int r14 = r16 - r14
            int r15 = java.lang.Math.round(r19)
            r21 = r10
            com.google.android.flexbox.a r10 = r0.f52610L
            r22 = r11
            r11 = r17
            r17 = r28
            r10.o(r11, r12, r13, r14, r15, r16)
        L14e:
            r23 = r16
            goto L1b4
        L151:
            r21 = r10
            r22 = r11
            r11 = r17
            r17 = r28
            int r13 = java.lang.Math.round(r3)
            int r10 = r11.getMeasuredHeight()
            int r14 = r16 - r10
            int r10 = java.lang.Math.round(r3)
            int r15 = r11.getMeasuredWidth()
            int r15 = r15 + r10
            com.google.android.flexbox.a r10 = r0.f52610L
            r10.o(r11, r12, r13, r14, r15, r16)
            goto L14e
        L172:
            r21 = r10
            r22 = r11
            r23 = r16
            r11 = r17
            r17 = r28
            if (r25 == 0) goto L199
            int r10 = java.lang.Math.round(r19)
            int r13 = r11.getMeasuredWidth()
            int r13 = r10 - r13
            int r15 = java.lang.Math.round(r19)
            int r10 = r11.getMeasuredHeight()
            int r16 = r10 + r5
            com.google.android.flexbox.a r10 = r0.f52610L
            r14 = r5
            r10.o(r11, r12, r13, r14, r15, r16)
            goto L1b4
        L199:
            r14 = r5
            int r13 = java.lang.Math.round(r3)
            int r5 = java.lang.Math.round(r3)
            int r10 = r11.getMeasuredWidth()
            int r15 = r10 + r5
            int r5 = r11.getMeasuredHeight()
            int r16 = r5 + r14
            com.google.android.flexbox.a r10 = r0.f52610L
            r10.o(r11, r12, r13, r14, r15, r16)
            r5 = r14
        L1b4:
            int r10 = r11.getMeasuredWidth()
            float r10 = (float) r10
            float r10 = r10 + r7
            int r13 = r9.rightMargin
            float r13 = (float) r13
            float r10 = r10 + r13
            float r3 = r3 + r10
            int r10 = r11.getMeasuredWidth()
            float r10 = (float) r10
            float r10 = r10 + r7
            int r9 = r9.leftMargin
            float r9 = (float) r9
            float r10 = r10 + r9
            float r19 = r19 - r10
            if (r25 == 0) goto L1d9
            r13 = 0
            r15 = 0
            r10 = r12
            r14 = r18
            r12 = r20
            r10.b(r11, r12, r13, r14, r15)
        L1d7:
            r12 = r10
            goto L1e7
        L1d9:
            r14 = r18
            r13 = r20
            r9 = 0
            r15 = 0
            r10 = r12
            r12 = r14
            r14 = r13
            r13 = r9
            r10.b(r11, r12, r13, r14, r15)
            goto L1d7
        L1e7:
            r15 = r19
            goto L1ee
        L1ea:
            r17 = r13
            goto Lec
        L1ee:
            int r11 = r22 + 1
            r9 = r27
            r13 = r17
            r10 = r21
            r16 = r23
            goto Ld1
        L1fa:
            r23 = r16
            int r3 = r12.f22633g
            int r5 = r5 + r3
            int r3 = r23 - r3
            int r8 = r8 + 1
            goto L1e
        L205:
            return
    }

    public void setAlignContent(int r2) {
            r1 = this;
            int r0 = r1.f52617e
            if (r0 == r2) goto L9
            r1.f52617e = r2
            r1.requestLayout()
        L9:
            return
    }

    public void setAlignItems(int r2) {
            r1 = this;
            int r0 = r1.f52616d
            if (r0 == r2) goto L9
            r1.f52616d = r2
            r1.requestLayout()
        L9:
            return
    }

    public void setDividerDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.setDividerDrawableHorizontal(r1)
            r0.setDividerDrawableVertical(r1)
            return
    }

    public void setDividerDrawableHorizontal(android.graphics.drawable.Drawable r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f52619g
            if (r2 != r0) goto L5
            return
        L5:
            r1.f52619g = r2
            r0 = 0
            if (r2 == 0) goto L11
            int r2 = r2.getIntrinsicHeight()
            r1.l = r2
            goto L13
        L11:
            r1.l = r0
        L13:
            android.graphics.drawable.Drawable r2 = r1.f52619g
            if (r2 != 0) goto L20
            android.graphics.drawable.Drawable r2 = r1.f52620h
            if (r2 != 0) goto L20
            r2 = 1
            r1.setWillNotDraw(r2)
            goto L23
        L20:
            r1.setWillNotDraw(r0)
        L23:
            r1.requestLayout()
            return
    }

    public void setDividerDrawableVertical(android.graphics.drawable.Drawable r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f52620h
            if (r2 != r0) goto L5
            return
        L5:
            r1.f52620h = r2
            r0 = 0
            if (r2 == 0) goto L11
            int r2 = r2.getIntrinsicWidth()
            r1.f52623x = r2
            goto L13
        L11:
            r1.f52623x = r0
        L13:
            android.graphics.drawable.Drawable r2 = r1.f52619g
            if (r2 != 0) goto L20
            android.graphics.drawable.Drawable r2 = r1.f52620h
            if (r2 != 0) goto L20
            r2 = 1
            r1.setWillNotDraw(r2)
            goto L23
        L20:
            r1.setWillNotDraw(r0)
        L23:
            r1.requestLayout()
            return
    }

    public void setFlexDirection(int r2) {
            r1 = this;
            int r0 = r1.f52613a
            if (r0 == r2) goto L9
            r1.f52613a = r2
            r1.requestLayout()
        L9:
            return
    }

    @Override // Ud.a
    public void setFlexLines(java.util.List<Ud.c> r1) {
            r0 = this;
            r0.f52611M = r1
            return
    }

    public void setFlexWrap(int r2) {
            r1 = this;
            int r0 = r1.f52614b
            if (r0 == r2) goto L9
            r1.f52614b = r2
            r1.requestLayout()
        L9:
            return
    }

    public void setJustifyContent(int r2) {
            r1 = this;
            int r0 = r1.f52615c
            if (r0 == r2) goto L9
            r1.f52615c = r2
            r1.requestLayout()
        L9:
            return
    }

    public void setMaxLine(int r2) {
            r1 = this;
            int r0 = r1.f52618f
            if (r0 == r2) goto L9
            r1.f52618f = r2
            r1.requestLayout()
        L9:
            return
    }

    public void setShowDivider(int r1) {
            r0 = this;
            r0.setShowDividerVertical(r1)
            r0.setShowDividerHorizontal(r1)
            return
    }

    public void setShowDividerHorizontal(int r2) {
            r1 = this;
            int r0 = r1.f52621j
            if (r2 == r0) goto L9
            r1.f52621j = r2
            r1.requestLayout()
        L9:
            return
    }

    public void setShowDividerVertical(int r2) {
            r1 = this;
            int r0 = r1.f52622k
            if (r2 == r0) goto L9
            r1.f52622k = r2
            r1.requestLayout()
        L9:
            return
    }

    public final void t(int r25, int r26, int r27, int r28, boolean r29, boolean r30) {
            r24 = this;
            r0 = r24
            int r1 = r0.getPaddingTop()
            int r2 = r0.getPaddingBottom()
            int r3 = r0.getPaddingRight()
            int r4 = r0.getPaddingLeft()
            int r5 = r27 - r25
            int r6 = r28 - r26
            int r5 = r5 - r3
            java.util.List<Ud.c> r3 = r0.f52611M
            int r3 = r3.size()
            r8 = 0
        L1e:
            if (r8 >= r3) goto L1ef
            java.util.List<Ud.c> r9 = r0.f52611M
            java.lang.Object r9 = r9.get(r8)
            r12 = r9
            Ud.c r12 = (Ud.c) r12
            boolean r9 = r0.q(r8)
            if (r9 == 0) goto L33
            int r9 = r0.f52623x
            int r4 = r4 + r9
            int r5 = r5 - r9
        L33:
            r16 = r5
            int r5 = r0.f52615c
            r9 = 1
            r10 = 4
            r11 = 0
            if (r5 == 0) goto Lc2
            if (r5 == r9) goto Lb8
            r13 = 2
            r14 = 1073741824(0x40000000, float:2.0)
            if (r5 == r13) goto Laa
            r13 = 3
            if (r5 == r13) goto L92
            if (r5 == r10) goto L79
            r13 = 5
            if (r5 != r13) goto L63
            int r5 = r12.a()
            if (r5 == 0) goto L5b
            int r13 = r12.f22631e
            int r13 = r6 - r13
            float r13 = (float) r13
            int r5 = r5 + 1
            float r5 = (float) r5
            float r13 = r13 / r5
            goto L5c
        L5b:
            r13 = r11
        L5c:
            float r5 = (float) r1
            float r5 = r5 + r13
            int r14 = r6 - r2
            float r14 = (float) r14
            float r14 = r14 - r13
            goto Lc7
        L63:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.<init>(r3)
            int r0 = r0.f52615c
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L79:
            int r5 = r12.a()
            if (r5 == 0) goto L87
            int r13 = r12.f22631e
            int r13 = r6 - r13
            float r13 = (float) r13
            float r5 = (float) r5
            float r13 = r13 / r5
            goto L88
        L87:
            r13 = r11
        L88:
            float r5 = (float) r1
            float r14 = r13 / r14
            float r5 = r5 + r14
            int r15 = r6 - r2
            float r15 = (float) r15
            float r14 = r15 - r14
            goto Lc7
        L92:
            float r5 = (float) r1
            int r13 = r12.a()
            if (r13 == r9) goto L9d
            int r13 = r13 + (-1)
            float r13 = (float) r13
            goto L9f
        L9d:
            r13 = 1065353216(0x3f800000, float:1.0)
        L9f:
            int r14 = r12.f22631e
            int r14 = r6 - r14
            float r14 = (float) r14
            float r13 = r14 / r13
            int r14 = r6 - r2
            float r14 = (float) r14
            goto Lc7
        Laa:
            float r5 = (float) r1
            int r13 = r12.f22631e
            int r13 = r6 - r13
            float r13 = (float) r13
            float r13 = r13 / r14
            float r5 = r5 + r13
            int r14 = r6 - r2
            float r14 = (float) r14
            float r14 = r14 - r13
        Lb6:
            r13 = r11
            goto Lc7
        Lb8:
            int r5 = r12.f22631e
            int r13 = r6 - r5
            int r13 = r13 + r2
            float r13 = (float) r13
            int r5 = r5 - r1
            float r14 = (float) r5
            r5 = r13
            goto Lb6
        Lc2:
            float r5 = (float) r1
            int r13 = r6 - r2
            float r14 = (float) r13
            goto Lb6
        Lc7:
            float r18 = java.lang.Math.max(r13, r11)
            r11 = 0
        Lcc:
            int r13 = r12.f22634h
            if (r11 >= r13) goto L1e4
            int r13 = r12.f22640o
            int r13 = r13 + r11
            android.view.View r15 = r0.o(r13)
            if (r15 == 0) goto L1d6
            int r7 = r15.getVisibility()
            r26 = r9
            r9 = 8
            if (r7 != r9) goto Leb
        Le3:
            r21 = r10
            r22 = r11
            r23 = r16
            goto L1da
        Leb:
            android.view.ViewGroup$LayoutParams r7 = r15.getLayoutParams()
            com.google.android.flexbox.FlexboxLayout$a r7 = (com.google.android.flexbox.FlexboxLayout.a) r7
            int r9 = r7.topMargin
            float r9 = (float) r9
            float r5 = r5 + r9
            int r9 = r7.bottomMargin
            float r9 = (float) r9
            float r14 = r14 - r9
            boolean r9 = r0.p(r13, r11)
            if (r9 == 0) goto L107
            int r9 = r0.l
            float r13 = (float) r9
            float r5 = r5 + r13
            float r14 = r14 - r13
        L104:
            r19 = r14
            goto L109
        L107:
            r9 = 0
            goto L104
        L109:
            int r13 = r12.f22634h
            int r13 = r13 + (-1)
            if (r11 != r13) goto L119
            int r13 = r0.f52621j
            r13 = r13 & r10
            if (r13 <= 0) goto L119
            int r13 = r0.l
            r20 = r13
            goto L11b
        L119:
            r20 = 0
        L11b:
            if (r29 == 0) goto L162
            if (r30 == 0) goto L142
            int r13 = r15.getMeasuredWidth()
            int r14 = r16 - r13
            int r13 = java.lang.Math.round(r19)
            int r17 = r15.getMeasuredHeight()
            int r13 = r13 - r17
            int r17 = java.lang.Math.round(r19)
            r21 = r10
            com.google.android.flexbox.a r10 = r0.f52610L
            r22 = r11
            r11 = r15
            r15 = r13
            r13 = 1
            r10.p(r11, r12, r13, r14, r15, r16, r17)
        L13f:
            r23 = r16
            goto L1a3
        L142:
            r21 = r10
            r22 = r11
            r11 = r15
            int r10 = r11.getMeasuredWidth()
            int r14 = r16 - r10
            int r15 = java.lang.Math.round(r5)
            int r10 = java.lang.Math.round(r5)
            int r13 = r11.getMeasuredHeight()
            int r17 = r13 + r10
            com.google.android.flexbox.a r10 = r0.f52610L
            r13 = 1
            r10.p(r11, r12, r13, r14, r15, r16, r17)
            goto L13f
        L162:
            r21 = r10
            r22 = r11
            r11 = r15
            r23 = r16
            if (r30 == 0) goto L187
            int r10 = java.lang.Math.round(r19)
            int r13 = r11.getMeasuredHeight()
            int r15 = r10 - r13
            int r10 = r11.getMeasuredWidth()
            int r16 = r10 + r4
            int r17 = java.lang.Math.round(r19)
            com.google.android.flexbox.a r10 = r0.f52610L
            r13 = 0
            r14 = r4
            r10.p(r11, r12, r13, r14, r15, r16, r17)
            goto L1a3
        L187:
            r14 = r4
            int r15 = java.lang.Math.round(r5)
            int r4 = r11.getMeasuredWidth()
            int r16 = r4 + r14
            int r4 = java.lang.Math.round(r5)
            int r10 = r11.getMeasuredHeight()
            int r17 = r10 + r4
            com.google.android.flexbox.a r10 = r0.f52610L
            r13 = 0
            r10.p(r11, r12, r13, r14, r15, r16, r17)
            r4 = r14
        L1a3:
            int r10 = r11.getMeasuredHeight()
            float r10 = (float) r10
            float r10 = r10 + r18
            int r13 = r7.bottomMargin
            float r13 = (float) r13
            float r10 = r10 + r13
            float r5 = r5 + r10
            int r10 = r11.getMeasuredHeight()
            float r10 = (float) r10
            float r10 = r10 + r18
            int r7 = r7.topMargin
            float r7 = (float) r7
            float r10 = r10 + r7
            float r19 = r19 - r10
            if (r30 == 0) goto L1c9
            r10 = r12
            r12 = 0
            r14 = 0
            r15 = r9
            r13 = r20
            r10.b(r11, r12, r13, r14, r15)
        L1c7:
            r12 = r10
            goto L1d3
        L1c9:
            r13 = r9
            r10 = r12
            r15 = r20
            r12 = 0
            r14 = 0
            r10.b(r11, r12, r13, r14, r15)
            goto L1c7
        L1d3:
            r14 = r19
            goto L1da
        L1d6:
            r26 = r9
            goto Le3
        L1da:
            int r11 = r22 + 1
            r9 = r26
            r10 = r21
            r16 = r23
            goto Lcc
        L1e4:
            r23 = r16
            int r5 = r12.f22633g
            int r4 = r4 + r5
            int r5 = r23 - r5
            int r8 = r8 + 1
            goto L1e
        L1ef:
            return
    }

    public final void u(int r9, int r10, int r11, int r12) {
            r8 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r10)
            int r1 = android.view.View.MeasureSpec.getSize(r10)
            int r2 = android.view.View.MeasureSpec.getMode(r11)
            int r3 = android.view.View.MeasureSpec.getSize(r11)
            if (r9 == 0) goto L3b
            r4 = 1
            if (r9 == r4) goto L3b
            r4 = 2
            if (r9 == r4) goto L28
            r4 = 3
            if (r9 != r4) goto L1c
            goto L28
        L1c:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Invalid flex direction: "
            java.lang.String r9 = F9.c.a(r9, r10)
            r8.<init>(r9)
            throw r8
        L28:
            int r9 = r8.getLargestMainSize()
            int r4 = r8.getSumOfCrossSize()
            int r5 = r8.getPaddingLeft()
            int r5 = r5 + r4
            int r4 = r8.getPaddingRight()
            int r4 = r4 + r5
            goto L4d
        L3b:
            int r9 = r8.getSumOfCrossSize()
            int r4 = r8.getPaddingTop()
            int r4 = r4 + r9
            int r9 = r8.getPaddingBottom()
            int r9 = r9 + r4
            int r4 = r8.getLargestMainSize()
        L4d:
            r5 = 16777216(0x1000000, float:2.3509887E-38)
            r6 = 1073741824(0x40000000, float:2.0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r7) goto L75
            if (r0 == 0) goto L70
            if (r0 != r6) goto L64
            if (r1 >= r4) goto L5f
            int r12 = android.view.View.combineMeasuredStates(r12, r5)
        L5f:
            int r10 = android.view.View.resolveSizeAndState(r1, r10, r12)
            goto L81
        L64:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Unknown width mode is set: "
            java.lang.String r9 = F9.c.a(r0, r9)
            r8.<init>(r9)
            throw r8
        L70:
            int r10 = android.view.View.resolveSizeAndState(r4, r10, r12)
            goto L81
        L75:
            if (r1 >= r4) goto L7c
            int r12 = android.view.View.combineMeasuredStates(r12, r5)
            goto L7d
        L7c:
            r1 = r4
        L7d:
            int r10 = android.view.View.resolveSizeAndState(r1, r10, r12)
        L81:
            r0 = 256(0x100, float:3.59E-43)
            if (r2 == r7) goto La5
            if (r2 == 0) goto La0
            if (r2 != r6) goto L94
            if (r3 >= r9) goto L8f
            int r12 = android.view.View.combineMeasuredStates(r12, r0)
        L8f:
            int r9 = android.view.View.resolveSizeAndState(r3, r11, r12)
            goto Lb1
        L94:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Unknown height mode is set: "
            java.lang.String r9 = F9.c.a(r2, r9)
            r8.<init>(r9)
            throw r8
        La0:
            int r9 = android.view.View.resolveSizeAndState(r9, r11, r12)
            goto Lb1
        La5:
            if (r3 >= r9) goto Lac
            int r12 = android.view.View.combineMeasuredStates(r12, r0)
            goto Lad
        Lac:
            r3 = r9
        Lad:
            int r9 = android.view.View.resolveSizeAndState(r3, r11, r12)
        Lb1:
            r8.setMeasuredDimension(r10, r9)
            return
    }
}
