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
import com.google.android.exoplayer2.C;
import p330q.A;
import p330q.I;
import p330q.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends A implements k.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f29342H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f29343L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f29344M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f29345Q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f29346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f29347h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f29348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f.b f29349k;
    public a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b f29350x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29351y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends I {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // p330q.I
        public final p310p.f b() {
            androidx.appcompat.widget.a.C0343a c0343a;
            b bVar = ActionMenuItemView.this.f29350x;
            if (bVar == null || (c0343a = androidx.appcompat.widget.a.this.f29797W) == null) {
                return null;
            }
            return c0343a.a();
        }

        @Override // p330q.I
        public final boolean c() {
            p310p.f fVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            f.b bVar = actionMenuItemView.f29349k;
            return bVar != null && bVar.d(actionMenuItemView.f29346g) && (fVarB = b()) != null && fVarB.b();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.f29346g.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(h hVar) {
        this.f29346g = hVar;
        setIcon(hVar.getIcon());
        setTitle(hVar.getTitleCondensed());
        setId(hVar.f29457a);
        setVisibility(hVar.isVisible() ? 0 : 8);
        setEnabled(hVar.isEnabled());
        if (hVar.hasSubMenu() && this.l == null) {
            this.l = new a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f29346g;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void i() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f29347h);
        if (this.f29348j != null && ((this.f29346g.f29479y & 4) != 4 || (!this.f29351y && !this.f29342H))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f29347h : null);
        CharSequence charSequence = this.f29346g.f29472q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z12 ? null : this.f29346g.f29461e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f29346g.f29473r;
        if (TextUtils.isEmpty(charSequence2)) {
            b0.a(this, z12 ? null : this.f29346g.f29461e);
        } else {
            b0.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f.b bVar = this.f29349k;
        if (bVar != null) {
            bVar.d(this.f29346g);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f29351y = h();
        i();
    }

    @Override // p330q.A, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i12 = this.f29344M) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int i13 = this.f29343L;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i13) : i13;
        if (mode != 1073741824 && i13 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, C.BUFFER_FLAG_ENCRYPTED), i11);
        }
        if (!zIsEmpty || this.f29348j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f29348j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.f29346g.hasSubMenu() && (aVar = this.l) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f29342H != z10) {
            this.f29342H = z10;
            h hVar = this.f29346g;
            if (hVar != null) {
                f fVar = hVar.f29469n;
                fVar.f29439k = true;
                fVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f29348j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f29345Q;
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
        i();
    }

    public void setItemInvoker(f.b bVar) {
        this.f29349k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        this.f29344M = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f29350x = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f29347h = charSequence;
        i();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f29351y = h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p191j.a.f59946c, i10, 0);
        this.f29343L = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f29345Q = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f29344M = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }
}
