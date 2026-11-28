package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange;

/* JADX INFO: renamed from: N6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3922j {

    /* JADX INFO: renamed from: a */
    public final int f13368a;

    /* JADX INFO: renamed from: b */
    public SVQueryRange f13369b;

    public C3922j(int i10) {
        this.f13368a = i10;
        this.f13369b = new SVQueryRange(0, i10);
    }

    public final void finalize() throws Throwable {
        SVQueryRange sVQueryRange = this.f13369b;
        if (sVQueryRange != null) {
            sVQueryRange.deallocate();
            this.f13369b = null;
        }
    }
}
