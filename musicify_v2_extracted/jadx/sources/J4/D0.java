package J4;

import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D0 implements C1391e1.c, i4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8030c;

    public /* synthetic */ D0(int i10, int i11, Object obj) {
        this.f8030c = obj;
        this.f8028a = i10;
        this.f8029b = i11;
    }

    @Override // J4.i4.b
    public void a(n4 n4Var, C1452q2.e eVar) {
        i4 i4Var = (i4) this.f8030c;
        n4Var.v(i4Var.M3(eVar, n4Var, this.f8028a), i4Var.M3(eVar, n4Var, this.f8029b));
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.H1(((C1391e1) this.f8030c).f8499c, i10, this.f8028a, this.f8029b);
    }
}
