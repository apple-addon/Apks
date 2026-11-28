package p268Mf;

import java.util.Objects;
import p372Rf.C5399E;
import p372Rf.C5405d;
import p452Ve.C7190F;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3739s implements InterfaceC3722b.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f12671a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f12672b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3740t f12673c;

    public C3739s(C3740t c3740t, long j10, long j11) {
        this.f12671a = j10;
        this.f12672b = j11;
        Objects.requireNonNull(c3740t);
        this.f12673c = c3740t;
    }

    @Override // p268Mf.InterfaceC3722b.c
    /* JADX INFO: renamed from: a */
    public final C7190F mo5739a(C3742v c3742v) {
        C3736p c3736p = this.f12673c.f12674a;
        long j10 = this.f12672b;
        c3736p.f12664a.m8026b("requestExpressIntegrityToken(%s)", Long.valueOf(j10));
        C7202l c7202l = new C7202l();
        C3731k c3731k = new C3731k(c3736p, c7202l, c3742v, this.f12671a, j10, c7202l);
        C5405d c5405d = c3736p.f12668e;
        c5405d.getClass();
        c5405d.m8029a().post(new C5399E(c5405d, c7202l, c7202l, c3731k));
        return c7202l.f24506a;
    }
}
