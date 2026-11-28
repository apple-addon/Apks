package Kc;

import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<?> f10907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class<?> f10908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ic.f f10909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p103ed.b f10910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ic.i f10911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10912j;

    public o(Object obj, Ic.f fVar, int i10, int i11, p103ed.b bVar, Class cls, Class cls2, Ic.i iVar) {
        P0.o.h(obj, "Argument must not be null");
        this.f10904b = obj;
        P0.o.h(fVar, "Signature must not be null");
        this.f10909g = fVar;
        this.f10905c = i10;
        this.f10906d = i11;
        P0.o.h(bVar, "Argument must not be null");
        this.f10910h = bVar;
        P0.o.h(cls, "Resource class must not be null");
        this.f10907e = cls;
        P0.o.h(cls2, "Transcode class must not be null");
        this.f10908f = cls2;
        P0.o.h(iVar, "Argument must not be null");
        this.f10911i = iVar;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f10904b.equals(oVar.f10904b) && this.f10909g.equals(oVar.f10909g) && this.f10906d == oVar.f10906d && this.f10905c == oVar.f10905c && this.f10910h.equals(oVar.f10910h) && this.f10907e.equals(oVar.f10907e) && this.f10908f.equals(oVar.f10908f) && this.f10911i.equals(oVar.f10911i);
    }

    @Override // Ic.f
    public final int hashCode() {
        if (this.f10912j == 0) {
            int iHashCode = this.f10904b.hashCode();
            this.f10912j = iHashCode;
            int iHashCode2 = ((((this.f10909g.hashCode() + (iHashCode * 31)) * 31) + this.f10905c) * 31) + this.f10906d;
            this.f10912j = iHashCode2;
            int iHashCode3 = this.f10910h.hashCode() + (iHashCode2 * 31);
            this.f10912j = iHashCode3;
            int iHashCode4 = this.f10907e.hashCode() + (iHashCode3 * 31);
            this.f10912j = iHashCode4;
            int iHashCode5 = this.f10908f.hashCode() + (iHashCode4 * 31);
            this.f10912j = iHashCode5;
            this.f10912j = this.f10911i.f7594b.hashCode() + (iHashCode5 * 31);
        }
        return this.f10912j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f10904b + ", width=" + this.f10905c + ", height=" + this.f10906d + ", resourceClass=" + this.f10907e + ", transcodeClass=" + this.f10908f + ", signature=" + this.f10909g + ", hashCode=" + this.f10912j + ", transformations=" + this.f10910h + ", options=" + this.f10911i + '}';
    }
}
