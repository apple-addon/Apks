package C1;

import O1.q;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f1579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint.FontMetricsInt f1581h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1583k;
    public boolean l;

    public i(float f10, int i10, float f11, int i11, O1.c cVar, int i12) {
        float fH0 = i10 == 0 ? cVar.H0(q.p(4294967296L, f10)) : 0.0f;
        float fH1 = i11 == 0 ? cVar.H0(q.p(4294967296L, f11)) : 0.0f;
        this.f1574a = f10;
        this.f1575b = i10;
        this.f1576c = f11;
        this.f1577d = i11;
        this.f1578e = fH0;
        this.f1579f = fH1;
        this.f1580g = i12;
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f1581h;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        kotlin.jvm.internal.l.m("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.l) {
            F1.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f1583k;
    }

    @Override // android.text.style.ReplacementSpan
    @SuppressLint({"DocumentExceptions"})
    public final int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        float f10;
        float f11;
        this.l = true;
        float textSize = paint.getTextSize();
        this.f1581h = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            F1.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i12 = this.f1575b;
        if (i12 == 0) {
            f10 = this.f1578e;
        } else {
            if (i12 != 1) {
                F1.a.b("Unsupported unit.");
                throw new p020ai.h();
            }
            f10 = this.f1574a * textSize;
        }
        this.f1582j = (int) Math.ceil(f10);
        int i13 = this.f1577d;
        if (i13 == 0) {
            f11 = this.f1579f;
        } else {
            if (i13 != 1) {
                F1.a.b("Unsupported unit.");
                throw new p020ai.h();
            }
            f11 = this.f1576c * textSize;
        }
        this.f1583k = (int) Math.ceil(f11);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.f1580g) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                    }
                    break;
                case 1:
                case 4:
                    if (b() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                        fontMetricsInt.descent = b() + fontMetricsInt.ascent;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = b() + iB;
                    }
                    break;
                default:
                    F1.a.a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        if (!this.l) {
            F1.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f1582j;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
    }
}
