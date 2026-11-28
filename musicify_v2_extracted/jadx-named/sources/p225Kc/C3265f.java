package p225Kc;

import java.security.MessageDigest;
import p183Ic.InterfaceC2361f;

/* JADX INFO: renamed from: Kc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3265f implements InterfaceC2361f {

    /* JADX INFO: renamed from: b */
    public final InterfaceC2361f f10900b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2361f f10901c;

    public C3265f(InterfaceC2361f interfaceC2361f, InterfaceC2361f interfaceC2361f2) {
        this.f10900b = interfaceC2361f;
        this.f10901c = interfaceC2361f2;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        this.f10900b.mo3729b(messageDigest);
        this.f10901c.mo3729b(messageDigest);
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C3265f) {
            C3265f c3265f = (C3265f) obj;
            if (this.f10900b.equals(c3265f.f10900b) && this.f10901c.equals(c3265f.f10901c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return this.f10901c.hashCode() + (this.f10900b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f10900b + ", signature=" + this.f10901c + '}';
    }
}
