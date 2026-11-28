package p166hf;

import J3.B;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.apple.android.music.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p330q.C5727f;
import p330q.X;
import p365rf.A;
import p365rf.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends C5727f {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f59227d0 = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int[] f59228e0 = {R.attr.state_error};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int[][] f59229f0 = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    @SuppressLint({"DiscouragedApi"})
    public static final int f59230g0 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f59231H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ColorStateList f59232L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ColorStateList f59233M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public PorterDuff.Mode f59234Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f59235T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int[] f59236U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f59237V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public CharSequence f59238W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f59239a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p451w5.d f59240b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C0699a f59241c0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet<c> f59242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet<b> f59243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f59244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f59245h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f59247k;
    public CharSequence l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f59248x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f59249y;

    /* JADX INFO: renamed from: hf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0699a extends p451w5.c {
        public C0699a() {
        }

        @Override // p451w5.c
        public final void a(Drawable drawable) {
            ColorStateList colorStateList = a.this.f59232L;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }

        @Override // p451w5.c
        public final void b(Drawable drawable) {
            a aVar = a.this;
            ColorStateList colorStateList = aVar.f59232L;
            if (colorStateList != null) {
                drawable.setTint(colorStateList.getColorForState(aVar.f59236U, colorStateList.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new C0700a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f59251a;

        /* JADX INFO: renamed from: hf.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0700a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                d dVar = new d(parcel);
                dVar.f59251a = ((Integer) parcel.readValue(d.class.getClassLoader())).intValue();
                return dVar;
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" CheckedState=");
            int i10 = this.f59251a;
            if (i10 != 1) {
                str = i10 != 2 ? "unchecked" : "indeterminate";
            } else {
                str = "checked";
            }
            return B.a(sb2, str, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f59251a));
        }
    }

    public a(Context context) {
        this(context, null);
    }

    private String getButtonStateDescription() {
        int i10 = this.f59235T;
        if (i10 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i10 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f59244g == null) {
            int iG = F2.a.g(this, R.attr.colorControlActivated);
            int iG2 = F2.a.g(this, R.attr.colorError);
            int iG3 = F2.a.g(this, R.attr.colorSurface);
            int iG4 = F2.a.g(this, R.attr.colorOnSurface);
            this.f59244g = new ColorStateList(f59229f0, new int[]{F2.a.j(1.0f, iG3, iG2), F2.a.j(1.0f, iG3, iG), F2.a.j(0.54f, iG3, iG4), F2.a.j(0.38f, iG3, iG4), F2.a.j(0.38f, iG3, iG4)});
        }
        return this.f59244g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f59232L;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void b() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawableMutate = this.f59248x;
        ColorStateList colorStateList3 = this.f59232L;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        Drawable drawableMutate2 = null;
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.f59248x = drawableMutate;
        Drawable drawable = this.f59249y;
        ColorStateList colorStateList4 = this.f59233M;
        PorterDuff.Mode mode = this.f59234Q;
        if (drawable != null) {
            if (colorStateList4 != null) {
                drawableMutate2 = drawable.mutate();
                if (mode != null) {
                    drawableMutate2.setTintMode(mode);
                }
            } else {
                drawableMutate2 = drawable;
            }
        }
        this.f59249y = drawableMutate2;
        if (this.f59231H) {
            p451w5.d dVar = this.f59240b0;
            if (dVar != null) {
                C0699a c0699a = this.f59241c0;
                dVar.c(c0699a);
                dVar.b(c0699a);
            }
            Drawable drawable2 = this.f59248x;
            if ((drawable2 instanceof AnimatedStateListDrawable) && dVar != null) {
                ((AnimatedStateListDrawable) drawable2).addTransition(R.id.checked, R.id.unchecked, dVar, false);
                ((AnimatedStateListDrawable) this.f59248x).addTransition(R.id.indeterminate, R.id.unchecked, dVar, false);
            }
        }
        Drawable drawable3 = this.f59248x;
        if (drawable3 != null && (colorStateList2 = this.f59232L) != null) {
            drawable3.setTintList(colorStateList2);
        }
        Drawable drawable4 = this.f59249y;
        if (drawable4 != null && (colorStateList = this.f59233M) != null) {
            drawable4.setTintList(colorStateList);
        }
        Drawable drawable5 = this.f59248x;
        Drawable drawable6 = this.f59249y;
        if (drawable5 == null) {
            drawable5 = drawable6;
        } else if (drawable6 != null) {
            int intrinsicWidth = drawable6.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable5.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable6.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable5.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable5.getIntrinsicWidth() || intrinsicHeight > drawable5.getIntrinsicHeight()) {
                float f10 = intrinsicWidth / intrinsicHeight;
                if (f10 >= drawable5.getIntrinsicWidth() / drawable5.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable5.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f10);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable5.getIntrinsicHeight();
                    intrinsicWidth = (int) (f10 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable5, drawable6});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable5 = layerDrawable;
        }
        super.setButtonDrawable(drawable5);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f59248x;
    }

    public Drawable getButtonIconDrawable() {
        return this.f59249y;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f59233M;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f59234Q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f59232L;
    }

    public int getCheckedState() {
        return this.f59235T;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.l;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f59235T == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f59245h && this.f59232L == null && this.f59233M == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f59227d0);
        }
        if (this.f59247k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f59228e0);
        }
        for (int i11 = 0; i11 < iArrOnCreateDrawableState.length; i11++) {
            int i12 = iArrOnCreateDrawableState[i11];
            if (i12 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i12 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i11] = 16842912;
            }
            this.f59236U = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f59236U = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f59246j || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (A.d(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f59247k) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.l));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f59251a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f59251a = getCheckedState();
        return dVar;
    }

    @Override // p330q.C5727f, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(Bj.a.f(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f59249y = drawable;
        b();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(Bj.a.f(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f59233M == colorStateList) {
            return;
        }
        this.f59233M = colorStateList;
        b();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f59234Q == mode) {
            return;
        }
        this.f59234Q = mode;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f59232L == colorStateList) {
            return;
        }
        this.f59232L = colorStateList;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        b();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f59246j = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f59235T != i10) {
            this.f59235T = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            if (this.f59238W == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f59237V) {
                return;
            }
            this.f59237V = true;
            LinkedHashSet<b> linkedHashSet = this.f59243f;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
            if (this.f59235T != 2 && (onCheckedChangeListener = this.f59239a0) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f59237V = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.l = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f59247k == z10) {
            return;
        }
        this.f59247k = z10;
        refreshDrawableState();
        Iterator<c> it = this.f59242e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f59239a0 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f59238W = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else if (charSequence == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f59245h = z10;
        if (z10) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    @Override // p330q.C5727f, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f59248x = drawable;
        this.f59231H = false;
        b();
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, i10);
        this.f59242e = new LinkedHashSet<>();
        this.f59243f = new LinkedHashSet<>();
        this.f59240b0 = p451w5.d.a(getContext(), R.drawable.mtrl_checkbox_button_checked_unchecked);
        this.f59241c0 = new C0699a();
        Context context2 = getContext();
        this.f59248x = getButtonDrawable();
        this.f59232L = getSuperButtonTintList();
        setSupportButtonTintList(null);
        X xE = x.e(context2, attributeSet, We.a.f25008D, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        this.f59249y = xE.b(2);
        Drawable drawable = this.f59248x;
        TypedArray typedArray = xE.f68786b;
        if (drawable != null && p480xf.b.b(R.attr.isMaterial3Theme, context2, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f59230g0 && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f59248x = Bj.a.f(context2, R.drawable.mtrl_checkbox_button);
                this.f59231H = true;
                if (this.f59249y == null) {
                    this.f59249y = Bj.a.f(context2, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f59233M = p480xf.c.b(context2, xE, 3);
        this.f59234Q = A.e(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f59245h = typedArray.getBoolean(10, false);
        this.f59246j = typedArray.getBoolean(6, true);
        this.f59247k = typedArray.getBoolean(9, false);
        this.l = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        xE.g();
        b();
    }
}
