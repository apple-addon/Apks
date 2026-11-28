package p173i1;

import O0.i;
import O1.c;
import R6.b;
import java.util.Collection;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p291o1.C5571k;
import p291o1.C5582q;
import p291o1.D0;
import p291o1.InterfaceC5565h;
import p291o1.J0;
import p291o1.K0;
import p291o1.L0;
import p308oi.l;

/* JADX INFO: renamed from: i1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5051h extends i.c implements L0, D0, InterfaceC5565h {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C5582q f59493L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C5045b f59494M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f59495Q;

    /* JADX INFO: renamed from: i1.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<AbstractC5051h, K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B f59496a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(B b10) {
            super(1);
            this.f59496a = b10;
        }

        @Override // p308oi.l
        public final K0 invoke(AbstractC5051h abstractC5051h) {
            if (!abstractC5051h.f59495Q) {
                return K0.ContinueTraversal;
            }
            this.f59496a.f62965a = false;
            return K0.CancelTraversal;
        }
    }

    public AbstractC5051h(C5045b c5045b, C5582q c5582q) {
        this.f59493L = c5582q;
        this.f59494M = c5045b;
    }

    @Override // p291o1.D0
    public final long S0() {
        C5582q c5582q = this.f59493L;
        if (c5582q == null) {
            return J0.f66545a;
        }
        c cVar = C5571k.g(this).f66481b0;
        int i10 = J0.f66546b;
        return J0.a.b(cVar.x0(c5582q.f66792a), cVar.x0(c5582q.f66793b), cVar.x0(c5582q.f66794c), cVar.x0(c5582q.f66795d));
    }

    @Override // O0.i.c
    public final void k2() {
        v2();
    }

    @Override // p291o1.D0
    public final void m1() {
        v2();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    @Override // p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        if (enumC5059p == EnumC5059p.Main) {
            ?? r10 = c5058o.f59518a;
            int size = ((Collection) r10).size();
            for (int i10 = 0; i10 < size; i10++) {
                if (u2(((x) r10.get(i10)).f59539i)) {
                    int i11 = c5058o.f59523f;
                    if (i11 == 4) {
                        this.f59495Q = true;
                        t2();
                        return;
                    } else {
                        if (i11 == 5) {
                            v2();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r2() {
        C5045b c5045b;
        F f10 = new F();
        b.j(this, new C5052i(1));
        AbstractC5051h abstractC5051h = (AbstractC5051h) f10.f62969a;
        if (abstractC5051h == null || (c5045b = abstractC5051h.f59494M) == null) {
            c5045b = this.f59494M;
        }
        s2(c5045b);
    }

    public abstract void s2(InterfaceC5062t interfaceC5062t);

    public final void t2() {
        B b10 = new B();
        b10.f62965a = true;
        b.l(this, new a(b10));
        if (b10.f62965a) {
            r2();
        }
    }

    public abstract boolean u2(int i10);

    /* JADX WARN: Multi-variable type inference failed */
    public final void v2() {
        if (this.f59495Q) {
            this.f59495Q = false;
            if (this.f14366H) {
                F f10 = new F();
                b.j(this, new C5050g(f10));
                AbstractC5051h abstractC5051h = (AbstractC5051h) f10.f62969a;
                if (abstractC5051h != null) {
                    abstractC5051h.r2();
                } else {
                    s2(null);
                }
            }
        }
    }
}
