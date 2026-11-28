package p258M5;

import android.app.Notification;

/* JADX INFO: renamed from: M5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3632k {

    /* JADX INFO: renamed from: a */
    public final int f12420a;

    /* JADX INFO: renamed from: b */
    public final int f12421b;

    /* JADX INFO: renamed from: c */
    public final Notification f12422c;

    public C3632k(int i10, int i11, Notification notification) {
        this.f12420a = i10;
        this.f12422c = notification;
        this.f12421b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3632k.class != obj.getClass()) {
            return false;
        }
        C3632k c3632k = (C3632k) obj;
        if (this.f12420a == c3632k.f12420a && this.f12421b == c3632k.f12421b) {
            return this.f12422c.equals(c3632k.f12422c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12422c.hashCode() + (((this.f12420a * 31) + this.f12421b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f12420a + ", mForegroundServiceType=" + this.f12421b + ", mNotification=" + this.f12422c + '}';
    }
}
