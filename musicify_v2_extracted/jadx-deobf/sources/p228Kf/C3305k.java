package p228Kf;

import android.os.Bundle;
import android.os.RemoteException;
import p248Lf.InterfaceC3531b;
import p267Me.AbstractRunnableC3709e;
import p267Me.C3719o;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Kf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3305k extends AbstractRunnableC3709e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7202l f11112b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3311q f11113c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3310p f11114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3305k(C3310p c3310p, C7202l c7202l, C7202l c7202l2, C3311q c3311q) {
        super(c7202l);
        this.f11112b = c7202l2;
        this.f11113c = c3311q;
        this.f11114d = c3310p;
    }

    @Override // p267Me.AbstractRunnableC3709e
    /* JADX INFO: renamed from: a */
    public final void mo5195a(Exception exc) {
        if (exc instanceof C3719o) {
            super.mo5195a(new C3297c(-5));
        } else {
            super.mo5195a(exc);
        }
    }

    @Override // p267Me.AbstractRunnableC3709e
    /* JADX INFO: renamed from: b */
    public final void mo5196b() {
        C7202l c7202l = this.f11112b;
        try {
            C3310p c3310p = this.f11114d;
            InterfaceC3531b interfaceC3531b = c3310p.f11126c.f12636m;
            String packageName = c3310p.f11125b.getPackageName();
            Bundle bundle = new Bundle();
            bundle.putInt("playcore.version.code", 4);
            interfaceC3531b.mo5459E2(packageName, bundle, new BinderC3308n(c3310p, c7202l, this.f11113c.f11127a));
        } catch (RemoteException e10) {
            C3310p.f11123d.m5729b(e10, "requestAgeSignalsAccess failed.", new Object[0]);
            c7202l.m9687c(new C3297c(-100));
        }
    }
}
