package p309Of;

import android.app.PendingIntent;

/* JADX INFO: renamed from: Of.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4495c extends AbstractC4494b {

    /* JADX INFO: renamed from: a */
    public final PendingIntent f15241a;

    /* JADX INFO: renamed from: b */
    public final boolean f15242b;

    public C4495c(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f15241a = pendingIntent;
        this.f15242b = z10;
    }

    @Override // p309Of.AbstractC4494b
    /* JADX INFO: renamed from: a */
    public final PendingIntent mo6825a() {
        return this.f15241a;
    }

    @Override // p309Of.AbstractC4494b
    /* JADX INFO: renamed from: b */
    public final boolean mo6826b() {
        return this.f15242b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4494b)) {
            return false;
        }
        AbstractC4494b abstractC4494b = (AbstractC4494b) obj;
        return this.f15241a.equals(abstractC4494b.mo6825a()) && this.f15242b == abstractC4494b.mo6826b();
    }

    public final int hashCode() {
        return (true != this.f15242b ? 1237 : 1231) ^ ((this.f15241a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f15241a.toString() + ", isNoOp=" + this.f15242b + "}";
    }
}
