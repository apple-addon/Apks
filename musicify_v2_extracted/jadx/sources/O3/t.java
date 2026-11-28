package O3;

import I3.C1281b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f14499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1281b0 f14500b;

    public /* synthetic */ t(u uVar, C1281b0 c1281b0) {
        this.f14499a = uVar;
        this.f14500b = c1281b0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f14499a;
        uVar.f14544f0.set(uVar.y(this.f14500b, uVar.f14532Z, 0));
    }
}
