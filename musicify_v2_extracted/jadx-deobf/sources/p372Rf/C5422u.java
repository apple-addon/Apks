package p372Rf;

import p118F9.C1365k;

/* JADX INFO: renamed from: Rf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5422u extends AbstractC5423v {

    /* JADX INFO: renamed from: a */
    public final int f18530a;

    /* JADX INFO: renamed from: b */
    public final long f18531b;

    public C5422u(int i10, long j10) {
        this.f18530a = i10;
        this.f18531b = j10;
    }

    @Override // p372Rf.AbstractC5423v
    /* JADX INFO: renamed from: a */
    public final int mo8048a() {
        return this.f18530a;
    }

    @Override // p372Rf.AbstractC5423v
    /* JADX INFO: renamed from: b */
    public final long mo8049b() {
        return this.f18531b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC5423v)) {
            return false;
        }
        AbstractC5423v abstractC5423v = (AbstractC5423v) obj;
        return this.f18530a == abstractC5423v.mo8048a() && this.f18531b == abstractC5423v.mo8049b();
    }

    public final int hashCode() {
        long j10 = this.f18531b;
        return ((this.f18530a ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f18530a);
        sb2.append(", eventTimestamp=");
        return C1365k.m2298b(this.f18531b, "}", sb2);
    }
}
