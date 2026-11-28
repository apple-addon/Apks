package Kc;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Ic.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p103ed.i<Class<?>, byte[]> f10948j = new p103ed.i<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.g f10949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f f10950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.f f10951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<?> f10954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ic.i f10955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ic.m<?> f10956i;

    public x(Lc.g gVar, Ic.f fVar, Ic.f fVar2, int i10, int i11, Ic.m mVar, Class cls, Ic.i iVar) {
        this.f10949b = gVar;
        this.f10950c = fVar;
        this.f10951d = fVar2;
        this.f10952e = i10;
        this.f10953f = i11;
        this.f10956i = mVar;
        this.f10954g = cls;
        this.f10955h = iVar;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        Object objF;
        Lc.g gVar = this.f10949b;
        synchronized (gVar) {
            Lc.g.b bVar = gVar.f11667b;
            Lc.i iVarC = (Lc.i) ((ArrayDeque) bVar.f6668a).poll();
            if (iVarC == null) {
                iVarC = bVar.C();
            }
            Lc.g.a aVar = (Lc.g.a) iVarC;
            aVar.f11673b = 8;
            aVar.f11674c = byte[].class;
            objF = gVar.f(aVar, byte[].class);
        }
        byte[] bArr = (byte[]) objF;
        ByteBuffer.wrap(bArr).putInt(this.f10952e).putInt(this.f10953f).array();
        this.f10951d.b(messageDigest);
        this.f10950c.b(messageDigest);
        messageDigest.update(bArr);
        Ic.m<?> mVar = this.f10956i;
        if (mVar != null) {
            mVar.b(messageDigest);
        }
        this.f10955h.b(messageDigest);
        p103ed.i<Class<?>, byte[]> iVar = f10948j;
        Class<?> cls = this.f10954g;
        byte[] bArrA = iVar.a(cls);
        if (bArrA == null) {
            bArrA = cls.getName().getBytes(Ic.f.f7587a);
            iVar.d(cls, bArrA);
        }
        messageDigest.update(bArrA);
        gVar.h(bArr);
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f10953f == xVar.f10953f && this.f10952e == xVar.f10952e && p103ed.l.b(this.f10956i, xVar.f10956i) && this.f10954g.equals(xVar.f10954g) && this.f10950c.equals(xVar.f10950c) && this.f10951d.equals(xVar.f10951d) && this.f10955h.equals(xVar.f10955h)) {
                return true;
            }
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        int iHashCode = ((((this.f10951d.hashCode() + (this.f10950c.hashCode() * 31)) * 31) + this.f10952e) * 31) + this.f10953f;
        Ic.m<?> mVar = this.f10956i;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        int iHashCode2 = this.f10954g.hashCode();
        return this.f10955h.f7594b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f10950c + ", signature=" + this.f10951d + ", width=" + this.f10952e + ", height=" + this.f10953f + ", decodedResourceClass=" + this.f10954g + ", transformation='" + this.f10956i + "', options=" + this.f10955h + '}';
    }
}
