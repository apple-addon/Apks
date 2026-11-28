package p604dd;

import java.security.MessageDigest;
import p183Ic.InterfaceC2361f;
import p315P0.C4569o;

/* JADX INFO: renamed from: dd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18096d implements InterfaceC2361f {

    /* JADX INFO: renamed from: b */
    public final Object f58250b;

    public C18096d(Object obj) {
        C4569o.m6867h(obj, "Argument must not be null");
        this.f58250b = obj;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(this.f58250b.toString().getBytes(InterfaceC2361f.f7667a));
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C18096d) {
            return this.f58250b.equals(((C18096d) obj).f58250b);
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return this.f58250b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f58250b + '}';
    }
}
