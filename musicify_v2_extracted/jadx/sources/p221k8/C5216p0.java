package p221k8;

import E1.M;
import Ei.k0;
import Fj.m;
import K.C1565w;
import L0.u;
import N5.S;
import N8.q;
import Nj.K;
import O0.h;
import O0.i;
import O1.f;
import Rb.I;
import Rb.n;
import S.A;
import S.B;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.T0;
import Sa.a0;
import Sb.C2314x1;
import U.L;
import U.O;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.metrics.c;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import p036bc.g;
import p200j8.x;
import p200j8.y;
import p200j8.z;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p308oi.s;
import p446w0.C6416h1;
import p446w0.C6442l;
import p446w0.C6443l0;
import p446w0.C6472p1;
import p446w0.G0;
import p446w0.G1;
import p446w0.S5;
import p446w0.V3;
import p446w0.Z3;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5216p0 {

    /* JADX INFO: renamed from: k8.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<A, f, p308oi.a<? extends Unit>, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f62475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f62476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<x, Unit> f62477c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(x xVar, q qVar, l<? super x, Unit> lVar) {
            this.f62475a = xVar;
            this.f62476b = qVar;
            this.f62477c = lVar;
        }

        @Override // p308oi.s
        public final Unit k(A a10, f fVar, p308oi.a<? extends Unit> aVar, InterfaceC6988n interfaceC6988n, Integer num) {
            int i10;
            A ModalBottomSheetDialog = a10;
            float f10 = fVar.f14397a;
            p308oi.a<? extends Unit> requestDismiss = aVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(ModalBottomSheetDialog, "$this$ModalBottomSheetDialog");
            kotlin.jvm.internal.l.g(requestDismiss, "requestDismiss");
            if ((iIntValue & 6) == 0) {
                i10 = (interfaceC6988n2.O(ModalBottomSheetDialog) ? 4 : 2) | iIntValue;
            } else {
                i10 = iIntValue;
            }
            if ((iIntValue & 48) == 0) {
                i10 |= interfaceC6988n2.d(f10) ? 32 : 16;
            }
            if ((iIntValue & BR.showDescription) == 0) {
                i10 |= interfaceC6988n2.C(requestDismiss) ? 256 : 128;
            }
            if ((i10 & 1171) == 1170 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C5216p0.b(ModalBottomSheetDialog, this.f62475a, this.f62476b, this.f62477c, requestDismiss, new f(f10), interfaceC6988n2, (i10 & 14) | (57344 & (i10 << 6)) | ((i10 << 12) & 458752), 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ A f62478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<x> f62479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C6472p1 f62480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ L f62481d;

        public b(A a10, InterfaceC7000t0 interfaceC7000t0, C6472p1 c6472p1, L l) {
            this.f62478a = a10;
            this.f62479b = interfaceC7000t0;
            this.f62480c = c6472p1;
            this.f62481d = l;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C5180d0.a(this.f62478a, this.f62479b, this.f62480c, this.f62481d, interfaceC6988n2, 48);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.p0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Z3 {
        @Override // p446w0.Z3
        public final boolean a(long j10) {
            long epochMilli = LocalDate.now(ZoneId.systemDefault()).atStartOfDay(ZoneId.systemDefault()).withZoneSameLocal((ZoneId) ZoneOffset.UTC).toInstant().toEpochMilli();
            return j10 >= new x(new Pair(Long.valueOf(epochMilli), Long.valueOf(epochMilli)), Integer.valueOf(y.Today.e())).f60354a.getFirst().longValue();
        }
    }

    /* JADX INFO: renamed from: k8.p0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f62482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f62483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<x, Unit> f62484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f62485d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(x xVar, q qVar, l<? super x, Unit> lVar, InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f62482a = xVar;
            this.f62483b = qVar;
            this.f62484c = lVar;
            this.f62485d = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i.a aVar = i.a.f14365a;
                i iVarB = C1565w.b(C2062f1.a(aVar, C5192h0.f62366a, C5192h0.f62367b), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35659q, ((p036bc.f) interfaceC6988n2.y(n.f17011f)).f35676a);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarB, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                B b10 = B.f18549a;
                M.c(C2062f1.f(aVar, p014ac.c.f28974a), interfaceC6988n2);
                interfaceC6988n2.P(-702778594);
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f62485d;
                boolean zO = interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C2314x1(interfaceC7000t0, 2);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                l<x, Unit> lVar = this.f62484c;
                C5216p0.b(b10, this.f62482a, this.f62483b, lVar, (p308oi.a) objA, null, interfaceC6988n2, 6, 16);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.p0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f62486a;

        public e(String str) {
            this.f62486a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(this.f62486a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35711o.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131070);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final InterfaceC7000t0<Boolean> interfaceC7000t0, final q qVar, final x xVar, final l<? super x, Unit> lVar, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final p308oi.a<Unit> aVar2;
        C6994q c6994qI = interfaceC6988n.i(567825854);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(interfaceC7000t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(qVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(xVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(lVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(aVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            c6994qI.P(-374577230);
            boolean z10 = (i11 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new S(interfaceC7000t0, 12);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            k0.c((p308oi.a) objA, aVar, 0L, H0.i.c(-2042515243, true, new a(xVar, qVar, lVar), c6994qI), c6994qI, ((i11 >> 9) & 112) | 3072);
            aVar2 = aVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.l0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C5216p0.a(interfaceC7000t0, qVar, xVar, lVar, aVar2, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0205  */
    /* JADX WARN: Code duplicated, block: B:104:0x0213  */
    /* JADX WARN: Code duplicated, block: B:105:0x0215  */
    /* JADX WARN: Code duplicated, block: B:108:0x0237 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0239  */
    /* JADX WARN: Code duplicated, block: B:112:0x0254  */
    /* JADX WARN: Code duplicated, block: B:113:0x0256  */
    /* JADX WARN: Code duplicated, block: B:117:0x0260  */
    /* JADX WARN: Code duplicated, block: B:120:0x026d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x026f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0298  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x014a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0176  */
    /* JADX WARN: Code duplicated, block: B:82:0x0186  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01db  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final A a10, final x xVar, final q qVar, final l<? super x, Unit> lVar, final p308oi.a<Unit> aVar, f fVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        f fVar2;
        int i13;
        f fVar3;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        final InterfaceC7000t0 interfaceC7000t0;
        final c cVar;
        x xVar2;
        Long first;
        x xVar3;
        Long second;
        final p425ui.f fVar4;
        final Locale locale;
        boolean zO;
        Object objA2;
        c cVar2;
        final C6472p1 c6472p1;
        Long lD;
        boolean z10;
        boolean zO2;
        Object objA3;
        boolean z11;
        boolean zC;
        Object objA4;
        final f fVar5;
        long jLongValue;
        Long lC;
        Pair pair;
        x xVarE;
        x xVarF;
        x xVarD;
        x xVarB;
        x xVarC;
        Pair pair2;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-1869600764);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(a10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(xVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(qVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(lVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(aVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((196608 & i10) == 0) {
                fVar2 = fVar;
                i12 |= c6994qI.O(fVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 = i12;
            if ((74899 & i13) == 74898 || !c6994qI.j()) {
                if (i14 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                c6994qI.P(174127176);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C4.f.h(xVar);
                    c6994qI.t(objA);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA;
                c6994qI.Y(false);
                cVar = new c();
                xVar2 = (x) interfaceC7000t0.getValue();
                if (xVar2 != null) {
                    first = xVar2.f60354a.getFirst();
                } else {
                    first = null;
                }
                xVar3 = (x) interfaceC7000t0.getValue();
                if (xVar3 != null) {
                    second = xVar3.f60354a.getSecond();
                } else {
                    second = null;
                }
                T0 t9 = C6416h1.f79178a;
                fVar4 = G0.f78193a;
                c6994qI.P(2088426481);
                locale = ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).getLocales().get(0);
                c6994qI.J();
                Object[] objArr = new Object[0];
                u uVarQ = L0.a.q(new I.G0(cVar, 3, locale), new Uj.A(3, (byte) 0));
                zO = c6994qI.O(first) | c6994qI.O(second) | c6994qI.O(first) | c6994qI.C(fVar4) | c6994qI.e(0) | c6994qI.O(cVar) | c6994qI.C(locale);
                objA2 = c6994qI.A();
                if (!zO || objA2 == c0912a) {
                    final Long l = first;
                    final Long l10 = second;
                    final Long l11 = first;
                    objA2 = new p308oi.a() { // from class: w0.e1
                        @Override // p308oi.a
                        public final Object invoke() {
                            return new C6472p1(l11, l10, l, fVar4, 0, cVar, locale);
                        }
                    };
                    cVar2 = cVar;
                    c6994qI.t(objA2);
                } else {
                    cVar2 = cVar;
                }
                c6472p1 = (C6472p1) L0.d.b(objArr, uVarQ, (p308oi.a) objA2, c6994qI, 0);
                c6472p1.f79584d.setValue(cVar2);
                lD = c6472p1.d();
                if (lD != null) {
                    jLongValue = lD.longValue();
                    lC = c6472p1.c();
                    Long lValueOf = Long.valueOf(jLongValue);
                    if (lC != null) {
                        jLongValue = lC.longValue();
                    }
                    pair = new Pair(lValueOf, Long.valueOf(jLongValue));
                    xVarE = z.e();
                    xVarF = z.f();
                    xVarD = z.d();
                    xVarB = z.b();
                    xVarC = z.c();
                    pair2 = new Pair(z.a(((Number) pair.getFirst()).longValue()), z.a(((Number) pair.getSecond()).longValue()));
                    if (!pair2.equals(xVarE.f60357d)) {
                        if (pair2.equals(xVarF.f60357d)) {
                            xVarE = xVarF;
                        } else if (pair2.equals(xVarD.f60357d)) {
                            xVarE = xVarD;
                        } else if (pair2.equals(xVarB.f60357d)) {
                            xVarE = xVarB;
                        } else if (pair2.equals(xVarC.f60357d)) {
                            xVarE = xVarC;
                        } else {
                            xVarE = new x(pair, null);
                        }
                    }
                    interfaceC7000t0.setValue(xVarE);
                }
                L lA = O.a(0, c6994qI, 3);
                if (interfaceC7000t0.getValue() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                H0.h hVarC = H0.i.c(765833237, true, new b(a10, interfaceC7000t0, c6472p1, lA), c6994qI);
                c6994qI.P(174160912);
                zO2 = c6994qI.O(c6472p1) | c6994qI.C(qVar);
                objA3 = c6994qI.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = new p308oi.a() { // from class: k8.n0
                        @Override // p308oi.a
                        public final Object invoke() {
                            interfaceC7000t0.setValue(null);
                            c6472p1.f(null, null);
                            c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA3);
                }
                p308oi.a aVar2 = (p308oi.a) objA3;
                c6994qI.Y(false);
                c6994qI.P(174175817);
                if ((i13 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zC = z11 | ((57344 & i13) == 16384) | c6994qI.C(qVar);
                objA4 = c6994qI.A();
                if (zC || objA4 == c0912a) {
                    C5213o0 c5213o0 = new C5213o0(lVar, interfaceC7000t0, aVar, qVar, 0);
                    c6994qI.t(c5213o0);
                    objA4 = c5213o0;
                }
                c6994qI.Y(false);
                f fVar6 = fVar3;
                C5189g0.a(hVarC, z10, aVar2, lA, (p308oi.a) objA4, fVar6, c6994qI, (458752 & i13) | 6);
                fVar5 = fVar6;
            } else {
                c6994qI.I();
                fVar5 = fVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.i0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        f fVar7 = fVar5;
                        C5216p0.b(a10, xVar, qVar, lVar, aVar, fVar7, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 196608;
        fVar2 = fVar;
        i13 = i12;
        if ((74899 & i13) == 74898) {
            if (i14 != 0) {
                fVar3 = null;
            } else {
                fVar3 = fVar2;
            }
            c6994qI.P(174127176);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(xVar);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            cVar = new c();
            xVar2 = (x) interfaceC7000t0.getValue();
            if (xVar2 != null) {
                first = xVar2.f60354a.getFirst();
            } else {
                first = null;
            }
            xVar3 = (x) interfaceC7000t0.getValue();
            if (xVar3 != null) {
                second = xVar3.f60354a.getSecond();
            } else {
                second = null;
            }
            T0 t10 = C6416h1.f79178a;
            fVar4 = G0.f78193a;
            c6994qI.P(2088426481);
            locale = ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).getLocales().get(0);
            c6994qI.J();
            Object[] objArr2 = new Object[0];
            u uVarQ2 = L0.a.q(new I.G0(cVar, 3, locale), new Uj.A(3, (byte) 0));
            zO = c6994qI.O(first) | c6994qI.O(second) | c6994qI.O(first) | c6994qI.C(fVar4) | c6994qI.e(0) | c6994qI.O(cVar) | c6994qI.C(locale);
            objA2 = c6994qI.A();
            if (zO) {
                final Long l12 = first;
                final Long l13 = second;
                final Long l14 = first;
                objA2 = new p308oi.a() { // from class: w0.e1
                    @Override // p308oi.a
                    public final Object invoke() {
                        return new C6472p1(l14, l13, l12, fVar4, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c6994qI.t(objA2);
            } else {
                final Long l15 = first;
                final Long l16 = second;
                final Long l17 = first;
                objA2 = new p308oi.a() { // from class: w0.e1
                    @Override // p308oi.a
                    public final Object invoke() {
                        return new C6472p1(l17, l16, l15, fVar4, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c6994qI.t(objA2);
            }
            c6472p1 = (C6472p1) L0.d.b(objArr2, uVarQ2, (p308oi.a) objA2, c6994qI, 0);
            c6472p1.f79584d.setValue(cVar2);
            lD = c6472p1.d();
            if (lD != null) {
                jLongValue = lD.longValue();
                lC = c6472p1.c();
                Long lValueOf2 = Long.valueOf(jLongValue);
                if (lC != null) {
                    jLongValue = lC.longValue();
                }
                pair = new Pair(lValueOf2, Long.valueOf(jLongValue));
                xVarE = z.e();
                xVarF = z.f();
                xVarD = z.d();
                xVarB = z.b();
                xVarC = z.c();
                pair2 = new Pair(z.a(((Number) pair.getFirst()).longValue()), z.a(((Number) pair.getSecond()).longValue()));
                if (!pair2.equals(xVarE.f60357d)) {
                    if (pair2.equals(xVarF.f60357d)) {
                        xVarE = xVarF;
                    } else if (pair2.equals(xVarD.f60357d)) {
                        xVarE = xVarD;
                    } else if (pair2.equals(xVarB.f60357d)) {
                        xVarE = xVarB;
                    } else if (pair2.equals(xVarC.f60357d)) {
                        xVarE = xVarC;
                    } else {
                        xVarE = new x(pair, null);
                    }
                }
                interfaceC7000t0.setValue(xVarE);
            }
            L lA2 = O.a(0, c6994qI, 3);
            if (interfaceC7000t0.getValue() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            H0.h hVarC2 = H0.i.c(765833237, true, new b(a10, interfaceC7000t0, c6472p1, lA2), c6994qI);
            c6994qI.P(174160912);
            zO2 = c6994qI.O(c6472p1) | c6994qI.C(qVar);
            objA3 = c6994qI.A();
            if (zO2) {
                objA3 = new p308oi.a() { // from class: k8.n0
                    @Override // p308oi.a
                    public final Object invoke() {
                        interfaceC7000t0.setValue(null);
                        c6472p1.f(null, null);
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            } else {
                objA3 = new p308oi.a() { // from class: k8.n0
                    @Override // p308oi.a
                    public final Object invoke() {
                        interfaceC7000t0.setValue(null);
                        c6472p1.f(null, null);
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            p308oi.a aVar3 = (p308oi.a) objA3;
            c6994qI.Y(false);
            c6994qI.P(174175817);
            if ((i13 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            zC = z11 | ((57344 & i13) == 16384) | c6994qI.C(qVar);
            objA4 = c6994qI.A();
            if (zC) {
                C5213o0 c5213o1 = new C5213o0(lVar, interfaceC7000t0, aVar, qVar, 0);
                c6994qI.t(c5213o1);
                objA4 = c5213o1;
            } else {
                C5213o0 c5213o2 = new C5213o0(lVar, interfaceC7000t0, aVar, qVar, 0);
                c6994qI.t(c5213o2);
                objA4 = c5213o2;
            }
            c6994qI.Y(false);
            f fVar7 = fVar3;
            C5189g0.a(hVarC2, z10, aVar3, lA2, (p308oi.a) objA4, fVar7, c6994qI, (458752 & i13) | 6);
            fVar5 = fVar7;
        } else {
            if (i14 != 0) {
                fVar3 = null;
            } else {
                fVar3 = fVar2;
            }
            c6994qI.P(174127176);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(xVar);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            cVar = new c();
            xVar2 = (x) interfaceC7000t0.getValue();
            if (xVar2 != null) {
                first = xVar2.f60354a.getFirst();
            } else {
                first = null;
            }
            xVar3 = (x) interfaceC7000t0.getValue();
            if (xVar3 != null) {
                second = xVar3.f60354a.getSecond();
            } else {
                second = null;
            }
            T0 t11 = C6416h1.f79178a;
            fVar4 = G0.f78193a;
            c6994qI.P(2088426481);
            locale = ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).getLocales().get(0);
            c6994qI.J();
            Object[] objArr3 = new Object[0];
            u uVarQ3 = L0.a.q(new I.G0(cVar, 3, locale), new Uj.A(3, (byte) 0));
            zO = c6994qI.O(first) | c6994qI.O(second) | c6994qI.O(first) | c6994qI.C(fVar4) | c6994qI.e(0) | c6994qI.O(cVar) | c6994qI.C(locale);
            objA2 = c6994qI.A();
            if (zO) {
                final Long l18 = first;
                final Long l19 = second;
                final Long l110 = first;
                objA2 = new p308oi.a() { // from class: w0.e1
                    @Override // p308oi.a
                    public final Object invoke() {
                        return new C6472p1(l110, l19, l18, fVar4, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c6994qI.t(objA2);
            } else {
                final Long l111 = first;
                final Long l112 = second;
                final Long l113 = first;
                objA2 = new p308oi.a() { // from class: w0.e1
                    @Override // p308oi.a
                    public final Object invoke() {
                        return new C6472p1(l113, l112, l111, fVar4, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c6994qI.t(objA2);
            }
            c6472p1 = (C6472p1) L0.d.b(objArr3, uVarQ3, (p308oi.a) objA2, c6994qI, 0);
            c6472p1.f79584d.setValue(cVar2);
            lD = c6472p1.d();
            if (lD != null) {
                jLongValue = lD.longValue();
                lC = c6472p1.c();
                Long lValueOf3 = Long.valueOf(jLongValue);
                if (lC != null) {
                    jLongValue = lC.longValue();
                }
                pair = new Pair(lValueOf3, Long.valueOf(jLongValue));
                xVarE = z.e();
                xVarF = z.f();
                xVarD = z.d();
                xVarB = z.b();
                xVarC = z.c();
                pair2 = new Pair(z.a(((Number) pair.getFirst()).longValue()), z.a(((Number) pair.getSecond()).longValue()));
                if (!pair2.equals(xVarE.f60357d)) {
                    if (pair2.equals(xVarF.f60357d)) {
                        xVarE = xVarF;
                    } else if (pair2.equals(xVarD.f60357d)) {
                        xVarE = xVarD;
                    } else if (pair2.equals(xVarB.f60357d)) {
                        xVarE = xVarB;
                    } else if (pair2.equals(xVarC.f60357d)) {
                        xVarE = xVarC;
                    } else {
                        xVarE = new x(pair, null);
                    }
                }
                interfaceC7000t0.setValue(xVarE);
            }
            L lA3 = O.a(0, c6994qI, 3);
            if (interfaceC7000t0.getValue() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            H0.h hVarC3 = H0.i.c(765833237, true, new b(a10, interfaceC7000t0, c6472p1, lA3), c6994qI);
            c6994qI.P(174160912);
            zO2 = c6994qI.O(c6472p1) | c6994qI.C(qVar);
            objA3 = c6994qI.A();
            if (zO2) {
                objA3 = new p308oi.a() { // from class: k8.n0
                    @Override // p308oi.a
                    public final Object invoke() {
                        interfaceC7000t0.setValue(null);
                        c6472p1.f(null, null);
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            } else {
                objA3 = new p308oi.a() { // from class: k8.n0
                    @Override // p308oi.a
                    public final Object invoke() {
                        interfaceC7000t0.setValue(null);
                        c6472p1.f(null, null);
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            p308oi.a aVar4 = (p308oi.a) objA3;
            c6994qI.Y(false);
            c6994qI.P(174175817);
            if ((i13 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            zC = z11 | ((57344 & i13) == 16384) | c6994qI.C(qVar);
            objA4 = c6994qI.A();
            if (zC) {
                C5213o0 c5213o3 = new C5213o0(lVar, interfaceC7000t0, aVar, qVar, 0);
                c6994qI.t(c5213o3);
                objA4 = c5213o3;
            } else {
                C5213o0 c5213o4 = new C5213o0(lVar, interfaceC7000t0, aVar, qVar, 0);
                c6994qI.t(c5213o4);
                objA4 = c5213o4;
            }
            c6994qI.Y(false);
            f fVar8 = fVar3;
            C5189g0.a(hVarC3, z10, aVar4, lA3, (p308oi.a) objA4, fVar8, c6994qI, (458752 & i13) | 6);
            fVar5 = fVar8;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.i0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    f fVar9 = fVar5;
                    C5216p0.b(a10, xVar, qVar, lVar, aVar, fVar9, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final InterfaceC7000t0<Boolean> interfaceC7000t0, final q qVar, final x xVar, final l<? super x, Unit> lVar, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(605590344);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(interfaceC7000t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(qVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(xVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(lVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(aVar) ? 16384 : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(754879732);
            boolean z10 = (i11 & 57344) == 16384;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new m(aVar, 13);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C6442l.d((p308oi.a) objA, null, null, H0.i.c(-648831614, true, new d(xVar, qVar, lVar, interfaceC7000t0), c6994qI), c6994qI, 3072, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.m0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C5216p0.c(interfaceC7000t0, qVar, xVar, lVar, aVar, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final InterfaceC7000t0<Boolean> showSheet, final String filterLabel, final boolean z10, final l<? super x, Unit> onUpdateSelection, final x xVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z11;
        kotlin.jvm.internal.l.g(showSheet, "showSheet");
        kotlin.jvm.internal.l.g(filterLabel, "filterLabel");
        kotlin.jvm.internal.l.g(onUpdateSelection, "onUpdateSelection");
        C6994q c6994qI = interfaceC6988n.i(15756022);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(showSheet) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(filterLabel) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onUpdateSelection) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(xVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            q qVar = (q) c6994qI.y(n.f17014i);
            i iVarB = ExtensionsKt.b(i.a.f14365a, "concert_hub_date_filter_chip", c6994qI);
            boolean z12 = xVar != null;
            float f10 = G1.f78194a;
            E1 e10 = n.f17009d;
            V3 v3A = G1.a(((p036bc.a) c6994qI.y(e10)).f35658p, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, ((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).l, ((p036bc.a) c6994qI.y(e10)).l, c6994qI, 2428);
            p003a0.g gVar = ((p036bc.f) c6994qI.y(n.f17011f)).f35686k;
            c6994qI.P(-1698770895);
            int i12 = i11 & 14;
            boolean zC = c6994qI.C(qVar) | (i12 == 4);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new a0(showSheet, 2, qVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C6443l0.b(z12, (p308oi.a) objA, H0.i.c(-1588273565, true, new e(filterLabel), c6994qI), iVarB, z10, null, gVar, v3A, null, null, c6994qI, ((i11 << 6) & 57344) | BR.showDescription, 3680);
            if (showSheet.getValue().booleanValue()) {
                c6994qI.P(-1698737379);
                boolean zC2 = c6994qI.C(qVar);
                Object objA2 = c6994qI.A();
                if (zC2 || objA2 == c0912a) {
                    objA2 = new Yb.a(qVar, 4);
                    c6994qI.t(objA2);
                }
                p308oi.a aVar = (p308oi.a) objA2;
                c6994qI.Y(false);
                if (I.a(c6994qI)) {
                    c6994qI.P(-1120935708);
                    c6994qI.P(-1698719228);
                    boolean zO = c6994qI.O(aVar) | (i12 == 4);
                    Object objA3 = c6994qI.A();
                    if (zO || objA3 == c0912a) {
                        z11 = false;
                        objA3 = new C5198j0(showSheet, 0, aVar);
                        c6994qI.t(objA3);
                    } else {
                        z11 = false;
                    }
                    c6994qI.Y(z11);
                    c6994qI = c6994qI;
                    c(showSheet, qVar, xVar, onUpdateSelection, (p308oi.a) objA3, c6994qI, ((i11 >> 6) & 896) | i12 | (i11 & 7168));
                    c6994qI.Y(z11);
                } else {
                    c6994qI = c6994qI;
                    c6994qI.P(-1120554160);
                    a(showSheet, qVar, xVar, onUpdateSelection, aVar, c6994qI, ((i11 >> 6) & 896) | i12 | (i11 & 7168));
                    c6994qI.Y(false);
                }
            } else {
                c6994qI = c6994qI;
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.k0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C5216p0.d(showSheet, filterLabel, z10, onUpdateSelection, xVar, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }
}
