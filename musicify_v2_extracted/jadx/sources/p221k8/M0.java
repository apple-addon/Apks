package p221k8;

import E1.M;
import Ei.k0;
import K.C1565w;
import N8.q;
import Nj.K;
import O.f1;
import O0.h;
import O0.i;
import O1.f;
import O4.C1810u;
import Rb.F;
import Rb.I;
import Rb.n;
import S.A;
import S.B;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import V.C2528t;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.N;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.c;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.util.Set;
import kotlin.Unit;
import p024b0.C3020l0;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p308oi.s;
import p446w0.C6442l;
import p446w0.C6443l0;
import p446w0.G1;
import p446w0.S5;
import p446w0.V3;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f62074a;

        public a(String str) {
            this.f62074a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(this.f62074a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35711o.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131070);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements s<A, f, p308oi.a<? extends Unit>, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Set<p200j8.A> f62075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity[] f62076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q f62077c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ l<Set<p200j8.A>, Unit> f62078d;

        public b(q qVar, Set set, l lVar, MediaEntity[] mediaEntityArr) {
            this.f62075a = set;
            this.f62076b = mediaEntityArr;
            this.f62077c = qVar;
            this.f62078d = lVar;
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
                M0.c(ModalBottomSheetDialog, this.f62075a, this.f62076b, this.f62077c, this.f62078d, requestDismiss, new f(f10), interfaceC6988n2, (i10 & 14) | ((i10 << 9) & 458752) | ((i10 << 15) & 3670016), 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<p200j8.A, Unit> f62079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity[] f62080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Set<p200j8.A>> f62081c;

        /* JADX WARN: Multi-variable type inference failed */
        public c(l<? super p200j8.A, Unit> lVar, MediaEntity[] mediaEntityArr, InterfaceC7000t0<Set<p200j8.A>> interfaceC7000t0) {
            this.f62079a = lVar;
            this.f62080b = mediaEntityArr;
            this.f62081c = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                D0.a(this.f62081c.getValue(), this.f62079a, this.f62080b, interfaceC6988n2, 48);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Set<p200j8.A> f62082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity[] f62083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q f62084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ l<Set<p200j8.A>, Unit> f62085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f62086e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Set<p200j8.A> set, MediaEntity[] mediaEntityArr, q qVar, l<? super Set<p200j8.A>, Unit> lVar, p308oi.a<Unit> aVar) {
            this.f62082a = set;
            this.f62083b = mediaEntityArr;
            this.f62084c = qVar;
            this.f62085d = lVar;
            this.f62086e = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i.a aVar = i.a.f14365a;
                i iVarB = C1565w.b(C2062f1.a(aVar, H0.f61981a, H0.f61982b), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35659q, ((p036bc.f) interfaceC6988n2.y(n.f17011f)).f35676a);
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
                M0.c(b10, this.f62082a, this.f62083b, this.f62084c, this.f62085d, this.f62086e, null, interfaceC6988n2, 6, 32);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(String filterLabel, boolean z10, Set<p200j8.A> genreFilterState, l<? super Set<p200j8.A>, Unit> onUpdateSelection, MediaEntity[] mediaEntityArr, p308oi.a<Unit> showGenresBottomSheet, p308oi.a<Unit> dismissGenresBottomSheet, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        kotlin.jvm.internal.l.g(filterLabel, "filterLabel");
        kotlin.jvm.internal.l.g(genreFilterState, "genreFilterState");
        kotlin.jvm.internal.l.g(onUpdateSelection, "onUpdateSelection");
        kotlin.jvm.internal.l.g(showGenresBottomSheet, "showGenresBottomSheet");
        kotlin.jvm.internal.l.g(dismissGenresBottomSheet, "dismissGenresBottomSheet");
        C6994q c6994qI = interfaceC6988n.i(661233397);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(filterLabel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(genreFilterState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onUpdateSelection) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(mediaEntityArr) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(showGenresBottomSheet) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(dismissGenresBottomSheet) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            q qVar = (q) c6994qI.y(n.f17014i);
            i iVarB = ExtensionsKt.b(i.a.f14365a, "concert_hub_genre_filter_chip", c6994qI);
            boolean z11 = !genreFilterState.isEmpty();
            float f10 = G1.f78194a;
            E1 e10 = n.f17009d;
            V3 v3A = G1.a(((p036bc.a) c6994qI.y(e10)).f35658p, ((p036bc.a) c6994qI.y(e10)).f35667z, ((p036bc.a) c6994qI.y(e10)).f35616C, ((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).l, ((p036bc.a) c6994qI.y(e10)).l, c6994qI, 2412);
            p003a0.g gVar = ((p036bc.f) c6994qI.y(n.f17011f)).f35686k;
            c6994qI.P(663290395);
            boolean zC = c6994qI.C(qVar) | ((458752 & i11) == 131072);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new F(showGenresBottomSheet, 3, qVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C6443l0.b(z11, (p308oi.a) objA, H0.i.c(47076706, true, new a(filterLabel), c6994qI), iVarB, z10, null, gVar, v3A, null, null, c6994qI, ((i11 << 9) & 57344) | BR.showDescription, 3680);
            if (mediaEntityArr != null) {
                c6994qI.P(663325775);
                boolean zC2 = c6994qI.C(qVar);
                Object objA2 = c6994qI.A();
                if (zC2 || objA2 == c0912a) {
                    objA2 = new C1810u(qVar, 8);
                    c6994qI.t(objA2);
                }
                p308oi.a aVar = (p308oi.a) objA2;
                c6994qI.Y(false);
                if (I.a(c6994qI)) {
                    c6994qI.P(-911439760);
                    c6994qI.P(663345646);
                    boolean zO = c6994qI.O(aVar) | ((3670016 & i11) == 1048576);
                    Object objA3 = c6994qI.A();
                    if (zO || objA3 == c0912a) {
                        objA3 = new N(dismissGenresBottomSheet, 2, aVar);
                        c6994qI.t(objA3);
                    }
                    p308oi.a aVar2 = (p308oi.a) objA3;
                    c6994qI.Y(false);
                    int i12 = i11 >> 6;
                    c6994qI = c6994qI;
                    d(qVar, genreFilterState, mediaEntityArr, onUpdateSelection, dismissGenresBottomSheet, aVar2, c6994qI, (i12 & 57344) | ((i11 >> 3) & 112) | (i12 & 896) | (i11 & 7168));
                    c6994qI.Y(false);
                } else {
                    c6994qI = c6994qI;
                    c6994qI.P(-910981921);
                    int i13 = i11 >> 6;
                    b(qVar, genreFilterState, mediaEntityArr, onUpdateSelection, dismissGenresBottomSheet, aVar, c6994qI, ((i11 >> 3) & 112) | (i13 & 896) | (i11 & 7168) | (i13 & 57344));
                    c6994qI.Y(false);
                }
            } else {
                c6994qI = c6994qI;
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3020l0(filterLabel, z10, genreFilterState, onUpdateSelection, mediaEntityArr, showGenresBottomSheet, dismissGenresBottomSheet, i10);
        }
    }

    public static final void b(q qVar, Set<p200j8.A> set, MediaEntity[] mediaEntityArr, l<? super Set<p200j8.A>, Unit> lVar, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        p308oi.a<Unit> aVar3;
        p308oi.a<Unit> aVar4;
        C6994q c6994qI = interfaceC6988n.i(-2125521739);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(qVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(set) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(mediaEntityArr) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(lVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(aVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(aVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar4 = aVar2;
            aVar3 = aVar;
        } else {
            int i12 = i11 >> 12;
            k0.c(aVar, aVar2, 0L, H0.i.c(1907511692, true, new b(qVar, set, lVar, mediaEntityArr), c6994qI), c6994qI, (i12 & 14) | 3072 | (i12 & 112));
            aVar3 = aVar;
            aVar4 = aVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new K0(qVar, set, mediaEntityArr, lVar, aVar3, aVar4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x0136  */
    /* JADX WARN: Code duplicated, block: B:83:0x0158  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void c(final A a10, final Set<p200j8.A> set, final MediaEntity[] mediaEntityArr, final q qVar, final l<? super Set<p200j8.A>, Unit> lVar, final p308oi.a<Unit> aVar, f fVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        f fVar2;
        f fVar3;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        final InterfaceC7000t0 interfaceC7000t0;
        Object objD;
        boolean z10;
        boolean z11;
        boolean zC;
        Object objA2;
        boolean zC2;
        Object objA3;
        final f fVar4;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(1991079054);
        if ((i10 & 48) == 0) {
            i12 = (c6994qI.C(set) ? 32 : 16) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(mediaEntityArr) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(qVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(lVar) ? 16384 : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c6994qI.C(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i13 = i11 & 32;
        if (i13 == 0) {
            if ((1572864 & i10) == 0) {
                fVar2 = fVar;
                i12 |= c6994qI.O(fVar2) ? 1048576 : 524288;
            }
            if ((599185 & i12) == 599184 || !c6994qI.j()) {
                if (i13 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                c6994qI.P(1007483090);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C4.f.h(set);
                    c6994qI.t(objA);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA;
                objD = J3.C.d(1007485322, c6994qI, false);
                if (objD == c0912a) {
                    objD = new f1(interfaceC7000t0, 2);
                    c6994qI.t(objD);
                }
                c6994qI.Y(false);
                boolean z12 = !((Set) interfaceC7000t0.getValue()).isEmpty();
                H0.h hVarC = H0.i.c(1073698720, true, new c((l) objD, mediaEntityArr, interfaceC7000t0), c6994qI);
                c6994qI.P(1007500473);
                if ((i12 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((458752 & i12) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zC = z10 | z11 | c6994qI.C(qVar);
                objA2 = c6994qI.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new p308oi.a() { // from class: k8.L0
                        @Override // p308oi.a
                        public final Object invoke() {
                            lVar.invoke((Set) interfaceC7000t0.getValue());
                            aVar.invoke();
                            c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA2);
                }
                p308oi.a aVar2 = (p308oi.a) objA2;
                c6994qI.Y(false);
                c6994qI.P(1007513898);
                zC2 = c6994qI.C(qVar);
                objA3 = c6994qI.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new C2528t(qVar, 1, interfaceC7000t0);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                G0.a(hVarC, aVar2, z12, (p308oi.a) objA3, fVar3, c6994qI, ((i12 >> 6) & 57344) | 6);
                fVar4 = fVar3;
            } else {
                c6994qI.I();
                fVar4 = fVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.I0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        f fVar5 = fVar4;
                        M0.c(a10, set, mediaEntityArr, qVar, lVar, aVar, fVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 1572864;
        fVar2 = fVar;
        if ((599185 & i12) == 599184) {
            if (i13 != 0) {
                fVar3 = null;
            } else {
                fVar3 = fVar2;
            }
            c6994qI.P(1007483090);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(set);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            objD = J3.C.d(1007485322, c6994qI, false);
            if (objD == c0912a) {
                objD = new f1(interfaceC7000t0, 2);
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            boolean z13 = !((Set) interfaceC7000t0.getValue()).isEmpty();
            H0.h hVarC2 = H0.i.c(1073698720, true, new c((l) objD, mediaEntityArr, interfaceC7000t0), c6994qI);
            c6994qI.P(1007500473);
            if ((i12 & 57344) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((458752 & i12) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zC = z10 | z11 | c6994qI.C(qVar);
            objA2 = c6994qI.A();
            if (zC) {
                objA2 = new p308oi.a() { // from class: k8.L0
                    @Override // p308oi.a
                    public final Object invoke() {
                        lVar.invoke((Set) interfaceC7000t0.getValue());
                        aVar.invoke();
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            } else {
                objA2 = new p308oi.a() { // from class: k8.L0
                    @Override // p308oi.a
                    public final Object invoke() {
                        lVar.invoke((Set) interfaceC7000t0.getValue());
                        aVar.invoke();
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            p308oi.a aVar3 = (p308oi.a) objA2;
            c6994qI.Y(false);
            c6994qI.P(1007513898);
            zC2 = c6994qI.C(qVar);
            objA3 = c6994qI.A();
            if (zC2) {
                objA3 = new C2528t(qVar, 1, interfaceC7000t0);
                c6994qI.t(objA3);
            } else {
                objA3 = new C2528t(qVar, 1, interfaceC7000t0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            G0.a(hVarC2, aVar3, z13, (p308oi.a) objA3, fVar3, c6994qI, ((i12 >> 6) & 57344) | 6);
            fVar4 = fVar3;
        } else {
            if (i13 != 0) {
                fVar3 = null;
            } else {
                fVar3 = fVar2;
            }
            c6994qI.P(1007483090);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(set);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            objD = J3.C.d(1007485322, c6994qI, false);
            if (objD == c0912a) {
                objD = new f1(interfaceC7000t0, 2);
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            boolean z14 = !((Set) interfaceC7000t0.getValue()).isEmpty();
            H0.h hVarC3 = H0.i.c(1073698720, true, new c((l) objD, mediaEntityArr, interfaceC7000t0), c6994qI);
            c6994qI.P(1007500473);
            if ((i12 & 57344) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((458752 & i12) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zC = z10 | z11 | c6994qI.C(qVar);
            objA2 = c6994qI.A();
            if (zC) {
                objA2 = new p308oi.a() { // from class: k8.L0
                    @Override // p308oi.a
                    public final Object invoke() {
                        lVar.invoke((Set) interfaceC7000t0.getValue());
                        aVar.invoke();
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            } else {
                objA2 = new p308oi.a() { // from class: k8.L0
                    @Override // p308oi.a
                    public final Object invoke() {
                        lVar.invoke((Set) interfaceC7000t0.getValue());
                        aVar.invoke();
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            p308oi.a aVar4 = (p308oi.a) objA2;
            c6994qI.Y(false);
            c6994qI.P(1007513898);
            zC2 = c6994qI.C(qVar);
            objA3 = c6994qI.A();
            if (zC2) {
                objA3 = new C2528t(qVar, 1, interfaceC7000t0);
                c6994qI.t(objA3);
            } else {
                objA3 = new C2528t(qVar, 1, interfaceC7000t0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            G0.a(hVarC3, aVar4, z14, (p308oi.a) objA3, fVar3, c6994qI, ((i12 >> 6) & 57344) | 6);
            fVar4 = fVar3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.I0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    f fVar5 = fVar4;
                    M0.c(a10, set, mediaEntityArr, qVar, lVar, aVar, fVar5, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final q qVar, final Set<p200j8.A> set, final MediaEntity[] mediaEntityArr, final l<? super Set<p200j8.A>, Unit> lVar, final p308oi.a<Unit> aVar, final p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1782032917);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(qVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(set) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(mediaEntityArr) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(lVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(aVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(aVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-188062037);
            boolean z10 = (i11 & 458752) == 131072;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new F7.n(aVar2, 8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C6442l.d((p308oi.a) objA, null, null, H0.i.c(-1320944945, true, new d(set, mediaEntityArr, qVar, lVar, aVar), c6994qI), c6994qI, 3072, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.J0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    M0.d(qVar, set, mediaEntityArr, lVar, aVar, aVar2, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }
}
