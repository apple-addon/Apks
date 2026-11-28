package com.google.android.material.floatingactionbutton;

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
import bf.C10020d;
import com.apple.android.music.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p037Bf.C0388j;
import p118F9.C1357c;
import p186If.C2395a;
import p472We.C7477a;
import p491Xe.C7835h;
import p722k.C19614i;
import p834qf.AbstractC22805a;
import p855rf.C22964d;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.InterfaceC8843b {

    /* JADX INFO: renamed from: n0 */
    public static final C17616b f56213n0 = new C17616b(Float.class, "width");

    /* JADX INFO: renamed from: o0 */
    public static final C17617c f56214o0 = new C17617c(Float.class, "height");

    /* JADX INFO: renamed from: p0 */
    public static final C17618d f56215p0 = new C17618d(Float.class, "paddingStart");

    /* JADX INFO: renamed from: q0 */
    public static final C17619e f56216q0 = new C17619e(Float.class, "paddingEnd");

    /* JADX INFO: renamed from: V */
    public int f56217V;

    /* JADX INFO: renamed from: W */
    public final C17620f f56218W;

    /* JADX INFO: renamed from: a0 */
    public final C17620f f56219a0;

    /* JADX INFO: renamed from: b0 */
    public final C17622h f56220b0;

    /* JADX INFO: renamed from: c0 */
    public final C17621g f56221c0;

    /* JADX INFO: renamed from: d0 */
    public final int f56222d0;

    /* JADX INFO: renamed from: e0 */
    public int f56223e0;

    /* JADX INFO: renamed from: f0 */
    public int f56224f0;

    /* JADX INFO: renamed from: g0 */
    public final ExtendedFloatingActionButtonBehavior f56225g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f56226h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f56227i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f56228j0;

    /* JADX INFO: renamed from: k0 */
    public ColorStateList f56229k0;

    /* JADX INFO: renamed from: l0 */
    public int f56230l0;

    /* JADX INFO: renamed from: m0 */
    public int f56231m0;

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17615a implements InterfaceC17623i {
        public C17615a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
        /* JADX INFO: renamed from: a */
        public final ViewGroup.LayoutParams mo22399a() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
        /* JADX INFO: renamed from: e */
        public final int mo22400e() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
        /* JADX INFO: renamed from: g */
        public final int mo22401g() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
        public final int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC17623i
        public final int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17616b extends Property<View, Float> {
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

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C17617c extends Property<View, Float> {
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

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C17618d extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            return Float.valueOf(view.getPaddingStart());
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            int iIntValue = f10.intValue();
            int paddingTop = view2.getPaddingTop();
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            view2.setPaddingRelative(iIntValue, paddingTop, view2.getPaddingEnd(), view2.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C17619e extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            return Float.valueOf(view.getPaddingEnd());
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            view2.setPaddingRelative(view2.getPaddingStart(), view2.getPaddingTop(), f10.intValue(), view2.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C17620f extends AbstractC22805a {

        /* JADX INFO: renamed from: g */
        public final InterfaceC17623i f56236g;

        /* JADX INFO: renamed from: h */
        public final boolean f56237h;

        public C17620f(C19614i c19614i, InterfaceC17623i interfaceC17623i, boolean z10) {
            super(ExtendedFloatingActionButton.this, c19614i);
            this.f56236g = interfaceC17623i;
            this.f56237h = z10;
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: b */
        public final void mo22402b() {
            this.f76011d.f63254a = null;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f56227i0 = false;
            extendedFloatingActionButton.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            InterfaceC17623i interfaceC17623i = this.f56236g;
            layoutParams.width = interfaceC17623i.mo22399a().width;
            layoutParams.height = interfaceC17623i.mo22399a().height;
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: d */
        public final void mo22403d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            boolean z10 = this.f56237h;
            extendedFloatingActionButton.f56226h0 = z10;
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!z10) {
                extendedFloatingActionButton.f56230l0 = layoutParams.width;
                extendedFloatingActionButton.f56231m0 = layoutParams.height;
            }
            InterfaceC17623i interfaceC17623i = this.f56236g;
            layoutParams.width = interfaceC17623i.mo22399a().width;
            layoutParams.height = interfaceC17623i.mo22399a().height;
            int paddingStart = interfaceC17623i.getPaddingStart();
            int paddingTop = extendedFloatingActionButton.getPaddingTop();
            int paddingEnd = interfaceC17623i.getPaddingEnd();
            int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            extendedFloatingActionButton.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
            extendedFloatingActionButton.requestLayout();
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: e */
        public final boolean mo22404e() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return this.f56237h == extendedFloatingActionButton.f56226h0 || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: f */
        public final int mo22405f() {
            return this.f56237h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // p834qf.AbstractC22805a, p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: g */
        public final AnimatorSet mo22406g() {
            C7835h c7835h = this.f76013f;
            if (c7835h == null) {
                if (this.f76012e == null) {
                    this.f76012e = C7835h.m10269b(this.f76008a, mo22405f());
                }
                c7835h = this.f76012e;
                c7835h.getClass();
            }
            boolean zM10274g = c7835h.m10274g("width");
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            InterfaceC17623i interfaceC17623i = this.f56236g;
            if (zM10274g) {
                PropertyValuesHolder[] propertyValuesHolderArrM10272e = c7835h.m10272e("width");
                propertyValuesHolderArrM10272e[0].setFloatValues(extendedFloatingActionButton.getWidth(), interfaceC17623i.mo22401g());
                c7835h.m10275h("width", propertyValuesHolderArrM10272e);
            }
            if (c7835h.m10274g("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrM10272e2 = c7835h.m10272e("height");
                propertyValuesHolderArrM10272e2[0].setFloatValues(extendedFloatingActionButton.getHeight(), interfaceC17623i.mo22400e());
                c7835h.m10275h("height", propertyValuesHolderArrM10272e2);
            }
            if (c7835h.m10274g("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrM10272e3 = c7835h.m10272e("paddingStart");
                PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrM10272e3[0];
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                propertyValuesHolder.setFloatValues(extendedFloatingActionButton.getPaddingStart(), interfaceC17623i.getPaddingStart());
                c7835h.m10275h("paddingStart", propertyValuesHolderArrM10272e3);
            }
            if (c7835h.m10274g("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrM10272e4 = c7835h.m10272e("paddingEnd");
                PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrM10272e4[0];
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                propertyValuesHolder2.setFloatValues(extendedFloatingActionButton.getPaddingEnd(), interfaceC17623i.getPaddingEnd());
                c7835h.m10275h("paddingEnd", propertyValuesHolderArrM10272e4);
            }
            if (c7835h.m10274g("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrM10272e5 = c7835h.m10272e("labelOpacity");
                boolean z10 = this.f56237h;
                propertyValuesHolderArrM10272e5[0].setFloatValues(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
                c7835h.m10275h("labelOpacity", propertyValuesHolderArrM10272e5);
            }
            return m29128a(c7835h);
        }

        @Override // p834qf.InterfaceC22811g
        public final void onAnimationStart(Animator animator) {
            C19614i c19614i = this.f76011d;
            Animator animator2 = (Animator) c19614i.f63254a;
            if (animator2 != null) {
                animator2.cancel();
            }
            c19614i.f63254a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f56226h0 = this.f56237h;
            extendedFloatingActionButton.f56227i0 = true;
            extendedFloatingActionButton.setHorizontallyScrolling(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g */
    /* JADX INFO: compiled from: MusicApp */
    public class C17621g extends AbstractC22805a {

        /* JADX INFO: renamed from: g */
        public boolean f56239g;

        public C17621g(C19614i c19614i) {
            super(ExtendedFloatingActionButton.this, c19614i);
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: b */
        public final void mo22402b() {
            this.f76011d.f63254a = null;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f56217V = 0;
            if (this.f56239g) {
                return;
            }
            extendedFloatingActionButton.setVisibility(8);
        }

        @Override // p834qf.AbstractC22805a, p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: c */
        public final void mo22407c() {
            super.mo22407c();
            this.f56239g = true;
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: d */
        public final void mo22403d() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: e */
        public final boolean mo22404e() {
            C17616b c17616b = ExtendedFloatingActionButton.f56213n0;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() == 0) {
                if (extendedFloatingActionButton.f56217V != 1) {
                    return false;
                }
            } else if (extendedFloatingActionButton.f56217V == 2) {
                return false;
            }
            return true;
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: f */
        public final int mo22405f() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // p834qf.InterfaceC22811g
        public final void onAnimationStart(Animator animator) {
            C19614i c19614i = this.f76011d;
            Animator animator2 = (Animator) c19614i.f63254a;
            if (animator2 != null) {
                animator2.cancel();
            }
            c19614i.f63254a = animator;
            this.f56239g = false;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f56217V = 1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h */
    /* JADX INFO: compiled from: MusicApp */
    public class C17622h extends AbstractC22805a {
        public C17622h(C19614i c19614i) {
            super(ExtendedFloatingActionButton.this, c19614i);
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: b */
        public final void mo22402b() {
            this.f76011d.f63254a = null;
            ExtendedFloatingActionButton.this.f56217V = 0;
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: d */
        public final void mo22403d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.setAlpha(1.0f);
            extendedFloatingActionButton.setScaleY(1.0f);
            extendedFloatingActionButton.setScaleX(1.0f);
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: e */
        public final boolean mo22404e() {
            C17616b c17616b = ExtendedFloatingActionButton.f56213n0;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() != 0) {
                if (extendedFloatingActionButton.f56217V != 2) {
                    return false;
                }
            } else if (extendedFloatingActionButton.f56217V == 1) {
                return false;
            }
            return true;
        }

        @Override // p834qf.InterfaceC22811g
        /* JADX INFO: renamed from: f */
        public final int mo22405f() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // p834qf.InterfaceC22811g
        public final void onAnimationStart(Animator animator) {
            C19614i c19614i = this.f76011d;
            Animator animator2 = (Animator) c19614i.f63254a;
            if (animator2 != null) {
                animator2.cancel();
            }
            c19614i.f63254a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f56217V = 2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17623i {
        /* JADX INFO: renamed from: a */
        ViewGroup.LayoutParams mo22399a();

        /* JADX INFO: renamed from: e */
        int mo22400e();

        /* JADX INFO: renamed from: g */
        int mo22401g();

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
    /* JADX INFO: renamed from: e */
    public static void m22395e(ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
        AbstractC22805a abstractC22805a;
        AnimatorSet animatorSetMo22406g;
        Iterator<Animator.AnimatorListener> it;
        ViewGroup.LayoutParams layoutParams;
        int i11 = 1;
        if (i10 == 0) {
            abstractC22805a = extendedFloatingActionButton.f56220b0;
        } else if (i10 == 1) {
            abstractC22805a = extendedFloatingActionButton.f56221c0;
        } else if (i10 == 2) {
            abstractC22805a = extendedFloatingActionButton.f56218W;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(C1357c.m2282a(i10, "Unknown strategy type: "));
            }
            abstractC22805a = extendedFloatingActionButton.f56219a0;
        }
        if (abstractC22805a.mo22404e()) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (extendedFloatingActionButton.isLaidOut()) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i10 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.f56230l0 = layoutParams.width;
                        extendedFloatingActionButton.f56231m0 = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.f56230l0 = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.f56231m0 = extendedFloatingActionButton.getHeight();
                    }
                }
                extendedFloatingActionButton.measure(0, 0);
                animatorSetMo22406g = abstractC22805a.mo22406g();
                animatorSetMo22406g.addListener(new C10020d(abstractC22805a, i11));
                it = abstractC22805a.f76010c.iterator();
                while (it.hasNext()) {
                    animatorSetMo22406g.addListener(it.next());
                }
                animatorSetMo22406g.start();
                return;
            }
        } else if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.f56228j0) {
                if (!extendedFloatingActionButton.isInEditMode()) {
                    if (i10 == 2) {
                        layoutParams = extendedFloatingActionButton.getLayoutParams();
                        if (layoutParams != null) {
                            extendedFloatingActionButton.f56230l0 = layoutParams.width;
                            extendedFloatingActionButton.f56231m0 = layoutParams.height;
                        } else {
                            extendedFloatingActionButton.f56230l0 = extendedFloatingActionButton.getWidth();
                            extendedFloatingActionButton.f56231m0 = extendedFloatingActionButton.getHeight();
                        }
                    }
                    extendedFloatingActionButton.measure(0, 0);
                    animatorSetMo22406g = abstractC22805a.mo22406g();
                    animatorSetMo22406g.addListener(new C10020d(abstractC22805a, i11));
                    it = abstractC22805a.f76010c.iterator();
                    while (it.hasNext()) {
                        animatorSetMo22406g.addListener(it.next());
                    }
                    animatorSetMo22406g.start();
                    return;
                }
            }
        } else if (extendedFloatingActionButton.f56228j0) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i10 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.f56230l0 = layoutParams.width;
                        extendedFloatingActionButton.f56231m0 = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.f56230l0 = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.f56231m0 = extendedFloatingActionButton.getHeight();
                    }
                }
                extendedFloatingActionButton.measure(0, 0);
                animatorSetMo22406g = abstractC22805a.mo22406g();
                animatorSetMo22406g.addListener(new C10020d(abstractC22805a, i11));
                it = abstractC22805a.f76010c.iterator();
                while (it.hasNext()) {
                    animatorSetMo22406g.addListener(it.next());
                }
                animatorSetMo22406g.start();
                return;
            }
        }
        abstractC22805a.mo22403d();
    }

    /* JADX INFO: renamed from: f */
    public final void m22396f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC8843b
    public CoordinatorLayout.AbstractC8844c<ExtendedFloatingActionButton> getBehavior() {
        return this.f56225g0;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i10 = this.f56222d0;
        if (i10 >= 0) {
            return i10;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    public C7835h getExtendMotionSpec() {
        return this.f56219a0.f76013f;
    }

    public C7835h getHideMotionSpec() {
        return this.f56221c0.f76013f;
    }

    public C7835h getShowMotionSpec() {
        return this.f56220b0.f76013f;
    }

    public C7835h getShrinkMotionSpec() {
        return this.f56218W.f76013f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f56226h0 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f56226h0 = false;
            this.f56218W.mo22403d();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.f56228j0 = z10;
    }

    public void setExtendMotionSpec(C7835h c7835h) {
        this.f56219a0.f76013f = c7835h;
    }

    public void setExtendMotionSpecResource(int i10) {
        setExtendMotionSpec(C7835h.m10269b(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.f56226h0 == z10) {
            return;
        }
        C17620f c17620f = z10 ? this.f56219a0 : this.f56218W;
        if (c17620f.mo22404e()) {
            return;
        }
        c17620f.mo22403d();
    }

    public void setHideMotionSpec(C7835h c7835h) {
        this.f56221c0.f76013f = c7835h;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(C7835h.m10269b(getContext(), i10));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.f56226h0 || this.f56227i0) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        this.f56223e0 = getPaddingStart();
        this.f56224f0 = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.f56226h0 || this.f56227i0) {
            return;
        }
        this.f56223e0 = i10;
        this.f56224f0 = i12;
    }

    public void setShowMotionSpec(C7835h c7835h) {
        this.f56220b0.f76013f = c7835h;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(C7835h.m10269b(getContext(), i10));
    }

    public void setShrinkMotionSpec(C7835h c7835h) {
        this.f56218W.f76013f = c7835h;
    }

    public void setShrinkMotionSpecResource(int i10) {
        setShrinkMotionSpec(C7835h.m10269b(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        this.f56229k0 = getTextColors();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC8844c<T> {

        /* JADX INFO: renamed from: a */
        public Rect f56232a;

        /* JADX INFO: renamed from: b */
        public final boolean f56233b;

        /* JADX INFO: renamed from: c */
        public final boolean f56234c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f56233b = false;
            this.f56234c = true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ boolean mo11612e(Rect rect, View view) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: h */
        public final void mo11615h(CoordinatorLayout.C8847f c8847f) {
            if (c8847f.f30917h == 0) {
                c8847f.f30917h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: i */
        public final boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                m22397x(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.C8847f ? ((CoordinatorLayout.C8847f) layoutParams).f30910a instanceof BottomSheetBehavior : false) {
                    m22398y(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: m */
        public final boolean mo10441m(CoordinatorLayout coordinatorLayout, View view, int i10) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            List<View> listM11601e = coordinatorLayout.m11601e(extendedFloatingActionButton);
            int size = listM11601e.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = listM11601e.get(i11);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.C8847f ? ((CoordinatorLayout.C8847f) layoutParams).f30910a instanceof BottomSheetBehavior : false) && m22398y(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m22397x(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m11605q(extendedFloatingActionButton, i10);
            return true;
        }

        /* JADX INFO: renamed from: x */
        public final boolean m22397x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.C8847f c8847f = (CoordinatorLayout.C8847f) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f56233b && !this.f56234c) || c8847f.f30915f != appBarLayout.getId()) {
                return false;
            }
            if (this.f56232a == null) {
                this.f56232a = new Rect();
            }
            Rect rect = this.f56232a;
            C22964d.m29304a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.m22395e(extendedFloatingActionButton, this.f56234c ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.m22395e(extendedFloatingActionButton, this.f56234c ? 3 : 0);
            }
            return true;
        }

        /* JADX INFO: renamed from: y */
        public final boolean m22398y(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.C8847f c8847f = (CoordinatorLayout.C8847f) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f56233b && !this.f56234c) || c8847f.f30915f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C8847f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.m22395e(extendedFloatingActionButton, this.f56234c ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.m22395e(extendedFloatingActionButton, this.f56234c ? 3 : 0);
            }
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25383q);
            this.f56233b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f56234c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, i10);
        this.f56217V = 0;
        C19614i c19614i = new C19614i();
        C17622h c17622h = new C17622h(c19614i);
        this.f56220b0 = c17622h;
        C17621g c17621g = new C17621g(c19614i);
        this.f56221c0 = c17621g;
        this.f56226h0 = true;
        this.f56227i0 = false;
        this.f56228j0 = false;
        Context context2 = getContext();
        this.f56225g0 = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25382p, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        C7835h c7835hM10268a = C7835h.m10268a(context2, typedArrayM29318d, 5);
        C7835h c7835hM10268a2 = C7835h.m10268a(context2, typedArrayM29318d, 4);
        C7835h c7835hM10268a3 = C7835h.m10268a(context2, typedArrayM29318d, 2);
        C7835h c7835hM10268a4 = C7835h.m10268a(context2, typedArrayM29318d, 6);
        this.f56222d0 = typedArrayM29318d.getDimensionPixelSize(0, -1);
        int i11 = typedArrayM29318d.getInt(3, 1);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        this.f56223e0 = getPaddingStart();
        this.f56224f0 = getPaddingEnd();
        C19614i c19614i2 = new C19614i();
        C17627a c17627a = new C17627a(this);
        C17628b c17628b = new C17628b(this, c17627a);
        C17629c c17629c = new C17629c(this, c17628b, c17627a);
        boolean z10 = true;
        InterfaceC17623i interfaceC17623i = c17627a;
        if (i11 != 1) {
            InterfaceC17623i interfaceC17623i2 = i11 != 2 ? c17629c : c17628b;
            z10 = true;
            interfaceC17623i = interfaceC17623i2;
        }
        C17620f c17620f = new C17620f(c19614i2, interfaceC17623i, z10);
        this.f56219a0 = c17620f;
        C17620f c17620f2 = new C17620f(c19614i2, new C17615a(), false);
        this.f56218W = c17620f2;
        c17622h.f76013f = c7835hM10268a;
        c17621g.f76013f = c7835hM10268a2;
        c17620f.f76013f = c7835hM10268a3;
        c17620f2.f76013f = c7835hM10268a4;
        typedArrayM29318d.recycle();
        setShapeAppearanceModel(C0388j.m679d(context2, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, C0388j.f1332m).m684a());
        this.f56229k0 = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.f56229k0 = getTextColors();
    }
}
