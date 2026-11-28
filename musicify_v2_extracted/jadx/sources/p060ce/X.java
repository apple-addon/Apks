package p060ce;

import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4441l0;
import com.google.android.gms.internal.cast.C4449m0;
import com.google.android.gms.internal.cast.C4462n5;
import java.util.Objects;
import p038be.k0;
import p082de.C4929h;
import p206je.C5155b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3205e f37218a;

    public /* synthetic */ X(C3205e c3205e) {
        Objects.requireNonNull(c3205e);
        this.f37218a = c3205e;
    }

    @Override // p038be.k0
    public final void a() {
        C3205e c3205e = this.f37218a;
        if (c3205e.f37260e == null) {
            return;
        }
        try {
            C4929h c4929h = c3205e.f37265j;
            if (c4929h != null) {
                c4929h.x();
            }
            c3205e.f37260e.o3();
        } catch (RemoteException unused) {
            C3205e.f37257n.b("Unable to call %s on %s.", "onConnected", InterfaceC3221v.class.getSimpleName());
        }
        C4462n5 c4462n5 = c3205e.f37267m;
        if (c4462n5 != null) {
            c4462n5.f53215a.a(new C4449m0(new C4441l0(3)));
        }
    }

    @Override // p038be.k0
    public final void b(int i10) {
        InterfaceC3221v interfaceC3221v = this.f37218a.f37260e;
        if (interfaceC3221v == null) {
            return;
        }
        try {
            interfaceC3221v.G1(new C5155b(i10, null, null));
        } catch (RemoteException unused) {
            C3205e.f37257n.b("Unable to call %s on %s.", "onConnectionFailed", InterfaceC3221v.class.getSimpleName());
        }
    }

    @Override // p038be.k0
    public final void c(int i10) {
        InterfaceC3221v interfaceC3221v = this.f37218a.f37260e;
        if (interfaceC3221v == null) {
            return;
        }
        try {
            interfaceC3221v.m(i10);
        } catch (RemoteException unused) {
            C3205e.f37257n.b("Unable to call %s on %s.", "onConnectionSuspended", InterfaceC3221v.class.getSimpleName());
        }
    }

    @Override // p038be.k0
    public final void d(int i10) {
        InterfaceC3221v interfaceC3221v = this.f37218a.f37260e;
        if (interfaceC3221v == null) {
            return;
        }
        try {
            interfaceC3221v.G1(new C5155b(i10, null, null));
        } catch (RemoteException unused) {
            C3205e.f37257n.b("Unable to call %s on %s.", "onDisconnected", InterfaceC3221v.class.getSimpleName());
        }
    }
}
