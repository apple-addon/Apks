package p081dd;

import Ic.f;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f56741c;

    public a(int i10, f fVar) {
        this.f56740b = i10;
        this.f56741c = fVar;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        this.f56741c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f56740b).array());
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f56740b == aVar.f56740b && this.f56741c.equals(aVar.f56741c)) {
                return true;
            }
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        return l.h(this.f56740b, this.f56741c);
    }
}
