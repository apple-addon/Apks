package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.drawerlayout.widget.DrawerLayout;
import com.apple.android.music.common.fragment.C11893k;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import nf.C20870a;
import p037Bf.AbstractC0393o;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p037Bf.C0394p;
import p037Bf.C0395q;
import p132G2.AbstractC1485a;
import p186If.C2395a;
import p258M5.RunnableC3621I;
import p279N5.C3874b0;
import p472We.C7477a;
import p491Xe.C7829b;
import p609e.C18191b;
import p742l2.C20117a;
import p771n2.C20727a;
import p784o.C20928g;
import p821q.C21695X;
import p855rf.C22971k;
import p855rf.C22972l;
import p855rf.C22972l.c;
import p855rf.C22972l.h;
import p855rf.C22978r;
import p855rf.C22984x;
import p900uf.C23516b;
import p900uf.C23517c;
import p900uf.ViewTreeObserverOnGlobalLayoutListenerC23525k;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p956xf.C25116c;
import tf.C23331d;
import tf.C23337j;
import tf.InterfaceC23329b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NavigationView extends C22978r implements InterfaceC23329b {

    /* JADX INFO: renamed from: c0 */
    public static final int[] f56369c0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: d0 */
    public static final int[] f56370d0 = {-16842910};

    /* JADX INFO: renamed from: H */
    public final ViewTreeObserverOnGlobalLayoutListenerC23525k f56371H;

    /* JADX INFO: renamed from: L */
    public boolean f56372L;

    /* JADX INFO: renamed from: M */
    public boolean f56373M;

    /* JADX INFO: renamed from: Q */
    public int f56374Q;

    /* JADX INFO: renamed from: T */
    public final boolean f56375T;

    /* JADX INFO: renamed from: U */
    public final int f56376U;

    /* JADX INFO: renamed from: V */
    public final AbstractC0393o f56377V;

    /* JADX INFO: renamed from: W */
    public final C23337j f56378W;

    /* JADX INFO: renamed from: a0 */
    public final C23331d f56379a0;

    /* JADX INFO: renamed from: b0 */
    public final C17636a f56380b0;

    /* JADX INFO: renamed from: h */
    public final C22971k f56381h;

    /* JADX INFO: renamed from: j */
    public final C22972l f56382j;

    /* JADX INFO: renamed from: k */
    public InterfaceC17638c f56383k;

    /* JADX INFO: renamed from: l */
    public final int f56384l;

    /* JADX INFO: renamed from: x */
    public final int[] f56385x;

    /* JADX INFO: renamed from: y */
    public C20928g f56386y;

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17636a extends DrawerLayout.AbstractC8968h {
        public C17636a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC8968h, androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
        /* JADX INFO: renamed from: a */
        public final void mo12112a(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                C23331d c23331d = navigationView.f56379a0;
                Objects.requireNonNull(c23331d);
                view.post(new RunnableC3621I(c23331d, 3));
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC8968h, androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
        /* JADX INFO: renamed from: b */
        public final void mo12113b(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                C23331d c23331d = navigationView.f56379a0;
                C23331d.a aVar = c23331d.f78002a;
                if (aVar != null) {
                    aVar.m29636c(c23331d.f78004c);
                }
                if (!navigationView.f56375T || navigationView.f56374Q == 0) {
                    return;
                }
                navigationView.f56374Q = 0;
                navigationView.m22448h(navigationView.getWidth(), navigationView.getHeight());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17638c {
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17639d extends AbstractC1485a {
        public static final Parcelable.Creator<C17639d> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public Bundle f56389c;

        /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17639d> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17639d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17639d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17639d[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17639d(parcel, null);
            }
        }

        public C17639d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f56389c = parcel.readBundle(classLoader);
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f56389c);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f56386y == null) {
            this.f56386y = new C20928g(getContext());
        }
        return this.f56386y;
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: a */
    public final void mo22247a(C18191b c18191b) {
        int i10 = ((DrawerLayout.C8966f) m22449i().second).f31259a;
        C23337j c23337j = this.f56378W;
        C18191b c18191b2 = c23337j.f78000f;
        c23337j.f78000f = c18191b;
        float f10 = c18191b.f58502c;
        if (c18191b2 != null) {
            c23337j.m29643c(f10, i10, c18191b.f58503d == 0);
        }
        if (this.f56375T) {
            this.f56374Q = C7829b.m10267c(c23337j.f77995a.getInterpolation(f10), 0, this.f56376U);
            m22448h(getWidth(), getHeight());
        }
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: b */
    public final void mo22248b() {
        m22449i();
        this.f56378W.m29641a();
        if (!this.f56375T || this.f56374Q == 0) {
            return;
        }
        this.f56374Q = 0;
        m22448h(getWidth(), getHeight());
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: c */
    public final void mo22249c(C18191b c18191b) {
        m22449i();
        this.f56378W.f78000f = c18191b;
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: d */
    public final void mo22250d() {
        Pair<DrawerLayout, DrawerLayout.C8966f> pairM22449i = m22449i();
        final DrawerLayout drawerLayout = (DrawerLayout) pairM22449i.first;
        C23337j c23337j = this.f56378W;
        C18191b c18191b = c23337j.f78000f;
        c23337j.f78000f = null;
        if (c18191b == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.m12096c(this, true);
            return;
        }
        int i10 = ((DrawerLayout.C8966f) pairM22449i.second).f31259a;
        int i11 = C23517c.f78637a;
        c23337j.m29642b(c18191b, i10, new C23516b(drawerLayout, this), new ValueAnimator.AnimatorUpdateListener() { // from class: uf.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                drawerLayout.setScrimColor(C20727a.m27293i(-1728053248, C7829b.m10267c(valueAnimator.getAnimatedFraction(), C23517c.f78637a, 0)));
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC0393o abstractC0393o = this.f56377V;
        if (abstractC0393o.mo702b()) {
            Path path = abstractC0393o.f1406e;
            if (!path.isEmpty()) {
                canvas.save();
                canvas.clipPath(path);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // p855rf.C22978r
    /* JADX INFO: renamed from: e */
    public final void mo22445e(C24877V c24877v) {
        C22972l c22972l = this.f56382j;
        c22972l.getClass();
        int iM30982d = c24877v.m30982d();
        if (c22972l.f76791b0 != iM30982d) {
            c22972l.f76791b0 = iM30982d;
            int i10 = (c22972l.f76790b.getChildCount() <= 0 && c22972l.f76787Z) ? c22972l.f76791b0 : 0;
            NavigationMenuView navigationMenuView = c22972l.f76788a;
            navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = c22972l.f76788a;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, c24877v.m30979a());
        C24861E.m30918c(c22972l.f76790b, c24877v);
    }

    /* JADX INFO: renamed from: f */
    public final ColorStateList m22446f(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM26662b = C20117a.m26662b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.apple.android.music.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListM26662b.getDefaultColor();
        int[] iArr = f56370d0;
        return new ColorStateList(new int[][]{iArr, f56369c0, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListM26662b.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    /* JADX INFO: renamed from: g */
    public final InsetDrawable m22447g(C21695X c21695x, ColorStateList colorStateList) {
        TypedArray typedArray = c21695x.f70481b;
        C0385g c0385g = new C0385g(C0388j.m676a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0)).m684a());
        c0385g.m667m(colorStateList);
        return new InsetDrawable((Drawable) c0385g, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    public C23337j getBackHelper() {
        return this.f56378W;
    }

    public MenuItem getCheckedItem() {
        return this.f56382j.f76796e.f76808e;
    }

    public int getDividerInsetEnd() {
        return this.f56382j.f76783V;
    }

    public int getDividerInsetStart() {
        return this.f56382j.f76782U;
    }

    public int getHeaderCount() {
        return this.f56382j.f76790b.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f56382j.f76805y;
    }

    public int getItemHorizontalPadding() {
        return this.f56382j.f76778L;
    }

    public int getItemIconPadding() {
        return this.f56382j.f76780Q;
    }

    public ColorStateList getItemIconTintList() {
        return this.f56382j.f76804x;
    }

    public int getItemMaxLines() {
        return this.f56382j.f76789a0;
    }

    public ColorStateList getItemTextColor() {
        return this.f56382j.f76803l;
    }

    public int getItemVerticalPadding() {
        return this.f56382j.f76779M;
    }

    public Menu getMenu() {
        return this.f56381h;
    }

    public int getSubheaderInsetEnd() {
        return this.f56382j.f76785X;
    }

    public int getSubheaderInsetStart() {
        return this.f56382j.f76784W;
    }

    /* JADX INFO: renamed from: h */
    public final void m22448h(int i10, int i11) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.C8966f)) {
            if ((this.f56374Q > 0 || this.f56375T) && (getBackground() instanceof C0385g)) {
                int i12 = ((DrawerLayout.C8966f) getLayoutParams()).f31259a;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                boolean z10 = Gravity.getAbsoluteGravity(i12, getLayoutDirection()) == 3;
                C0385g c0385g = (C0385g) getBackground();
                C0388j.a aVarM682g = c0385g.f1299a.f1313a.m682g();
                aVarM682g.m685c(this.f56374Q);
                if (z10) {
                    aVarM682g.m688f(0.0f);
                    aVarM682g.m686d(0.0f);
                } else {
                    aVarM682g.m689g(0.0f);
                    aVarM682g.m687e(0.0f);
                }
                C0388j c0388jM684a = aVarM682g.m684a();
                c0385g.setShapeAppearanceModel(c0388jM684a);
                AbstractC0393o abstractC0393o = this.f56377V;
                abstractC0393o.f1404c = c0388jM684a;
                abstractC0393o.m703c();
                abstractC0393o.mo701a(this);
                abstractC0393o.f1405d = new RectF(0.0f, 0.0f, i10, i11);
                abstractC0393o.m703c();
                abstractC0393o.mo701a(this);
                abstractC0393o.f1403b = true;
                abstractC0393o.mo701a(this);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final Pair<DrawerLayout, DrawerLayout.C8966f> m22449i() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.C8966f)) {
            return new Pair<>((DrawerLayout) parent, (DrawerLayout.C8966f) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    @Override // p855rf.C22978r, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5967l(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            C23331d c23331d = this.f56379a0;
            if (c23331d.f78002a != null) {
                DrawerLayout drawerLayout = (DrawerLayout) parent;
                C17636a c17636a = this.f56380b0;
                if (c17636a == null) {
                    drawerLayout.getClass();
                } else {
                    ArrayList arrayList = drawerLayout.f31234U;
                    if (arrayList != null) {
                        arrayList.remove(c17636a);
                    }
                }
                drawerLayout.m12094a(c17636a);
                if (DrawerLayout.m12092l(this)) {
                    c23331d.m29633a(true);
                }
            }
        }
    }

    @Override // p855rf.C22978r, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f56371H);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            C17636a c17636a = this.f56380b0;
            if (c17636a == null) {
                drawerLayout.getClass();
                return;
            }
            ArrayList arrayList = drawerLayout.f31234U;
            if (arrayList == null) {
                return;
            }
            arrayList.remove(c17636a);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = this.f56384l;
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), i12), C16311C.BUFFER_FLAG_ENCRYPTED);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C17639d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C17639d c17639d = (C17639d) parcelable;
        super.onRestoreInstanceState(c17639d.f4562a);
        this.f56381h.m11252t(c17639d.f56389c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C17639d c17639d = new C17639d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c17639d.f56389c = bundle;
        this.f56381h.m11254v(bundle);
        return c17639d;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m22448h(i10, i11);
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.f56373M = z10;
    }

    public void setCheckedItem(int i10) {
        MenuItem menuItemFindItem = this.f56381h.findItem(i10);
        if (menuItemFindItem != null) {
            this.f56382j.f76796e.m29309x((C8608h) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76783V = i10;
        c22972l.mo11214j(false);
    }

    public void setDividerInsetStart(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76782U = i10;
        c22972l.mo11214j(false);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C3874b0.m5965j(this, f10);
    }

    public void setForceCompatClippingEnabled(boolean z10) {
        AbstractC0393o abstractC0393o = this.f56377V;
        if (z10 != abstractC0393o.f1402a) {
            abstractC0393o.f1402a = z10;
            abstractC0393o.mo701a(this);
        }
    }

    public void setItemBackground(Drawable drawable) {
        C22972l c22972l = this.f56382j;
        c22972l.f76805y = drawable;
        c22972l.mo11214j(false);
    }

    public void setItemBackgroundResource(int i10) {
        setItemBackground(getContext().getDrawable(i10));
    }

    public void setItemHorizontalPadding(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76778L = i10;
        c22972l.mo11214j(false);
    }

    public void setItemHorizontalPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        C22972l c22972l = this.f56382j;
        c22972l.f76778L = dimensionPixelSize;
        c22972l.mo11214j(false);
    }

    public void setItemIconPadding(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76780Q = i10;
        c22972l.mo11214j(false);
    }

    public void setItemIconPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        C22972l c22972l = this.f56382j;
        c22972l.f76780Q = dimensionPixelSize;
        c22972l.mo11214j(false);
    }

    public void setItemIconSize(int i10) {
        C22972l c22972l = this.f56382j;
        if (c22972l.f76781T != i10) {
            c22972l.f76781T = i10;
            c22972l.f76786Y = true;
            c22972l.mo11214j(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        C22972l c22972l = this.f56382j;
        c22972l.f76804x = colorStateList;
        c22972l.mo11214j(false);
    }

    public void setItemMaxLines(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76789a0 = i10;
        c22972l.mo11214j(false);
    }

    public void setItemTextAppearance(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76801j = i10;
        c22972l.mo11214j(false);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76802k = z10;
        c22972l.mo11214j(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        C22972l c22972l = this.f56382j;
        c22972l.f76803l = colorStateList;
        c22972l.mo11214j(false);
    }

    public void setItemVerticalPadding(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76779M = i10;
        c22972l.mo11214j(false);
    }

    public void setItemVerticalPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        C22972l c22972l = this.f56382j;
        c22972l.f76779M = dimensionPixelSize;
        c22972l.mo11214j(false);
    }

    public void setNavigationItemSelectedListener(InterfaceC17638c interfaceC17638c) {
        this.f56383k = interfaceC17638c;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        C22972l c22972l = this.f56382j;
        if (c22972l != null) {
            c22972l.f76795d0 = i10;
            NavigationMenuView navigationMenuView = c22972l.f76788a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i10);
            }
        }
    }

    public void setSubheaderInsetEnd(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76785X = i10;
        c22972l.mo11214j(false);
    }

    public void setSubheaderInsetStart(int i10) {
        C22972l c22972l = this.f56382j;
        c22972l.f76784W = i10;
        c22972l.mo11214j(false);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.f56372L = z10;
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.navigationViewStyle);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0189 A[PHI: r10
      0x0189: PHI (r10v3 android.graphics.drawable.Drawable) = 
      (r10v2 android.graphics.drawable.Drawable)
      (r10v7 android.graphics.drawable.Drawable)
      (r10v2 android.graphics.drawable.Drawable)
     binds: [B:54:0x014f, B:60:0x0175, B:58:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public NavigationView(Context context, AttributeSet attributeSet, int i10) {
        AbstractC0393o c0394p;
        ColorStateList colorStateListM22446f;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        super(C2395a.m3770a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_NavigationView), attributeSet, i10);
        C22972l c22972l = new C22972l();
        this.f56382j = c22972l;
        this.f56385x = new int[2];
        this.f56372L = true;
        this.f56373M = true;
        this.f56374Q = 0;
        if (Build.VERSION.SDK_INT >= 33) {
            c0394p = new C0395q(this);
        } else {
            c0394p = new C0394p(this);
        }
        this.f56377V = c0394p;
        this.f56378W = new C23337j(this);
        this.f56379a0 = new C23331d(this, this);
        this.f56380b0 = new C17636a();
        Context context2 = getContext();
        C22971k c22971k = new C22971k(context2);
        this.f56381h = c22971k;
        C21695X c21695xM29319e = C22984x.m29319e(context2, attributeSet, C7477a.f25351L, i10, com.apple.android.music.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray typedArray = c21695xM29319e.f70481b;
        if (typedArray.hasValue(1)) {
            Drawable drawableM28382b = c21695xM29319e.m28382b(1);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            setBackground(drawableM28382b);
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        this.f56374Q = dimensionPixelSize;
        this.f56375T = dimensionPixelSize == 0;
        this.f56376U = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.m3_navigation_drawer_layout_corner_size);
        Drawable background = getBackground();
        ColorStateList colorStateListM27437a = C20870a.m27437a(background);
        if (background == null || colorStateListM27437a != null) {
            C0385g c0385g = new C0385g(C0388j.m678c(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_NavigationView).m684a());
            if (colorStateListM27437a != null) {
                c0385g.m667m(colorStateListM27437a);
            }
            c0385g.m665k(context2);
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            setBackground(c0385g);
        }
        if (typedArray.hasValue(8)) {
            setElevation(typedArray.getDimensionPixelSize(8, 0));
        }
        setFitsSystemWindows(typedArray.getBoolean(2, false));
        this.f56384l = typedArray.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListM28381a = typedArray.hasValue(31) ? c21695xM29319e.m28381a(31) : null;
        int resourceId = typedArray.hasValue(34) ? typedArray.getResourceId(34, 0) : 0;
        if (resourceId == 0 && colorStateListM28381a == null) {
            colorStateListM28381a = m22446f(R.attr.textColorSecondary);
        }
        if (typedArray.hasValue(14)) {
            colorStateListM22446f = c21695xM29319e.m28381a(14);
        } else {
            colorStateListM22446f = m22446f(R.attr.textColorSecondary);
        }
        int resourceId2 = typedArray.hasValue(24) ? typedArray.getResourceId(24, 0) : 0;
        boolean z13 = typedArray.getBoolean(25, true);
        if (typedArray.hasValue(13)) {
            setItemIconSize(typedArray.getDimensionPixelSize(13, 0));
        }
        ColorStateList colorStateListM28381a2 = typedArray.hasValue(26) ? c21695xM29319e.m28381a(26) : null;
        if (resourceId2 == 0 && colorStateListM28381a2 == null) {
            colorStateListM28381a2 = m22446f(R.attr.textColorPrimary);
        }
        Drawable drawableM28382b2 = c21695xM29319e.m28382b(10);
        if (drawableM28382b2 == null && (typedArray.hasValue(17) || typedArray.hasValue(18))) {
            drawableM28382b2 = m22447g(c21695xM29319e, C25116c.m31233b(getContext(), c21695xM29319e, 19));
            ColorStateList colorStateListM31233b = C25116c.m31233b(context2, c21695xM29319e, 16);
            if (colorStateListM31233b != null) {
                c22972l.f76777H = new RippleDrawable(colorStateListM31233b, null, m22447g(c21695xM29319e, null));
                i11 = 0;
                c22972l.mo11214j(false);
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        if (typedArray.hasValue(11)) {
            setItemHorizontalPadding(typedArray.getDimensionPixelSize(11, i11));
        }
        if (typedArray.hasValue(27)) {
            setItemVerticalPadding(typedArray.getDimensionPixelSize(27, i11));
        }
        setDividerInsetStart(typedArray.getDimensionPixelSize(6, i11));
        setDividerInsetEnd(typedArray.getDimensionPixelSize(5, i11));
        setSubheaderInsetStart(typedArray.getDimensionPixelSize(33, i11));
        setSubheaderInsetEnd(typedArray.getDimensionPixelSize(32, i11));
        setTopInsetScrimEnabled(typedArray.getBoolean(35, this.f56372L));
        setBottomInsetScrimEnabled(typedArray.getBoolean(4, this.f56373M));
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(12, 0);
        setItemMaxLines(typedArray.getInt(15, 1));
        c22971k.f29856e = new C17637b();
        c22972l.f76794d = 1;
        c22972l.mo11228l(context2, c22971k);
        if (resourceId != 0) {
            c22972l.f76799g = resourceId;
            z10 = false;
            c22972l.mo11214j(false);
        } else {
            z10 = false;
        }
        c22972l.f76800h = colorStateListM28381a;
        c22972l.mo11214j(z10);
        c22972l.f76804x = colorStateListM22446f;
        c22972l.mo11214j(z10);
        int overScrollMode = getOverScrollMode();
        c22972l.f76795d0 = overScrollMode;
        NavigationMenuView navigationMenuView = c22972l.f76788a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            c22972l.f76801j = resourceId2;
            z11 = false;
            c22972l.mo11214j(false);
        } else {
            z11 = false;
        }
        c22972l.f76802k = z13;
        c22972l.mo11214j(z11);
        c22972l.f76803l = colorStateListM28381a2;
        c22972l.mo11214j(z11);
        c22972l.f76805y = drawableM28382b2;
        c22972l.mo11214j(z11);
        c22972l.f76780Q = dimensionPixelSize2;
        c22972l.mo11214j(z11);
        c22971k.m11234b(c22972l, c22971k.f29852a);
        if (c22972l.f76788a == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) c22972l.f76798f.inflate(com.apple.android.music.R.layout.design_navigation_menu, this, z11);
            c22972l.f76788a = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(c22972l.new h(c22972l.f76788a));
            if (c22972l.f76796e == null) {
                C22972l.c cVar = c22972l.new c();
                c22972l.f76796e = cVar;
                cVar.m13539u(true);
            }
            int i12 = c22972l.f76795d0;
            if (i12 != -1) {
                c22972l.f76788a.setOverScrollMode(i12);
            }
            LinearLayout linearLayout = (LinearLayout) c22972l.f76798f.inflate(com.apple.android.music.R.layout.design_navigation_item_header, (ViewGroup) c22972l.f76788a, false);
            c22972l.f76790b = linearLayout;
            WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
            linearLayout.setImportantForAccessibility(2);
            c22972l.f76788a.setAdapter(c22972l.f76796e);
        }
        addView(c22972l.f76788a);
        ?? r10 = 0;
        if (typedArray.hasValue(28)) {
            int resourceId3 = typedArray.getResourceId(28, 0);
            C22972l.c cVar2 = c22972l.f76796e;
            if (cVar2 != null) {
                cVar2.f76809f = true;
            }
            getMenuInflater().inflate(resourceId3, c22971k);
            C22972l.c cVar3 = c22972l.f76796e;
            if (cVar3 != null) {
                z12 = false;
                cVar3.f76809f = false;
            } else {
                z12 = false;
            }
            c22972l.mo11214j(z12);
            r10 = z12;
        }
        if (typedArray.hasValue(9)) {
            c22972l.f76790b.addView(c22972l.f76798f.inflate(typedArray.getResourceId(9, r10), c22972l.f76790b, (boolean) r10));
            NavigationMenuView navigationMenuView3 = c22972l.f76788a;
            navigationMenuView3.setPadding(r10, r10, r10, navigationMenuView3.getPaddingBottom());
        }
        c21695xM29319e.m28385g();
        this.f56371H = new ViewTreeObserverOnGlobalLayoutListenerC23525k(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f56371H);
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f56381h.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f56382j.f76796e.m29309x((C8608h) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17637b implements C8606f.a {
        public C17637b() {
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: a */
        public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
            InterfaceC17638c interfaceC17638c = NavigationView.this.f56383k;
            if (interfaceC17638c == null) {
                return false;
            }
            ((C11893k) interfaceC17638c).m16046a(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: b */
        public final void mo11259b(C8606f c8606f) {
        }
    }
}
