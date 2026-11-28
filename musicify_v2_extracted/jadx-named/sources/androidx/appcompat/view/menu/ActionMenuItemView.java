package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C8657a;
import com.google.android.exoplayer2.C16311C;
import p701j.C19253a;
import p806p.InterfaceC21293f;
import p821q.AbstractViewOnTouchListenerC21681I;
import p821q.C21673A;
import p821q.C21701b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C21673A implements InterfaceC8611k.a, View.OnClickListener, ActionMenuView.InterfaceC8621a {

    /* JADX INFO: renamed from: H */
    public boolean f29762H;

    /* JADX INFO: renamed from: L */
    public final int f29763L;

    /* JADX INFO: renamed from: M */
    public int f29764M;

    /* JADX INFO: renamed from: Q */
    public final int f29765Q;

    /* JADX INFO: renamed from: g */
    public C8608h f29766g;

    /* JADX INFO: renamed from: h */
    public CharSequence f29767h;

    /* JADX INFO: renamed from: j */
    public Drawable f29768j;

    /* JADX INFO: renamed from: k */
    public C8606f.b f29769k;

    /* JADX INFO: renamed from: l */
    public C8599a f29770l;

    /* JADX INFO: renamed from: x */
    public AbstractC8600b f29771x;

    /* JADX INFO: renamed from: y */
    public boolean f29772y;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8599a extends AbstractViewOnTouchListenerC21681I {
        public C8599a() {
            super(ActionMenuItemView.this);
        }

        @Override // p821q.AbstractViewOnTouchListenerC21681I
        /* JADX INFO: renamed from: b */
        public final InterfaceC21293f mo11201b() {
            C8657a.a aVar;
            AbstractC8600b abstractC8600b = ActionMenuItemView.this.f29771x;
            if (abstractC8600b == null || (aVar = C8657a.this.f30230W) == null) {
                return null;
            }
            return aVar.m11269a();
        }

        @Override // p821q.AbstractViewOnTouchListenerC21681I
        /* JADX INFO: renamed from: c */
        public final boolean mo11202c() {
            InterfaceC21293f interfaceC21293fMo11201b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C8606f.b bVar = actionMenuItemView.f29769k;
            return bVar != null && bVar.mo11204d(actionMenuItemView.f29766g) && (interfaceC21293fMo11201b = mo11201b()) != null && interfaceC21293fMo11201b.mo11208b();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC8600b {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC8621a
    /* JADX INFO: renamed from: a */
    public final boolean mo11196a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC8621a
    /* JADX INFO: renamed from: b */
    public final boolean mo11197b() {
        return !TextUtils.isEmpty(getText()) && this.f29766g.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    /* JADX INFO: renamed from: c */
    public final void mo11198c(C8608h c8608h) {
        this.f29766g = c8608h;
        setIcon(c8608h.getIcon());
        setTitle(c8608h.getTitleCondensed());
        setId(c8608h.f29882a);
        setVisibility(c8608h.isVisible() ? 0 : 8);
        setEnabled(c8608h.isEnabled());
        if (c8608h.hasSubMenu() && this.f29770l == null) {
            this.f29770l = new C8599a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    public C8608h getItemData() {
        return this.f29766g;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m11199h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m11200i() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f29767h);
        if (this.f29768j != null && ((this.f29766g.f29906y & 4) != 4 || (!this.f29772y && !this.f29762H))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f29767h : null);
        CharSequence charSequence = this.f29766g.f29898q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z12 ? null : this.f29766g.f29886e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f29766g.f29899r;
        if (TextUtils.isEmpty(charSequence2)) {
            C21701b0.m28391a(this, z12 ? null : this.f29766g.f29886e);
        } else {
            C21701b0.m28391a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C8606f.b bVar = this.f29769k;
        if (bVar != null) {
            bVar.mo11204d(this.f29766g);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f29772y = m11199h();
        m11200i();
    }

    @Override // p821q.C21673A, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i12 = this.f29764M) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int i13 = this.f29763L;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i13) : i13;
        if (mode != 1073741824 && i13 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, C16311C.BUFFER_FLAG_ENCRYPTED), i11);
        }
        if (!zIsEmpty || this.f29768j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f29768j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C8599a c8599a;
        if (this.f29766g.hasSubMenu() && (c8599a = this.f29770l) != null && c8599a.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f29762H != z10) {
            this.f29762H = z10;
            C8608h c8608h = this.f29766g;
            if (c8608h != null) {
                C8606f c8606f = c8608h.f29895n;
                c8606f.f29862k = true;
                c8606f.mo11248p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f29768j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f29765Q;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        m11200i();
    }

    public void setItemInvoker(C8606f.b bVar) {
        this.f29769k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        this.f29764M = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(AbstractC8600b abstractC8600b) {
        this.f29771x = abstractC8600b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f29767h = charSequence;
        m11200i();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f29772y = m11199h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C19253a.f61514c, i10, 0);
        this.f29763L = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f29765Q = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f29764M = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }
}
