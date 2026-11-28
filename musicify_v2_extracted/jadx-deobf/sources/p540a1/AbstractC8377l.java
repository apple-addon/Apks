package p540a1;

import ai.C8537n;
import p106Ei.C1118N;
import p295O1.EnumC4300n;
import p419U0.C6546f;
import p438V0.AbstractC6974U;
import p438V0.C7000k;
import p438V0.C7010r;
import p438V0.C7017y;
import p438V0.C7018z;
import p478X0.InterfaceC7568e;

/* JADX INFO: renamed from: a1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8377l {

    /* JADX INFO: renamed from: a */
    public final AbstractC6974U f29080a;

    /* JADX INFO: renamed from: b */
    public C7000k f29081b;

    /* JADX INFO: renamed from: c */
    public C7010r f29082c;

    /* JADX INFO: renamed from: d */
    public long f29083d;

    /* JADX INFO: renamed from: e */
    public long f29084e;

    /* JADX INFO: renamed from: f */
    public long f29085f;

    /* JADX INFO: renamed from: g */
    public EnumC4300n f29086g;

    /* JADX INFO: renamed from: h */
    public float f29087h;

    public AbstractC8377l(AbstractC6974U abstractC6974U) {
        this.f29080a = abstractC6974U;
        int i10 = C7017y.f23613j;
        this.f29083d = C7017y.f23612i;
        this.f29084e = 0L;
        this.f29085f = 9205357640488583168L;
        this.f29086g = EnumC4300n.Ltr;
        this.f29087h = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo10893a(InterfaceC7568e interfaceC7568e, long j10, long j11, C7000k c7000k);

    /* JADX INFO: renamed from: b */
    public final void m10895b(InterfaceC7568e interfaceC7568e, C7018z c7018z, long j10, long j11, float f10, int i10) {
        AbstractC6974U abstractC6974U = this.f29080a;
        C7018z c7018z2 = null;
        if (abstractC6974U instanceof AbstractC6974U.a) {
            this.f29081b = ((AbstractC6974U.a) abstractC6974U).f23505a;
            this.f29084e = 0L;
        } else if (abstractC6974U instanceof AbstractC6974U.c) {
            AbstractC6974U.c cVar = (AbstractC6974U.c) abstractC6974U;
            if (C1118N.m1833f(cVar.f23507a)) {
                this.f29081b = null;
                this.f29084e = cVar.f23507a.f22029e;
            } else {
                this.f29081b = cVar.f23508b;
                this.f29084e = 0L;
            }
        } else {
            if (!(abstractC6974U instanceof AbstractC6974U.b)) {
                throw new C8537n();
            }
            this.f29081b = null;
            this.f29084e = 0L;
        }
        if (c7018z != null) {
            c7018z2 = c7018z;
        } else if (j11 != 16) {
            C7010r c7010r = this.f29082c;
            if (c7010r == null || !C7017y.m9470c(this.f29083d, j11)) {
                c7010r = new C7010r(j11, 5);
                this.f29083d = j11;
                this.f29082c = c7010r;
            }
            c7018z2 = c7010r;
        }
        long j12 = this.f29085f;
        if (j12 == 9205357640488583168L || !C6546f.m8832a(j12, j10) || this.f29086g != interfaceC7568e.getLayoutDirection() || this.f29087h != interfaceC7568e.getDensity()) {
            mo10893a(interfaceC7568e, j10, this.f29084e, this.f29081b);
            this.f29085f = j10;
            this.f29086g = interfaceC7568e.getLayoutDirection();
            this.f29087h = interfaceC7568e.getDensity();
        }
        mo10894c(interfaceC7568e, this.f29084e, this.f29081b, f10, c7018z2, i10);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo10894c(InterfaceC7568e interfaceC7568e, long j10, C7000k c7000k, float f10, C7018z c7018z, int i10);
}
