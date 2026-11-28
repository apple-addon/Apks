package p048c2;

import p070d2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class m extends j {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f36554x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f36555y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f36556z0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f36546A0 = 0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f36547B0 = 0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f36548C0 = 0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f36549D0 = false;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f36550E0 = 0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f36551F0 = 0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final b.a f36552G0 = new b.a();

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public b.InterfaceC0658b f36553H0 = null;

    public final void b0(e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        b.InterfaceC0658b interfaceC0658b;
        e eVar2;
        while (true) {
            interfaceC0658b = this.f36553H0;
            if (interfaceC0658b != null || (eVar2 = this.f36423W) == null) {
                break;
            } else {
                this.f36553H0 = ((f) eVar2).f36493z0;
            }
        }
        b.a aVar = this.f36552G0;
        aVar.f56515a = bVar;
        aVar.f56516b = bVar2;
        aVar.f56517c = i10;
        aVar.f56518d = i11;
        interfaceC0658b.b(eVar, aVar);
        eVar.W(aVar.f56519e);
        eVar.R(aVar.f56520f);
        eVar.f36406F = aVar.f56522h;
        eVar.N(aVar.f56521g);
    }

    @Override // p048c2.j, p048c2.i
    public final void c() {
        for (int i10 = 0; i10 < this.f36544w0; i10++) {
            e eVar = this.f36543v0[i10];
            if (eVar != null) {
                eVar.f36408H = true;
            }
        }
    }

    public void a0(int i10, int i11, int i12, int i13) {
    }
}
