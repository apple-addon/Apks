package p195J3;

import android.media.metrics.NetworkEvent;
import p360R3.C4962F;
import p521Z3.InterfaceC8176F;

/* JADX INFO: renamed from: J3.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2467L0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7978a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7979b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7980c;

    public /* synthetic */ RunnableC2467L0(Object obj, int i10, Object obj2) {
        this.f7978a = i10;
        this.f7979b = obj;
        this.f7980c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7978a) {
            case 0:
                ((C2473O0) this.f7979b).f8007d.reportNetworkEvent((NetworkEvent) this.f7980c);
                break;
            default:
                ((C4962F) this.f7979b).m7215t((InterfaceC8176F) this.f7980c);
                break;
        }
    }
}
