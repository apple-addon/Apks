package J4;

import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X1 implements G2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1377b2 f8338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A1.a f8341d;

    public /* synthetic */ X1(C1377b2 c1377b2, String str, int i10, A1.a aVar) {
        this.f8338a = c1377b2;
        this.f8339b = str;
        this.f8340c = i10;
        this.f8341d = aVar;
    }

    @Override // J4.G2.e
    public final void c(C1452q2.d dVar, int i10) throws RemoteException {
        boolean zC;
        C1377b2 c1377b2 = this.f8338a;
        String str = this.f8339b;
        int i11 = this.f8340c;
        A1.a aVar = this.f8341d;
        synchronized (c1377b2) {
            zC = c1377b2.f8442J.c(dVar, str);
        }
        if (zC) {
            dVar.g(i10, i11, aVar, str);
        }
    }
}
