package p631f2;

import android.view.animation.Interpolator;
import p479X1.C7576c;

/* JADX INFO: renamed from: f2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class InterpolatorC18370m implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7576c f59115a;

    public InterpolatorC18370m(C7576c c7576c) {
        this.f59115a = c7576c;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return (float) this.f59115a.mo10068a(f10);
    }
}
