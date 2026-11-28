package Gf;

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
import p330q.X;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class z extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f5497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.A f5498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f5499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f5500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f5501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f5502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView.ScaleType f5504h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View.OnLongClickListener f5505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5506k;

    public z(TextInputLayout textInputLayout, X x10) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f5497a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f5500d = checkableImageButton;
        p330q.A a10 = new p330q.A(getContext());
        this.f5498b = a10;
        if (p480xf.c.e(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f5505j;
        checkableImageButton.setOnClickListener(null);
        s.d(checkableImageButton, onLongClickListener);
        this.f5505j = null;
        checkableImageButton.setOnLongClickListener(null);
        s.d(checkableImageButton, null);
        TypedArray typedArray = x10.f68786b;
        if (typedArray.hasValue(69)) {
            this.f5501e = p480xf.c.b(getContext(), x10, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f5502f = p365rf.A.e(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(x10.b(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f5503g) {
            this.f5503g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeB = s.b(typedArray.getInt(68, -1));
            this.f5504h = scaleTypeB;
            checkableImageButton.setScaleType(scaleTypeB);
        }
        a10.setVisibility(8);
        a10.setId(R.id.textinput_prefix_text);
        a10.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        a10.setAccessibilityLiveRegion(1);
        a10.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            a10.setTextColor(x10.a(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f5499c = TextUtils.isEmpty(text2) ? null : text2;
        a10.setText(text2);
        e();
        addView(checkableImageButton);
        addView(a10);
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.f5500d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return this.f5498b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f5500d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f5501e;
            PorterDuff.Mode mode = this.f5502f;
            TextInputLayout textInputLayout = this.f5497a;
            s.a(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            s.c(textInputLayout, checkableImageButton, this.f5501e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f5505j;
        checkableImageButton.setOnClickListener(null);
        s.d(checkableImageButton, onLongClickListener);
        this.f5505j = null;
        checkableImageButton.setOnLongClickListener(null);
        s.d(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z10) {
        CheckableImageButton checkableImageButton = this.f5500d;
        if ((checkableImageButton.getVisibility() == 0) != z10) {
            checkableImageButton.setVisibility(z10 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f5497a.f55236d;
        if (editText == null) {
            return;
        }
        if (this.f5500d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
        this.f5498b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i10 = (this.f5499c == null || this.f5506k) ? 8 : 0;
        setVisibility((this.f5500d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f5498b.setVisibility(i10);
        this.f5497a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        d();
    }
}
