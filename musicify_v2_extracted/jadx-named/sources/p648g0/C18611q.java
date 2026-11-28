package p648g0;

import p064Ck.C0711q0;
import p295O1.C4296j;
import p295O1.C4297k;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p379S1.InterfaceC5694S;

/* JADX INFO: renamed from: g0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18611q implements InterfaceC5694S {

    /* JADX INFO: renamed from: a */
    public final C0711q0 f59984a;

    /* JADX INFO: renamed from: b */
    public C4298l f59985b;

    /* JADX INFO: renamed from: c */
    public EnumC4300n f59986c;

    /* JADX INFO: renamed from: d */
    public C4298l f59987d;

    /* JADX INFO: renamed from: e */
    public C4296j f59988e;

    public C18611q(C0711q0 c0711q0) {
        this.f59984a = c0711q0;
    }

    @Override // p379S1.InterfaceC5694S
    /* JADX INFO: renamed from: a */
    public final long mo1292a(C4297k c4297k, long j10, EnumC4300n enumC4300n, long j11) {
        C4296j c4296j = this.f59988e;
        if (c4296j != null) {
            C4298l c4298l = this.f59985b;
            if ((c4298l == null ? false : C4298l.m6491b(c4298l.f14589a, j10)) && this.f59986c == enumC4300n) {
                C4298l c4298l2 = this.f59987d;
                if (c4298l2 != null ? C4298l.m6491b(c4298l2.f14589a, j11) : false) {
                    return c4296j.f14583a;
                }
            }
        }
        long jMo1292a = this.f59984a.mo1292a(c4297k, j10, enumC4300n, j11);
        this.f59985b = new C4298l(j10);
        this.f59986c = enumC4300n;
        this.f59987d = new C4298l(j11);
        this.f59988e = new C4296j(jMo1292a);
        return jMo1292a;
    }
}
