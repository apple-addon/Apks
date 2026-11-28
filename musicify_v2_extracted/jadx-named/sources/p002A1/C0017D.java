package p002A1;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import bi.C10075n;
import com.apple.android.music.library3.librarypin.C13018p;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p023B1.C0219d;
import p045C1.C0462a;
import p045C1.C0465d;
import p045C1.C0469h;
import p110F1.C1235a;

/* JADX INFO: renamed from: A1.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0017D {

    /* JADX INFO: renamed from: a */
    public final TextPaint f79a;

    /* JADX INFO: renamed from: b */
    public final TextUtils.TruncateAt f80b;

    /* JADX INFO: renamed from: c */
    public final boolean f81c;

    /* JADX INFO: renamed from: d */
    public final boolean f82d;

    /* JADX INFO: renamed from: e */
    public C0219d f83e;

    /* JADX INFO: renamed from: f */
    public final Layout f84f;

    /* JADX INFO: renamed from: g */
    public final int f85g;

    /* JADX INFO: renamed from: h */
    public final int f86h;

    /* JADX INFO: renamed from: i */
    public final int f87i;

    /* JADX INFO: renamed from: j */
    public final float f88j;

    /* JADX INFO: renamed from: k */
    public final float f89k;

    /* JADX INFO: renamed from: l */
    public final boolean f90l;

    /* JADX INFO: renamed from: m */
    public final Paint.FontMetricsInt f91m;

    /* JADX INFO: renamed from: n */
    public final int f92n;

    /* JADX INFO: renamed from: o */
    public final C0469h[] f93o;

    /* JADX INFO: renamed from: p */
    public final Rect f94p = new Rect();

    /* JADX INFO: renamed from: q */
    public C0034o f95q;

    /* JADX WARN: Code duplicated, block: B:115:0x0219  */
    /* JADX WARN: Code duplicated, block: B:116:0x021b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0220  */
    /* JADX WARN: Code duplicated, block: B:119:0x0222  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r32v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    public C0017D(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, boolean z10, int i12, int i13, int i14, int i15, int i16, int i17, C0036q c0036q) {
        int i18;
        Layout layoutM56a;
        C0469h[] c0469hArr;
        int i19;
        int i20;
        int i21;
        char c10;
        long j10;
        int i22;
        long jM70a;
        int i23;
        int i24;
        long jM70a2;
        ?? IsFallbackLineSpacingEnabled;
        long jM70a3;
        Paint.FontMetricsInt fontMetricsInt;
        C0469h c0469h;
        C0469h c0469h2;
        int i25;
        this.f79a = textPaint;
        this.f80b = truncateAt;
        this.f81c = z10;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicM71b = C0019F.m71b(i11);
        Layout.Alignment alignment = C0015B.f76a;
        Layout.Alignment alignment2 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? Layout.Alignment.ALIGN_NORMAL : C0015B.f77b : C0015B.f76a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z11 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, C0462a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsM117a = c0036q.m117a();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            if (metricsM117a == null || c0036q.m119c() > f10 || z11) {
                this.f90l = false;
                i18 = i12;
                layoutM56a = C0014A.m56a(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristicM71b, alignment2, i18, truncateAt, (int) Math.ceil(d10), i17, z10, i13, i14, i15, i16);
                textDirectionHeuristicM71b = textDirectionHeuristicM71b;
            } else {
                this.f90l = true;
                if (iCeil < 0) {
                    C1235a.m2146a("negative width");
                }
                if (iCeil < 0) {
                    C1235a.m2146a("negative ellipsized width");
                }
                layoutM56a = Build.VERSION.SDK_INT >= 33 ? C0027h.m90a(charSequence, textPaint, iCeil, alignment2, metricsM117a, z10, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsM117a, z10, truncateAt, iCeil);
                i18 = i12;
            }
            this.f84f = layoutM56a;
            Trace.endSection();
            int iMin = Math.min(layoutM56a.getLineCount(), i18);
            this.f85g = iMin;
            int i26 = iMin - 1;
            this.f82d = iMin >= i18 && (layoutM56a.getEllipsisCount(i26) > 0 || layoutM56a.getLineEnd(i26) != charSequence.length());
            if (layoutM56a.getText() instanceof Spanned) {
                CharSequence text = layoutM56a.getText();
                C19981l.m26523e(text, "null cannot be cast to non-null type android.text.Spanned");
                if (C13018p.m16747j((Spanned) text, C0469h.class) || layoutM56a.getText().length() <= 0) {
                    CharSequence text2 = layoutM56a.getText();
                    C19981l.m26523e(text2, "null cannot be cast to non-null type android.text.Spanned");
                    i19 = 0;
                    c0469hArr = (C0469h[]) ((Spanned) text2).getSpans(0, layoutM56a.getText().length(), C0469h.class);
                } else {
                    c0469hArr = null;
                    i19 = 0;
                }
            } else {
                c0469hArr = null;
                i19 = 0;
            }
            this.f93o = c0469hArr;
            if (c0469hArr == null || (c0469h2 = (C0469h) C10075n.m14359S(c0469hArr)) == null) {
                i20 = 2;
                i21 = i19;
            } else {
                if (c0469h2.f1556c) {
                    i20 = 2;
                    i25 = c0469h2.f1559f == 2 ? 1 : i25;
                    i21 = i25;
                } else {
                    i20 = 2;
                }
                i25 = i19;
                i21 = i25;
            }
            int i27 = (c0469hArr == null || (c0469h = (C0469h) C10075n.m14359S(c0469hArr)) == null || !c0469h.f1557d || c0469h.f1559f != i20) ? i19 : 1;
            if (i21 == 0 || i27 == 0) {
                if (z10) {
                    c10 = ' ';
                    j10 = 4294967295L;
                    i22 = 33;
                } else {
                    if (this.f90l) {
                        i22 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((BoringLayout) layoutM56a).isFallbackLineSpacingEnabled() : i19;
                    } else {
                        i22 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((StaticLayout) layoutM56a).isFallbackLineSpacingEnabled() : 1;
                    }
                    if (IsFallbackLineSpacingEnabled != 0) {
                        c10 = ' ';
                        j10 = 4294967295L;
                    } else {
                        TextPaint paint = layoutM56a.getPaint();
                        CharSequence text3 = layoutM56a.getText();
                        c10 = ' ';
                        Rect rectM120a = C0037r.m120a(paint, text3, layoutM56a.getLineStart(i19), layoutM56a.getLineEnd(i19));
                        int lineAscent = layoutM56a.getLineAscent(i19);
                        j10 = 4294967295L;
                        int i28 = rectM120a.top;
                        int topPadding = i28 < lineAscent ? lineAscent - i28 : layoutM56a.getTopPadding();
                        rectM120a = iMin != 1 ? C0037r.m120a(paint, text3, layoutM56a.getLineStart(i26), layoutM56a.getLineEnd(i26)) : rectM120a;
                        int lineDescent = layoutM56a.getLineDescent(i26);
                        int i29 = rectM120a.bottom;
                        int bottomPadding = i29 > lineDescent ? i29 - lineDescent : layoutM56a.getBottomPadding();
                        jM70a = (topPadding == 0 && bottomPadding == 0) ? jM70a : C0019F.m70a(topPadding, bottomPadding);
                        if (i21 != 0) {
                            i23 = i19;
                        } else {
                            i23 = (int) (jM70a >> c10);
                        }
                        if (i27 != 0) {
                            i24 = i19;
                        } else {
                            i24 = (int) (jM70a & j10);
                        }
                        jM70a2 = C0019F.m70a(i23, i24);
                    }
                }
                jM70a = C0019F.f97b;
                if (i21 != 0) {
                    i23 = i19;
                } else {
                    i23 = (int) (jM70a >> c10);
                }
                if (i27 != 0) {
                    i24 = i19;
                } else {
                    i24 = (int) (jM70a & j10);
                }
                jM70a2 = C0019F.m70a(i23, i24);
            } else {
                jM70a2 = C0019F.f97b;
                c10 = ' ';
                j10 = 4294967295L;
                i22 = 33;
            }
            if (c0469hArr != null) {
                int length2 = c0469hArr.length;
                int iMax = i19;
                int iMax2 = iMax;
                for (int i30 = iMax2; i30 < length2; i30++) {
                    C0469h c0469h3 = c0469hArr[i30];
                    int i31 = c0469h3.f1564k;
                    iMax = i31 < 0 ? Math.max(iMax, Math.abs(i31)) : iMax;
                    int i32 = c0469h3.f1565l;
                    if (i32 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i32));
                    }
                }
                jM70a3 = (iMax == 0 && iMax2 == 0) ? C0019F.f97b : C0019F.m70a(iMax, iMax2);
            } else {
                jM70a3 = C0019F.f97b;
            }
            this.f86h = Math.max((int) (jM70a2 >> c10), (int) (jM70a3 >> c10));
            this.f87i = Math.max((int) (jM70a2 & j10), (int) (jM70a3 & j10));
            TextPaint textPaint2 = this.f79a;
            C0469h[] c0469hArr2 = this.f93o;
            int i33 = this.f85g - 1;
            Layout layout = this.f84f;
            if (layout.getLineStart(i33) != layout.getLineEnd(i33) || c0469hArr2 == null || c0469hArr2.length == 0) {
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                C0469h c0469h4 = (C0469h) C10075n.m14357Q(c0469hArr2);
                spannableString.setSpan(new C0469h(c0469h4.f1554a, spannableString.length(), (i33 == 0 || !c0469h4.f1557d) ? c0469h4.f1557d : i19, c0469h4.f1557d, c0469h4.f1558e, c0469h4.f1559f), i19, spannableString.length(), i22);
                StaticLayout staticLayoutM56a = C0014A.m56a(spannableString, textPaint2, Log.LOG_LEVEL_OFF, spannableString.length(), textDirectionHeuristicM71b, C0033n.f105a, Log.LOG_LEVEL_OFF, null, Log.LOG_LEVEL_OFF, 0, this.f81c, 0, 0, 0, 0);
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutM56a.getLineAscent(i19);
                fontMetricsInt.descent = staticLayoutM56a.getLineDescent(i19);
                fontMetricsInt.top = staticLayoutM56a.getLineTop(i19);
                fontMetricsInt.bottom = staticLayoutM56a.getLineBottom(i19);
            }
            this.f92n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (m62e(i26) - m64g(i26))) : i19;
            this.f91m = fontMetricsInt;
            Layout layout2 = this.f84f;
            this.f88j = C0465d.m824a(layout2, i26, layout2.getPaint());
            Layout layout3 = this.f84f;
            this.f89k = C0465d.m825b(layout3, i26, layout3.getPaint());
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m58a() {
        boolean z10 = this.f82d;
        Layout layout = this.f84f;
        return (z10 ? layout.getLineBottom(this.f85g - 1) : layout.getHeight()) + this.f86h + this.f87i + this.f92n;
    }

    /* JADX INFO: renamed from: b */
    public final float m59b(int i10) {
        if (i10 == this.f85g - 1) {
            return this.f88j + this.f89k;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final C0034o m60c() {
        C0034o c0034o = this.f95q;
        if (c0034o != null) {
            return c0034o;
        }
        C0034o c0034o2 = new C0034o(this.f84f);
        this.f95q = c0034o2;
        return c0034o2;
    }

    /* JADX INFO: renamed from: d */
    public final float m61d(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f86h + ((i10 != this.f85g + (-1) || (fontMetricsInt = this.f91m) == null) ? this.f84f.getLineBaseline(i10) : m64g(i10) - fontMetricsInt.ascent);
    }

    /* JADX INFO: renamed from: e */
    public final float m62e(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        int i11 = this.f85g;
        int i12 = i11 - 1;
        Layout layout = this.f84f;
        if (i10 != i12 || (fontMetricsInt = this.f91m) == null) {
            return this.f86h + layout.getLineBottom(i10) + (i10 == i11 + (-1) ? this.f87i : 0);
        }
        return layout.getLineBottom(i10 - 1) + fontMetricsInt.bottom;
    }

    /* JADX INFO: renamed from: f */
    public final int m63f(int i10) {
        ThreadLocal<C0016C> threadLocal = C0019F.f96a;
        Layout layout = this.f84f;
        return (layout.getEllipsisCount(i10) <= 0 || this.f80b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i10) : layout.getText().length();
    }

    /* JADX INFO: renamed from: g */
    public final float m64g(int i10) {
        return this.f84f.getLineTop(i10) + (i10 == 0 ? 0 : this.f86h);
    }

    /* JADX INFO: renamed from: h */
    public final float m65h(int i10, boolean z10) {
        return m59b(this.f84f.getLineForOffset(i10)) + m60c().m113c(i10, true, z10);
    }

    /* JADX INFO: renamed from: i */
    public final float m66i(int i10, boolean z10) {
        return m59b(this.f84f.getLineForOffset(i10)) + m60c().m113c(i10, false, z10);
    }

    /* JADX INFO: renamed from: j */
    public final C0219d m67j() {
        C0219d c0219d = this.f83e;
        if (c0219d != null) {
            return c0219d;
        }
        Layout layout = this.f84f;
        C0219d c0219d2 = new C0219d(layout.getText(), layout.getText().length(), this.f79a.getTextLocale());
        this.f83e = c0219d2;
        return c0219d2;
    }
}
