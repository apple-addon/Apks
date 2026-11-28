package p331q0;

import G4.C1135c;
import V0.C2558y;
import p506z0.C0;
import p506z0.G1;

/* JADX INFO: renamed from: q0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5775o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f69239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f69240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f69241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f69242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f69243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f69244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f69245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0 f69246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0 f69247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0 f69248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0 f69249k;
    public final C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0 f69250m;

    public C5775o(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        C2558y c2558y = new C2558y(j10);
        G1 g10 = G1.f85886a;
        this.f69239a = new C0(c2558y, g10);
        this.f69240b = new C0(new C2558y(j11), g10);
        this.f69241c = new C0(new C2558y(j12), g10);
        this.f69242d = new C0(new C2558y(j13), g10);
        this.f69243e = new C0(new C2558y(j14), g10);
        this.f69244f = new C0(new C2558y(j15), g10);
        this.f69245g = new C0(new C2558y(j16), g10);
        this.f69246h = new C0(new C2558y(j17), g10);
        this.f69247i = new C0(new C2558y(j18), g10);
        this.f69248j = new C0(new C2558y(j19), g10);
        this.f69249k = new C0(new C2558y(j20), g10);
        this.l = new C0(new C2558y(j21), g10);
        this.f69250m = new C0(Boolean.TRUE, g10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a() {
        return ((C2558y) this.f69249k.getValue()).f23313a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        return ((C2558y) this.f69239a.getValue()).f23313a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long c() {
        return ((C2558y) this.f69244f.getValue()).f23313a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        return ((Boolean) this.f69250m.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Colors(primary=");
        sb2.append((Object) C2558y.i(b()));
        sb2.append(", primaryVariant=");
        C1135c.f(((C2558y) this.f69240b.getValue()).f23313a, ", secondary=", sb2);
        C1135c.f(((C2558y) this.f69241c.getValue()).f23313a, ", secondaryVariant=", sb2);
        C1135c.f(((C2558y) this.f69242d.getValue()).f23313a, ", background=", sb2);
        sb2.append((Object) C2558y.i(((C2558y) this.f69243e.getValue()).f23313a));
        sb2.append(", surface=");
        sb2.append((Object) C2558y.i(c()));
        sb2.append(", error=");
        C1135c.f(((C2558y) this.f69245g.getValue()).f23313a, ", onPrimary=", sb2);
        C1135c.f(((C2558y) this.f69246h.getValue()).f23313a, ", onSecondary=", sb2);
        C1135c.f(((C2558y) this.f69247i.getValue()).f23313a, ", onBackground=", sb2);
        sb2.append((Object) C2558y.i(((C2558y) this.f69248j.getValue()).f23313a));
        sb2.append(", onSurface=");
        sb2.append((Object) C2558y.i(a()));
        sb2.append(", onError=");
        sb2.append((Object) C2558y.i(((C2558y) this.l.getValue()).f23313a));
        sb2.append(", isLight=");
        sb2.append(d());
        sb2.append(')');
        return sb2.toString();
    }
}
