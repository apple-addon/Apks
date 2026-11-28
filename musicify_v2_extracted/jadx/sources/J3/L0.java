package J3;

import android.media.metrics.NetworkEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7891c;

    public /* synthetic */ L0(Object obj, int i10, Object obj2) {
        this.f7889a = i10;
        this.f7890b = obj;
        this.f7891c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7889a) {
            case 0:
                ((O0) this.f7890b).f7918d.reportNetworkEvent((NetworkEvent) this.f7891c);
                break;
            default:
                ((R3.F) this.f7890b).t((Z3.F) this.f7891c);
                break;
        }
    }
}
