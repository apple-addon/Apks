package Re;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k4 f17631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f17632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4665p0 f17633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K2 f17634f;

    public S2(K2 k10, String str, String str2, k4 k4Var, boolean z10, InterfaceC4665p0 interfaceC4665p0) {
        this.f17629a = str;
        this.f17630b = str2;
        this.f17631c = k4Var;
        this.f17632d = z10;
        this.f17633e = interfaceC4665p0;
        this.f17634f = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f17631c;
        String str = this.f17629a;
        InterfaceC4665p0 interfaceC4665p0 = this.f17633e;
        K2 k10 = this.f17634f;
        Bundle bundle = new Bundle();
        try {
            try {
                U u9 = k10.f17447d;
                String str2 = this.f17630b;
                if (u9 == null) {
                    k10.j().f17991f.c("Failed to get user properties; not connected to service", str, str2);
                    k10.e().H(interfaceC4665p0, bundle);
                } else {
                    Bundle bundleV = o4.v(u9.E3(str, str2, this.f17632d, k4Var));
                    k10.A();
                    k10.e().H(interfaceC4665p0, bundleV);
                }
            } catch (RemoteException e10) {
                k10.j().f17991f.c("Failed to get user properties; remote exception", str, e10);
                k10.e().H(interfaceC4665p0, bundle);
            }
        } catch (Throwable th2) {
            k10.e().H(interfaceC4665p0, bundle);
            throw th2;
        }
    }
}
