package p228Kf;

import android.os.Bundle;
import android.os.RemoteException;
import p248Lf.InterfaceC3531b;
import p267Me.AbstractRunnableC3709e;
import p267Me.C3719o;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Kf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3304j extends AbstractRunnableC3709e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7202l f11109b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3300f f11110c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3310p f11111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3304j(C3310p c3310p, C7202l c7202l, C7202l c7202l2, C3300f c3300f) {
        super(c7202l);
        this.f11109b = c7202l2;
        this.f11110c = c3300f;
        this.f11111d = c3310p;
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
        C7202l c7202l = this.f11109b;
        try {
            C3310p c3310p = this.f11111d;
            InterfaceC3531b interfaceC3531b = c3310p.f11126c.f12636m;
            String packageName = c3310p.f11125b.getPackageName();
            Bundle bundle = new Bundle();
            bundle.putInt("playcore.version.code", 4);
            interfaceC3531b.mo5460r2(packageName, bundle, new BinderC3309o(c3310p, c7202l));
        } catch (RemoteException e10) {
            C3310p.f11123d.m5729b(e10, "checkAgeSignals(%s)", this.f11110c);
            c7202l.m9687c(new C3297c(-100));
        }
    }
}
