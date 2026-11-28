package p822q0;

import p134G4.C1521c;
import p438V0.C7017y;
import p984z0.C25512C0;
import p984z0.C25525G1;

/* JADX INFO: renamed from: q0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21817o {

    /* JADX INFO: renamed from: a */
    public final C25512C0 f70939a;

    /* JADX INFO: renamed from: b */
    public final C25512C0 f70940b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f70941c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f70942d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f70943e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f70944f;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f70945g;

    /* JADX INFO: renamed from: h */
    public final C25512C0 f70946h;

    /* JADX INFO: renamed from: i */
    public final C25512C0 f70947i;

    /* JADX INFO: renamed from: j */
    public final C25512C0 f70948j;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f70949k;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f70950l;

    /* JADX INFO: renamed from: m */
    public final C25512C0 f70951m;

    public C21817o(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        C7017y c7017y = new C7017y(j10);
        C25525G1 c25525g1 = C25525G1.f87792a;
        this.f70939a = new C25512C0(c7017y, c25525g1);
        this.f70940b = new C25512C0(new C7017y(j11), c25525g1);
        this.f70941c = new C25512C0(new C7017y(j12), c25525g1);
        this.f70942d = new C25512C0(new C7017y(j13), c25525g1);
        this.f70943e = new C25512C0(new C7017y(j14), c25525g1);
        this.f70944f = new C25512C0(new C7017y(j15), c25525g1);
        this.f70945g = new C25512C0(new C7017y(j16), c25525g1);
        this.f70946h = new C25512C0(new C7017y(j17), c25525g1);
        this.f70947i = new C25512C0(new C7017y(j18), c25525g1);
        this.f70948j = new C25512C0(new C7017y(j19), c25525g1);
        this.f70949k = new C25512C0(new C7017y(j20), c25525g1);
        this.f70950l = new C25512C0(new C7017y(j21), c25525g1);
        this.f70951m = new C25512C0(Boolean.TRUE, c25525g1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final long m28494a() {
        return ((C7017y) this.f70949k.getValue()).f23614a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final long m28495b() {
        return ((C7017y) this.f70939a.getValue()).f23614a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final long m28496c() {
        return ((C7017y) this.f70944f.getValue()).f23614a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final boolean m28497d() {
        return ((Boolean) this.f70951m.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Colors(primary=");
        sb2.append((Object) C7017y.m9476i(m28495b()));
        sb2.append(", primaryVariant=");
        C1521c.m2626f(((C7017y) this.f70940b.getValue()).f23614a, ", secondary=", sb2);
        C1521c.m2626f(((C7017y) this.f70941c.getValue()).f23614a, ", secondaryVariant=", sb2);
        C1521c.m2626f(((C7017y) this.f70942d.getValue()).f23614a, ", background=", sb2);
        sb2.append((Object) C7017y.m9476i(((C7017y) this.f70943e.getValue()).f23614a));
        sb2.append(", surface=");
        sb2.append((Object) C7017y.m9476i(m28496c()));
        sb2.append(", error=");
        C1521c.m2626f(((C7017y) this.f70945g.getValue()).f23614a, ", onPrimary=", sb2);
        C1521c.m2626f(((C7017y) this.f70946h.getValue()).f23614a, ", onSecondary=", sb2);
        C1521c.m2626f(((C7017y) this.f70947i.getValue()).f23614a, ", onBackground=", sb2);
        sb2.append((Object) C7017y.m9476i(((C7017y) this.f70948j.getValue()).f23614a));
        sb2.append(", onSurface=");
        sb2.append((Object) C7017y.m9476i(m28494a()));
        sb2.append(", onError=");
        sb2.append((Object) C7017y.m9476i(((C7017y) this.f70950l.getValue()).f23614a));
        sb2.append(", isLight=");
        sb2.append(m28497d());
        sb2.append(')');
        return sb2.toString();
    }
}
