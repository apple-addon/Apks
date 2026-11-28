package p221k8;

import D1.c;
import K.i1;
import K.p1;
import Nj.G;
import Nj.K;
import O0.h;
import O1.q;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import Sb.B3;
import com.apple.android.music.R;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p025b1.d;
import p042bi.o;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p200j8.C;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: k8.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5211n1 {

    /* JADX INFO: renamed from: k8.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationRecentSectionKt$ConcertHubLocationRecentSection$1$1", f = "ConcertHubLocationRecentSection.kt", l = {30}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p1 f62459b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p1 p1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62459b = p1Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62459b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62458a;
            if (i10 == 0) {
                r.b(obj);
                this.f62458a = 1;
                p1 p1Var = this.f62459b;
                if (c.w(p1Var, 0 - p1Var.f9759a.p(), this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p1 f62460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B3<C> f62461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<C, Unit> f62462c;

        /* JADX WARN: Multi-variable type inference failed */
        public b(p1 p1Var, B3<C> b10, l<? super C, Unit> lVar) {
            this.f62460a = p1Var;
            this.f62461b = b10;
            this.f62462c = lVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarC = i1.c(O0.i.a.f14365a, this.f62460a, true, true);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC2 = h.c(iVarC, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(-1792847102);
                B3<C> b10 = this.f62461b;
                int i10 = 0;
                for (C c10 : b10.f19361a) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        o.z();
                        throw null;
                    }
                    C c11 = c10;
                    int i12 = i10;
                    d dVarA = p371s0.c.a();
                    interfaceC6988n2.P(-1776182012);
                    l<C, Unit> lVar = this.f62462c;
                    boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(c11);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        objA = new C5198j0(lVar, 1, c11);
                        interfaceC6988n2.t(objA);
                    }
                    p308oi.a aVar2 = (p308oi.a) objA;
                    interfaceC6988n2.J();
                    List list = b10.f19361a;
                    C5220q1.a(c11, dVarA, aVar2, i12 < list.size() - 1, list.size() == 1, false, interfaceC6988n2, 0, 32);
                    i10 = i11;
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    public static final void a(final B3<C> recentLocationsState, final l<? super C, Unit> onUpdateSelection, p308oi.a<Unit> clearRecentLocations, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        p308oi.a<Unit> aVar;
        S0 s0A0;
        kotlin.jvm.internal.l.g(recentLocationsState, "recentLocationsState");
        kotlin.jvm.internal.l.g(onUpdateSelection, "onUpdateSelection");
        kotlin.jvm.internal.l.g(clearRecentLocations, "clearRecentLocations");
        C6994q c6994qI = interfaceC6988n.i(-777658406);
        int i11 = (c6994qI.O(recentLocationsState) ? 4 : 2) | i10 | (c6994qI.C(onUpdateSelection) ? 32 : 16) | (c6994qI.C(clearRecentLocations) ? 256 : 128) | (c6994qI.d(f10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) != 1170 || !c6994qI.j()) {
            if (!recentLocationsState.f19361a.isEmpty()) {
                p1 p1VarB = i1.b(c6994qI);
                Object objD0 = v.d0(recentLocationsState);
                c6994qI.P(-2088716331);
                boolean zO = c6994qI.O(p1VarB);
                Object objA = c6994qI.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new a(p1VarB, null);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                V.g(objD0, (p) objA, c6994qI);
                aVar = clearRecentLocations;
                C5243y1.a(q.s(c6994qI, R.string.recent_locations), aVar, C2062f1.h(O0.i.a.f14365a, 0.0f, f10, 1), H0.i.c(230238248, true, new b(p1VarB, recentLocationsState, onUpdateSelection), c6994qI), p003a0.h.a(C5214o1.f62470a), c6994qI, ((i11 >> 3) & 112) | 3072, 0);
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                final p308oi.a<Unit> aVar2 = aVar;
                s0A0.f85921d = new p(onUpdateSelection, aVar2, f10, i10) { // from class: k8.m1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ l f62444b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ a f62445c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ float f62446d;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1);
                        a aVar3 = this.f62445c;
                        float f11 = this.f62446d;
                        C5211n1.a(this.f62443a, this.f62444b, aVar3, f11, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        aVar = clearRecentLocations;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final p308oi.a aVar3 = aVar;
            s0A0.f85921d = new p(onUpdateSelection, aVar3, f10, i10) { // from class: k8.m1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f62444b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f62445c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f62446d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    a aVar4 = this.f62445c;
                    float f11 = this.f62446d;
                    C5211n1.a(this.f62443a, this.f62444b, aVar4, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
