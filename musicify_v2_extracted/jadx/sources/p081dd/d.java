package p081dd;

import Ic.f;
import P0.o;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f56744b;

    public d(Object obj) {
        o.h(obj, "Argument must not be null");
        this.f56744b = obj;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f56744b.toString().getBytes(f.f7587a));
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f56744b.equals(((d) obj).f56744b);
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        return this.f56744b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f56744b + '}';
    }
}
