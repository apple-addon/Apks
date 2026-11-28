package p360R3;

import android.util.Pair;
import com.google.android.exoplayer2.C16311C;
import java.util.Objects;
import p112F3.C1255m;
import p441V3.InterfaceC7028b;
import p987z3.AbstractC25712M;
import p987z3.C25722a;
import p987z3.C25744w;

/* JADX INFO: renamed from: R3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4996s extends AbstractC4977V {

    /* JADX INFO: renamed from: l */
    public final boolean f17019l;

    /* JADX INFO: renamed from: m */
    public final AbstractC25712M.d f17020m;

    /* JADX INFO: renamed from: n */
    public final AbstractC25712M.b f17021n;

    /* JADX INFO: renamed from: o */
    public a f17022o;

    /* JADX INFO: renamed from: p */
    public C4995r f17023p;

    /* JADX INFO: renamed from: q */
    public boolean f17024q;

    /* JADX INFO: renamed from: r */
    public boolean f17025r;

    /* JADX INFO: renamed from: s */
    public boolean f17026s;

    /* JADX INFO: renamed from: R3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4992o {

        /* JADX INFO: renamed from: h */
        public static final Object f17027h = new Object();

        /* JADX INFO: renamed from: f */
        public final Object f17028f;

        /* JADX INFO: renamed from: g */
        public final Object f17029g;

        public a(AbstractC25712M abstractC25712M, Object obj, Object obj2) {
            super(abstractC25712M);
            this.f17028f = obj;
            this.f17029g = obj2;
        }

        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: b */
        public final int mo3564b(Object obj) {
            Object obj2;
            if (f17027h.equals(obj) && (obj2 = this.f17029g) != null) {
                obj = obj2;
            }
            return this.f16998e.mo3564b(obj);
        }

        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: f */
        public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
            this.f16998e.mo3567f(i10, bVar, z10);
            if (Objects.equals(bVar.f88425b, this.f17029g) && z10) {
                bVar.f88425b = f17027h;
            }
            return bVar;
        }

        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: l */
        public final Object mo3570l(int i10) {
            Object objMo3570l = this.f16998e.mo3570l(i10);
            return Objects.equals(objMo3570l, this.f17029g) ? f17027h : objMo3570l;
        }

        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: m */
        public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
            this.f16998e.mo3571m(i10, dVar, j10);
            if (Objects.equals(dVar.f88453a, this.f17028f)) {
                dVar.f88453a = AbstractC25712M.d.f88444r;
            }
            return dVar;
        }
    }

    /* JADX INFO: renamed from: R3.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25712M {

        /* JADX INFO: renamed from: e */
        public final C25744w f17030e;

        public b(C25744w c25744w) {
            this.f17030e = c25744w;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: b */
        public final int mo3564b(Object obj) {
            return obj == a.f17027h ? 0 : -1;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: f */
        public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
            bVar.m32100i(z10 ? 0 : null, z10 ? a.f17027h : null, 0, C16311C.TIME_UNSET, 0L, C25722a.f88621f, true);
            return bVar;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: h */
        public final int mo3617h() {
            return 1;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: l */
        public final Object mo3570l(int i10) {
            return a.f17027h;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: m */
        public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
            dVar.m32102b(AbstractC25712M.d.f88444r, this.f17030e, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, C16311C.TIME_UNSET, false, true, null, 0L, C16311C.TIME_UNSET, 0, 0, 0L);
            dVar.f88464l = true;
            return dVar;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: o */
        public final int mo3618o() {
            return 1;
        }
    }

    public C4996s(InterfaceC4999v interfaceC4999v, boolean z10) {
        super(interfaceC4999v);
        this.f17019l = z10 && interfaceC4999v.mo7260k();
        this.f17020m = new AbstractC25712M.d();
        this.f17021n = new AbstractC25712M.b();
        AbstractC25712M abstractC25712MMo7261l = interfaceC4999v.mo7261l();
        if (abstractC25712MMo7261l == null) {
            this.f17022o = new a(new b(interfaceC4999v.mo7198b()), AbstractC25712M.d.f88444r, a.f17027h);
        } else {
            this.f17022o = new a(abstractC25712MMo7261l, null, null);
            this.f17026s = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // p360R3.AbstractC4977V
    /* JADX INFO: renamed from: A */
    public final void mo7257A(AbstractC25712M abstractC25712M) {
        long j10;
        a aVar;
        InterfaceC4999v.b bVarM7292a;
        a aVar2;
        if (this.f17025r) {
            a aVar3 = this.f17022o;
            this.f17022o = new a(abstractC25712M, aVar3.f17028f, aVar3.f17029g);
            C4995r c4995r = this.f17023p;
            if (c4995r != null) {
                m7291E(c4995r.f17018h);
            }
        } else {
            if (!abstractC25712M.m32091p()) {
                AbstractC25712M.d dVar = this.f17020m;
                abstractC25712M.m32090n(0, dVar);
                long j11 = dVar.f88465m;
                Object obj = dVar.f88453a;
                C4995r c4995r2 = this.f17023p;
                if (c4995r2 != null) {
                    a aVar4 = this.f17022o;
                    Object obj2 = c4995r2.f17011a.f17038a;
                    AbstractC25712M.b bVar = this.f17021n;
                    aVar4.mo3568g(obj2, bVar);
                    long j12 = bVar.f88428e + c4995r2.f17012b;
                    this.f17022o.mo3571m(0, dVar, 0L);
                    if (j12 != dVar.f88465m) {
                        j10 = j12;
                    } else {
                        j10 = j11;
                    }
                } else {
                    j10 = j11;
                }
                Pair<Object, Long> pairM32088i = abstractC25712M.m32088i(this.f17020m, this.f17021n, 0, j10);
                Object obj3 = pairM32088i.first;
                long jLongValue = ((Long) pairM32088i.second).longValue();
                if (this.f17026s) {
                    a aVar5 = this.f17022o;
                    aVar = new a(abstractC25712M, aVar5.f17028f, aVar5.f17029g);
                } else {
                    aVar = new a(abstractC25712M, obj, obj3);
                }
                this.f17022o = aVar;
                C4995r c4995r3 = this.f17023p;
                if (c4995r3 != null && m7291E(jLongValue)) {
                    InterfaceC4999v.b bVar2 = c4995r3.f17011a;
                    Object obj4 = this.f17022o.f17029g;
                    Object obj5 = bVar2.f17038a;
                    if (obj4 != null && obj5.equals(a.f17027h)) {
                        obj5 = this.f17022o.f17029g;
                    }
                    bVarM7292a = bVar2.m7292a(obj5);
                }
                this.f17026s = true;
                this.f17025r = true;
                m7275s(this.f17022o);
                if (bVarM7292a != null) {
                    C4995r c4995r4 = this.f17023p;
                    c4995r4.getClass();
                    c4995r4.m7289e(bVarM7292a);
                }
            }
            if (this.f17026s) {
                a aVar6 = this.f17022o;
                aVar2 = new a(abstractC25712M, aVar6.f17028f, aVar6.f17029g);
            } else {
                aVar2 = new a(abstractC25712M, AbstractC25712M.d.f88444r, a.f17027h);
            }
            this.f17022o = aVar2;
        }
        bVarM7292a = null;
        this.f17026s = true;
        this.f17025r = true;
        m7275s(this.f17022o);
        if (bVarM7292a != null) {
            C4995r c4995r5 = this.f17023p;
            c4995r5.getClass();
            c4995r5.m7289e(bVarM7292a);
        }
    }

    @Override // p360R3.AbstractC4977V
    /* JADX INFO: renamed from: C */
    public final void mo7259C() {
        if (this.f17019l) {
            return;
        }
        this.f17024q = true;
        m7258B();
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final C4995r mo7200h(InterfaceC4999v.b bVar, InterfaceC7028b interfaceC7028b, long j10) {
        C4995r c4995r = new C4995r(bVar, interfaceC7028b, j10);
        C1255m.m2211y(c4995r.f17014d == null);
        c4995r.f17014d = this.f16910k;
        if (!this.f17025r) {
            this.f17023p = c4995r;
            if (!this.f17024q) {
                this.f17024q = true;
                m7258B();
            }
            return c4995r;
        }
        Object obj = this.f17022o.f17029g;
        Object obj2 = bVar.f17038a;
        if (obj != null && obj2.equals(a.f17027h)) {
            obj2 = this.f17022o.f17029g;
        }
        c4995r.m7289e(bVar.m7292a(obj2));
        return c4995r;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m7291E(long j10) {
        C4995r c4995r = this.f17023p;
        int iMo3564b = this.f17022o.mo3564b(c4995r.f17011a.f17038a);
        if (iMo3564b == -1) {
            return false;
        }
        a aVar = this.f17022o;
        AbstractC25712M.b bVar = this.f17021n;
        aVar.mo3567f(iMo3564b, bVar, false);
        long j11 = bVar.f88427d;
        if (j11 != C16311C.TIME_UNSET && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        c4995r.f17018h = j10;
        return true;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: g */
    public final boolean mo7199g(C25744w c25744w) {
        return this.f16910k.mo7199g(c25744w);
    }

    @Override // p360R3.AbstractC4977V, p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: i */
    public final void mo7201i(C25744w c25744w) {
        if (this.f17026s) {
            a aVar = this.f17022o;
            AbstractC25712M abstractC25712M = aVar.f16998e;
            int i10 = C4974S.f16902g;
            this.f17022o = new a(abstractC25712M instanceof C4974S ? new C4974S(((C4974S) abstractC25712M).f16998e, c25744w) : new C4974S(abstractC25712M, c25744w), aVar.f17028f, aVar.f17029g);
        } else {
            this.f17022o = new a(new b(c25744w), AbstractC25712M.d.f88444r, a.f17027h);
        }
        this.f16910k.mo7201i(c25744w);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: j */
    public final void mo7202j(InterfaceC4998u interfaceC4998u) {
        C4995r c4995r = (C4995r) interfaceC4998u;
        if (c4995r.f17015e != null) {
            InterfaceC4999v interfaceC4999v = c4995r.f17014d;
            interfaceC4999v.getClass();
            interfaceC4999v.mo7202j(c4995r.f17015e);
        }
        if (interfaceC4998u == this.f17023p) {
            this.f17023p = null;
        }
    }

    @Override // p360R3.AbstractC4984g, p360R3.AbstractC4978a
    /* JADX INFO: renamed from: t */
    public final void mo7204t() {
        this.f17025r = false;
        this.f17024q = false;
        super.mo7204t();
    }

    @Override // p360R3.AbstractC4977V
    /* JADX INFO: renamed from: z */
    public final InterfaceC4999v.b mo7264z(InterfaceC4999v.b bVar) {
        Object obj = bVar.f17038a;
        Object obj2 = this.f17022o.f17029g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = a.f17027h;
        }
        return bVar.m7292a(obj);
    }
}
