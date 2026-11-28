package p573c2;

import p593d2.C18033b;

/* JADX INFO: renamed from: c2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10119m extends C10116j {

    /* JADX INFO: renamed from: x0 */
    public int f37122x0 = 0;

    /* JADX INFO: renamed from: y0 */
    public int f37123y0 = 0;

    /* JADX INFO: renamed from: z0 */
    public int f37124z0 = 0;

    /* JADX INFO: renamed from: A0 */
    public int f37114A0 = 0;

    /* JADX INFO: renamed from: B0 */
    public int f37115B0 = 0;

    /* JADX INFO: renamed from: C0 */
    public int f37116C0 = 0;

    /* JADX INFO: renamed from: D0 */
    public boolean f37117D0 = false;

    /* JADX INFO: renamed from: E0 */
    public int f37118E0 = 0;

    /* JADX INFO: renamed from: F0 */
    public int f37119F0 = 0;

    /* JADX INFO: renamed from: G0 */
    public final C18033b.a f37120G0 = new C18033b.a();

    /* JADX INFO: renamed from: H0 */
    public C18033b.b f37121H0 = null;

    /* JADX INFO: renamed from: b0 */
    public final void m14579b0(C10111e c10111e, C10111e.b bVar, int i10, C10111e.b bVar2, int i11) {
        C18033b.b bVar3;
        C10111e c10111e2;
        while (true) {
            bVar3 = this.f37121H0;
            if (bVar3 != null || (c10111e2 = this.f36988W) == null) {
                break;
            } else {
                this.f37121H0 = ((C10112f) c10111e2).f37060z0;
            }
        }
        C18033b.a aVar = this.f37120G0;
        aVar.f58012a = bVar;
        aVar.f58013b = bVar2;
        aVar.f58014c = i10;
        aVar.f58015d = i11;
        bVar3.mo8843b(c10111e, aVar);
        c10111e.m14535W(aVar.f58016e);
        c10111e.m14530R(aVar.f58017f);
        c10111e.f36971F = aVar.f58019h;
        c10111e.m14526N(aVar.f58018g);
    }

    @Override // p573c2.C10116j, p573c2.InterfaceC10115i
    /* JADX INFO: renamed from: c */
    public final void mo14575c() {
        for (int i10 = 0; i10 < this.f37112w0; i10++) {
            C10111e c10111e = this.f37111v0[i10];
            if (c10111e != null) {
                c10111e.f36973H = true;
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void mo14069a0(int i10, int i11, int i12, int i13) {
    }
}
