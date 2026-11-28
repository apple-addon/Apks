package p045C1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: C1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0473l extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final boolean f1582a;

    /* JADX INFO: renamed from: b */
    public final boolean f1583b;

    public C0473l(boolean z10, boolean z11) {
        this.f1582a = z10;
        this.f1583b = z11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f1582a);
        textPaint.setStrikeThruText(this.f1583b);
    }
}
