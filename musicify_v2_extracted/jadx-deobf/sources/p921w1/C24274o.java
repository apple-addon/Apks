package p921w1;

import android.graphics.Rect;
import android.graphics.Region;
import p295O1.C4297k;

/* JADX INFO: renamed from: w1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24274o {

    /* JADX INFO: renamed from: a */
    public final Region f81974a = new Region();

    /* JADX INFO: renamed from: a */
    public final C4297k m30484a() {
        Rect bounds = this.f81974a.getBounds();
        return new C4297k(bounds.left, bounds.top, bounds.right, bounds.bottom);
    }

    /* JADX INFO: renamed from: b */
    public final void m30485b(C4297k c4297k) {
        this.f81974a.set(c4297k.f14585a, c4297k.f14586b, c4297k.f14587c, c4297k.f14588d);
    }
}
