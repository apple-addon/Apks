package p045C1;

import ai.C8531h;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.C19981l;
import p110F1.C1235a;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: C1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0470i extends ReplacementSpan {

    /* JADX INFO: renamed from: a */
    public final float f1566a;

    /* JADX INFO: renamed from: b */
    public final int f1567b;

    /* JADX INFO: renamed from: c */
    public final float f1568c;

    /* JADX INFO: renamed from: d */
    public final int f1569d;

    /* JADX INFO: renamed from: e */
    public final float f1570e;

    /* JADX INFO: renamed from: f */
    public final float f1571f;

    /* JADX INFO: renamed from: g */
    public final int f1572g;

    /* JADX INFO: renamed from: h */
    public Paint.FontMetricsInt f1573h;

    /* JADX INFO: renamed from: j */
    public int f1574j;

    /* JADX INFO: renamed from: k */
    public int f1575k;

    /* JADX INFO: renamed from: l */
    public boolean f1576l;

    public C0470i(float f10, int i10, float f11, int i11, InterfaceC4289c interfaceC4289c, int i12) {
        float fMo6315H0 = i10 == 0 ? interfaceC4289c.mo6315H0(C4303q.m6517p(4294967296L, f10)) : 0.0f;
        float fMo6315H1 = i11 == 0 ? interfaceC4289c.mo6315H0(C4303q.m6517p(4294967296L, f11)) : 0.0f;
        this.f1566a = f10;
        this.f1567b = i10;
        this.f1568c = f11;
        this.f1569d = i11;
        this.f1570e = fMo6315H0;
        this.f1571f = fMo6315H1;
        this.f1572g = i12;
    }

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt m826a() {
        Paint.FontMetricsInt fontMetricsInt = this.f1573h;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        C19981l.m26531m("fontMetrics");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final int m827b() {
        if (!this.f1576l) {
            C1235a.m2148c("PlaceholderSpan is not laid out yet.");
        }
        return this.f1575k;
    }

    @Override // android.text.style.ReplacementSpan
    @SuppressLint({"DocumentExceptions"})
    public final int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        float f10;
        float f11;
        this.f1576l = true;
        float textSize = paint.getTextSize();
        this.f1573h = paint.getFontMetricsInt();
        if (m826a().descent <= m826a().ascent) {
            C1235a.m2146a("Invalid fontMetrics: line height can not be negative.");
        }
        int i12 = this.f1567b;
        if (i12 == 0) {
            f10 = this.f1570e;
        } else {
            if (i12 != 1) {
                C1235a.m2147b("Unsupported unit.");
                throw new C8531h();
            }
            f10 = this.f1566a * textSize;
        }
        this.f1574j = (int) Math.ceil(f10);
        int i13 = this.f1569d;
        if (i13 == 0) {
            f11 = this.f1571f;
        } else {
            if (i13 != 1) {
                C1235a.m2147b("Unsupported unit.");
                throw new C8531h();
            }
            f11 = this.f1568c * textSize;
        }
        this.f1575k = (int) Math.ceil(f11);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = m826a().ascent;
            fontMetricsInt.descent = m826a().descent;
            fontMetricsInt.leading = m826a().leading;
            switch (this.f1572g) {
                case 0:
                    if (fontMetricsInt.ascent > (-m827b())) {
                        fontMetricsInt.ascent = -m827b();
                    }
                    break;
                case 1:
                case 4:
                    if (m827b() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                        fontMetricsInt.descent = m827b() + fontMetricsInt.ascent;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - m827b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - m827b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < m827b()) {
                        int iM827b = fontMetricsInt.ascent - ((m827b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iM827b;
                        fontMetricsInt.descent = m827b() + iM827b;
                    }
                    break;
                default:
                    C1235a.m2146a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(m826a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(m826a().bottom, fontMetricsInt.descent);
        }
        if (!this.f1576l) {
            C1235a.m2148c("PlaceholderSpan is not laid out yet.");
        }
        return this.f1574j;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
    }
}
