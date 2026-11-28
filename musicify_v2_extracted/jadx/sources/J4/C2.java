package J4;

import Uj.C2505d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8023b;

    public /* synthetic */ C2(Object obj, int i10) {
        this.f8022a = i10;
        this.f8023b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8022a) {
            case 0:
                ((G2) this.f8023b).A();
                break;
            default:
                Nj.H.d((C2505d) this.f8023b, null);
                break;
        }
    }
}
