package p676hf;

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
import p041Bj.C0433a;
import p111F2.C1236a;
import p186If.C2395a;
import p195J3.C2446B;
import p472We.C7477a;
import p821q.C21695X;
import p821q.C21708f;
import p855rf.C22957A;
import p855rf.C22984x;
import p925w5.AbstractC24314c;
import p925w5.C24315d;
import p956xf.C25115b;
import p956xf.C25116c;

/* JADX INFO: renamed from: hf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18958a extends C21708f {

    /* JADX INFO: renamed from: d0 */
    public static final int[] f60787d0 = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: e0 */
    public static final int[] f60788e0 = {R.attr.state_error};

    /* JADX INFO: renamed from: f0 */
    public static final int[][] f60789f0 = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: g0 */
    @SuppressLint({"DiscouragedApi"})
    public static final int f60790g0 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: H */
    public boolean f60791H;

    /* JADX INFO: renamed from: L */
    public ColorStateList f60792L;

    /* JADX INFO: renamed from: M */
    public ColorStateList f60793M;

    /* JADX INFO: renamed from: Q */
    public PorterDuff.Mode f60794Q;

    /* JADX INFO: renamed from: T */
    public int f60795T;

    /* JADX INFO: renamed from: U */
    public int[] f60796U;

    /* JADX INFO: renamed from: V */
    public boolean f60797V;

    /* JADX INFO: renamed from: W */
    public CharSequence f60798W;

    /* JADX INFO: renamed from: a0 */
    public CompoundButton.OnCheckedChangeListener f60799a0;

    /* JADX INFO: renamed from: b0 */
    public final C24315d f60800b0;

    /* JADX INFO: renamed from: c0 */
    public final a f60801c0;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet<c> f60802e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet<b> f60803f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f60804g;

    /* JADX INFO: renamed from: h */
    public boolean f60805h;

    /* JADX INFO: renamed from: j */
    public boolean f60806j;

    /* JADX INFO: renamed from: k */
    public boolean f60807k;

    /* JADX INFO: renamed from: l */
    public CharSequence f60808l;

    /* JADX INFO: renamed from: x */
    public Drawable f60809x;

    /* JADX INFO: renamed from: y */
    public Drawable f60810y;

    /* JADX INFO: renamed from: hf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC24314c {
        public a() {
        }

        @Override // p925w5.AbstractC24314c
        /* JADX INFO: renamed from: a */
        public final void mo15404a(Drawable drawable) {
            ColorStateList colorStateList = C18958a.this.f60792L;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }

        @Override // p925w5.AbstractC24314c
        /* JADX INFO: renamed from: b */
        public final void mo25151b(Drawable drawable) {
            C18958a c18958a = C18958a.this;
            ColorStateList colorStateList = c18958a.f60792L;
            if (colorStateList != null) {
                drawable.setTint(colorStateList.getColorForState(c18958a.f60796U, colorStateList.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: hf.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m25152a();
    }

    /* JADX INFO: renamed from: hf.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void m25153a();
    }

    /* JADX INFO: renamed from: hf.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f60812a;

        /* JADX INFO: renamed from: hf.a$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                d dVar = new d(parcel);
                dVar.f60812a = ((Integer) parcel.readValue(d.class.getClassLoader())).intValue();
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
            int i10 = this.f60812a;
            if (i10 != 1) {
                str = i10 != 2 ? "unchecked" : "indeterminate";
            } else {
                str = "checked";
            }
            return C2446B.m3847a(sb2, str, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f60812a));
        }
    }

    public C18958a(Context context) {
        this(context, null);
    }

    private String getButtonStateDescription() {
        int i10 = this.f60795T;
        if (i10 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i10 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f60804g == null) {
            int iM2155g = C1236a.m2155g(this, R.attr.colorControlActivated);
            int iM2155g2 = C1236a.m2155g(this, R.attr.colorError);
            int iM2155g3 = C1236a.m2155g(this, R.attr.colorSurface);
            int iM2155g4 = C1236a.m2155g(this, R.attr.colorOnSurface);
            this.f60804g = new ColorStateList(f60789f0, new int[]{C1236a.m2158j(1.0f, iM2155g3, iM2155g2), C1236a.m2158j(1.0f, iM2155g3, iM2155g), C1236a.m2158j(0.54f, iM2155g3, iM2155g4), C1236a.m2158j(0.38f, iM2155g3, iM2155g4), C1236a.m2158j(0.38f, iM2155g3, iM2155g4)});
        }
        return this.f60804g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f60792L;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* JADX INFO: renamed from: b */
    public final void m25150b() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawableMutate = this.f60809x;
        ColorStateList colorStateList3 = this.f60792L;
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
        this.f60809x = drawableMutate;
        Drawable drawable = this.f60810y;
        ColorStateList colorStateList4 = this.f60793M;
        PorterDuff.Mode mode = this.f60794Q;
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
        this.f60810y = drawableMutate2;
        if (this.f60791H) {
            C24315d c24315d = this.f60800b0;
            if (c24315d != null) {
                a aVar = this.f60801c0;
                c24315d.m30525c(aVar);
                c24315d.m30524b(aVar);
            }
            Drawable drawable2 = this.f60809x;
            if ((drawable2 instanceof AnimatedStateListDrawable) && c24315d != null) {
                ((AnimatedStateListDrawable) drawable2).addTransition(R.id.checked, R.id.unchecked, c24315d, false);
                ((AnimatedStateListDrawable) this.f60809x).addTransition(R.id.indeterminate, R.id.unchecked, c24315d, false);
            }
        }
        Drawable drawable3 = this.f60809x;
        if (drawable3 != null && (colorStateList2 = this.f60792L) != null) {
            drawable3.setTintList(colorStateList2);
        }
        Drawable drawable4 = this.f60810y;
        if (drawable4 != null && (colorStateList = this.f60793M) != null) {
            drawable4.setTintList(colorStateList);
        }
        Drawable drawable5 = this.f60809x;
        Drawable drawable6 = this.f60810y;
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
        return this.f60809x;
    }

    public Drawable getButtonIconDrawable() {
        return this.f60810y;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f60793M;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f60794Q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f60792L;
    }

    public int getCheckedState() {
        return this.f60795T;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f60808l;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f60795T == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f60805h && this.f60792L == null && this.f60793M == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f60787d0);
        }
        if (this.f60807k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f60788e0);
        }
        for (int i11 = 0; i11 < iArrOnCreateDrawableState.length; i11++) {
            int i12 = iArrOnCreateDrawableState[i11];
            if (i12 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i12 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i11] = 16842912;
            }
            this.f60796U = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f60796U = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f60806j || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (C22957A.m29278d(this) ? -1 : 1);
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
        if (accessibilityNodeInfo != null && this.f60807k) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f60808l));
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
        setCheckedState(dVar.f60812a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f60812a = getCheckedState();
        return dVar;
    }

    @Override // p821q.C21708f, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(C0433a.m810f(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f60810y = drawable;
        m25150b();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(C0433a.m810f(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f60793M == colorStateList) {
            return;
        }
        this.f60793M = colorStateList;
        m25150b();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f60794Q == mode) {
            return;
        }
        this.f60794Q = mode;
        m25150b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f60792L == colorStateList) {
            return;
        }
        this.f60792L = colorStateList;
        m25150b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m25150b();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f60806j = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f60795T != i10) {
            this.f60795T = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            if (this.f60798W == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f60797V) {
                return;
            }
            this.f60797V = true;
            LinkedHashSet<b> linkedHashSet = this.f60803f;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().m25152a();
                }
            }
            if (this.f60795T != 2 && (onCheckedChangeListener = this.f60799a0) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f60797V = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f60808l = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f60807k == z10) {
            return;
        }
        this.f60807k = z10;
        refreshDrawableState();
        Iterator<c> it = this.f60802e.iterator();
        while (it.hasNext()) {
            it.next().m25153a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f60799a0 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f60798W = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else if (charSequence == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f60805h = z10;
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

    public C18958a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    @Override // p821q.C21708f, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f60809x = drawable;
        this.f60791H = false;
        m25150b();
    }

    public C18958a(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, i10);
        this.f60802e = new LinkedHashSet<>();
        this.f60803f = new LinkedHashSet<>();
        this.f60800b0 = C24315d.m30523a(getContext(), R.drawable.mtrl_checkbox_button_checked_unchecked);
        this.f60801c0 = new a();
        Context context2 = getContext();
        this.f60809x = getButtonDrawable();
        this.f60792L = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C21695X c21695xM29319e = C22984x.m29319e(context2, attributeSet, C7477a.f25343D, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        this.f60810y = c21695xM29319e.m28382b(2);
        Drawable drawable = this.f60809x;
        TypedArray typedArray = c21695xM29319e.f70481b;
        if (drawable != null && C25115b.m31230b(R.attr.isMaterial3Theme, context2, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f60790g0 && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f60809x = C0433a.m810f(context2, R.drawable.mtrl_checkbox_button);
                this.f60791H = true;
                if (this.f60810y == null) {
                    this.f60810y = C0433a.m810f(context2, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f60793M = C25116c.m31233b(context2, c21695xM29319e, 3);
        this.f60794Q = C22957A.m29279e(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f60805h = typedArray.getBoolean(10, false);
        this.f60806j = typedArray.getBoolean(6, true);
        this.f60807k = typedArray.getBoolean(9, false);
        this.f60808l = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        c21695xM29319e.m28385g();
        m25150b();
    }
}
