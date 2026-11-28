package p184Id;

import p118F9.C1365k;

/* JADX INFO: renamed from: Id.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2370b extends AbstractC2375g {

    /* JADX INFO: renamed from: a */
    public final AbstractC2375g.a f7677a;

    /* JADX INFO: renamed from: b */
    public final long f7678b;

    public C2370b(AbstractC2375g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f7677a = aVar;
        this.f7678b = j10;
    }

    @Override // p184Id.AbstractC2375g
    /* JADX INFO: renamed from: a */
    public final long mo3738a() {
        return this.f7678b;
    }

    @Override // p184Id.AbstractC2375g
    /* JADX INFO: renamed from: b */
    public final AbstractC2375g.a mo3739b() {
        return this.f7677a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2375g)) {
            return false;
        }
        AbstractC2375g abstractC2375g = (AbstractC2375g) obj;
        return this.f7677a.equals(abstractC2375g.mo3739b()) && this.f7678b == abstractC2375g.mo3738a();
    }

    public final int hashCode() {
        int iHashCode = (this.f7677a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f7678b;
        return ((int) ((j10 >>> 32) ^ j10)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f7677a);
        sb2.append(", nextRequestWaitMillis=");
        return C1365k.m2298b(this.f7678b, "}", sb2);
    }
}
