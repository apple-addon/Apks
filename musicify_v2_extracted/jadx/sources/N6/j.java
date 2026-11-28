package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SVQueryRange f13202b;

    public j(int i10) {
        this.f13201a = i10;
        this.f13202b = new SVQueryRange(0, i10);
    }

    public final void finalize() throws Throwable {
        SVQueryRange sVQueryRange = this.f13202b;
        if (sVQueryRange != null) {
            sVQueryRange.deallocate();
            this.f13202b = null;
        }
    }
}
