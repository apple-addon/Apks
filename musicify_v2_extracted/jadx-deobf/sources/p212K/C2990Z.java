package p212K;

import ai.C8541r;
import android.view.KeyEvent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p108F.C1178E;
import p108F.C1223r;
import p128Fj.C1464m;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p335Q.InterfaceC4709k;
import p649g1.C18623c;
import p683i1.C19051M;
import p683i1.C19057T;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21475p1;
import p921w1.C24249H;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: K.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2990Z extends AbstractC2998c {

    /* JADX INFO: renamed from: o0 */
    public InterfaceC21222a<Unit> f9678o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f9679p0;

    /* JADX INFO: renamed from: q0 */
    public final C1178E<InterfaceC4124r0> f9680q0;

    /* JADX INFO: renamed from: r0 */
    public final C1178E<a> f9681r0;

    /* JADX INFO: renamed from: K.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: K.Z$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyDownEvent$1", m24904f = "Clickable.kt", m24905l = {1138}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f9682a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2990Z.this.new b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f9682a;
            C2990Z c2990z = C2990Z.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                long jMo27611b = ((InterfaceC21475p1) C21004i.m27763a(c2990z, C21471o0.f69662s)).mo27611b();
                this.f9682a = 1;
                if (C4075S.m6178b(jMo27611b, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            InterfaceC21222a<Unit> interfaceC21222a = c2990z.f9678o0;
            if (interfaceC21222a != null) {
                interfaceC21222a.invoke();
            }
            return Unit.f64582a;
        }
    }

    public C2990Z() {
        throw null;
    }

    public C2990Z(InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, boolean z10, InterfaceC4709k interfaceC4709k, InterfaceC2958I0 interfaceC2958I0, boolean z11, boolean z12) {
        super(interfaceC4709k, interfaceC2958I0, z11, z12, null, null, interfaceC21222a);
        this.f9678o0 = interfaceC21222a2;
        this.f9679p0 = z10;
        int i10 = C1223r.f3678a;
        this.f9680q0 = new C1178E<>(6);
        this.f9681r0 = new C1178E<>(6);
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: C2 */
    public final void mo4815C2() {
        m4816G2();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: D2 */
    public final boolean mo4805D2(KeyEvent keyEvent) {
        boolean z10;
        long jM24754i = C18623c.m24754i(keyEvent);
        if (this.f9678o0 != null) {
            C1178E<InterfaceC4124r0> c1178e = this.f9680q0;
            if (c1178e.m2122b(jM24754i) == null) {
                c1178e.m2013g(jM24754i, C4101g.m6221c(m6437f2(), null, null, new b(null), 3));
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (this.f9681r0.m2122b(jM24754i) == null) {
            return z10;
        }
        throw null;
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: E2 */
    public final void mo4806E2(KeyEvent keyEvent) {
        long jM24754i = C18623c.m24754i(keyEvent);
        C1178E<InterfaceC4124r0> c1178e = this.f9680q0;
        boolean z10 = false;
        if (c1178e.m2122b(jM24754i) != null) {
            InterfaceC4124r0 interfaceC4124r0M2122b = c1178e.m2122b(jM24754i);
            if (interfaceC4124r0M2122b != null) {
                if (interfaceC4124r0M2122b.isActive()) {
                    interfaceC4124r0M2122b.mo6132a(null);
                } else {
                    z10 = true;
                }
            }
            c1178e.m2012f(jM24754i);
        }
        if (z10) {
            return;
        }
        this.f9701Y.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0 A[LOOP:2: B:24:0x0071->B:35:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[EDGE_INSN: B:44:0x00a3->B:36:0x00a3 BREAK  A[LOOP:2: B:24:0x0071->B:35:0x00a0], SYNTHETIC] */
    /* JADX INFO: renamed from: G2 */
    public final void m4816G2() {
        char c10;
        long j10;
        long j11;
        C1178E<InterfaceC4124r0> c1178e = this.f9680q0;
        Object[] objArr = c1178e.f3675c;
        long[] jArr = c1178e.f3673a;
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
                            ((InterfaceC4124r0) objArr[(i10 << 3) + i12]).mo6132a(null);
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
        c1178e.m2009c();
        C1178E<a> c1178e2 = this.f9681r0;
        Object[] objArr2 = c1178e2.f3675c;
        long[] jArr2 = c1178e2.f3673a;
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
        c1178e2.m2009c();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: l2 */
    public final void mo3015l2() {
        m4816G2();
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: u2 */
    public final void mo4817u2(InterfaceC24253L interfaceC24253L) {
        if (this.f9678o0 != null) {
            C1464m c1464m = new C1464m(this, 1);
            InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
            interfaceC24253L.mo11527d(C24275p.f81980c, new C24260a(null, c1464m));
        }
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: v2 */
    public final C19057T mo4809v2() {
        return C19051M.m25264a(new C2999c0(this));
    }
}
