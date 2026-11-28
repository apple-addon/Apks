package J3;

import com.apple.android.music.replay.ReplayFragment;

/* JADX INFO: renamed from: J3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1356p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7971b;

    public /* synthetic */ RunnableC1356p(Object obj, int i10) {
        this.f7970a = i10;
        this.f7971b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7970a) {
            case 0:
                K k10 = (K) this.f7971b;
                InterfaceC1328b.a aVarD = k10.D();
                k10.I(aVarD, 1028, new C1365w(aVarD));
                k10.f7876f.d();
                break;
            default:
                ((ReplayFragment) this.f7971b).e1();
                break;
        }
    }
}
