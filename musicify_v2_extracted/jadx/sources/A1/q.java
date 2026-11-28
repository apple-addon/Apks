package A1;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f156d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f157e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f160h;

    public q(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f153a = charSequence;
        this.f154b = textPaint;
        this.f155c = i10;
    }

    public final BoringLayout.Metrics a() {
        BoringLayout.Metrics metricsIsBoring;
        if (!this.f159g) {
            TextDirectionHeuristic textDirectionHeuristicB = F.b(this.f155c);
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f153a;
            TextPaint textPaint = this.f154b;
            if (i10 >= 33) {
                metricsIsBoring = BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristicB, true, null);
            } else {
                metricsIsBoring = !textDirectionHeuristicB.isRtl(charSequence, 0, charSequence.length()) ? BoringLayout.isBoring(charSequence, textPaint, null) : null;
            }
            this.f158f = metricsIsBoring;
            this.f159g = true;
        }
        return this.f158f;
    }

    public final CharSequence b() {
        CharSequence charSequence = this.f160h;
        if (charSequence != null) {
            kotlin.jvm.internal.l.d(charSequence);
            return charSequence;
        }
        CharSequence charSequence2 = this.f153a;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            if (com.apple.android.music.library3.librarypin.p.j(spanned, CharacterStyle.class)) {
                CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence2.length(), CharacterStyle.class);
                if (characterStyleArr != null && characterStyleArr.length != 0) {
                    SpannableString spannableString = null;
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence2);
                            }
                            spannableString.removeSpan(characterStyle);
                        }
                    }
                    if (spannableString != null) {
                        charSequence2 = spannableString;
                    }
                }
            }
        }
        this.f160h = charSequence2;
        return charSequence2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    public final float c() {
        if (!Float.isNaN(this.f156d)) {
            return this.f156d;
        }
        BoringLayout.Metrics metricsA = a();
        float fCeil = metricsA != null ? metricsA.width : -1;
        TextPaint textPaint = this.f154b;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(b(), 0, b().length(), textPaint));
        }
        if (fCeil != 0.0f) {
            CharSequence charSequence = this.f153a;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (com.apple.android.music.library3.librarypin.p.j(spanned, C1.f.class) || com.apple.android.music.library3.librarypin.p.j(spanned, C1.e.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f156d = fCeil;
        return fCeil;
    }
}
