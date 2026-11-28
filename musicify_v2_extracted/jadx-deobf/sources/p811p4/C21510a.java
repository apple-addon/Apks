package p811p4;

import p118F9.C1365k;

/* JADX INFO: renamed from: p4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21510a extends AbstractC21511b {

    /* JADX INFO: renamed from: a */
    public final long f69770a;

    /* JADX INFO: renamed from: b */
    public final long f69771b;

    public C21510a(long j10, long j11) {
        this.f69770a = j11;
        this.f69771b = j10;
    }

    @Override // p811p4.AbstractC21511b
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb2.append(this.f69770a);
        sb2.append(", identifier= ");
        return C1365k.m2298b(this.f69771b, " }", sb2);
    }
}
