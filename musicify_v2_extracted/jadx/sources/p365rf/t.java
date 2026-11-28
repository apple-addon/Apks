package p365rf;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f75108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f75109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75111d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f75118k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f75112e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75113f = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f75114g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f75115h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f75116i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f75117j = true;
    public TextUtils.TruncateAt l = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    public t(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f75108a = charSequence;
        this.f75109b = textPaint;
        this.f75110c = i10;
        this.f75111d = charSequence.length();
    }

    public final StaticLayout a() throws a {
        if (this.f75108a == null) {
            this.f75108a = "";
        }
        int iMax = Math.max(0, this.f75110c);
        CharSequence charSequenceEllipsize = this.f75108a;
        int i10 = this.f75113f;
        TextPaint textPaint = this.f75109b;
        if (i10 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f75111d);
        this.f75111d = iMin;
        if (this.f75118k && this.f75113f == 1) {
            this.f75112e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f75112e);
        builderObtain.setIncludePad(this.f75117j);
        builderObtain.setTextDirection(this.f75118k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f75113f);
        float f10 = this.f75114g;
        if (f10 != 0.0f || this.f75115h != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f75115h);
        }
        if (this.f75113f > 1) {
            builderObtain.setHyphenationFrequency(this.f75116i);
        }
        return builderObtain.build();
    }
}
