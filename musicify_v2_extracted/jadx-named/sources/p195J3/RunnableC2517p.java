package p195J3;

import com.apple.android.music.replay.ReplayFragment;

/* JADX INFO: renamed from: J3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2517p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8061a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8062b;

    public /* synthetic */ RunnableC2517p(Object obj, int i10) {
        this.f8061a = i10;
        this.f8062b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8061a) {
            case 0:
                C2464K c2464k = (C2464K) this.f8062b;
                InterfaceC2489b.a aVarM3885D = c2464k.m3885D();
                c2464k.m3890I(aVarM3885D, 1028, new C2531w(aVarM3885D));
                c2464k.f7965f.m1053d();
                break;
            default:
                ((ReplayFragment) this.f8062b).m18792e1();
                break;
        }
    }
}
