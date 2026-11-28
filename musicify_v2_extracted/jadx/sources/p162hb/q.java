package p162hb;

import Ba.C;
import E1.M;
import J3.A;
import K.C1565w;
import Nj.G;
import O0.h;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.T0;
import Sb.C2189f1;
import Sb.C2298v;
import Sb.E1;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import V0.a0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p183ib.c;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.composables.SongCreditsScreenKt$SongCreditsScreen$1$1", f = "SongCreditsScreen.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N8.q f59174a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(N8.q qVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59174a = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f59174a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            com.apple.android.music.metrics.c.i(this.f59174a, null);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.viewmodel.a f59175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f59176b;

        public b(com.apple.android.music.songcredits2.viewmodel.a aVar, p308oi.a<Unit> aVar2) {
            this.f59175a = aVar;
            this.f59176b = aVar2;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                l.a(((com.apple.android.music.songcredits2.viewmodel.a.c) this.f59175a).f50550a, this.f59176b, interfaceC6988n2, 0);
                M.c(C2062f1.f(O0.i.a.f14365a, 32), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f59177a;

        public c(p308oi.a<Unit> aVar) {
            this.f59177a = aVar;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                n.a(this.f59177a, interfaceC6988n2, 0);
                M.c(C2062f1.f(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p183ib.c f59178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f59179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p<ib.b.c, Integer, Unit> f59180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p<ib.b.c, Integer, Unit> f59181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f59182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f59183f;

        public d(p183ib.c cVar, ArrayList arrayList, p pVar, p pVar2, N8.d dVar, int i10) {
            this.f59178a = cVar;
            this.f59179b = arrayList;
            this.f59180c = pVar;
            this.f59181d = pVar2;
            this.f59182e = dVar;
            this.f59183f = i10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p183ib.c cVar = this.f59178a;
                j.b(cVar.f59761a, cVar.f59762b, this.f59179b, this.f59180c, this.f59181d, interfaceC6988n2, 0);
                M.c(C2062f1.f(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
                N8.d dVar = this.f59182e;
                if (dVar != null) {
                    interfaceC6988n2.P(1907311261);
                    boolean zC = interfaceC6988n2.C(cVar);
                    int i10 = this.f59183f;
                    boolean zE = zC | interfaceC6988n2.e(i10) | interfaceC6988n2.C(dVar);
                    Object objA = interfaceC6988n2.A();
                    if (zE || objA == InterfaceC6988n.a.f86081a) {
                        objA = new r(cVar, i10, dVar, null);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    V.g(cVar.f59761a, (p) objA, interfaceC6988n2);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f59184a;

        public e(p308oi.a<Unit> aVar) {
            this.f59184a = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.a(null, this.f59184a, null, null, interfaceC6988n2, 24576, 13);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
    }

    public static final void a(final com.apple.android.music.songcredits2.viewmodel.a uiState, final p308oi.a<Unit> onLyricsClicked, final p<? super ib.b.c, ? super Integer, Unit> onCreditArtistClicked, final p<? super ib.b.c, ? super Integer, Unit> onCreditArtistLongClicked, final p308oi.a<Unit> onPlayButtonClicked, final p308oi.a<Unit> onClickOptionOverflow, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(uiState, "uiState");
        l.g(onLyricsClicked, "onLyricsClicked");
        l.g(onCreditArtistClicked, "onCreditArtistClicked");
        l.g(onCreditArtistLongClicked, "onCreditArtistLongClicked");
        l.g(onPlayButtonClicked, "onPlayButtonClicked");
        l.g(onClickOptionOverflow, "onClickOptionOverflow");
        C6994q c6994qI = interfaceC6988n.i(1417928854);
        int i11 = i10 | (c6994qI.O(uiState) ? 4 : 2) | (c6994qI.C(onLyricsClicked) ? 32 : 16) | (c6994qI.C(onCreditArtistClicked) ? 256 : 128) | (c6994qI.C(onCreditArtistLongClicked) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onPlayButtonClicked) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onClickOptionOverflow) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            N8.q qVar = (N8.q) c6994qI.y(n.f17014i);
            final N8.d f26924a = qVar.getF26924a();
            Unit unit = Unit.f62964a;
            c6994qI.P(769987793);
            boolean zC = c6994qI.C(qVar);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new a(qVar, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(unit, (p) objA, c6994qI);
            c6994qI.P(769990354);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                Method enclosingMethod = f.class.getEnclosingMethod();
                objA2 = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            if (uiState instanceof com.apple.android.music.songcredits2.viewmodel.a.b) {
                c6994qI.P(-1899975359);
                E1.a(null, c6994qI, 0, 1);
                c6994qI.Y(false);
            } else if (uiState instanceof com.apple.android.music.songcredits2.viewmodel.a.C0611a) {
                c6994qI.P(-1899886482);
                C2189f1.d(((com.apple.android.music.songcredits2.viewmodel.a.C0611a) uiState).f50548a, null, c6994qI, 0, 2);
                c6994qI.Y(false);
            } else {
                if (!(uiState instanceof com.apple.android.music.songcredits2.viewmodel.a.c)) {
                    throw A.a(769996228, c6994qI, false);
                }
                c6994qI.P(-1899645085);
                O0.i.a aVar = O0.i.a.f14365a;
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC = h.c(aVar, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                L lA = O.a(0, c6994qI, 3);
                C5525w c5525wM = Gj.f.m(c6994qI);
                O0.i iVarB = ExtensionsKt.b(C1565w.b(Gj.f.k(aVar, c5525wM, 0.0f, 6), p411u1.a.a(c6994qI, R.color.credits_page_background_color), a0.f23213a), "song_credits_lazy_column", c6994qI);
                C2298v.f20504a.getClass();
                T0 t0E = C2298v.e(false, 0.0f, c6994qI, BR.showDescription, 3);
                p506z0.E1 e10 = n.f17008c;
                T0 t0E2 = ExtensionsKt.e(t0E, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, c6994qI, 10);
                c6994qI.P(-577850390);
                boolean zC2 = ((57344 & i11) == 16384) | ((i11 & 14) == 4) | ((i11 & 112) == 32) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048) | c6994qI.C(f26924a);
                Object objA3 = c6994qI.A();
                if (zC2 || objA3 == c0912a) {
                    p308oi.l lVar = new p308oi.l() { // from class: hb.o
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            U.E LazyColumn = (U.E) obj;
                            l.g(LazyColumn, "$this$LazyColumn");
                            a aVar3 = onPlayButtonClicked;
                            com.apple.android.music.songcredits2.viewmodel.a aVar4 = uiState;
                            U.E.f(LazyColumn, null, new H0.h(985681243, new q.b(aVar4, aVar3), true), 3);
                            com.apple.android.music.songcredits2.viewmodel.a.c cVar = (com.apple.android.music.songcredits2.viewmodel.a.c) aVar4;
                            if (cVar.f50551b) {
                                U.E.f(LazyColumn, null, new H0.h(-940526368, new q.c(onLyricsClicked), true), 3);
                            }
                            int i12 = 0;
                            for (Object obj2 : cVar.f50552c) {
                                int i13 = i12 + 1;
                                if (i12 < 0) {
                                    p042bi.o.z();
                                    throw null;
                                }
                                c cVar2 = (c) obj2;
                                ArrayList arrayList = cVar2.f59763c;
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    U.E.f(LazyColumn, null, new H0.h(-2101992611, new q.d(cVar2, arrayList, onCreditArtistClicked, onCreditArtistLongClicked, f26924a, i12), true), 3);
                                }
                                i12 = i13;
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar);
                    objA3 = lVar;
                }
                c6994qI.Y(r20);
                C2403c.a(iVarB, lA, t0E2, null, null, null, false, null, (p308oi.l) objA3, c6994qI, 0, 504);
                c6994qI = c6994qI;
                F.a(n.f17007b.b(c5525wM), H0.i.c(-573007024, true, new e(onClickOptionOverflow), c6994qI), c6994qI, 56);
                c6994qI.Y(true);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(onLyricsClicked, onCreditArtistClicked, onCreditArtistLongClicked, onPlayButtonClicked, onClickOptionOverflow, i10) { // from class: hb.p

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f59169b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.p f59170c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.p f59171d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f59172e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ a f59173f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar3 = this.f59172e;
                    a aVar4 = this.f59173f;
                    q.a(this.f59168a, this.f59169b, this.f59170c, this.f59171d, aVar3, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
