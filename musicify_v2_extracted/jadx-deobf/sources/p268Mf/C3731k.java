package p268Mf;

import android.os.RemoteException;
import java.util.Objects;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3731k extends AbstractC3735o {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3742v f12652c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f12653d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f12654e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7202l f12655f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C3736p f12656g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3731k(C3736p c3736p, C7202l c7202l, C3742v c3742v, long j10, long j11, C7202l c7202l2) {
        super(c3736p, c7202l);
        this.f12652c = c3742v;
        this.f12653d = j10;
        this.f12654e = j11;
        this.f12655f = c7202l2;
        Objects.requireNonNull(c3736p);
        this.f12656g = c3736p;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: b */
    public final void mo5747b() {
        C3742v c3742v = this.f12652c;
        C7202l c7202l = this.f12655f;
        C3736p c3736p = this.f12656g;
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
            c3736p.f12668e.f18508n.mo8050C1(C3736p.m5751a(c3736p, c3742v, this.f12653d, this.f12654e), new BinderC3733m(c3736p, c7202l));
        } catch (RemoteException e10) {
            c3736p.f12664a.m8025a(e10, "requestExpressIntegrityToken(%s, %s, %s)", null, c3742v.f12676a, Long.valueOf(this.f12653d));
            c7202l.m9687c(new C3721a(-100, e10));
        }
    }
}
