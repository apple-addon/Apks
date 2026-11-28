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
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.k;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import p330q.AbstractC5722a;
import p468x2.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC5722a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public LinearLayout f29526H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public TextView f29527L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public TextView f29528M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f29529Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f29530T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f29531U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f29532V;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f29533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f29534k;
    public View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View f29535x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f29536y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p289o.b f29537a;

        public a(p289o.b bVar) {
            this.f29537a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f29537a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public final void f(p289o.b bVar) {
        View view = this.l;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f29532V, (ViewGroup) this, false);
            this.l = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.l);
        }
        View viewFindViewById = this.l.findViewById(R.id.action_mode_close_button);
        this.f29535x = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        f fVarE = bVar.e();
        androidx.appcompat.widget.a aVar = this.f68793d;
        if (aVar != null) {
            aVar.b();
            androidx.appcompat.widget.a.C0343a c0343a = aVar.f29797W;
            if (c0343a != null && c0343a.b()) {
                c0343a.f29490i.dismiss();
            }
        }
        androidx.appcompat.widget.a aVar2 = new androidx.appcompat.widget.a(getContext());
        this.f68793d = aVar2;
        aVar2.f29804y = true;
        aVar2.f29790H = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        fVarE.b(this.f68793d, this.f68791b);
        androidx.appcompat.widget.a aVar3 = this.f68793d;
        k kVar = aVar3.f29378h;
        if (kVar == null) {
            k kVar2 = (k) aVar3.f29374d.inflate(aVar3.f29376f, (ViewGroup) this, false);
            aVar3.f29378h = kVar2;
            kVar2.a(aVar3.f29373c);
            aVar3.j(true);
        }
        k kVar3 = aVar3.f29378h;
        if (kVar != kVar3) {
            ((ActionMenuView) kVar3).setPresenter(aVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) kVar3;
        this.f68792c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f68792c, layoutParams);
    }

    public final void g() {
        if (this.f29526H == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f29526H = linearLayout;
            this.f29527L = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f29528M = (TextView) this.f29526H.findViewById(R.id.action_bar_subtitle);
            int i10 = this.f29529Q;
            if (i10 != 0) {
                this.f29527L.setTextAppearance(getContext(), i10);
            }
            int i11 = this.f29530T;
            if (i11 != 0) {
                this.f29528M.setTextAppearance(getContext(), i11);
            }
        }
        this.f29527L.setText(this.f29533j);
        this.f29528M.setText(this.f29534k);
        boolean zIsEmpty = TextUtils.isEmpty(this.f29533j);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f29534k);
        this.f29528M.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f29526H.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f29526H.getParent() == null) {
            addView(this.f29526H);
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

    @Override // p330q.AbstractC5722a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // p330q.AbstractC5722a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f29534k;
    }

    public CharSequence getTitle() {
        return this.f29533j;
    }

    public final void h() {
        removeAllViews();
        this.f29536y = null;
        this.f68792c = null;
        this.f68793d = null;
        View view = this.f29535x;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.a aVar = this.f68793d;
        if (aVar != null) {
            aVar.b();
            androidx.appcompat.widget.a.C0343a c0343a = this.f68793d.f29797W;
            if (c0343a == null || !c0343a.b()) {
                return;
            }
            c0343a.f29490i.dismiss();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11 = getLayoutDirection() == 1;
        int paddingRight = z11 ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.l.getLayoutParams();
            int i14 = z11 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = z11 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i16 = z11 ? paddingRight - i14 : paddingRight + i14;
            int iD = AbstractC5722a.d(i16, paddingTop, paddingTop2, this.l, z11) + i16;
            paddingRight = z11 ? iD - i15 : iD + i15;
        }
        LinearLayout linearLayout = this.f29526H;
        if (linearLayout != null && this.f29536y == null && linearLayout.getVisibility() != 8) {
            paddingRight += AbstractC5722a.d(paddingRight, paddingTop, paddingTop2, this.f29526H, z11);
        }
        View view2 = this.f29536y;
        if (view2 != null) {
            AbstractC5722a.d(paddingRight, paddingTop, paddingTop2, view2, z11);
        }
        int paddingLeft = z11 ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f68792c;
        if (actionMenuView != null) {
            AbstractC5722a.d(paddingLeft, paddingTop, paddingTop2, actionMenuView, !z11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = C.BUFFER_FLAG_ENCRYPTED;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f68794e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.l;
        if (view != null) {
            int iC = AbstractC5722a.c(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.l.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f68792c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = AbstractC5722a.c(this.f68792c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f29526H;
        if (linearLayout != null && this.f29536y == null) {
            if (this.f29531U) {
                this.f29526H.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f29526H.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f29526H.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = AbstractC5722a.c(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f29536y;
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
            this.f29536y.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i14), View.MeasureSpec.makeMeasureSpec(iMin, i12));
        }
        if (this.f68794e > 0) {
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

    @Override // p330q.AbstractC5722a
    public void setContentHeight(int i10) {
        this.f68794e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f29536y;
        if (view2 != null) {
            removeView(view2);
        }
        this.f29536y = view;
        if (view != null && (linearLayout = this.f29526H) != null) {
            removeView(linearLayout);
            this.f29526H = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f29534k = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f29533j = charSequence;
        g();
        E.l(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f29531U) {
            requestLayout();
        }
        this.f29531U = z10;
    }

    @Override // p330q.AbstractC5722a, android.view.View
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p191j.a.f59947d, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = Bj.a.f(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        }
        setBackground(drawable);
        this.f29529Q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f29530T = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f68794e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f29532V = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }
}
