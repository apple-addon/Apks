package A1;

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
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextUtils.TruncateAt f120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B1.d f123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Layout f124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f129k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f131n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C1.h[] f132o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f133p = new Rect();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o f134q;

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
    public D(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, boolean z10, int i12, int i13, int i14, int i15, int i16, int i17, q qVar) {
        int i18;
        Layout layoutA;
        C1.h[] hVarArr;
        int i19;
        int i20;
        int i21;
        char c10;
        long j10;
        int i22;
        long jA;
        int i23;
        int i24;
        long jA2;
        ?? IsFallbackLineSpacingEnabled;
        long jA3;
        Paint.FontMetricsInt fontMetricsInt;
        C1.h hVar;
        C1.h hVar2;
        int i25;
        this.f119a = textPaint;
        this.f120b = truncateAt;
        this.f121c = z10;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = F.b(i11);
        Layout.Alignment alignment = B.f116a;
        Layout.Alignment alignment2 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? Layout.Alignment.ALIGN_NORMAL : B.f117b : B.f116a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z11 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, C1.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = qVar.a();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            if (metricsA == null || qVar.c() > f10 || z11) {
                this.l = false;
                i18 = i12;
                layoutA = A.a(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristicB, alignment2, i18, truncateAt, (int) Math.ceil(d10), i17, z10, i13, i14, i15, i16);
                textDirectionHeuristicB = textDirectionHeuristicB;
            } else {
                this.l = true;
                if (iCeil < 0) {
                    F1.a.a("negative width");
                }
                if (iCeil < 0) {
                    F1.a.a("negative ellipsized width");
                }
                layoutA = Build.VERSION.SDK_INT >= 33 ? h.a(charSequence, textPaint, iCeil, alignment2, metricsA, z10, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z10, truncateAt, iCeil);
                i18 = i12;
            }
            this.f124f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i18);
            this.f125g = iMin;
            int i26 = iMin - 1;
            this.f122d = iMin >= i18 && (layoutA.getEllipsisCount(i26) > 0 || layoutA.getLineEnd(i26) != charSequence.length());
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text = layoutA.getText();
                kotlin.jvm.internal.l.e(text, "null cannot be cast to non-null type android.text.Spanned");
                if (com.apple.android.music.library3.librarypin.p.j((Spanned) text, C1.h.class) || layoutA.getText().length() <= 0) {
                    CharSequence text2 = layoutA.getText();
                    kotlin.jvm.internal.l.e(text2, "null cannot be cast to non-null type android.text.Spanned");
                    i19 = 0;
                    hVarArr = (C1.h[]) ((Spanned) text2).getSpans(0, layoutA.getText().length(), C1.h.class);
                } else {
                    hVarArr = null;
                    i19 = 0;
                }
            } else {
                hVarArr = null;
                i19 = 0;
            }
            this.f132o = hVarArr;
            if (hVarArr == null || (hVar2 = (C1.h) p042bi.n.S(hVarArr)) == null) {
                i20 = 2;
                i21 = i19;
            } else {
                if (hVar2.f1565c) {
                    i20 = 2;
                    i25 = hVar2.f1568f == 2 ? 1 : i25;
                    i21 = i25;
                } else {
                    i20 = 2;
                }
                i25 = i19;
                i21 = i25;
            }
            int i27 = (hVarArr == null || (hVar = (C1.h) p042bi.n.S(hVarArr)) == null || !hVar.f1566d || hVar.f1568f != i20) ? i19 : 1;
            if (i21 == 0 || i27 == 0) {
                if (z10) {
                    c10 = ' ';
                    j10 = 4294967295L;
                    i22 = 33;
                } else {
                    if (this.l) {
                        i22 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((BoringLayout) layoutA).isFallbackLineSpacingEnabled() : i19;
                    } else {
                        i22 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((StaticLayout) layoutA).isFallbackLineSpacingEnabled() : 1;
                    }
                    if (IsFallbackLineSpacingEnabled != 0) {
                        c10 = ' ';
                        j10 = 4294967295L;
                    } else {
                        TextPaint paint = layoutA.getPaint();
                        CharSequence text3 = layoutA.getText();
                        c10 = ' ';
                        Rect rectA = r.a(paint, text3, layoutA.getLineStart(i19), layoutA.getLineEnd(i19));
                        int lineAscent = layoutA.getLineAscent(i19);
                        j10 = 4294967295L;
                        int i28 = rectA.top;
                        int topPadding = i28 < lineAscent ? lineAscent - i28 : layoutA.getTopPadding();
                        rectA = iMin != 1 ? r.a(paint, text3, layoutA.getLineStart(i26), layoutA.getLineEnd(i26)) : rectA;
                        int lineDescent = layoutA.getLineDescent(i26);
                        int i29 = rectA.bottom;
                        int bottomPadding = i29 > lineDescent ? i29 - lineDescent : layoutA.getBottomPadding();
                        jA = (topPadding == 0 && bottomPadding == 0) ? jA : F.a(topPadding, bottomPadding);
                        if (i21 != 0) {
                            i23 = i19;
                        } else {
                            i23 = (int) (jA >> c10);
                        }
                        if (i27 != 0) {
                            i24 = i19;
                        } else {
                            i24 = (int) (jA & j10);
                        }
                        jA2 = F.a(i23, i24);
                    }
                }
                jA = F.f136b;
                if (i21 != 0) {
                    i23 = i19;
                } else {
                    i23 = (int) (jA >> c10);
                }
                if (i27 != 0) {
                    i24 = i19;
                } else {
                    i24 = (int) (jA & j10);
                }
                jA2 = F.a(i23, i24);
            } else {
                jA2 = F.f136b;
                c10 = ' ';
                j10 = 4294967295L;
                i22 = 33;
            }
            if (hVarArr != null) {
                int length2 = hVarArr.length;
                int iMax = i19;
                int iMax2 = iMax;
                for (int i30 = iMax2; i30 < length2; i30++) {
                    C1.h hVar3 = hVarArr[i30];
                    int i31 = hVar3.f1573k;
                    iMax = i31 < 0 ? Math.max(iMax, Math.abs(i31)) : iMax;
                    int i32 = hVar3.l;
                    if (i32 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i32));
                    }
                }
                jA3 = (iMax == 0 && iMax2 == 0) ? F.f136b : F.a(iMax, iMax2);
            } else {
                jA3 = F.f136b;
            }
            this.f126h = Math.max((int) (jA2 >> c10), (int) (jA3 >> c10));
            this.f127i = Math.max((int) (jA2 & j10), (int) (jA3 & j10));
            TextPaint textPaint2 = this.f119a;
            C1.h[] hVarArr2 = this.f132o;
            int i33 = this.f125g - 1;
            Layout layout = this.f124f;
            if (layout.getLineStart(i33) != layout.getLineEnd(i33) || hVarArr2 == null || hVarArr2.length == 0) {
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                C1.h hVar4 = (C1.h) p042bi.n.Q(hVarArr2);
                spannableString.setSpan(new C1.h(hVar4.f1563a, spannableString.length(), (i33 == 0 || !hVar4.f1566d) ? hVar4.f1566d : i19, hVar4.f1566d, hVar4.f1567e, hVar4.f1568f), i19, spannableString.length(), i22);
                StaticLayout staticLayoutA = A.a(spannableString, textPaint2, Log.LOG_LEVEL_OFF, spannableString.length(), textDirectionHeuristicB, n.f144a, Log.LOG_LEVEL_OFF, null, Log.LOG_LEVEL_OFF, 0, this.f121c, 0, 0, 0, 0);
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(i19);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(i19);
                fontMetricsInt.top = staticLayoutA.getLineTop(i19);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(i19);
            }
            this.f131n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i26) - g(i26))) : i19;
            this.f130m = fontMetricsInt;
            Layout layout2 = this.f124f;
            this.f128j = C1.d.a(layout2, i26, layout2.getPaint());
            Layout layout3 = this.f124f;
            this.f129k = C1.d.b(layout3, i26, layout3.getPaint());
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final int a() {
        boolean z10 = this.f122d;
        Layout layout = this.f124f;
        return (z10 ? layout.getLineBottom(this.f125g - 1) : layout.getHeight()) + this.f126h + this.f127i + this.f131n;
    }

    public final float b(int i10) {
        if (i10 == this.f125g - 1) {
            return this.f128j + this.f129k;
        }
        return 0.0f;
    }

    public final o c() {
        o oVar = this.f134q;
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = new o(this.f124f);
        this.f134q = oVar2;
        return oVar2;
    }

    public final float d(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f126h + ((i10 != this.f125g + (-1) || (fontMetricsInt = this.f130m) == null) ? this.f124f.getLineBaseline(i10) : g(i10) - fontMetricsInt.ascent);
    }

    public final float e(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        int i11 = this.f125g;
        int i12 = i11 - 1;
        Layout layout = this.f124f;
        if (i10 != i12 || (fontMetricsInt = this.f130m) == null) {
            return this.f126h + layout.getLineBottom(i10) + (i10 == i11 + (-1) ? this.f127i : 0);
        }
        return layout.getLineBottom(i10 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i10) {
        ThreadLocal<C> threadLocal = F.f135a;
        Layout layout = this.f124f;
        return (layout.getEllipsisCount(i10) <= 0 || this.f120b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i10) : layout.getText().length();
    }

    public final float g(int i10) {
        return this.f124f.getLineTop(i10) + (i10 == 0 ? 0 : this.f126h);
    }

    public final float h(int i10, boolean z10) {
        return b(this.f124f.getLineForOffset(i10)) + c().c(i10, true, z10);
    }

    public final float i(int i10, boolean z10) {
        return b(this.f124f.getLineForOffset(i10)) + c().c(i10, false, z10);
    }

    public final B1.d j() {
        B1.d dVar = this.f123e;
        if (dVar != null) {
            return dVar;
        }
        Layout layout = this.f124f;
        B1.d dVar2 = new B1.d(layout.getText(), layout.getText().length(), this.f119a.getTextLocale());
        this.f123e = dVar2;
        return dVar2;
    }
}
