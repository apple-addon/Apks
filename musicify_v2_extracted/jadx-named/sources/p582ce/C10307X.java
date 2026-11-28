package p582ce;

import android.os.RemoteException;
import be.C9999k0;
import com.google.android.gms.internal.cast.C16798l0;
import com.google.android.gms.internal.cast.C16807m0;
import com.google.android.gms.internal.cast.C16821n5;
import de.C18127h;
import java.util.Objects;
import je.C19512b;

/* JADX INFO: renamed from: ce.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10307X extends C9999k0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10312e f37797a;

    public /* synthetic */ C10307X(C10312e c10312e) {
        Objects.requireNonNull(c10312e);
        this.f37797a = c10312e;
    }

    @Override // be.C9999k0
    /* JADX INFO: renamed from: a */
    public final void mo14240a() {
        C10312e c10312e = this.f37797a;
        if (c10312e.f37841e == null) {
            return;
        }
        try {
            C18127h c18127h = c10312e.f37846j;
            if (c18127h != null) {
                c18127h.m24149x();
            }
            c10312e.f37841e.mo14816o3();
        } catch (RemoteException unused) {
            C10312e.f37838n.m24857b("Unable to call %s on %s.", "onConnected", InterfaceC10329v.class.getSimpleName());
        }
        C16821n5 c16821n5 = c10312e.f37849m;
        if (c16821n5 != null) {
            c16821n5.f54654a.m20390a(new C16807m0(new C16798l0(3)));
        }
    }

    @Override // be.C9999k0
    /* JADX INFO: renamed from: b */
    public final void mo14241b(int i10) {
        InterfaceC10329v interfaceC10329v = this.f37797a.f37841e;
        if (interfaceC10329v == null) {
            return;
        }
        try {
            interfaceC10329v.mo14813G1(new C19512b(i10, null, null));
        } catch (RemoteException unused) {
            C10312e.f37838n.m24857b("Unable to call %s on %s.", "onConnectionFailed", InterfaceC10329v.class.getSimpleName());
        }
    }

    @Override // be.C9999k0
    /* JADX INFO: renamed from: c */
    public final void mo14242c(int i10) {
        InterfaceC10329v interfaceC10329v = this.f37797a.f37841e;
        if (interfaceC10329v == null) {
            return;
        }
        try {
            interfaceC10329v.mo14815m(i10);
        } catch (RemoteException unused) {
            C10312e.f37838n.m24857b("Unable to call %s on %s.", "onConnectionSuspended", InterfaceC10329v.class.getSimpleName());
        }
    }

    @Override // be.C9999k0
    /* JADX INFO: renamed from: d */
    public final void mo14243d(int i10) {
        InterfaceC10329v interfaceC10329v = this.f37797a.f37841e;
        if (interfaceC10329v == null) {
            return;
        }
        try {
            interfaceC10329v.mo14813G1(new C19512b(i10, null, null));
        } catch (RemoteException unused) {
            C10312e.f37838n.m24857b("Unable to call %s on %s.", "onDisconnected", InterfaceC10329v.class.getSimpleName());
        }
    }
}
