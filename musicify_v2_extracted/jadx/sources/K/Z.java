package K;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import android.view.KeyEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p291o1.C5567i;
import p312p1.C5675o0;
import p447w1.C6546a;
import p447w1.C6561p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends AbstractC1526c {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p308oi.a<Unit> f9566o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f9567p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final F.E<InterfaceC1721r0> f9568q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final F.E<a> f9569r0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyDownEvent$1", f = "Clickable.kt", l = {1138}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9570a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Z.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9570a;
            Z z10 = Z.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                long jB = ((p312p1.p1) C5567i.a(z10, C5675o0.f67976s)).b();
                this.f9570a = 1;
                if (Nj.S.b(jB, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p308oi.a<Unit> aVar2 = z10.f9566o0;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            return Unit.f62964a;
        }
    }

    public Z() {
        throw null;
    }

    public Z(p308oi.a aVar, p308oi.a aVar2, boolean z10, Q.k kVar, I0 i10, boolean z11, boolean z12) {
        super(kVar, i10, z11, z12, null, null, aVar);
        this.f9566o0 = aVar2;
        this.f9567p0 = z10;
        int i11 = F.r.f3668a;
        this.f9568q0 = new F.E<>(6);
        this.f9569r0 = new F.E<>(6);
    }

    @Override // K.AbstractC1526c
    public final void C2() {
        G2();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // K.AbstractC1526c
    public final boolean D2(KeyEvent keyEvent) {
        boolean z10;
        long jI = p133g1.c.i(keyEvent);
        if (this.f9566o0 != null) {
            F.E<InterfaceC1721r0> e10 = this.f9568q0;
            if (e10.b(jI) == null) {
                e10.g(jI, C1699g.c(f2(), null, null, new b(null), 3));
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (this.f9569r0.b(jI) == null) {
            return z10;
        }
        throw null;
    }

    @Override // K.AbstractC1526c
    public final void E2(KeyEvent keyEvent) {
        long jI = p133g1.c.i(keyEvent);
        F.E<InterfaceC1721r0> e10 = this.f9568q0;
        boolean z10 = false;
        if (e10.b(jI) != null) {
            InterfaceC1721r0 interfaceC1721r0B = e10.b(jI);
            if (interfaceC1721r0B != null) {
                if (interfaceC1721r0B.isActive()) {
                    interfaceC1721r0B.a(null);
                } else {
                    z10 = true;
                }
            }
            e10.f(jI);
        }
        if (z10) {
            return;
        }
        this.f9589Y.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0 A[LOOP:2: B:24:0x0071->B:35:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[EDGE_INSN: B:44:0x00a3->B:36:0x00a3 BREAK  A[LOOP:2: B:24:0x0071->B:35:0x00a0], SYNTHETIC] */
    public final void G2() {
        char c10;
        long j10;
        long j11;
        F.E<InterfaceC1721r0> e10 = this.f9568q0;
        Object[] objArr = e10.f3665c;
        long[] jArr = e10.f3663a;
        int length = jArr.length - 2;
        char c11 = 7;
        if (length >= 0) {
            int i10 = 0;
            j10 = 128;
            while (true) {
                long j12 = jArr[i10];
                j11 = 255;
                if ((((~j12) << c11) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j12 & 255) < 128) {
                            ((InterfaceC1721r0) objArr[(i10 << 3) + i12]).a(null);
                        }
                        j12 >>= 8;
                        i12++;
                        c11 = c11;
                    }
                    c10 = c11;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    c10 = c11;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c11 = c10;
            }
        } else {
            c10 = 7;
            j10 = 128;
            j11 = 255;
        }
        e10.c();
        F.E<a> e11 = this.f9569r0;
        Object[] objArr2 = e11.f3665c;
        long[] jArr2 = e11.f3663a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j13 = jArr2[i13];
                if ((((~j13) << c10) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i13 != length2) {
                        break;
                        break;
                    }
                    i13++;
                } else {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j13 & j11) < j10) {
                            ((a) objArr2[(i13 << 3) + i15]).getClass();
                            throw null;
                        }
                        j13 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    } else if (i13 != length2) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        e11.c();
    }

    @Override // O0.i.c
    public final void l2() {
        G2();
    }

    @Override // K.AbstractC1526c
    public final void u2(p447w1.L l) {
        if (this.f9566o0 != null) {
            Fj.m mVar = new Fj.m(this, 1);
            p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
            l.d(C6561p.f80155c, new C6546a(null, mVar));
        }
    }

    @Override // K.AbstractC1526c
    public final p173i1.T v2() {
        return p173i1.M.a(new C1527c0(this));
    }
}
