package p225Kc;

import java.security.MessageDigest;
import p183Ic.C2364i;
import p183Ic.InterfaceC2361f;
import p315P0.C4569o;
import p622ed.C18269b;

/* JADX INFO: renamed from: Kc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3274o implements InterfaceC2361f {

    /* JADX INFO: renamed from: b */
    public final Object f11029b;

    /* JADX INFO: renamed from: c */
    public final int f11030c;

    /* JADX INFO: renamed from: d */
    public final int f11031d;

    /* JADX INFO: renamed from: e */
    public final Class<?> f11032e;

    /* JADX INFO: renamed from: f */
    public final Class<?> f11033f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2361f f11034g;

    /* JADX INFO: renamed from: h */
    public final C18269b f11035h;

    /* JADX INFO: renamed from: i */
    public final C2364i f11036i;

    /* JADX INFO: renamed from: j */
    public int f11037j;

    public C3274o(Object obj, InterfaceC2361f interfaceC2361f, int i10, int i11, C18269b c18269b, Class cls, Class cls2, C2364i c2364i) {
        C4569o.m6867h(obj, "Argument must not be null");
        this.f11029b = obj;
        C4569o.m6867h(interfaceC2361f, "Signature must not be null");
        this.f11034g = interfaceC2361f;
        this.f11030c = i10;
        this.f11031d = i11;
        C4569o.m6867h(c18269b, "Argument must not be null");
        this.f11035h = c18269b;
        C4569o.m6867h(cls, "Resource class must not be null");
        this.f11032e = cls;
        C4569o.m6867h(cls2, "Transcode class must not be null");
        this.f11033f = cls2;
        C4569o.m6867h(c2364i, "Argument must not be null");
        this.f11036i = c2364i;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (!(obj instanceof C3274o)) {
            return false;
        }
        C3274o c3274o = (C3274o) obj;
        return this.f11029b.equals(c3274o.f11029b) && this.f11034g.equals(c3274o.f11034g) && this.f11031d == c3274o.f11031d && this.f11030c == c3274o.f11030c && this.f11035h.equals(c3274o.f11035h) && this.f11032e.equals(c3274o.f11032e) && this.f11033f.equals(c3274o.f11033f) && this.f11036i.equals(c3274o.f11036i);
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        if (this.f11037j == 0) {
            int iHashCode = this.f11029b.hashCode();
            this.f11037j = iHashCode;
            int iHashCode2 = ((((this.f11034g.hashCode() + (iHashCode * 31)) * 31) + this.f11030c) * 31) + this.f11031d;
            this.f11037j = iHashCode2;
            int iHashCode3 = this.f11035h.hashCode() + (iHashCode2 * 31);
            this.f11037j = iHashCode3;
            int iHashCode4 = this.f11032e.hashCode() + (iHashCode3 * 31);
            this.f11037j = iHashCode4;
            int iHashCode5 = this.f11033f.hashCode() + (iHashCode4 * 31);
            this.f11037j = iHashCode5;
            this.f11037j = this.f11036i.f7674b.hashCode() + (iHashCode5 * 31);
        }
        return this.f11037j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f11029b + ", width=" + this.f11030c + ", height=" + this.f11031d + ", resourceClass=" + this.f11032e + ", transcodeClass=" + this.f11033f + ", signature=" + this.f11034g + ", hashCode=" + this.f11037j + ", transformations=" + this.f11035h + ", options=" + this.f11036i + '}';
    }
}
