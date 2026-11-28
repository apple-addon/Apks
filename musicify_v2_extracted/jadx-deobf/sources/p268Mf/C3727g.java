package p268Mf;

import android.text.TextUtils;
import p372Rf.C5399E;
import p372Rf.C5405d;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.C7204n;

/* JADX INFO: renamed from: Mf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3727g implements InterfaceC3722b {

    /* JADX INFO: renamed from: a */
    public final C3736p f12644a;

    /* JADX INFO: renamed from: b */
    public final C3740t f12645b;

    public C3727g(C3736p c3736p, C3740t c3740t) {
        this.f12644a = c3736p;
        this.f12645b = c3740t;
    }

    @Override // p268Mf.InterfaceC3722b
    /* JADX INFO: renamed from: a */
    public final AbstractC7201k mo5736a(C3741u c3741u) {
        if (!TextUtils.isEmpty(null)) {
            try {
                return C7204n.m9693e(new C3739s(this.f12645b, c3741u.f12675a, Long.parseLong(null)));
            } catch (NumberFormatException e10) {
                return C7204n.m9692d(e10);
            }
        }
        long j10 = c3741u.f12675a;
        Object[] objArr = {Long.valueOf(j10)};
        C3736p c3736p = this.f12644a;
        c3736p.f12664a.m8026b("warmUpIntegrityToken(%s)", objArr);
        C7202l c7202l = new C7202l();
        C3730j c3730j = new C3730j(c3736p, c7202l, j10, c7202l);
        C5405d c5405d = c3736p.f12668e;
        c5405d.getClass();
        c5405d.m8029a().post(new C5399E(c5405d, c7202l, c7202l, c3730j));
        C3726f c3726f = new C3726f();
        c3726f.f12642a = this;
        c3726f.f12643b = c3741u;
        return c7202l.f24506a.mo9676p(c3726f);
    }
}
