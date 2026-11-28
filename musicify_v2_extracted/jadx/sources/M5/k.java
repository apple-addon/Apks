package M5;

import android.app.Notification;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f12270c;

    public k(int i10, int i11, Notification notification) {
        this.f12268a = i10;
        this.f12270c = notification;
        this.f12269b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f12268a == kVar.f12268a && this.f12269b == kVar.f12269b) {
            return this.f12270c.equals(kVar.f12270c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12270c.hashCode() + (((this.f12268a * 31) + this.f12269b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f12268a + ", mForegroundServiceType=" + this.f12269b + ", mNotification=" + this.f12270c + '}';
    }
}
