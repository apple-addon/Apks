package p045C1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: C1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0471j extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final int f1577a;

    /* JADX INFO: renamed from: b */
    public final float f1578b;

    /* JADX INFO: renamed from: c */
    public final float f1579c;

    /* JADX INFO: renamed from: d */
    public final float f1580d;

    public C0471j(int i10, float f10, float f11, float f12) {
        this.f1577a = i10;
        this.f1578b = f10;
        this.f1579c = f11;
        this.f1580d = f12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f1580d, this.f1578b, this.f1579c, this.f1577a);
    }
}
