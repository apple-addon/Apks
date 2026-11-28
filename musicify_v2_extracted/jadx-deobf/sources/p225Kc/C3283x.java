package p225Kc;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import p183Ic.C2364i;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2368m;
import p245Lc.C3498g;
import p245Lc.InterfaceC3500i;
import p622ed.C18276i;
import p622ed.C18279l;

/* JADX INFO: renamed from: Kc.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3283x implements InterfaceC2361f {

    /* JADX INFO: renamed from: j */
    public static final C18276i<Class<?>, byte[]> f11073j = new C18276i<>(50);

    /* JADX INFO: renamed from: b */
    public final C3498g f11074b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2361f f11075c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2361f f11076d;

    /* JADX INFO: renamed from: e */
    public final int f11077e;

    /* JADX INFO: renamed from: f */
    public final int f11078f;

    /* JADX INFO: renamed from: g */
    public final Class<?> f11079g;

    /* JADX INFO: renamed from: h */
    public final C2364i f11080h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2368m<?> f11081i;

    public C3283x(C3498g c3498g, InterfaceC2361f interfaceC2361f, InterfaceC2361f interfaceC2361f2, int i10, int i11, InterfaceC2368m interfaceC2368m, Class cls, C2364i c2364i) {
        this.f11074b = c3498g;
        this.f11075c = interfaceC2361f;
        this.f11076d = interfaceC2361f2;
        this.f11077e = i10;
        this.f11078f = i11;
        this.f11081i = interfaceC2368m;
        this.f11079g = cls;
        this.f11080h = c2364i;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        Object objM5427f;
        C3498g c3498g = this.f11074b;
        synchronized (c3498g) {
            C3498g.b bVar = c3498g.f11802b;
            InterfaceC3500i interfaceC3500iM5431C = (InterfaceC3500i) ((ArrayDeque) bVar.f6733a).poll();
            if (interfaceC3500iM5431C == null) {
                interfaceC3500iM5431C = bVar.m5431C();
            }
            C3498g.a aVar = (C3498g.a) interfaceC3500iM5431C;
            aVar.f11808b = 8;
            aVar.f11809c = byte[].class;
            objM5427f = c3498g.m5427f(aVar, byte[].class);
        }
        byte[] bArr = (byte[]) objM5427f;
        ByteBuffer.wrap(bArr).putInt(this.f11077e).putInt(this.f11078f).array();
        this.f11076d.mo3729b(messageDigest);
        this.f11075c.mo3729b(messageDigest);
        messageDigest.update(bArr);
        InterfaceC2368m<?> interfaceC2368m = this.f11081i;
        if (interfaceC2368m != null) {
            interfaceC2368m.mo3729b(messageDigest);
        }
        this.f11080h.mo3729b(messageDigest);
        C18276i<Class<?>, byte[]> c18276i = f11073j;
        Class<?> cls = this.f11079g;
        byte[] bArrM24283a = c18276i.m24283a(cls);
        if (bArrM24283a == null) {
            bArrM24283a = cls.getName().getBytes(InterfaceC2361f.f7667a);
            c18276i.m24284d(cls, bArrM24283a);
        }
        messageDigest.update(bArrM24283a);
        c3498g.m5429h(bArr);
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C3283x) {
            C3283x c3283x = (C3283x) obj;
            if (this.f11078f == c3283x.f11078f && this.f11077e == c3283x.f11077e && C18279l.m24289b(this.f11081i, c3283x.f11081i) && this.f11079g.equals(c3283x.f11079g) && this.f11075c.equals(c3283x.f11075c) && this.f11076d.equals(c3283x.f11076d) && this.f11080h.equals(c3283x.f11080h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        int iHashCode = ((((this.f11076d.hashCode() + (this.f11075c.hashCode() * 31)) * 31) + this.f11077e) * 31) + this.f11078f;
        InterfaceC2368m<?> interfaceC2368m = this.f11081i;
        if (interfaceC2368m != null) {
            iHashCode = (iHashCode * 31) + interfaceC2368m.hashCode();
        }
        int iHashCode2 = this.f11079g.hashCode();
        return this.f11080h.f7674b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f11075c + ", signature=" + this.f11076d + ", width=" + this.f11077e + ", height=" + this.f11078f + ", decodedResourceClass=" + this.f11079g + ", transformation='" + this.f11081i + "', options=" + this.f11080h + '}';
    }
}
