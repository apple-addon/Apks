package p604dd;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p183Ic.InterfaceC2361f;
import p622ed.C18279l;

/* JADX INFO: renamed from: dd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18093a implements InterfaceC2361f {

    /* JADX INFO: renamed from: b */
    public final int f58246b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2361f f58247c;

    public C18093a(int i10, InterfaceC2361f interfaceC2361f) {
        this.f58246b = i10;
        this.f58247c = interfaceC2361f;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        this.f58247c.mo3729b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f58246b).array());
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C18093a) {
            C18093a c18093a = (C18093a) obj;
            if (this.f58246b == c18093a.f58246b && this.f58247c.equals(c18093a.f58247c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return C18279l.m24295h(this.f58246b, this.f58247c);
    }
}
