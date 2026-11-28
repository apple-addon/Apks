package Kc;

import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f f10778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f f10779c;

    public f(Ic.f fVar, Ic.f fVar2) {
        this.f10778b = fVar;
        this.f10779c = fVar2;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        this.f10778b.b(messageDigest);
        this.f10779c.b(messageDigest);
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f10778b.equals(fVar.f10778b) && this.f10779c.equals(fVar.f10779c)) {
                return true;
            }
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        return this.f10779c.hashCode() + (this.f10778b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f10778b + ", signature=" + this.f10779c + '}';
    }
}
