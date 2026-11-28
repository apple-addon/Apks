package p315p4;

import F9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68084b;

    public a(long j10, long j11) {
        this.f68083a = j11;
        this.f68084b = j10;
    }

    @Override // p315p4.b
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb2.append(this.f68083a);
        sb2.append(", identifier= ");
        return k.b(this.f68084b, " }", sb2);
    }
}
