package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.InterfaceC8611k;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import p041Bj.C0433a;
import p701j.C19253a;
import p784o.AbstractC20923b;
import p821q.AbstractC21698a;
import p943x2.C24861E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC21698a {

    /* JADX INFO: renamed from: H */
    public LinearLayout f29954H;

    /* JADX INFO: renamed from: L */
    public TextView f29955L;

    /* JADX INFO: renamed from: M */
    public TextView f29956M;

    /* JADX INFO: renamed from: Q */
    public final int f29957Q;

    /* JADX INFO: renamed from: T */
    public final int f29958T;

    /* JADX INFO: renamed from: U */
    public boolean f29959U;

    /* JADX INFO: renamed from: V */
    public final int f29960V;

    /* JADX INFO: renamed from: j */
    public CharSequence f29961j;

    /* JADX INFO: renamed from: k */
    public CharSequence f29962k;

    /* JADX INFO: renamed from: l */
    public View f29963l;

    /* JADX INFO: renamed from: x */
    public View f29964x;

    /* JADX INFO: renamed from: y */
    public View f29965y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC8614a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20923b f29966a;

        public ViewOnClickListenerC8614a(AbstractC20923b abstractC20923b) {
            this.f29966a = abstractC20923b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f29966a.mo26180c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m11274f(AbstractC20923b abstractC20923b) {
        View view = this.f29963l;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f29960V, (ViewGroup) this, false);
            this.f29963l = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f29963l);
        }
        View viewFindViewById = this.f29963l.findViewById(R.id.action_mode_close_button);
        this.f29964x = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC8614a(abstractC20923b));
        C8606f c8606fMo26182e = abstractC20923b.mo26182e();
        C8657a c8657a = this.f70488d;
        if (c8657a != null) {
            c8657a.m11352b();
            C8657a.a aVar = c8657a.f30230W;
            if (aVar != null && aVar.m11270b()) {
                aVar.f29917i.dismiss();
            }
        }
        C8657a c8657a2 = new C8657a(getContext());
        this.f70488d = c8657a2;
        c8657a2.f30238y = true;
        c8657a2.f30223H = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c8606fMo26182e.m11234b(this.f70488d, this.f70486b);
        C8657a c8657a3 = this.f70488d;
        InterfaceC8611k interfaceC8611k = c8657a3.f29800h;
        if (interfaceC8611k == null) {
            InterfaceC8611k interfaceC8611k2 = (InterfaceC8611k) c8657a3.f29796d.inflate(c8657a3.f29798f, (ViewGroup) this, false);
            c8657a3.f29800h = interfaceC8611k2;
            interfaceC8611k2.mo11203a(c8657a3.f29795c);
            c8657a3.mo11214j(true);
        }
        InterfaceC8611k interfaceC8611k3 = c8657a3.f29800h;
        if (interfaceC8611k != interfaceC8611k3) {
            ((ActionMenuView) interfaceC8611k3).setPresenter(c8657a3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC8611k3;
        this.f70487c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f70487c, layoutParams);
    }

    /* JADX INFO: renamed from: g */
    public final void m11275g() {
        if (this.f29954H == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f29954H = linearLayout;
            this.f29955L = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f29956M = (TextView) this.f29954H.findViewById(R.id.action_bar_subtitle);
            int i10 = this.f29957Q;
            if (i10 != 0) {
                this.f29955L.setTextAppearance(getContext(), i10);
            }
            int i11 = this.f29958T;
            if (i11 != 0) {
                this.f29956M.setTextAppearance(getContext(), i11);
            }
        }
        this.f29955L.setText(this.f29961j);
        this.f29956M.setText(this.f29962k);
        boolean zIsEmpty = TextUtils.isEmpty(this.f29961j);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f29962k);
        this.f29956M.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f29954H.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f29954H.getParent() == null) {
            addView(this.f29954H);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // p821q.AbstractC21698a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // p821q.AbstractC21698a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f29962k;
    }

    public CharSequence getTitle() {
        return this.f29961j;
    }

    /* JADX INFO: renamed from: h */
    public final void m11276h() {
        removeAllViews();
        this.f29965y = null;
        this.f70487c = null;
        this.f70488d = null;
        View view = this.f29964x;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8657a c8657a = this.f70488d;
        if (c8657a != null) {
            c8657a.m11352b();
            C8657a.a aVar = this.f70488d.f30230W;
            if (aVar == null || !aVar.m11270b()) {
                return;
            }
            aVar.f29917i.dismiss();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11 = getLayoutDirection() == 1;
        int paddingRight = z11 ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f29963l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f29963l.getLayoutParams();
            int i14 = z11 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = z11 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i16 = z11 ? paddingRight - i14 : paddingRight + i14;
            int iM28389d = AbstractC21698a.m28389d(i16, paddingTop, paddingTop2, this.f29963l, z11) + i16;
            paddingRight = z11 ? iM28389d - i15 : iM28389d + i15;
        }
        LinearLayout linearLayout = this.f29954H;
        if (linearLayout != null && this.f29965y == null && linearLayout.getVisibility() != 8) {
            paddingRight += AbstractC21698a.m28389d(paddingRight, paddingTop, paddingTop2, this.f29954H, z11);
        }
        View view2 = this.f29965y;
        if (view2 != null) {
            AbstractC21698a.m28389d(paddingRight, paddingTop, paddingTop2, view2, z11);
        }
        int paddingLeft = z11 ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f70487c;
        if (actionMenuView != null) {
            AbstractC21698a.m28389d(paddingLeft, paddingTop, paddingTop2, actionMenuView, !z11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = C16311C.BUFFER_FLAG_ENCRYPTED;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f70489e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f29963l;
        if (view != null) {
            int iM28388c = AbstractC21698a.m28388c(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f29963l.getLayoutParams();
            paddingLeft = iM28388c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f70487c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = AbstractC21698a.m28388c(this.f70487c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f29954H;
        if (linearLayout != null && this.f29965y == null) {
            if (this.f29959U) {
                this.f29954H.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f29954H.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f29954H.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = AbstractC21698a.m28388c(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f29965y;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i13 = layoutParams.width;
            int i14 = i13 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i13 >= 0) {
                paddingLeft = Math.min(i13, paddingLeft);
            }
            int i15 = layoutParams.height;
            if (i15 == -2) {
                i12 = Integer.MIN_VALUE;
            }
            if (i15 >= 0) {
                iMin = Math.min(i15, iMin);
            }
            this.f29965y.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i14), View.MeasureSpec.makeMeasureSpec(iMin, i12));
        }
        if (this.f70489e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // p821q.AbstractC21698a
    public void setContentHeight(int i10) {
        this.f70489e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f29965y;
        if (view2 != null) {
            removeView(view2);
        }
        this.f29965y = view;
        if (view != null && (linearLayout = this.f29954H) != null) {
            removeView(linearLayout);
            this.f29954H = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f29962k = charSequence;
        m11275g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f29961j = charSequence;
        m11275g();
        C24861E.m30927l(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f29959U) {
            requestLayout();
        }
        this.f29959U = z10;
    }

    @Override // p821q.AbstractC21698a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C19253a.f61515d, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = C0433a.m810f(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        }
        setBackground(drawable);
        this.f29957Q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f29958T = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f70489e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f29960V = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }
}
