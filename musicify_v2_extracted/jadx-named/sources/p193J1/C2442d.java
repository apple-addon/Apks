package p193J1;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p010Aa.C0099e;
import p048C4.C0558f;
import p127Fi.C1443i;
import p419U0.C6546f;
import p438V0.AbstractC6987d0;
import p984z0.C25512C0;
import p984z0.C25538M;

/* JADX INFO: renamed from: J1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2442d extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a */
    public final AbstractC6987d0 f7947a;

    /* JADX INFO: renamed from: b */
    public final float f7948b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f7949c = C0558f.m1093h(new C6546f(9205357640488583168L));

    /* JADX INFO: renamed from: d */
    public final C25538M f7950d = C0558f.m1091f(new C0099e(this, 2));

    public C2442d(AbstractC6987d0 abstractC6987d0, float f10) {
        this.f7947a = abstractC6987d0;
        this.f7948b = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        C1443i.m2491k(textPaint, this.f7948b);
        textPaint.setShader((Shader) this.f7950d.getValue());
    }
}
