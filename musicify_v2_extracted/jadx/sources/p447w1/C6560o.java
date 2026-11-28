package p447w1;

import O1.k;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: renamed from: w1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6560o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Region f80149a = new Region();

    public final k a() {
        Rect bounds = this.f80149a.getBounds();
        return new k(bounds.left, bounds.top, bounds.right, bounds.bottom);
    }

    public final void b(k kVar) {
        this.f80149a.set(kVar.f14402a, kVar.f14403b, kVar.f14404c, kVar.f14405d);
    }
}
