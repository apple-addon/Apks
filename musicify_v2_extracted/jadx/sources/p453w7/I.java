package p453w7;

import H0.i;
import O.W0;
import O1.q;
import O4.z;
import Rb.n;
import Sb.C2208i;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.C3029o0;
import p036bc.h;
import p308oi.a;
import p308oi.p;
import p411u1.f;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f80369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f80370b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f80371a;

        public a(boolean z10) {
            this.f80371a = z10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.c(f.b(R.drawable.playlistedit_redo, interfaceC6988n2, 54), q.s(interfaceC6988n2, R.string.redo), null, this.f80371a ? I.f80369a : I.f80370b, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f80372a;

        public b(boolean z10) {
            this.f80372a = z10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.c(f.b(R.drawable.playlistedit_undo, interfaceC6988n2, 54), q.s(interfaceC6988n2, R.string.undo), null, this.f80372a ? I.f80369a : I.f80370b, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    static {
        int i10 = C2558y.f23312j;
        f80369a = C2558y.f23307e;
        f80370b = h.f35771i;
    }

    public static final void a(p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, final int i10) {
        final p308oi.a<Unit> aVar;
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1608144775);
        int i11 = (c6994qI.C(onClick) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            aVar = onClick;
        } else {
            aVar = onClick;
            C2208i.a(C6565b.f80451a, aVar, false, 0L, c6994qI, ((i11 << 3) & 112) | 6, 12);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, aVar) { // from class: w7.G

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ a f80367a;

                {
                    this.f80367a = aVar;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    I.a(this.f80367a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, int i10) {
        p308oi.a<Unit> aVar;
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1003398763);
        int i11 = (c6994qI.C(onClick) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            aVar = onClick;
        } else {
            aVar = onClick;
            C2208i.a(C6565b.f80452b, aVar, false, 0L, c6994qI, ((i11 << 3) & 112) | 6, 12);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new W0(aVar, i10, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public static final void c(boolean z10, p308oi.a onClick, InterfaceC6988n interfaceC6988n, final int i10) {
        final boolean z11;
        final p308oi.a aVar;
        S0 s0A0;
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1388124871);
        int i11 = (c6994qI.c(false) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(onClick) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) != 146 || !c6994qI.j()) {
            if (z10) {
                z11 = z10;
                aVar = onClick;
                C2208i.a(i.c(-1264219180, true, new H(z10), c6994qI), aVar, z11, ((p036bc.a) c6994qI.y(n.f17009d)).l, c6994qI, ((i11 >> 3) & 112) | 6 | ((i11 << 3) & 896), 0);
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p(z11, aVar, i10) { // from class: w7.E

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ boolean f80363a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ a f80364b;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(1);
                        I.c(this.f80363a, this.f80364b, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        z11 = z10;
        aVar = onClick;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z11, aVar, i10) { // from class: w7.E

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f80363a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f80364b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    I.c(this.f80363a, this.f80364b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(boolean z10, p308oi.a<Unit> redo, InterfaceC6988n interfaceC6988n, int i10) {
        boolean z11;
        l.g(redo, "redo");
        C6994q c6994qI = interfaceC6988n.i(-1301875222);
        int i11 = (c6994qI.c(z10) ? 4 : 2) | i10 | (c6994qI.C(redo) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            z11 = z10;
        } else {
            H0.h hVarC = i.c(-883519040, true, new a(z10), c6994qI);
            c6994qI.P(-2006619118);
            boolean z12 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                objA = new F7.o(redo, 7);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            z11 = z10;
            C2208i.a(hVarC, (p308oi.a) objA, z11, 0L, c6994qI, ((i11 << 6) & 896) | 6, 8);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3029o0(z11, redo, i10);
        }
    }

    public static final void e(boolean z10, final p308oi.a<Unit> undo, InterfaceC6988n interfaceC6988n, final int i10) {
        final boolean z11;
        l.g(undo, "undo");
        C6994q c6994qI = interfaceC6988n.i(-1060458300);
        int i11 = (c6994qI.c(z10) ? 4 : 2) | i10 | (c6994qI.C(undo) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            z11 = z10;
        } else {
            H0.h hVarC = i.c(-642102118, true, new b(z10), c6994qI);
            c6994qI.P(-612083976);
            boolean z12 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                objA = new z(undo, 8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            z11 = z10;
            C2208i.a(hVarC, (p308oi.a) objA, z11, 0L, c6994qI, ((i11 << 6) & 896) | 6, 8);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z11, undo, i10) { // from class: w7.F

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f80365a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f80366b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    I.e(this.f80365a, this.f80366b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
