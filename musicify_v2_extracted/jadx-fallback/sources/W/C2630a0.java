package W;

/* JADX INFO: renamed from: W.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2630a0 implements p506z0.D1<p425ui.f> {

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

    static {
            return
    }

    public C2630a0(int r4, int r5, int r6) {
            r3 = this;
            r3.<init>()
            r3.f24459a = r5
            r3.f24460b = r6
            int r0 = r4 / r5
            int r0 = r0 * r5
            int r1 = r0 - r6
            r2 = 0
            int r1 = java.lang.Math.max(r1, r2)
            int r0 = r0 + r5
            int r0 = r0 + r6
            ui.f r5 = p425ui.j.n(r1, r0)
            z0.G1 r6 = p506z0.G1.f85886a
            z0.C0 r0 = new z0.C0
            r0.<init>(r5, r6)
            r3.f24461c = r0
            r3.f24462d = r4
            return
    }

    public final void d(int r5) {
            r4 = this;
            int r0 = r4.f24462d
            if (r5 == r0) goto L1e
            r4.f24462d = r5
            int r0 = r4.f24459a
            int r5 = r5 / r0
            int r5 = r5 * r0
            int r1 = r4.f24460b
            int r2 = r5 - r1
            r3 = 0
            int r2 = java.lang.Math.max(r2, r3)
            int r5 = r5 + r0
            int r5 = r5 + r1
            ui.f r5 = p425ui.j.n(r2, r5)
            z0.C0 r4 = r4.f24461c
            r4.setValue(r5)
        L1e:
            return
    }

    @Override // p506z0.D1
    public final p425ui.f getValue() {
            r0 = this;
            z0.C0 r0 = r0.f24461c
            java.lang.Object r0 = r0.getValue()
            ui.f r0 = (p425ui.f) r0
            return r0
    }
}
