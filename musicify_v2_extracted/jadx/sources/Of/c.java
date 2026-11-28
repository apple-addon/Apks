package Of;

import android.app.PendingIntent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f15052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15053b;

    public c(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f15052a = pendingIntent;
        this.f15053b = z10;
    }

    @Override // Of.b
    public final PendingIntent a() {
        return this.f15052a;
    }

    @Override // Of.b
    public final boolean b() {
        return this.f15053b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15052a.equals(bVar.a()) && this.f15053b == bVar.b();
    }

    public final int hashCode() {
        return (true != this.f15053b ? 1237 : 1231) ^ ((this.f15052a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f15052a.toString() + ", isNoOp=" + this.f15053b + "}";
    }
}
