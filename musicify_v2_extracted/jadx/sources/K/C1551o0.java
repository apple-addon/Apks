package K;

import Nj.C1727u0;
import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: K.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1551o0 extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9752b;

    public C1551o0(Context context) {
        super(context);
        this.f9751a = C1727u0.b(context).f14394a * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i10) {
        this.f9752b = 0.0f;
        super.onAbsorb(i10);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10, float f11) {
        this.f9752b = 0.0f;
        super.onPull(f10, f11);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f9752b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f10) {
        this.f9752b = 0.0f;
        super.onPull(f10);
    }
}
