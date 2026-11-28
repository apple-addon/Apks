package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p424uf.f f76964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p424uf.g f76965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p424uf.h f76966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p289o.g f76967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public uf.j.b f76968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public uf.j.a f76969f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(android.view.MenuItem r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a(android.view.MenuItem r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends G2.a {
        public static final android.os.Parcelable.Creator<uf.j.c> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.os.Bundle f76970c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<uf.j.c> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    uf.j$c r1 = new uf.j$c
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final uf.j.c createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    uf.j$c r0 = new uf.j$c
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    uf.j$c[] r0 = new uf.j.c[r1]
                    return r0
            }
        }

        static {
                uf.j$c$a r0 = new uf.j$c$a
                r0.<init>()
                uf.j.c.CREATOR = r0
                return
        }

        public c(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                if (r2 != 0) goto Lb
                java.lang.Class<uf.j$c> r2 = uf.j.c.class
                java.lang.ClassLoader r2 = r2.getClassLoader()
            Lb:
                android.os.Bundle r1 = r1.readBundle(r2)
                r0.f76970c = r1
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                android.os.Bundle r0 = r0.f76970c
                r1.writeBundle(r0)
                return
        }
    }

    public j(android.content.Context r13, android.util.AttributeSet r14, int r15) {
            r12 = this;
            r4 = 2132083918(0x7f1504ce, float:1.9807992E38)
            android.content.Context r13 = If.a.a(r13, r14, r15, r4)
            r12.<init>(r13, r14, r15)
            uf.h r13 = new uf.h
            r13.<init>()
            r6 = 0
            r13.f76959b = r6
            r12.f76966c = r13
            android.content.Context r0 = r12.getContext()
            int[] r2 = We.a.f25015K
            r7 = 12
            r8 = 10
            int[] r5 = new int[]{r7, r8}
            r1 = r14
            r3 = r15
            q.X r14 = p365rf.x.e(r0, r1, r2, r3, r4, r5)
            uf.f r15 = new uf.f
            java.lang.Class r2 = r12.getClass()
            int r5 = r12.getMaxItemCount()
            r15.<init>(r0, r2, r5)
            r12.f76964a = r15
            cf.b r2 = new cf.b
            r2.<init>(r0)
            r12.f76965b = r2
            r13.f76958a = r2
            r5 = 1
            r13.f76960c = r5
            r2.setPresenter(r13)
            android.content.Context r9 = r15.f29429a
            r15.b(r13, r9)
            r12.getContext()
            uf.g r9 = r13.f76958a
            r9.f76953j0 = r15
            android.content.res.TypedArray r9 = r14.f68786b
            r10 = 6
            boolean r11 = r9.hasValue(r10)
            if (r11 == 0) goto L63
            android.content.res.ColorStateList r10 = r14.a(r10)
            r2.setIconTintList(r10)
            goto L6a
        L63:
            android.content.res.ColorStateList r10 = r2.c()
            r2.setIconTintList(r10)
        L6a:
            android.content.res.Resources r10 = r12.getResources()
            r11 = 2131166360(0x7f070498, float:1.7946963E38)
            int r10 = r10.getDimensionPixelSize(r11)
            r11 = 5
            int r10 = r9.getDimensionPixelSize(r11, r10)
            r12.setItemIconSize(r10)
            boolean r10 = r9.hasValue(r7)
            if (r10 == 0) goto L8a
            int r7 = r9.getResourceId(r7, r6)
            r12.setItemTextAppearanceInactive(r7)
        L8a:
            boolean r7 = r9.hasValue(r8)
            if (r7 == 0) goto L97
            int r7 = r9.getResourceId(r8, r6)
            r12.setItemTextAppearanceActive(r7)
        L97:
            r7 = 11
            boolean r7 = r9.getBoolean(r7, r5)
            r12.setItemTextAppearanceActiveBoldEnabled(r7)
            r7 = 13
            boolean r8 = r9.hasValue(r7)
            if (r8 == 0) goto Laf
            android.content.res.ColorStateList r7 = r14.a(r7)
            r12.setItemTextColor(r7)
        Laf:
            android.graphics.drawable.Drawable r7 = r12.getBackground()
            android.content.res.ColorStateList r8 = p284nf.a.a(r7)
            if (r7 == 0) goto Lbb
            if (r8 == 0) goto Ld5
        Lbb:
            Bf.j$a r1 = Bf.j.c(r0, r1, r3, r4)
            Bf.j r1 = r1.a()
            Bf.g r3 = new Bf.g
            r3.<init>(r1)
            if (r8 == 0) goto Lcd
            r3.m(r8)
        Lcd:
            r3.k(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r12.setBackground(r3)
        Ld5:
            r1 = 8
            boolean r3 = r9.hasValue(r1)
            if (r3 == 0) goto Le4
            int r1 = r9.getDimensionPixelSize(r1, r6)
            r12.setItemPaddingTop(r1)
        Le4:
            r1 = 7
            boolean r3 = r9.hasValue(r1)
            if (r3 == 0) goto Lf2
            int r1 = r9.getDimensionPixelSize(r1, r6)
            r12.setItemPaddingBottom(r1)
        Lf2:
            boolean r1 = r9.hasValue(r6)
            if (r1 == 0) goto Lff
            int r1 = r9.getDimensionPixelSize(r6, r6)
            r12.setActiveIndicatorLabelPadding(r1)
        Lff:
            r1 = 2
            boolean r3 = r9.hasValue(r1)
            if (r3 == 0) goto L10e
            int r3 = r9.getDimensionPixelSize(r1, r6)
            float r3 = (float) r3
            r12.setElevation(r3)
        L10e:
            android.content.res.ColorStateList r3 = p480xf.c.b(r0, r14, r5)
            android.graphics.drawable.Drawable r4 = r12.getBackground()
            android.graphics.drawable.Drawable r4 = r4.mutate()
            r4.setTintList(r3)
            r3 = 14
            r4 = -1
            int r3 = r9.getInteger(r3, r4)
            r12.setLabelVisibilityMode(r3)
            r3 = 4
            int r4 = r9.getResourceId(r3, r6)
            if (r4 == 0) goto L132
            r2.setItemBackgroundRes(r4)
            goto L13b
        L132:
            r4 = 9
            android.content.res.ColorStateList r4 = p480xf.c.b(r0, r14, r4)
            r12.setItemRippleColor(r4)
        L13b:
            r4 = 3
            int r7 = r9.getResourceId(r4, r6)
            if (r7 == 0) goto L179
            r12.setItemActiveIndicatorEnabled(r5)
            int[] r8 = We.a.f25014J
            android.content.res.TypedArray r7 = r0.obtainStyledAttributes(r7, r8)
            int r8 = r7.getDimensionPixelSize(r5, r6)
            r12.setItemActiveIndicatorWidth(r8)
            int r8 = r7.getDimensionPixelSize(r6, r6)
            r12.setItemActiveIndicatorHeight(r8)
            int r4 = r7.getDimensionPixelOffset(r4, r6)
            r12.setItemActiveIndicatorMarginHorizontal(r4)
            android.content.res.ColorStateList r1 = p480xf.c.a(r0, r7, r1)
            r12.setItemActiveIndicatorColor(r1)
            int r1 = r7.getResourceId(r3, r6)
            Bf.j$a r0 = Bf.j.a(r0, r1, r6)
            Bf.j r0 = r0.a()
            r12.setItemActiveIndicatorShapeAppearance(r0)
            r7.recycle()
        L179:
            r0 = 15
            boolean r1 = r9.hasValue(r0)
            if (r1 == 0) goto L193
            int r0 = r9.getResourceId(r0, r6)
            r13.f76959b = r5
            android.view.MenuInflater r1 = r12.getMenuInflater()
            r1.inflate(r0, r15)
            r13.f76959b = r6
            r13.j(r5)
        L193:
            r14.g()
            r12.addView(r2)
            uf.i r13 = new uf.i
            com.google.android.material.bottomnavigation.BottomNavigationView r12 = (com.google.android.material.bottomnavigation.BottomNavigationView) r12
            r13.<init>(r12)
            r15.f29433e = r13
            return
    }

    private android.view.MenuInflater getMenuInflater() {
            r2 = this;
            o.g r0 = r2.f76967d
            if (r0 != 0) goto Lf
            o.g r0 = new o.g
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.f76967d = r0
        Lf:
            o.g r2 = r2.f76967d
            return r2
    }

    public int getActiveIndicatorLabelPadding() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getActiveIndicatorLabelPadding()
            return r0
    }

    public android.content.res.ColorStateList getItemActiveIndicatorColor() {
            r0 = this;
            uf.g r0 = r0.f76965b
            android.content.res.ColorStateList r0 = r0.getItemActiveIndicatorColor()
            return r0
    }

    public int getItemActiveIndicatorHeight() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemActiveIndicatorHeight()
            return r0
    }

    public int getItemActiveIndicatorMarginHorizontal() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemActiveIndicatorMarginHorizontal()
            return r0
    }

    public Bf.j getItemActiveIndicatorShapeAppearance() {
            r0 = this;
            uf.g r0 = r0.f76965b
            Bf.j r0 = r0.getItemActiveIndicatorShapeAppearance()
            return r0
    }

    public int getItemActiveIndicatorWidth() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemActiveIndicatorWidth()
            return r0
    }

    public android.graphics.drawable.Drawable getItemBackground() {
            r0 = this;
            uf.g r0 = r0.f76965b
            android.graphics.drawable.Drawable r0 = r0.getItemBackground()
            return r0
    }

    @java.lang.Deprecated
    public int getItemBackgroundResource() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemBackgroundRes()
            return r0
    }

    public int getItemIconSize() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemIconSize()
            return r0
    }

    public android.content.res.ColorStateList getItemIconTintList() {
            r0 = this;
            uf.g r0 = r0.f76965b
            android.content.res.ColorStateList r0 = r0.getIconTintList()
            return r0
    }

    public int getItemPaddingBottom() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemPaddingBottom()
            return r0
    }

    public int getItemPaddingTop() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemPaddingTop()
            return r0
    }

    public android.content.res.ColorStateList getItemRippleColor() {
            r0 = this;
            uf.g r0 = r0.f76965b
            android.content.res.ColorStateList r0 = r0.getItemRippleColor()
            return r0
    }

    public int getItemTextAppearanceActive() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemTextAppearanceActive()
            return r0
    }

    public int getItemTextAppearanceInactive() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getItemTextAppearanceInactive()
            return r0
    }

    public android.content.res.ColorStateList getItemTextColor() {
            r0 = this;
            uf.g r0 = r0.f76965b
            android.content.res.ColorStateList r0 = r0.getItemTextColor()
            return r0
    }

    public int getLabelVisibilityMode() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getLabelVisibilityMode()
            return r0
    }

    public abstract int getMaxItemCount();

    public android.view.Menu getMenu() {
            r0 = this;
            uf.f r0 = r0.f76964a
            return r0
    }

    public androidx.appcompat.view.menu.k getMenuView() {
            r0 = this;
            uf.g r0 = r0.f76965b
            return r0
    }

    public p424uf.h getPresenter() {
            r0 = this;
            uf.h r0 = r0.f76966c
            return r0
    }

    public int getSelectedItemId() {
            r0 = this;
            uf.g r0 = r0.f76965b
            int r0 = r0.getSelectedItemId()
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            N5.b0.l(r0)
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof uf.j.c
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            uf.j$c r2 = (uf.j.c) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            uf.f r1 = r1.f76964a
            android.os.Bundle r2 = r2.f76970c
            r1.t(r2)
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            uf.j$c r1 = new uf.j$c
            r1.<init>(r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.f76970c = r0
            uf.f r2 = r2.f76964a
            r2.v(r0)
            return r1
    }

    public void setActiveIndicatorLabelPadding(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setActiveIndicatorLabelPadding(r1)
            return
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            N5.b0.j(r0, r1)
            return
    }

    public void setItemActiveIndicatorColor(android.content.res.ColorStateList r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemActiveIndicatorColor(r1)
            return
    }

    public void setItemActiveIndicatorEnabled(boolean r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemActiveIndicatorEnabled(r1)
            return
    }

    public void setItemActiveIndicatorHeight(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemActiveIndicatorHeight(r1)
            return
    }

    public void setItemActiveIndicatorMarginHorizontal(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemActiveIndicatorMarginHorizontal(r1)
            return
    }

    public void setItemActiveIndicatorShapeAppearance(Bf.j r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemActiveIndicatorShapeAppearance(r1)
            return
    }

    public void setItemActiveIndicatorWidth(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemActiveIndicatorWidth(r1)
            return
    }

    public void setItemBackground(android.graphics.drawable.Drawable r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemBackground(r1)
            return
    }

    public void setItemBackgroundResource(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemBackgroundRes(r1)
            return
    }

    public void setItemIconSize(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemIconSize(r1)
            return
    }

    public void setItemIconSizeRes(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            r1.setItemIconSize(r2)
            return
    }

    public void setItemIconTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setIconTintList(r1)
            return
    }

    public void setItemPaddingBottom(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemPaddingBottom(r1)
            return
    }

    public void setItemPaddingTop(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemPaddingTop(r1)
            return
    }

    public void setItemRippleColor(android.content.res.ColorStateList r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemRippleColor(r1)
            return
    }

    public void setItemTextAppearanceActive(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemTextAppearanceActive(r1)
            return
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemTextAppearanceActiveBoldEnabled(r1)
            return
    }

    public void setItemTextAppearanceInactive(int r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemTextAppearanceInactive(r1)
            return
    }

    public void setItemTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            uf.g r0 = r0.f76965b
            r0.setItemTextColor(r1)
            return
    }

    public void setLabelVisibilityMode(int r3) {
            r2 = this;
            uf.g r0 = r2.f76965b
            int r1 = r0.getLabelVisibilityMode()
            if (r1 == r3) goto L11
            r0.setLabelVisibilityMode(r3)
            uf.h r2 = r2.f76966c
            r3 = 0
            r2.j(r3)
        L11:
            return
    }

    public void setOnItemReselectedListener(uf.j.a r1) {
            r0 = this;
            r0.f76969f = r1
            return
    }

    public void setOnItemSelectedListener(uf.j.b r1) {
            r0 = this;
            r0.f76968e = r1
            return
    }

    public void setSelectedItemId(int r3) {
            r2 = this;
            uf.f r0 = r2.f76964a
            android.view.MenuItem r3 = r0.findItem(r3)
            if (r3 == 0) goto L15
            uf.h r2 = r2.f76966c
            r1 = 0
            boolean r2 = r0.q(r3, r2, r1)
            if (r2 != 0) goto L15
            r2 = 1
            r3.setChecked(r2)
        L15:
            return
    }
}
