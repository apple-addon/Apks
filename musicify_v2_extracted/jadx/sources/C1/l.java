package C1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1590b;

    public l(boolean z10, boolean z11) {
        this.f1589a = z10;
        this.f1590b = z11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f1589a);
        textPaint.setStrikeThruText(this.f1590b);
    }
}
