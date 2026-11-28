package J1;

import Aa.e;
import C4.f;
import Fi.i;
import V0.d0;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p506z0.C0;
import p506z0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f7858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f7860c = f.h(new U0.f(9205357640488583168L));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M f7861d = f.f(new e(this, 2));

    public d(d0 d0Var, float f10) {
        this.f7858a = d0Var;
        this.f7859b = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        i.k(textPaint, this.f7859b);
        textPaint.setShader((Shader) this.f7861d.getValue());
    }
}
