package p438V0;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: V0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7002l implements InterfaceC6978Y {

    /* JADX INFO: renamed from: a */
    public final PathMeasure f23588a;

    public C7002l(PathMeasure pathMeasure) {
        this.f23588a = pathMeasure;
    }

    @Override // p438V0.InterfaceC6978Y
    /* JADX INFO: renamed from: a */
    public final boolean mo9403a(float f10, float f11, C7000k c7000k) {
        if (c7000k == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        return this.f23588a.getSegment(f10, f11, c7000k.f23584a, true);
    }

    @Override // p438V0.InterfaceC6978Y
    /* JADX INFO: renamed from: b */
    public final void mo9404b(C7000k c7000k) {
        this.f23588a.setPath(c7000k != null ? c7000k.f23584a : null, false);
    }

    @Override // p438V0.InterfaceC6978Y
    public final float getLength() {
        return this.f23588a.getLength();
    }
}
