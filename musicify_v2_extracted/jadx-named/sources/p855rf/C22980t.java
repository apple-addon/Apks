package p855rf;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: rf.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22980t {

    /* JADX INFO: renamed from: a */
    public CharSequence f76833a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f76834b;

    /* JADX INFO: renamed from: c */
    public final int f76835c;

    /* JADX INFO: renamed from: d */
    public int f76836d;

    /* JADX INFO: renamed from: k */
    public boolean f76843k;

    /* JADX INFO: renamed from: e */
    public Layout.Alignment f76837e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f */
    public int f76838f = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: g */
    public float f76839g = 0.0f;

    /* JADX INFO: renamed from: h */
    public float f76840h = 1.0f;

    /* JADX INFO: renamed from: i */
    public int f76841i = 1;

    /* JADX INFO: renamed from: j */
    public boolean f76842j = true;

    /* JADX INFO: renamed from: l */
    public TextUtils.TruncateAt f76844l = null;

    /* JADX INFO: renamed from: rf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    public C22980t(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f76833a = charSequence;
        this.f76834b = textPaint;
        this.f76835c = i10;
        this.f76836d = charSequence.length();
    }

    /* JADX INFO: renamed from: a */
    public final StaticLayout m29312a() throws a {
        if (this.f76833a == null) {
            this.f76833a = "";
        }
        int iMax = Math.max(0, this.f76835c);
        CharSequence charSequenceEllipsize = this.f76833a;
        int i10 = this.f76838f;
        TextPaint textPaint = this.f76834b;
        if (i10 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f76844l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f76836d);
        this.f76836d = iMin;
        if (this.f76843k && this.f76838f == 1) {
            this.f76837e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f76837e);
        builderObtain.setIncludePad(this.f76842j);
        builderObtain.setTextDirection(this.f76843k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f76844l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f76838f);
        float f10 = this.f76839g;
        if (f10 != 0.0f || this.f76840h != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f76840h);
        }
        if (this.f76838f > 1) {
            builderObtain.setHyphenationFrequency(this.f76841i);
        }
        return builderObtain.build();
    }
}
