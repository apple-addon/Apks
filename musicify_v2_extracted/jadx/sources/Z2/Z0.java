package Z2;

import android.widget.RemoteViews;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteViews f27715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2788x0 f27716b;

    public Z0(RemoteViews remoteViews, C2788x0 c2788x0) {
        this.f27715a = remoteViews;
        this.f27716b = c2788x0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z0)) {
            return false;
        }
        Z0 z10 = (Z0) obj;
        return kotlin.jvm.internal.l.c(this.f27715a, z10.f27715a) && kotlin.jvm.internal.l.c(this.f27716b, z10.f27716b);
    }

    public final int hashCode() {
        return this.f27716b.hashCode() + (this.f27715a.hashCode() * 31);
    }

    public final String toString() {
        return "RemoteViewsInfo(remoteViews=" + this.f27715a + ", view=" + this.f27716b + ')';
    }
}
