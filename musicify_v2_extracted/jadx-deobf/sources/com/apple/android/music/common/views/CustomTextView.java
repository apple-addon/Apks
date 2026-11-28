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
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.AbstractC13790m;
import com.apple.android.music.utils.C15545b1;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import java.util.Objects;
import kotlin.Unit;
import p002A1.C0044y;
import p053C9.C0595k;
import p355Qj.InterfaceC4899x0;
import p452Ve.RunnableC7206p;
import p712ja.C19388L0;
import p771n2.C20727a;
import p803oi.InterfaceC21233l;
import p821q.C21673A;
import p829q8.C21972G0;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextView extends C21673A {

    /* JADX INFO: renamed from: T */
    public static final C12051c f43435T = new C12051c();

    /* JADX INFO: renamed from: U */
    public static final C12052d f43436U = new C12052d();

    /* JADX INFO: renamed from: V */
    public static final C12054f f43437V = new C12054f();

    /* JADX INFO: renamed from: H */
    public InterfaceC12053e f43438H;

    /* JADX INFO: renamed from: L */
    public boolean f43439L;

    /* JADX INFO: renamed from: M */
    public Integer f43440M;

    /* JADX INFO: renamed from: Q */
    public boolean f43441Q;

    /* JADX INFO: renamed from: g */
    public CharSequence f43442g;

    /* JADX INFO: renamed from: h */
    public final boolean f43443h;

    /* JADX INFO: renamed from: j */
    public boolean f43444j;

    /* JADX INFO: renamed from: k */
    public boolean f43445k;

    /* JADX INFO: renamed from: l */
    public Integer f43446l;

    /* JADX INFO: renamed from: x */
    public final Integer f43447x;

    /* JADX INFO: renamed from: y */
    public boolean f43448y;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.CustomTextView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12049a implements InterfaceC21233l<View, Unit> {
        public C12049a() {
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(View view) {
            C12051c c12051c = CustomTextView.f43435T;
            CustomTextView.this.m16117i();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.CustomTextView$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12050b extends ImageSpan {
        public C12050b(Drawable drawable) {
            super(drawable, 2);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                CustomTextView customTextView = CustomTextView.this;
                Integer numValueOf = customTextView.f43440M;
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(customTextView.getContext().getColor(R.color.favorite_star_color));
                }
                drawable.setTintMode(PorterDuff.Mode.SRC_IN);
                drawable.setTint(numValueOf.intValue());
            }
            super.draw(canvas, charSequence, i10, i11, f10, i12, i13, i14, paint);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.CustomTextView$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12051c {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.CustomTextView$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12052d {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.CustomTextView$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC12053e {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.CustomTextView$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12054f {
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
        spannableString.setSpan(new C12050b(drawableMutate), 1, 2, 18);
        return spannableString;
    }

    private int getEffectiveExplicitBadgeColor() {
        int iIntValue;
        Integer num = this.f43446l;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            Integer num2 = this.f43447x;
            iIntValue = num2 != null ? num2.intValue() : getContext().getColor(R.color.system_gray);
        }
        return !isEnabled() ? C20727a.m27293i(iIntValue, 76) : iIntValue;
    }

    public Integer getExplicitBadgeColor() {
        return this.f43446l;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m16116h() {
        return getLeftFadingEdgeStrength() > 0.0f || getRightFadingEdgeStrength() > 0.0f;
    }

    /* JADX INFO: renamed from: i */
    public final void m16117i() {
        boolean z10;
        boolean z11;
        boolean z12;
        CharSequence spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (this.f43444j) {
            int effectiveExplicitBadgeColor = getEffectiveExplicitBadgeColor();
            Context context = getContext();
            int[] iArr = {effectiveExplicitBadgeColor};
            int i10 = C15557f1.f52645a;
            String str = (String) ((InterfaceC4899x0) C19388L0.f62097q.getValue()).getValue();
            if (str == null || str.isEmpty()) {
                spannableStringBuilder = new SpannableStringBuilder();
            } else {
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new C12094M(C15545b1.m19389a(context, "fonts/NotoSansSymbols.otf")), 0, str.length(), 33);
                context.getResources().getColor(R.color.system_gray);
                spannableString.setSpan(new ForegroundColorSpan(iArr[0]), 0, str.length(), 33);
                spannableStringBuilder = spannableString;
            }
            spannableStringBuilder2.append(spannableStringBuilder);
        }
        if (this.f43439L) {
            spannableStringBuilder2.append(getDynamicSpannableFavoriteIcon());
        }
        Layout layout = getLayout();
        Object obj = f43436U;
        Object obj2 = f43435T;
        if (layout == null) {
            if (this.f43442g.equals(getText())) {
                m16119k(spannableStringBuilder2);
                return;
            }
            if (getText() instanceof Spanned) {
                Spanned spanned = (Spanned) getText();
                boolean z13 = spanned.getSpanStart(obj2) >= 0;
                z10 = spanned.getSpanStart(obj) >= 0;
                boolean z14 = this.f43444j;
                if ((!z14 || z13) && ((!(z11 = this.f43439L) || z10) && ((z14 || !z13) && ((z11 || !z10) && !this.f43448y)))) {
                    return;
                }
                this.f43448y = false;
                m16119k(spannableStringBuilder2);
                return;
            }
            return;
        }
        int ellipsisStart = getLayout().getEllipsisStart(getLineCount() - 1);
        boolean z15 = (getText() instanceof Spanned) && ((Spanned) getText()).getSpanStart(f43437V) >= 0;
        if (ellipsisStart > 0 && this.f43443h && (this.f43442g.equals(getText()) || z15)) {
            if (spannableStringBuilder2.length() > 0) {
                spannableStringBuilder2.insert(0, "…");
                spannableStringBuilder2.insert(0, this.f43442g.subSequence(0, Math.max(0, ellipsisStart - spannableStringBuilder2.length())));
                if (this.f43444j) {
                    spannableStringBuilder2.setSpan(obj2, 0, 0, 17);
                }
                if (this.f43439L) {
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
        if (this.f43442g.equals(getText())) {
            m16119k(spannableStringBuilder2);
            return;
        }
        if (getText() instanceof Spanned) {
            Spanned spanned2 = (Spanned) getText();
            boolean z16 = spanned2.getSpanStart(obj2) >= 0;
            z10 = spanned2.getSpanStart(obj) >= 0;
            boolean z17 = this.f43444j;
            if ((!z17 || z16) && ((!(z12 = this.f43439L) || z10) && ((z17 || !z16) && ((z12 || !z10) && !this.f43448y)))) {
                return;
            }
            this.f43448y = false;
            m16119k(spannableStringBuilder2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m16118j() {
        return (getLeftFadingEdgeStrength() == 0.0f) ^ (getRightFadingEdgeStrength() == 0.0f);
    }

    /* JADX INFO: renamed from: k */
    public final void m16119k(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            if (this.f43442g.equals(getText())) {
                return;
            }
            setText(this.f43442g);
            return;
        }
        spannableStringBuilder.insert(0, this.f43442g);
        if (this.f43444j) {
            spannableStringBuilder.setSpan(f43435T, 0, 0, 17);
        }
        if (this.f43439L) {
            spannableStringBuilder.setSpan(f43436U, 0, 0, 17);
        }
        if (spannableStringBuilder.equals(getText())) {
            return;
        }
        spannableStringBuilder.setSpan(f43437V, 0, 0, 17);
        setText(spannableStringBuilder);
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(this, new RunnableC7206p(new C12049a(), this));
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f43438H != null && m16116h() && m16118j()) {
            AbstractC13790m abstractC13790m = AbstractC13790m.this;
            abstractC13790m.f48085V.removeMessages(R.id.check_title_marquee);
            abstractC13790m.f48085V.sendEmptyMessageDelayed(R.id.check_title_marquee, 3000L);
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEvent(int i10) {
        if (i10 == 4 && this.f43441Q) {
            return;
        }
        super.sendAccessibilityEvent(i10);
    }

    public void setBlockAccessibilityAnnounceForMarquee(boolean z10) {
        this.f43441Q = z10;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        boolean zIsEnabled = isEnabled();
        super.setEnabled(z10);
        if (zIsEnabled == z10 || !this.f43444j) {
            return;
        }
        this.f43448y = true;
        if (getLayout() != null) {
            m16117i();
        } else {
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(this, new RunnableC7206p(new C0595k(this, 10), this));
        }
    }

    public void setExplicitBadgeColor(Integer num) {
        if (num == null) {
            num = this.f43447x;
        }
        if (num == null) {
            num = Integer.valueOf(getContext().getColor(R.color.system_gray));
        }
        boolean zEquals = num.equals(this.f43446l);
        boolean z10 = !zEquals;
        if (zEquals) {
            return;
        }
        this.f43448y = z10;
        this.f43446l = num;
        invalidate();
    }

    public void setFavoriteTintColor(Integer num) {
        if (num == null) {
            num = Integer.valueOf(getContext().getColor(R.color.favorite_star_color));
        }
        if (num.equals(this.f43440M)) {
            return;
        }
        this.f43440M = num;
        invalidate();
    }

    public void setIsGreyedOut(boolean z10) {
        if (this.f43445k != z10) {
            C21972G0.m28630u(this, z10);
        }
        this.f43445k = z10;
    }

    public void setMarqueeListener(InterfaceC12053e interfaceC12053e) {
        this.f43438H = interfaceC12053e;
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
                LineBreakConfig lineBreakConfigBuild = C0044y.m128a().setLineBreakStyle(getLineBreakStyle()).setLineBreakWordStyle(getLineBreakWordStyle()).build();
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
        this.f43442g = "";
        this.f43441Q = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38768g);
            this.f43446l = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(2, context.getColor(R.color.system_gray)));
            this.f43440M = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(3, context.getColor(R.color.favorite_star_color)));
            this.f43443h = typedArrayObtainStyledAttributes.getBoolean(0, true);
            if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
                setMonospacedDigitsEnabled(true);
            }
            typedArrayObtainStyledAttributes.recycle();
            setText(super.getText());
        }
        Integer num = this.f43446l;
        if (num != null && num.intValue() != context.getColor(R.color.system_gray)) {
            this.f43447x = this.f43446l;
        } else {
            this.f43447x = null;
        }
        C15566i1.m19448p(this, attributeSet);
    }
}
