package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.text.LineBreakConfig;
import android.os.Build;
import android.text.Layout;
import android.text.PrecomputedText;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.AbstractC3918m;
import com.apple.android.music.utils.b1;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import java.util.Objects;
import kotlin.Unit;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextView extends p330q.A {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final c f42238T = new c();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final d f42239U = new d();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final f f42240V = new f();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public e f42241H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f42242L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Integer f42243M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f42244Q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f42245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f42246h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42248k;
    public Integer l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Integer f42249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f42250y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p308oi.l<View, Unit> {
        public a() {
        }

        @Override // p308oi.l
        public final Unit invoke(View view) {
            c cVar = CustomTextView.f42238T;
            CustomTextView.this.i();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends ImageSpan {
        public b(Drawable drawable) {
            super(drawable, 2);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                CustomTextView customTextView = CustomTextView.this;
                Integer numValueOf = customTextView.f42243M;
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(customTextView.getContext().getColor(R.color.favorite_star_color));
                }
                drawable.setTintMode(PorterDuff.Mode.SRC_IN);
                drawable.setTint(numValueOf.intValue());
            }
            super.draw(canvas, charSequence, i10, i11, f10, i12, i13, i14, paint);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {
    }

    public CustomTextView(Context context) {
        this(context, null, 0);
    }

    private SpannableString getDynamicSpannableFavoriteIcon() {
        Drawable drawable = getContext().getDrawable(R.drawable.list_item_favorite_icon);
        if (drawable == null) {
            return new SpannableString("");
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setBounds(0, 0, drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight());
        SpannableString spannableString = new SpannableString("  ");
        spannableString.setSpan(new b(drawableMutate), 1, 2, 18);
        return spannableString;
    }

    private int getEffectiveExplicitBadgeColor() {
        int iIntValue;
        Integer num = this.l;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            Integer num2 = this.f42249x;
            iIntValue = num2 != null ? num2.intValue() : getContext().getColor(R.color.system_gray);
        }
        return !isEnabled() ? p272n2.a.i(iIntValue, 76) : iIntValue;
    }

    public Integer getExplicitBadgeColor() {
        return this.l;
    }

    public final boolean h() {
        return getLeftFadingEdgeStrength() > 0.0f || getRightFadingEdgeStrength() > 0.0f;
    }

    public final void i() {
        boolean z10;
        boolean z11;
        boolean z12;
        CharSequence spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (this.f42247j) {
            int effectiveExplicitBadgeColor = getEffectiveExplicitBadgeColor();
            Context context = getContext();
            int[] iArr = {effectiveExplicitBadgeColor};
            int i10 = f1.f51264a;
            String str = (String) ((Qj.x0) p202ja.L0.f60522q.getValue()).getValue();
            if (str == null || str.isEmpty()) {
                spannableStringBuilder = new SpannableStringBuilder();
            } else {
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new M(b1.a(context, "fonts/NotoSansSymbols.otf")), 0, str.length(), 33);
                context.getResources().getColor(R.color.system_gray);
                spannableString.setSpan(new ForegroundColorSpan(iArr[0]), 0, str.length(), 33);
                spannableStringBuilder = spannableString;
            }
            spannableStringBuilder2.append(spannableStringBuilder);
        }
        if (this.f42242L) {
            spannableStringBuilder2.append(getDynamicSpannableFavoriteIcon());
        }
        Layout layout = getLayout();
        Object obj = f42239U;
        Object obj2 = f42238T;
        if (layout == null) {
            if (this.f42245g.equals(getText())) {
                k(spannableStringBuilder2);
                return;
            }
            if (getText() instanceof Spanned) {
                Spanned spanned = (Spanned) getText();
                boolean z13 = spanned.getSpanStart(obj2) >= 0;
                z10 = spanned.getSpanStart(obj) >= 0;
                boolean z14 = this.f42247j;
                if ((!z14 || z13) && ((!(z11 = this.f42242L) || z10) && ((z14 || !z13) && ((z11 || !z10) && !this.f42250y)))) {
                    return;
                }
                this.f42250y = false;
                k(spannableStringBuilder2);
                return;
            }
            return;
        }
        int ellipsisStart = getLayout().getEllipsisStart(getLineCount() - 1);
        boolean z15 = (getText() instanceof Spanned) && ((Spanned) getText()).getSpanStart(f42240V) >= 0;
        if (ellipsisStart > 0 && this.f42246h && (this.f42245g.equals(getText()) || z15)) {
            if (spannableStringBuilder2.length() > 0) {
                spannableStringBuilder2.insert(0, "…");
                spannableStringBuilder2.insert(0, this.f42245g.subSequence(0, Math.max(0, ellipsisStart - spannableStringBuilder2.length())));
                if (this.f42247j) {
                    spannableStringBuilder2.setSpan(obj2, 0, 0, 17);
                }
                if (this.f42242L) {
                    spannableStringBuilder2.setSpan(obj, 0, 0, 17);
                }
                if (spannableStringBuilder2.equals(getText())) {
                    return;
                }
                setText(spannableStringBuilder2);
                return;
            }
            return;
        }
        if (this.f42245g.equals(getText())) {
            k(spannableStringBuilder2);
            return;
        }
        if (getText() instanceof Spanned) {
            Spanned spanned2 = (Spanned) getText();
            boolean z16 = spanned2.getSpanStart(obj2) >= 0;
            z10 = spanned2.getSpanStart(obj) >= 0;
            boolean z17 = this.f42247j;
            if ((!z17 || z16) && ((!(z12 = this.f42242L) || z10) && ((z17 || !z16) && ((z12 || !z10) && !this.f42250y)))) {
                return;
            }
            this.f42250y = false;
            k(spannableStringBuilder2);
        }
    }

    public final boolean j() {
        return (getLeftFadingEdgeStrength() == 0.0f) ^ (getRightFadingEdgeStrength() == 0.0f);
    }

    public final void k(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            if (this.f42245g.equals(getText())) {
                return;
            }
            setText(this.f42245g);
            return;
        }
        spannableStringBuilder.insert(0, this.f42245g);
        if (this.f42247j) {
            spannableStringBuilder.setSpan(f42238T, 0, 0, 17);
        }
        if (this.f42242L) {
            spannableStringBuilder.setSpan(f42239U, 0, 0, 17);
        }
        if (spannableStringBuilder.equals(getText())) {
            return;
        }
        spannableStringBuilder.setSpan(f42240V, 0, 0, 17);
        setText(spannableStringBuilder);
        ViewTreeObserverOnPreDrawListenerC6775t.a(this, new Ve.p(new a(), this));
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f42241H != null && h() && j()) {
            AbstractC3918m abstractC3918m = AbstractC3918m.this;
            abstractC3918m.f46813V.removeMessages(R.id.check_title_marquee);
            abstractC3918m.f46813V.sendEmptyMessageDelayed(R.id.check_title_marquee, 3000L);
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEvent(int i10) {
        if (i10 == 4 && this.f42244Q) {
            return;
        }
        super.sendAccessibilityEvent(i10);
    }

    public void setBlockAccessibilityAnnounceForMarquee(boolean z10) {
        this.f42244Q = z10;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        boolean zIsEnabled = isEnabled();
        super.setEnabled(z10);
        if (zIsEnabled == z10 || !this.f42247j) {
            return;
        }
        this.f42250y = true;
        if (getLayout() != null) {
            i();
        } else {
            ViewTreeObserverOnPreDrawListenerC6775t.a(this, new Ve.p(new C9.k(this, 10), this));
        }
    }

    public void setExplicitBadgeColor(Integer num) {
        if (num == null) {
            num = this.f42249x;
        }
        if (num == null) {
            num = Integer.valueOf(getContext().getColor(R.color.system_gray));
        }
        boolean zEquals = num.equals(this.l);
        boolean z10 = !zEquals;
        if (zEquals) {
            return;
        }
        this.f42250y = z10;
        this.l = num;
        invalidate();
    }

    public void setFavoriteTintColor(Integer num) {
        if (num == null) {
            num = Integer.valueOf(getContext().getColor(R.color.favorite_star_color));
        }
        if (num.equals(this.f42243M)) {
            return;
        }
        this.f42243M = num;
        invalidate();
    }

    public void setIsGreyedOut(boolean z10) {
        if (this.f42248k != z10) {
            p338q8.G0.u(this, z10);
        }
        this.f42248k = z10;
    }

    public void setMarqueeListener(e eVar) {
        this.f42241H = eVar;
    }

    public void setMonospacedDigitsEnabled(boolean z10) {
        getPaint().setFontFeatureSettings("tnum".concat(z10 ? " 1" : " 0"));
    }

    public void setSmoothScalingPaintFlags(boolean z10) {
        if (z10) {
            setPaintFlags(getPaintFlags() | 192);
        } else {
            setPaintFlags(getPaintFlags() & (-193));
        }
    }

    public void setSubPixelPositioningFlag(boolean z10) {
        if (z10) {
            setPaintFlags(getPaintFlags() | 128);
        } else {
            setPaintFlags(getPaintFlags() & (-129));
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        PrecomputedText precomputedText = charSequence instanceof PrecomputedText ? (PrecomputedText) charSequence : null;
        if (precomputedText != null) {
            Objects.toString(charSequence);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 36) {
                getTextDirectionHeuristic();
                LineBreakConfig lineBreakConfigBuild = A1.y.a().setLineBreakStyle(getLineBreakStyle()).setLineBreakWordStyle(getLineBreakWordStyle()).build();
                TextPaint paint = getPaint();
                int breakStrategy = getBreakStrategy();
                int hyphenationFrequency = getHyphenationFrequency();
                PrecomputedText.Params params = precomputedText.getParams();
                if (params.getBreakStrategy() == breakStrategy && params.getHyphenationFrequency() == hyphenationFrequency && params.getLineBreakConfig().equals(lineBreakConfigBuild) && params.getTextPaint().equalsForTextMeasurement(paint)) {
                    params.getTextDirection();
                } else {
                    Objects.toString(charSequence);
                    setTextMetricsParams(precomputedText.getParams());
                }
            } else {
                PrecomputedText.Params textMetricsParams = getTextMetricsParams();
                TextPaint textPaint = textMetricsParams.getTextPaint();
                textMetricsParams.getTextDirection();
                int breakStrategy2 = textMetricsParams.getBreakStrategy();
                int hyphenationFrequency2 = textMetricsParams.getHyphenationFrequency();
                PrecomputedText.Params params2 = precomputedText.getParams();
                if (i10 >= 33) {
                    LineBreakConfig lineBreakConfig = textMetricsParams.getLineBreakConfig();
                    if (params2.getBreakStrategy() == breakStrategy2 && params2.getHyphenationFrequency() == hyphenationFrequency2 && params2.getLineBreakConfig().equals(lineBreakConfig) && params2.getTextPaint().equalsForTextMeasurement(textPaint)) {
                        params2.getTextDirection();
                    } else {
                        Objects.toString(charSequence);
                        setTextMetricsParams(precomputedText.getParams());
                    }
                } else if (params2.getBreakStrategy() == breakStrategy2 && params2.getHyphenationFrequency() == hyphenationFrequency2 && params2.getTextPaint().equalsForTextMeasurement(textPaint)) {
                    params2.getTextDirection();
                } else {
                    Objects.toString(charSequence);
                    setTextMetricsParams(precomputedText.getParams());
                }
            }
        }
        super.setText(charSequence, bufferType);
    }

    public CustomTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42245g = "";
        this.f42244Q = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38143g);
            this.l = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(2, context.getColor(R.color.system_gray)));
            this.f42243M = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(3, context.getColor(R.color.favorite_star_color)));
            this.f42246h = typedArrayObtainStyledAttributes.getBoolean(0, true);
            if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
                setMonospacedDigitsEnabled(true);
            }
            typedArrayObtainStyledAttributes.recycle();
            setText(super.getText());
        }
        Integer num = this.l;
        if (num != null && num.intValue() != context.getColor(R.color.system_gray)) {
            this.f42249x = this.l;
        } else {
            this.f42249x = null;
        }
        i1.p(this, attributeSet);
    }
}
