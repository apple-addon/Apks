package p268Mf;

import android.os.RemoteException;
import java.util.Objects;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3730j extends AbstractC3735o {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f12649c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7202l f12650d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3736p f12651e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3730j(C3736p c3736p, C7202l c7202l, long j10, C7202l c7202l2) {
        super(c3736p, c7202l);
        this.f12649c = j10;
        this.f12650d = c7202l2;
        Objects.requireNonNull(c3736p);
        this.f12651e = c3736p;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: b */
    public final void mo5747b() {
        C7202l c7202l = this.f12650d;
        long j10 = this.f12649c;
        C3736p c3736p = this.f12651e;
        if (C3736p.m5753c(c3736p)) {
            mo5750a(new C3721a(-2, null));
            return;
        }
        C7202l c7202l2 = c3736p.f12666c;
        if (c7202l2.f24506a.mo9675o() && ((Integer) c7202l2.f24506a.mo9671k()).intValue() < 83420000) {
            mo5750a(new C3721a(-14, null));
            return;
        }
        try {
            c3736p.f12668e.f18508n.mo8051c2(C3736p.m5752b(c3736p, j10), new BinderC3734n(c3736p, c7202l));
        } catch (RemoteException e10) {
            c3736p.f12664a.m8025a(e10, "warmUpIntegrityToken(%s)", Long.valueOf(j10));
            c7202l.m9687c(new C3721a(-100, e10));
        }
    }
}
