package com.google.android.material.floatingactionbutton;

import Bf.j;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p365rf.C6256d;
import p365rf.x;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final b f54756n0 = new b(Float.class, "width");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final c f54757o0 = new c(Float.class, "height");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final d f54758p0 = new d(Float.class, "paddingStart");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final e f54759q0 = new e(Float.class, "paddingEnd");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f54760V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final f f54761W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final f f54762a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final h f54763b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final g f54764c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f54765d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f54766e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f54767f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ExtendedFloatingActionButtonBehavior f54768g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f54769h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f54770i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f54771j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ColorStateList f54772k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f54773l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f54774m0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements i {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final ViewGroup.LayoutParams a() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int e() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int g() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            view2.getLayoutParams().width = f10.intValue();
            view2.requestLayout();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            view2.getLayoutParams().height = f10.intValue();
            view2.requestLayout();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            return Float.valueOf(view.getPaddingStart());
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            int iIntValue = f10.intValue();
            int paddingTop = view2.getPaddingTop();
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            view2.setPaddingRelative(iIntValue, paddingTop, view2.getPaddingEnd(), view2.getPaddingBottom());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            return Float.valueOf(view.getPaddingEnd());
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            view2.setPaddingRelative(view2.getPaddingStart(), view2.getPaddingTop(), f10.intValue(), view2.getPaddingBottom());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends p344qf.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final i f54779g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f54780h;

        public f(p212k.i iVar, i iVar2, boolean z10) {
            super(ExtendedFloatingActionButton.this, iVar);
            this.f54779g = iVar2;
            this.f54780h = z10;
        }

        @Override // p344qf.g
        public final void b() {
            this.f74298d.f61654a = null;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f54770i0 = false;
            extendedFloatingActionButton.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            i iVar = this.f54779g;
            layoutParams.width = iVar.a().width;
            layoutParams.height = iVar.a().height;
        }

        @Override // p344qf.g
        public final void d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            boolean z10 = this.f54780h;
            extendedFloatingActionButton.f54769h0 = z10;
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!z10) {
                extendedFloatingActionButton.f54773l0 = layoutParams.width;
                extendedFloatingActionButton.f54774m0 = layoutParams.height;
            }
            i iVar = this.f54779g;
            layoutParams.width = iVar.a().width;
            layoutParams.height = iVar.a().height;
            int paddingStart = iVar.getPaddingStart();
            int paddingTop = extendedFloatingActionButton.getPaddingTop();
            int paddingEnd = iVar.getPaddingEnd();
            int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            extendedFloatingActionButton.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
            extendedFloatingActionButton.requestLayout();
        }

        @Override // p344qf.g
        public final boolean e() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return this.f54780h == extendedFloatingActionButton.f54769h0 || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
        }

        @Override // p344qf.g
        public final int f() {
            return this.f54780h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // p344qf.a, p344qf.g
        public final AnimatorSet g() {
            Xe.h hVar = this.f74300f;
            if (hVar == null) {
                if (this.f74299e == null) {
                    this.f74299e = Xe.h.b(this.f74295a, f());
                }
                hVar = this.f74299e;
                hVar.getClass();
            }
            boolean zG = hVar.g("width");
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            i iVar = this.f54779g;
            if (zG) {
                PropertyValuesHolder[] propertyValuesHolderArrE = hVar.e("width");
                propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), iVar.g());
                hVar.h("width", propertyValuesHolderArrE);
            }
            if (hVar.g("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrE2 = hVar.e("height");
                propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), iVar.e());
                hVar.h("height", propertyValuesHolderArrE2);
            }
            if (hVar.g("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrE3 = hVar.e("paddingStart");
                PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE3[0];
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                propertyValuesHolder.setFloatValues(extendedFloatingActionButton.getPaddingStart(), iVar.getPaddingStart());
                hVar.h("paddingStart", propertyValuesHolderArrE3);
            }
            if (hVar.g("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrE4 = hVar.e("paddingEnd");
                PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE4[0];
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                propertyValuesHolder2.setFloatValues(extendedFloatingActionButton.getPaddingEnd(), iVar.getPaddingEnd());
                hVar.h("paddingEnd", propertyValuesHolderArrE4);
            }
            if (hVar.g("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrE5 = hVar.e("labelOpacity");
                boolean z10 = this.f54780h;
                propertyValuesHolderArrE5[0].setFloatValues(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
                hVar.h("labelOpacity", propertyValuesHolderArrE5);
            }
            return a(hVar);
        }

        @Override // p344qf.g
        public final void onAnimationStart(Animator animator) {
            p212k.i iVar = this.f74298d;
            Animator animator2 = (Animator) iVar.f61654a;
            if (animator2 != null) {
                animator2.cancel();
            }
            iVar.f61654a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f54769h0 = this.f54780h;
            extendedFloatingActionButton.f54770i0 = true;
            extendedFloatingActionButton.setHorizontallyScrolling(true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends p344qf.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f54782g;

        public g(p212k.i iVar) {
            super(ExtendedFloatingActionButton.this, iVar);
        }

        @Override // p344qf.g
        public final void b() {
            this.f74298d.f61654a = null;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f54760V = 0;
            if (this.f54782g) {
                return;
            }
            extendedFloatingActionButton.setVisibility(8);
        }

        @Override // p344qf.a, p344qf.g
        public final void c() {
            super.c();
            this.f54782g = true;
        }

        @Override // p344qf.g
        public final void d() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // p344qf.g
        public final boolean e() {
            b bVar = ExtendedFloatingActionButton.f54756n0;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() == 0) {
                if (extendedFloatingActionButton.f54760V != 1) {
                    return false;
                }
            } else if (extendedFloatingActionButton.f54760V == 2) {
                return false;
            }
            return true;
        }

        @Override // p344qf.g
        public final int f() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // p344qf.g
        public final void onAnimationStart(Animator animator) {
            p212k.i iVar = this.f74298d;
            Animator animator2 = (Animator) iVar.f61654a;
            if (animator2 != null) {
                animator2.cancel();
            }
            iVar.f61654a = animator;
            this.f54782g = false;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f54760V = 1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends p344qf.a {
        public h(p212k.i iVar) {
            super(ExtendedFloatingActionButton.this, iVar);
        }

        @Override // p344qf.g
        public final void b() {
            this.f74298d.f61654a = null;
            ExtendedFloatingActionButton.this.f54760V = 0;
        }

        @Override // p344qf.g
        public final void d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.setAlpha(1.0f);
            extendedFloatingActionButton.setScaleY(1.0f);
            extendedFloatingActionButton.setScaleX(1.0f);
        }

        @Override // p344qf.g
        public final boolean e() {
            b bVar = ExtendedFloatingActionButton.f54756n0;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() != 0) {
                if (extendedFloatingActionButton.f54760V != 2) {
                    return false;
                }
            } else if (extendedFloatingActionButton.f54760V == 1) {
                return false;
            }
            return true;
        }

        @Override // p344qf.g
        public final int f() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // p344qf.g
        public final void onAnimationStart(Animator animator) {
            p212k.i iVar = this.f74298d;
            Animator animator2 = (Animator) iVar.f61654a;
            if (animator2 != null) {
                animator2.cancel();
            }
            iVar.f61654a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f54760V = 2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        ViewGroup.LayoutParams a();

        int e();

        int g();

        int getPaddingEnd();

        int getPaddingStart();
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x004d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0053  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[LOOP:0: B:37:0x007e->B:39:0x0084, LOOP_END] */
    public static void e(ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
        p344qf.a aVar;
        AnimatorSet animatorSetG;
        Iterator<Animator.AnimatorListener> it;
        ViewGroup.LayoutParams layoutParams;
        int i11 = 1;
        if (i10 == 0) {
            aVar = extendedFloatingActionButton.f54763b0;
        } else if (i10 == 1) {
            aVar = extendedFloatingActionButton.f54764c0;
        } else if (i10 == 2) {
            aVar = extendedFloatingActionButton.f54761W;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(F9.c.a(i10, "Unknown strategy type: "));
            }
            aVar = extendedFloatingActionButton.f54762a0;
        }
        if (aVar.e()) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (extendedFloatingActionButton.isLaidOut()) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i10 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.f54773l0 = layoutParams.width;
                        extendedFloatingActionButton.f54774m0 = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.f54773l0 = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.f54774m0 = extendedFloatingActionButton.getHeight();
                    }
                }
                extendedFloatingActionButton.measure(0, 0);
                animatorSetG = aVar.g();
                animatorSetG.addListener(new p039bf.d(aVar, i11));
                it = aVar.f74297c.iterator();
                while (it.hasNext()) {
                    animatorSetG.addListener(it.next());
                }
                animatorSetG.start();
                return;
            }
        } else if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.f54771j0) {
                if (!extendedFloatingActionButton.isInEditMode()) {
                    if (i10 == 2) {
                        layoutParams = extendedFloatingActionButton.getLayoutParams();
                        if (layoutParams != null) {
                            extendedFloatingActionButton.f54773l0 = layoutParams.width;
                            extendedFloatingActionButton.f54774m0 = layoutParams.height;
                        } else {
                            extendedFloatingActionButton.f54773l0 = extendedFloatingActionButton.getWidth();
                            extendedFloatingActionButton.f54774m0 = extendedFloatingActionButton.getHeight();
                        }
                    }
                    extendedFloatingActionButton.measure(0, 0);
                    animatorSetG = aVar.g();
                    animatorSetG.addListener(new p039bf.d(aVar, i11));
                    it = aVar.f74297c.iterator();
                    while (it.hasNext()) {
                        animatorSetG.addListener(it.next());
                    }
                    animatorSetG.start();
                    return;
                }
            }
        } else if (extendedFloatingActionButton.f54771j0) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i10 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.f54773l0 = layoutParams.width;
                        extendedFloatingActionButton.f54774m0 = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.f54773l0 = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.f54774m0 = extendedFloatingActionButton.getHeight();
                    }
                }
                extendedFloatingActionButton.measure(0, 0);
                animatorSetG = aVar.g();
                animatorSetG.addListener(new p039bf.d(aVar, i11));
                it = aVar.f74297c.iterator();
                while (it.hasNext()) {
                    animatorSetG.addListener(it.next());
                }
                animatorSetG.start();
                return;
            }
        }
        aVar.d();
    }

    public final void f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.f54768g0;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i10 = this.f54765d0;
        if (i10 >= 0) {
            return i10;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    public Xe.h getExtendMotionSpec() {
        return this.f54762a0.f74300f;
    }

    public Xe.h getHideMotionSpec() {
        return this.f54764c0.f74300f;
    }

    public Xe.h getShowMotionSpec() {
        return this.f54763b0.f74300f;
    }

    public Xe.h getShrinkMotionSpec() {
        return this.f54761W.f74300f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f54769h0 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f54769h0 = false;
            this.f54761W.d();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.f54771j0 = z10;
    }

    public void setExtendMotionSpec(Xe.h hVar) {
        this.f54762a0.f74300f = hVar;
    }

    public void setExtendMotionSpecResource(int i10) {
        setExtendMotionSpec(Xe.h.b(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.f54769h0 == z10) {
            return;
        }
        f fVar = z10 ? this.f54762a0 : this.f54761W;
        if (fVar.e()) {
            return;
        }
        fVar.d();
    }

    public void setHideMotionSpec(Xe.h hVar) {
        this.f54764c0.f74300f = hVar;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(Xe.h.b(getContext(), i10));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.f54769h0 || this.f54770i0) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        this.f54766e0 = getPaddingStart();
        this.f54767f0 = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.f54769h0 || this.f54770i0) {
            return;
        }
        this.f54766e0 = i10;
        this.f54767f0 = i12;
    }

    public void setShowMotionSpec(Xe.h hVar) {
        this.f54763b0.f74300f = hVar;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(Xe.h.b(getContext(), i10));
    }

    public void setShrinkMotionSpec(Xe.h hVar) {
        this.f54761W.f74300f = hVar;
    }

    public void setShrinkMotionSpecResource(int i10) {
        setShrinkMotionSpec(Xe.h.b(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        this.f54772k0 = getTextColors();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f54775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f54776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f54777c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f54776b = false;
            this.f54777c = true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ boolean e(Rect rect, View view) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void h(CoordinatorLayout.f fVar) {
            if (fVar.f30466h == 0) {
                fVar.f30466h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                x(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f30459a instanceof BottomSheetBehavior : false) {
                    y(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            List<View> listE = coordinatorLayout.e(extendedFloatingActionButton);
            int size = listE.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = listE.get(i11);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f30459a instanceof BottomSheetBehavior : false) && y(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (x(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.q(extendedFloatingActionButton, i10);
            return true;
        }

        public final boolean x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f54776b && !this.f54777c) || fVar.f30464f != appBarLayout.getId()) {
                return false;
            }
            if (this.f54775a == null) {
                this.f54775a = new Rect();
            }
            Rect rect = this.f54775a;
            C6256d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f54777c ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f54777c ? 3 : 0);
            }
            return true;
        }

        public final boolean y(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f54776b && !this.f54777c) || fVar.f30464f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f54777c ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, this.f54777c ? 3 : 0);
            }
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25047q);
            this.f54776b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f54777c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, i10);
        this.f54760V = 0;
        p212k.i iVar = new p212k.i();
        h hVar = new h(iVar);
        this.f54763b0 = hVar;
        g gVar = new g(iVar);
        this.f54764c0 = gVar;
        this.f54769h0 = true;
        this.f54770i0 = false;
        this.f54771j0 = false;
        Context context2 = getContext();
        this.f54768g0 = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25046p, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        Xe.h hVarA = Xe.h.a(context2, typedArrayD, 5);
        Xe.h hVarA2 = Xe.h.a(context2, typedArrayD, 4);
        Xe.h hVarA3 = Xe.h.a(context2, typedArrayD, 2);
        Xe.h hVarA4 = Xe.h.a(context2, typedArrayD, 6);
        this.f54765d0 = typedArrayD.getDimensionPixelSize(0, -1);
        int i11 = typedArrayD.getInt(3, 1);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        this.f54766e0 = getPaddingStart();
        this.f54767f0 = getPaddingEnd();
        p212k.i iVar2 = new p212k.i();
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a(this);
        com.google.android.material.floatingactionbutton.b bVar = new com.google.android.material.floatingactionbutton.b(this, aVar);
        com.google.android.material.floatingactionbutton.c cVar = new com.google.android.material.floatingactionbutton.c(this, bVar, aVar);
        boolean z10 = true;
        i iVar3 = aVar;
        if (i11 != 1) {
            i iVar4 = i11 != 2 ? cVar : bVar;
            z10 = true;
            iVar3 = iVar4;
        }
        f fVar = new f(iVar2, iVar3, z10);
        this.f54762a0 = fVar;
        f fVar2 = new f(iVar2, new a(), false);
        this.f54761W = fVar2;
        hVar.f74300f = hVarA;
        gVar.f74300f = hVarA2;
        fVar.f74300f = hVarA3;
        fVar2.f74300f = hVarA4;
        typedArrayD.recycle();
        setShapeAppearanceModel(j.d(context2, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, j.f1347m).a());
        this.f54772k0 = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.f54772k0 = getTextColors();
    }
}
