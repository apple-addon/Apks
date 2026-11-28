package p196J4;

import p481X3.InterfaceC7633J;

/* JADX INFO: renamed from: J4.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2659Y0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8441a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8442b;

    public /* synthetic */ RunnableC2659Y0(Object obj, int i10) {
        this.f8441a = i10;
        this.f8442b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8441a) {
            case 0:
                C2694e1 c2694e1 = (C2694e1) this.f8442b;
                C2694e1.d dVar = c2694e1.f8606o;
                if (dVar != null) {
                    c2694e1.f8595d.unbindService(dVar);
                    c2694e1.f8606o = null;
                }
                c2694e1.f8594c.f9260f.clear();
                break;
            default:
                ((InterfaceC7633J.a) this.f8442b).mo10134d();
                break;
        }
    }
}
