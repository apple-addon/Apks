package p150H;

import bi.C10086y;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.C2098c;
import p170I.C2118i1;
import p170I.C2137p;
import p170I.InterfaceC2125l;
import p292Nj.C4101g;
import p294O0.C4276e;
import p295O1.C4288b;
import p295O1.C4298l;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;

/* JADX INFO: renamed from: H.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1784Y0 extends AbstractC1776U0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC2125l<C4298l> f5759L;

    /* JADX INFO: renamed from: M */
    public C4276e f5760M;

    /* JADX INFO: renamed from: U */
    public boolean f5763U;

    /* JADX INFO: renamed from: Q */
    public long f5761Q = C1779W.f5752a;

    /* JADX INFO: renamed from: T */
    public long f5762T = C4288b.m6460b(0, 0, 15);

    /* JADX INFO: renamed from: V */
    public final C25512C0 f5764V = C0558f.m1093h(null);

    /* JADX INFO: renamed from: H.Y0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C2098c<C4298l, C2137p> f5765a;

        /* JADX INFO: renamed from: b */
        public long f5766b;

        public a() {
            throw null;
        }

        public a(C2098c c2098c, long j10) {
            this.f5765a = c2098c;
            this.f5766b = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f5765a, aVar.f5765a) && C4298l.m6491b(this.f5766b, aVar.f5766b);
        }

        public final int hashCode() {
            return Long.hashCode(this.f5766b) + (this.f5765a.hashCode() * 31);
        }

        public final String toString() {
            return "AnimData(anim=" + this.f5765a + ", startSize=" + ((Object) C4298l.m6492c(this.f5766b)) + ')';
        }
    }

    /* JADX INFO: renamed from: H.Y0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f5768b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f5769c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f5770d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC20514d0 f5771e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC20556y0 f5772f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, int i10, int i11, InterfaceC20514d0 interfaceC20514d0, AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f5768b = j10;
            this.f5769c = i10;
            this.f5770d = i11;
            this.f5771e = interfaceC20514d0;
            this.f5772f = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a.m27087j(aVar, this.f5772f, C1784Y0.this.f5760M.mo6428a(this.f5768b, (((long) this.f5770d) & 4294967295L) | (((long) this.f5769c) << 32), this.f5771e.getLayoutDirection()));
            return Unit.f64582a;
        }
    }

    public C1784Y0(InterfaceC2125l interfaceC2125l, C4276e c4276e) {
        this.f5759L = interfaceC2125l;
        this.f5760M = c4276e;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        this.f5761Q = C1779W.f5752a;
        this.f5763U = false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: l2 */
    public final void mo3015l2() {
        this.f5764V.setValue(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z;
        char c10;
        a aVar;
        long jM6462d;
        a aVar2;
        if (interfaceC20514d0.mo9773k0()) {
            this.f5762T = j10;
            this.f5763U = true;
            abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        } else {
            abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(this.f5763U ? this.f5762T : j10);
        }
        AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
        long j11 = (((long) abstractC20556y0.f66671b) & 4294967295L) | (((long) abstractC20556y0.f66670a) << 32);
        if (interfaceC20514d0.mo9773k0()) {
            this.f5761Q = j11;
            c10 = ' ';
            jM6462d = j11;
            j11 = jM6462d;
        } else {
            long j12 = !C4298l.m6491b(this.f5761Q, C1779W.f5752a) ? this.f5761Q : j11;
            C25512C0 c25512c0 = this.f5764V;
            a aVar3 = (a) c25512c0.getValue();
            if (aVar3 != null) {
                C2098c<C4298l, C2137p> c2098c = aVar3.f5765a;
                c10 = ' ';
                boolean z10 = (C4298l.m6491b(j12, c2098c.m3481d().f14589a) || ((Boolean) c2098c.f6783d.getValue()).booleanValue()) ? false : true;
                if (!C4298l.m6491b(j12, ((C4298l) c2098c.f6784e.getValue()).f14589a) || z10) {
                    aVar3.f5766b = c2098c.m3481d().f14589a;
                    aVar2 = aVar3;
                    C4101g.m6221c(m6437f2(), null, null, new C1786Z0(aVar2, j12, this, null), 3);
                } else {
                    aVar2 = aVar3;
                }
                aVar = aVar2;
            } else {
                c10 = ' ';
                long j13 = 1;
                aVar = new a(new C2098c(new C4298l(j12), C2118i1.f6840h, new C4298l((j13 << 32) | (j13 & 4294967295L)), 8), j12);
            }
            c25512c0.setValue(aVar);
            jM6462d = C4288b.m6462d(j10, aVar.f5765a.m3481d().f14589a);
        }
        int i10 = (int) (jM6462d >> c10);
        int i11 = (int) (jM6462d & 4294967295L);
        return interfaceC20514d0.mo9770G0(i10, i11, C10086y.f36820a, new b(j11, i10, i11, interfaceC20514d0, abstractC20556y0));
    }
}
