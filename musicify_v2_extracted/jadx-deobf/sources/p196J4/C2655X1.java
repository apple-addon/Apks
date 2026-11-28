package p196J4;

import android.os.RemoteException;

/* JADX INFO: renamed from: J4.X1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2655X1 implements C2572G2.e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2677b2 f8431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f8432b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8433c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractServiceC2541A1.a f8434d;

    public /* synthetic */ C2655X1(C2677b2 c2677b2, String str, int i10, AbstractServiceC2541A1.a aVar) {
        this.f8431a = c2677b2;
        this.f8432b = str;
        this.f8433c = i10;
        this.f8434d = aVar;
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public final void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        boolean zM9198c;
        C2677b2 c2677b2 = this.f8431a;
        String str = this.f8432b;
        int i11 = this.f8433c;
        AbstractServiceC2541A1.a aVar = this.f8434d;
        synchronized (c2677b2) {
            zM9198c = c2677b2.f8537J.m9198c(dVar, str);
        }
        if (zM9198c) {
            dVar.mo4251g(i10, i11, aVar, str);
        }
    }
}
