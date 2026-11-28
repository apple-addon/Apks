package p268Mf;

import p118F9.C1365k;

/* JADX INFO: renamed from: Mf.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3741u extends InterfaceC3722b.a {

    /* JADX INFO: renamed from: a */
    public final long f12675a = 843686588413L;

    @Override // p268Mf.InterfaceC3722b.a
    /* JADX INFO: renamed from: a */
    public final long mo5737a() {
        return this.f12675a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC3722b.a) {
            return this.f12675a == ((InterfaceC3722b.a) obj).mo5737a();
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f12675a;
        return (((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * (-721379959);
    }

    public final String toString() {
        return C1365k.m2298b(this.f12675a, ", webViewRequestMode=0, sessionId=null}", new StringBuilder("PrepareIntegrityTokenRequest{cloudProjectNumber="));
    }
}
