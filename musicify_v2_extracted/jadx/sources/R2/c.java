package R2;

import android.text.TextPaint;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<StringBuilder> f16435b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f16436a;

    public c() {
        TextPaint textPaint = new TextPaint();
        this.f16436a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
