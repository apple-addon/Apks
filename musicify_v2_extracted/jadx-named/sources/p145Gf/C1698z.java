package p145Gf;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.apple.android.music.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import p821q.C21673A;
import p821q.C21695X;
import p855rf.C22957A;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;

/* JADX INFO: renamed from: Gf.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class C1698z extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f5543a;

    /* JADX INFO: renamed from: b */
    public final C21673A f5544b;

    /* JADX INFO: renamed from: c */
    public CharSequence f5545c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f5546d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f5547e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f5548f;

    /* JADX INFO: renamed from: g */
    public int f5549g;

    /* JADX INFO: renamed from: h */
    public ImageView.ScaleType f5550h;

    /* JADX INFO: renamed from: j */
    public View.OnLongClickListener f5551j;

    /* JADX INFO: renamed from: k */
    public boolean f5552k;

    public C1698z(TextInputLayout textInputLayout, C21695X c21695x) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f5543a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f5546d = checkableImageButton;
        C21673A c21673a = new C21673A(getContext());
        this.f5544b = c21673a;
        if (C25116c.m31236e(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f5551j;
        checkableImageButton.setOnClickListener(null);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
        this.f5551j = null;
        checkableImageButton.setOnLongClickListener(null);
        C1691s.m2827d(checkableImageButton, null);
        TypedArray typedArray = c21695x.f70481b;
        if (typedArray.hasValue(69)) {
            this.f5547e = C25116c.m31233b(getContext(), c21695x, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f5548f = C22957A.m29279e(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            m2842b(c21695x.m28382b(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f5549g) {
            this.f5549g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeM2825b = C1691s.m2825b(typedArray.getInt(68, -1));
            this.f5550h = scaleTypeM2825b;
            checkableImageButton.setScaleType(scaleTypeM2825b);
        }
        c21673a.setVisibility(8);
        c21673a.setId(R.id.textinput_prefix_text);
        c21673a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c21673a.setAccessibilityLiveRegion(1);
        c21673a.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            c21673a.setTextColor(c21695x.m28381a(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f5545c = TextUtils.isEmpty(text2) ? null : text2;
        c21673a.setText(text2);
        m2845e();
        addView(checkableImageButton);
        addView(c21673a);
    }

    /* JADX INFO: renamed from: a */
    public final int m2841a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.f5546d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return this.f5544b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    /* JADX INFO: renamed from: b */
    public final void m2842b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f5546d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f5547e;
            PorterDuff.Mode mode = this.f5548f;
            TextInputLayout textInputLayout = this.f5543a;
            C1691s.m2824a(textInputLayout, checkableImageButton, colorStateList, mode);
            m2843c(true);
            C1691s.m2826c(textInputLayout, checkableImageButton, this.f5547e);
            return;
        }
        m2843c(false);
        View.OnLongClickListener onLongClickListener = this.f5551j;
        checkableImageButton.setOnClickListener(null);
        C1691s.m2827d(checkableImageButton, onLongClickListener);
        this.f5551j = null;
        checkableImageButton.setOnLongClickListener(null);
        C1691s.m2827d(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2843c(boolean z10) {
        CheckableImageButton checkableImageButton = this.f5546d;
        if ((checkableImageButton.getVisibility() == 0) != z10) {
            checkableImageButton.setVisibility(z10 ? 0 : 8);
            m2844d();
            m2845e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2844d() {
        int paddingStart;
        EditText editText = this.f5543a.f56706d;
        if (editText == null) {
            return;
        }
        if (this.f5546d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
        this.f5544b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    /* JADX INFO: renamed from: e */
    public final void m2845e() {
        int i10 = (this.f5545c == null || this.f5552k) ? 8 : 0;
        setVisibility((this.f5546d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f5544b.setVisibility(i10);
        this.f5543a.m22553q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        m2844d();
    }
}
