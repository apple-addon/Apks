package p196J4;

import p292Nj.C4054H;
import p436Uj.C6877d;

/* JADX INFO: renamed from: J4.C2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2552C2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8113a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8114b;

    public /* synthetic */ RunnableC2552C2(Object obj, int i10) {
        this.f8113a = i10;
        this.f8114b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8113a) {
            case 0:
                ((C2572G2) this.f8114b).m4211A();
                break;
            default:
                C4054H.m6145d((C6877d) this.f8114b, null);
                break;
        }
    }
}
