package p196J4;

import android.os.RemoteException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p047C3.C0550x;
import p112F3.C1255m;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: J4.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2609O implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2694e1 f8298a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC8297q f8299b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8300c;

    public /* synthetic */ RunnableC2609O(C2694e1 c2694e1, InterfaceFutureC8297q interfaceFutureC8297q, int i10) {
        this.f8298a = c2694e1;
        this.f8299b = interfaceFutureC8297q;
        this.f8300c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C2799v4 c2799v4;
        InterfaceFutureC8297q interfaceFutureC8297q = this.f8299b;
        int i10 = this.f8300c;
        C2694e1 c2694e1 = this.f8298a;
        c2694e1.getClass();
        try {
            c2799v4 = (C2799v4) interfaceFutureC8297q.get();
            C1255m.m2207u(c2799v4, "SessionResult must not be null");
        } catch (InterruptedException | ExecutionException e10) {
            C0550x.m1063h("Session operation failed", e10);
            c2799v4 = new C2799v4(-1);
        } catch (CancellationException e11) {
            C0550x.m1063h("Session operation cancelled", e11);
            c2799v4 = new C2799v4(1);
        }
        InterfaceC2770r interfaceC2770r = c2694e1.f8586D;
        if (interfaceC2770r == null) {
            return;
        }
        try {
            interfaceC2770r.mo4451z2(c2694e1.f8594c, i10, c2799v4.m4654b());
        } catch (RemoteException unused) {
            C0550x.m1062g("Error in sending");
        }
    }
}
