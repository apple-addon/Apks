package com.google.android.material.navigation;

import Bf.o;
import Bf.p;
import Bf.q;
import M5.I;
import N5.b0;
import Xe.b;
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
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.exoplayer2.C;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import p089e.C4946b;
import p289o.g;
import p330q.X;
import p365rf.l;
import p365rf.r;
import p365rf.x;
import p404tf.j;
import p424uf.k;
import p468x2.E;
import p468x2.Q;
import p468x2.V;
import rf.l.c;
import rf.l.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NavigationView extends r implements p404tf.b {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int[] f54908c0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f54909d0 = {-16842910};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final k f54910H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f54911L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f54912M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54913Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f54914T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f54915U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final o f54916V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final j f54917W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p404tf.d f54918a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final a f54919b0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p365rf.k f54920h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f54921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f54922k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f54923x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g f54924y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends DrawerLayout.h {
        public a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
        public final void a(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                p404tf.d dVar = navigationView.f54918a0;
                Objects.requireNonNull(dVar);
                view.post(new I(dVar, 3));
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
        public final void b(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                p404tf.d dVar = navigationView.f54918a0;
                tf.d.a aVar = dVar.f76257a;
                if (aVar != null) {
                    aVar.c(dVar.f76259c);
                }
                if (!navigationView.f54914T || navigationView.f54913Q == 0) {
                    return;
                }
                navigationView.f54913Q = 0;
                navigationView.h(navigationView.getWidth(), navigationView.getHeight());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends G2.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bundle f54927c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new d[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f54927c = parcel.readBundle(classLoader);
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f54927c);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f54924y == null) {
            this.f54924y = new g(getContext());
        }
        return this.f54924y;
    }

    @Override // p404tf.b
    public final void a(C4946b c4946b) {
        int i10 = ((DrawerLayout.f) i().second).f30802a;
        j jVar = this.f54917W;
        C4946b c4946b2 = jVar.f76255f;
        jVar.f76255f = c4946b;
        float f10 = c4946b.f56990c;
        if (c4946b2 != null) {
            jVar.c(f10, i10, c4946b.f56991d == 0);
        }
        if (this.f54914T) {
            this.f54913Q = Xe.b.c(jVar.f76250a.getInterpolation(f10), 0, this.f54915U);
            h(getWidth(), getHeight());
        }
    }

    @Override // p404tf.b
    public final void b() {
        i();
        this.f54917W.a();
        if (!this.f54914T || this.f54913Q == 0) {
            return;
        }
        this.f54913Q = 0;
        h(getWidth(), getHeight());
    }

    @Override // p404tf.b
    public final void c(C4946b c4946b) {
        i();
        this.f54917W.f76255f = c4946b;
    }

    @Override // p404tf.b
    public final void d() {
        Pair<DrawerLayout, DrawerLayout.f> pairI = i();
        final DrawerLayout drawerLayout = (DrawerLayout) pairI.first;
        j jVar = this.f54917W;
        C4946b c4946b = jVar.f76255f;
        jVar.f76255f = null;
        if (c4946b == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.c(this, true);
            return;
        }
        int i10 = ((DrawerLayout.f) pairI.second).f30802a;
        int i11 = p424uf.c.f76883a;
        jVar.b(c4946b, i10, new p424uf.b(drawerLayout, this), new ValueAnimator.AnimatorUpdateListener() { // from class: uf.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                drawerLayout.setScrimColor(p272n2.a.i(-1728053248, b.c(valueAnimator.getAnimatedFraction(), c.f76883a, 0)));
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o oVar = this.f54916V;
        if (oVar.b()) {
            Path path = oVar.f1418e;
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

    @Override // p365rf.r
    public final void e(V v9) {
        l lVar = this.f54921j;
        lVar.getClass();
        int iD = v9.d();
        if (lVar.f75067b0 != iD) {
            lVar.f75067b0 = iD;
            int i10 = (lVar.f75066b.getChildCount() <= 0 && lVar.f75063Z) ? lVar.f75067b0 : 0;
            NavigationMenuView navigationMenuView = lVar.f75064a;
            navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = lVar.f75064a;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, v9.a());
        E.c(lVar.f75066b, v9);
    }

    public final ColorStateList f(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListB = p235l2.a.b(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.apple.android.music.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListB.getDefaultColor();
        int[] iArr = f54909d0;
        return new ColorStateList(new int[][]{iArr, f54908c0, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListB.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    public final InsetDrawable g(X x10, ColorStateList colorStateList) {
        TypedArray typedArray = x10.f68786b;
        Bf.g gVar = new Bf.g(Bf.j.a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0)).a());
        gVar.m(colorStateList);
        return new InsetDrawable((Drawable) gVar, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    public j getBackHelper() {
        return this.f54917W;
    }

    public MenuItem getCheckedItem() {
        return this.f54921j.f75072e.f75083e;
    }

    public int getDividerInsetEnd() {
        return this.f54921j.f75059V;
    }

    public int getDividerInsetStart() {
        return this.f54921j.f75058U;
    }

    public int getHeaderCount() {
        return this.f54921j.f75066b.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f54921j.f75080y;
    }

    public int getItemHorizontalPadding() {
        return this.f54921j.f75054L;
    }

    public int getItemIconPadding() {
        return this.f54921j.f75056Q;
    }

    public ColorStateList getItemIconTintList() {
        return this.f54921j.f75079x;
    }

    public int getItemMaxLines() {
        return this.f54921j.f75065a0;
    }

    public ColorStateList getItemTextColor() {
        return this.f54921j.l;
    }

    public int getItemVerticalPadding() {
        return this.f54921j.f75055M;
    }

    public Menu getMenu() {
        return this.f54920h;
    }

    public int getSubheaderInsetEnd() {
        return this.f54921j.f75061X;
    }

    public int getSubheaderInsetStart() {
        return this.f54921j.f75060W;
    }

    public final void h(int i10, int i11) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.f)) {
            if ((this.f54913Q > 0 || this.f54914T) && (getBackground() instanceof Bf.g)) {
                int i12 = ((DrawerLayout.f) getLayoutParams()).f30802a;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                boolean z10 = Gravity.getAbsoluteGravity(i12, getLayoutDirection()) == 3;
                Bf.g gVar = (Bf.g) getBackground();
                Bf.j.a aVarG = gVar.f1316a.f1329a.g();
                aVarG.c(this.f54913Q);
                if (z10) {
                    aVarG.f(0.0f);
                    aVarG.d(0.0f);
                } else {
                    aVarG.g(0.0f);
                    aVarG.e(0.0f);
                }
                Bf.j jVarA = aVarG.a();
                gVar.setShapeAppearanceModel(jVarA);
                o oVar = this.f54916V;
                oVar.f1416c = jVarA;
                oVar.c();
                oVar.a(this);
                oVar.f1417d = new RectF(0.0f, 0.0f, i10, i11);
                oVar.c();
                oVar.a(this);
                oVar.f1415b = true;
                oVar.a(this);
            }
        }
    }

    public final Pair<DrawerLayout, DrawerLayout.f> i() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.f)) {
            return new Pair<>((DrawerLayout) parent, (DrawerLayout.f) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    @Override // p365rf.r, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0.l(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            p404tf.d dVar = this.f54918a0;
            if (dVar.f76257a != null) {
                DrawerLayout drawerLayout = (DrawerLayout) parent;
                a aVar = this.f54919b0;
                if (aVar == null) {
                    drawerLayout.getClass();
                } else {
                    ArrayList arrayList = drawerLayout.f30778U;
                    if (arrayList != null) {
                        arrayList.remove(aVar);
                    }
                }
                drawerLayout.a(aVar);
                if (DrawerLayout.l(this)) {
                    dVar.a(true);
                }
            }
        }
    }

    @Override // p365rf.r, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f54910H);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            a aVar = this.f54919b0;
            if (aVar == null) {
                drawerLayout.getClass();
                return;
            }
            ArrayList arrayList = drawerLayout.f30778U;
            if (arrayList == null) {
                return;
            }
            arrayList.remove(aVar);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = this.l;
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), i12), C.BUFFER_FLAG_ENCRYPTED);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.f4542a);
        this.f54920h.t(dVar.f54927c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        dVar.f54927c = bundle;
        this.f54920h.v(bundle);
        return dVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        h(i10, i11);
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.f54912M = z10;
    }

    public void setCheckedItem(int i10) {
        MenuItem menuItemFindItem = this.f54920h.findItem(i10);
        if (menuItemFindItem != null) {
            this.f54921j.f75072e.x((h) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i10) {
        l lVar = this.f54921j;
        lVar.f75059V = i10;
        lVar.j(false);
    }

    public void setDividerInsetStart(int i10) {
        l lVar = this.f54921j;
        lVar.f75058U = i10;
        lVar.j(false);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        b0.j(this, f10);
    }

    public void setForceCompatClippingEnabled(boolean z10) {
        o oVar = this.f54916V;
        if (z10 != oVar.f1414a) {
            oVar.f1414a = z10;
            oVar.a(this);
        }
    }

    public void setItemBackground(Drawable drawable) {
        l lVar = this.f54921j;
        lVar.f75080y = drawable;
        lVar.j(false);
    }

    public void setItemBackgroundResource(int i10) {
        setItemBackground(getContext().getDrawable(i10));
    }

    public void setItemHorizontalPadding(int i10) {
        l lVar = this.f54921j;
        lVar.f75054L = i10;
        lVar.j(false);
    }

    public void setItemHorizontalPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        l lVar = this.f54921j;
        lVar.f75054L = dimensionPixelSize;
        lVar.j(false);
    }

    public void setItemIconPadding(int i10) {
        l lVar = this.f54921j;
        lVar.f75056Q = i10;
        lVar.j(false);
    }

    public void setItemIconPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        l lVar = this.f54921j;
        lVar.f75056Q = dimensionPixelSize;
        lVar.j(false);
    }

    public void setItemIconSize(int i10) {
        l lVar = this.f54921j;
        if (lVar.f75057T != i10) {
            lVar.f75057T = i10;
            lVar.f75062Y = true;
            lVar.j(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        l lVar = this.f54921j;
        lVar.f75079x = colorStateList;
        lVar.j(false);
    }

    public void setItemMaxLines(int i10) {
        l lVar = this.f54921j;
        lVar.f75065a0 = i10;
        lVar.j(false);
    }

    public void setItemTextAppearance(int i10) {
        l lVar = this.f54921j;
        lVar.f75077j = i10;
        lVar.j(false);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        l lVar = this.f54921j;
        lVar.f75078k = z10;
        lVar.j(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        l lVar = this.f54921j;
        lVar.l = colorStateList;
        lVar.j(false);
    }

    public void setItemVerticalPadding(int i10) {
        l lVar = this.f54921j;
        lVar.f75055M = i10;
        lVar.j(false);
    }

    public void setItemVerticalPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        l lVar = this.f54921j;
        lVar.f75055M = dimensionPixelSize;
        lVar.j(false);
    }

    public void setNavigationItemSelectedListener(c cVar) {
        this.f54922k = cVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        l lVar = this.f54921j;
        if (lVar != null) {
            lVar.f75071d0 = i10;
            NavigationMenuView navigationMenuView = lVar.f75064a;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i10);
            }
        }
    }

    public void setSubheaderInsetEnd(int i10) {
        l lVar = this.f54921j;
        lVar.f75061X = i10;
        lVar.j(false);
    }

    public void setSubheaderInsetStart(int i10) {
        l lVar = this.f54921j;
        lVar.f75060W = i10;
        lVar.j(false);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.f54911L = z10;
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
        o pVar;
        ColorStateList colorStateListF;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        super(If.a.a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_NavigationView), attributeSet, i10);
        l lVar = new l();
        this.f54921j = lVar;
        this.f54923x = new int[2];
        this.f54911L = true;
        this.f54912M = true;
        this.f54913Q = 0;
        if (Build.VERSION.SDK_INT >= 33) {
            pVar = new q(this);
        } else {
            pVar = new p(this);
        }
        this.f54916V = pVar;
        this.f54917W = new j(this);
        this.f54918a0 = new p404tf.d(this, this);
        this.f54919b0 = new a();
        Context context2 = getContext();
        p365rf.k kVar = new p365rf.k(context2);
        this.f54920h = kVar;
        X xE = x.e(context2, attributeSet, We.a.f25016L, i10, com.apple.android.music.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray typedArray = xE.f68786b;
        if (typedArray.hasValue(1)) {
            Drawable drawableB = xE.b(1);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            setBackground(drawableB);
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        this.f54913Q = dimensionPixelSize;
        this.f54914T = dimensionPixelSize == 0;
        this.f54915U = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.m3_navigation_drawer_layout_corner_size);
        Drawable background = getBackground();
        ColorStateList colorStateListA = p284nf.a.a(background);
        if (background == null || colorStateListA != null) {
            Bf.g gVar = new Bf.g(Bf.j.c(context2, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_NavigationView).a());
            if (colorStateListA != null) {
                gVar.m(colorStateListA);
            }
            gVar.k(context2);
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            setBackground(gVar);
        }
        if (typedArray.hasValue(8)) {
            setElevation(typedArray.getDimensionPixelSize(8, 0));
        }
        setFitsSystemWindows(typedArray.getBoolean(2, false));
        this.l = typedArray.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListA2 = typedArray.hasValue(31) ? xE.a(31) : null;
        int resourceId = typedArray.hasValue(34) ? typedArray.getResourceId(34, 0) : 0;
        if (resourceId == 0 && colorStateListA2 == null) {
            colorStateListA2 = f(R.attr.textColorSecondary);
        }
        if (typedArray.hasValue(14)) {
            colorStateListF = xE.a(14);
        } else {
            colorStateListF = f(R.attr.textColorSecondary);
        }
        int resourceId2 = typedArray.hasValue(24) ? typedArray.getResourceId(24, 0) : 0;
        boolean z13 = typedArray.getBoolean(25, true);
        if (typedArray.hasValue(13)) {
            setItemIconSize(typedArray.getDimensionPixelSize(13, 0));
        }
        ColorStateList colorStateListA3 = typedArray.hasValue(26) ? xE.a(26) : null;
        if (resourceId2 == 0 && colorStateListA3 == null) {
            colorStateListA3 = f(R.attr.textColorPrimary);
        }
        Drawable drawableB2 = xE.b(10);
        if (drawableB2 == null && (typedArray.hasValue(17) || typedArray.hasValue(18))) {
            drawableB2 = g(xE, p480xf.c.b(getContext(), xE, 19));
            ColorStateList colorStateListB = p480xf.c.b(context2, xE, 16);
            if (colorStateListB != null) {
                lVar.f75053H = new RippleDrawable(colorStateListB, null, g(xE, null));
                i11 = 0;
                lVar.j(false);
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
        setTopInsetScrimEnabled(typedArray.getBoolean(35, this.f54911L));
        setBottomInsetScrimEnabled(typedArray.getBoolean(4, this.f54912M));
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(12, 0);
        setItemMaxLines(typedArray.getInt(15, 1));
        kVar.f29433e = new b();
        lVar.f75070d = 1;
        lVar.l(context2, kVar);
        if (resourceId != 0) {
            lVar.f75075g = resourceId;
            z10 = false;
            lVar.j(false);
        } else {
            z10 = false;
        }
        lVar.f75076h = colorStateListA2;
        lVar.j(z10);
        lVar.f75079x = colorStateListF;
        lVar.j(z10);
        int overScrollMode = getOverScrollMode();
        lVar.f75071d0 = overScrollMode;
        NavigationMenuView navigationMenuView = lVar.f75064a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            lVar.f75077j = resourceId2;
            z11 = false;
            lVar.j(false);
        } else {
            z11 = false;
        }
        lVar.f75078k = z13;
        lVar.j(z11);
        lVar.l = colorStateListA3;
        lVar.j(z11);
        lVar.f75080y = drawableB2;
        lVar.j(z11);
        lVar.f75056Q = dimensionPixelSize2;
        lVar.j(z11);
        kVar.b(lVar, kVar.f29429a);
        if (lVar.f75064a == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) lVar.f75074f.inflate(com.apple.android.music.R.layout.design_navigation_menu, this, z11);
            lVar.f75064a = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(lVar.new h(lVar.f75064a));
            if (lVar.f75072e == null) {
                l.c cVar = lVar.new c();
                lVar.f75072e = cVar;
                cVar.u(true);
            }
            int i12 = lVar.f75071d0;
            if (i12 != -1) {
                lVar.f75064a.setOverScrollMode(i12);
            }
            LinearLayout linearLayout = (LinearLayout) lVar.f75074f.inflate(com.apple.android.music.R.layout.design_navigation_item_header, (ViewGroup) lVar.f75064a, false);
            lVar.f75066b = linearLayout;
            WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
            linearLayout.setImportantForAccessibility(2);
            lVar.f75064a.setAdapter(lVar.f75072e);
        }
        addView(lVar.f75064a);
        ?? r10 = 0;
        if (typedArray.hasValue(28)) {
            int resourceId3 = typedArray.getResourceId(28, 0);
            l.c cVar2 = lVar.f75072e;
            if (cVar2 != null) {
                cVar2.f75084f = true;
            }
            getMenuInflater().inflate(resourceId3, kVar);
            l.c cVar3 = lVar.f75072e;
            if (cVar3 != null) {
                z12 = false;
                cVar3.f75084f = false;
            } else {
                z12 = false;
            }
            lVar.j(z12);
            r10 = z12;
        }
        if (typedArray.hasValue(9)) {
            lVar.f75066b.addView(lVar.f75074f.inflate(typedArray.getResourceId(9, r10), lVar.f75066b, (boolean) r10));
            NavigationMenuView navigationMenuView3 = lVar.f75064a;
            navigationMenuView3.setPadding(r10, r10, r10, navigationMenuView3.getPaddingBottom());
        }
        xE.g();
        this.f54910H = new k(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f54910H);
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f54920h.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f54921j.f75072e.x((androidx.appcompat.view.menu.h) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements f.a {
        public b() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(f fVar, MenuItem menuItem) {
            c cVar = NavigationView.this.f54922k;
            if (cVar == null) {
                return false;
            }
            ((com.apple.android.music.common.fragment.k) cVar).a(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(f fVar) {
        }
    }
}
