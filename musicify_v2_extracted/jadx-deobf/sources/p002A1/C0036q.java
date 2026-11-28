package p002A1;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import com.apple.android.music.library3.librarypin.C13018p;
import kotlin.jvm.internal.C19981l;
import p045C1.C0466e;
import p045C1.C0467f;

/* JADX INFO: renamed from: A1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0036q {

    /* JADX INFO: renamed from: a */
    public final CharSequence f114a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f115b;

    /* JADX INFO: renamed from: c */
    public final int f116c;

    /* JADX INFO: renamed from: d */
    public float f117d = Float.NaN;

    /* JADX INFO: renamed from: e */
    public float f118e = Float.NaN;

    /* JADX INFO: renamed from: f */
    public BoringLayout.Metrics f119f;

    /* JADX INFO: renamed from: g */
    public boolean f120g;

    /* JADX INFO: renamed from: h */
    public CharSequence f121h;

    public C0036q(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f114a = charSequence;
        this.f115b = textPaint;
        this.f116c = i10;
    }

    /* JADX INFO: renamed from: a */
    public final BoringLayout.Metrics m117a() {
        BoringLayout.Metrics metricsIsBoring;
        if (!this.f120g) {
            TextDirectionHeuristic textDirectionHeuristicM71b = C0019F.m71b(this.f116c);
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f114a;
            TextPaint textPaint = this.f115b;
            if (i10 >= 33) {
                metricsIsBoring = BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristicM71b, true, null);
            } else {
                metricsIsBoring = !textDirectionHeuristicM71b.isRtl(charSequence, 0, charSequence.length()) ? BoringLayout.isBoring(charSequence, textPaint, null) : null;
            }
            this.f119f = metricsIsBoring;
            this.f120g = true;
        }
        return this.f119f;
    }

    /* JADX INFO: renamed from: b */
    public final CharSequence m118b() {
        CharSequence charSequence = this.f121h;
        if (charSequence != null) {
            C19981l.m26522d(charSequence);
            return charSequence;
        }
        CharSequence charSequence2 = this.f114a;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            if (C13018p.m16747j(spanned, CharacterStyle.class)) {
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
        this.f121h = charSequence2;
        return charSequence2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX INFO: renamed from: c */
    public final float m119c() {
        if (!Float.isNaN(this.f117d)) {
            return this.f117d;
        }
        BoringLayout.Metrics metricsM117a = m117a();
        float fCeil = metricsM117a != null ? metricsM117a.width : -1;
        TextPaint textPaint = this.f115b;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(m118b(), 0, m118b().length(), textPaint));
        }
        if (fCeil != 0.0f) {
            CharSequence charSequence = this.f114a;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (C13018p.m16747j(spanned, C0467f.class) || C13018p.m16747j(spanned, C0466e.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f117d = fCeil;
        return fCeil;
    }
}
