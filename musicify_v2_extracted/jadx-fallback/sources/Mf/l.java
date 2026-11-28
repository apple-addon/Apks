package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class l extends Rf.z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ve.l f12504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Mf.p f12505g;

    public l(Mf.p r1, Ve.l r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f12505g = r1
            r0.<init>()
            java.lang.String r1 = "com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback"
            r0.attachInterface(r0, r1)
            r0.f12504f = r2
            return
    }

    @Override // Rf.A
    public void d3(android.os.Bundle r1) throws android.os.RemoteException {
            r0 = this;
            Mf.p r1 = r0.f12505g
            Rf.d r1 = r1.f12515e
            Ve.l r0 = r0.f12504f
            r1.c(r0)
            return
    }

    @Override // Rf.A
    public void k(android.os.Bundle r1) throws android.os.RemoteException {
            r0 = this;
            Mf.p r1 = r0.f12505g
            Rf.d r1 = r1.f12515e
            Ve.l r0 = r0.f12504f
            r1.c(r0)
            return
    }
}
