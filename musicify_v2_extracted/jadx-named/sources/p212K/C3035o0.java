package p212K;

import android.content.Context;
import android.widget.EdgeEffect;
import p292Nj.C4130u0;

/* JADX INFO: renamed from: K.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3035o0 extends EdgeEffect {

    /* JADX INFO: renamed from: a */
    public final float f9863a;

    /* JADX INFO: renamed from: b */
    public float f9864b;

    public C3035o0(Context context) {
        super(context);
        this.f9863a = C4130u0.m6258b(context).f14577a * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i10) {
        this.f9864b = 0.0f;
        super.onAbsorb(i10);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10, float f11) {
        this.f9864b = 0.0f;
        super.onPull(f10, f11);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f9864b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10) {
        this.f9864b = 0.0f;
        super.onPull(f10);
    }
}
