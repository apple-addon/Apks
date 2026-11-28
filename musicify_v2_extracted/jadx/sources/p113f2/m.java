package p113f2;

import X1.c;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f57586a;

    public m(c cVar) {
        this.f57586a = cVar;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return (float) this.f57586a.a(f10);
    }
}
