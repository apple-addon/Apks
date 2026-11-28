package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class m extends p048c2.j {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f36546A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f36547B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f36548C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f36549D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f36550E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f36551F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final d2.b.a f36552G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public p070d2.b.InterfaceC0658b f36553H0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f36554x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f36555y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f36556z0;

    public m() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f36554x0 = r0
            r1.f36555y0 = r0
            r1.f36556z0 = r0
            r1.f36546A0 = r0
            r1.f36547B0 = r0
            r1.f36548C0 = r0
            r1.f36549D0 = r0
            r1.f36550E0 = r0
            r1.f36551F0 = r0
            d2.b$a r0 = new d2.b$a
            r0.<init>()
            r1.f36552G0 = r0
            r0 = 0
            r1.f36553H0 = r0
            return
    }

    public void a0(int r1, int r2, int r3, int r4) {
            r0 = this;
            return
    }

    public final void b0(p048c2.e r3, c2.e.b r4, int r5, c2.e.b r6, int r7) {
            r2 = this;
        L0:
            d2.b$b r0 = r2.f36553H0
            if (r0 != 0) goto Lf
            c2.e r1 = r2.f36423W
            if (r1 == 0) goto Lf
            c2.f r1 = (p048c2.f) r1
            d2.b$b r0 = r1.f36493z0
            r2.f36553H0 = r0
            goto L0
        Lf:
            d2.b$a r2 = r2.f36552G0
            r2.f56515a = r4
            r2.f56516b = r6
            r2.f56517c = r5
            r2.f56518d = r7
            r0.b(r3, r2)
            int r4 = r2.f56519e
            r3.W(r4)
            int r4 = r2.f56520f
            r3.R(r4)
            boolean r4 = r2.f56522h
            r3.f36406F = r4
            int r2 = r2.f56521g
            r3.N(r2)
            return
    }

    @Override // p048c2.j, p048c2.i
    public final void c() {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r3.f36544w0
            if (r0 >= r1) goto L11
            c2.e[] r1 = r3.f36543v0
            r1 = r1[r0]
            if (r1 == 0) goto Le
            r2 = 1
            r1.f36408H = r2
        Le:
            int r0 = r0 + 1
            goto L1
        L11:
            return
    }
}
