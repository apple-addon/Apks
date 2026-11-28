package p520Z2;

import android.widget.RemoteViews;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Z2.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8099Z0 {

    /* JADX INFO: renamed from: a */
    public final RemoteViews f28107a;

    /* JADX INFO: renamed from: b */
    public final C8166x0 f28108b;

    public C8099Z0(RemoteViews remoteViews, C8166x0 c8166x0) {
        this.f28107a = remoteViews;
        this.f28108b = c8166x0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8099Z0)) {
            return false;
        }
        C8099Z0 c8099z0 = (C8099Z0) obj;
        return C19981l.m26521c(this.f28107a, c8099z0.f28107a) && C19981l.m26521c(this.f28108b, c8099z0.f28108b);
    }

    public final int hashCode() {
        return this.f28108b.hashCode() + (this.f28107a.hashCode() * 31);
    }

    public final String toString() {
        return "RemoteViewsInfo(remoteViews=" + this.f28107a + ", view=" + this.f28108b + ')';
    }
}
