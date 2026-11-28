package p145Gf;

import p942x1.C24853c;

/* JADX INFO: renamed from: Gf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC1687o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5471a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5472b;

    public /* synthetic */ RunnableC1687o(Object obj, int i10) {
        this.f5471a = i10;
        this.f5472b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5471a) {
            case 0:
                C1689q c1689q = (C1689q) this.f5472b;
                boolean zIsPopupShowing = c1689q.f5477h.isPopupShowing();
                c1689q.m2819t(zIsPopupShowing);
                c1689q.f5482m = zIsPopupShowing;
                break;
            default:
                ((C24853c) this.f5472b).invoke();
                break;
        }
    }
}
