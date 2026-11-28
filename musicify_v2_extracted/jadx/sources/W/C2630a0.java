package W;

import p506z0.D1;
import p506z0.G1;

/* JADX INFO: renamed from: W.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2630a0 implements D1<p425ui.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f24461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24462d;

    /* JADX INFO: renamed from: W.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2630a0(int i10, int i11, int i12) {
        this.f24459a = i11;
        this.f24460b = i12;
        int i13 = (i10 / i11) * i11;
        this.f24461c = new p506z0.C0(p425ui.j.n(Math.max(i13 - i12, 0), i13 + i11 + i12), G1.f85886a);
        this.f24462d = i10;
    }

    public final void d(int i10) {
        if (i10 != this.f24462d) {
            this.f24462d = i10;
            int i11 = this.f24459a;
            int i12 = (i10 / i11) * i11;
            int i13 = this.f24460b;
            this.f24461c.setValue(p425ui.j.n(Math.max(i12 - i13, 0), i12 + i11 + i13));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.D1
    public final p425ui.f getValue() {
        return (p425ui.f) this.f24461c.getValue();
    }
}
