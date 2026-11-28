package C1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1587d;

    public j(int i10, float f10, float f11, float f12) {
        this.f1584a = i10;
        this.f1585b = f10;
        this.f1586c = f11;
        this.f1587d = f12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f1587d, this.f1585b, this.f1586c, this.f1584a);
    }
}
