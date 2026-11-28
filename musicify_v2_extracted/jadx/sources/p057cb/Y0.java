package p057cb;

import Ba.C;
import E1.M;
import Gj.A;
import Gj.B;
import H0.h;
import I.W;
import J3.C1366x;
import K.C1565w;
import K.E;
import K.U;
import N5.T;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.m0;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.T0;
import Sb.C2298v;
import Sb.C2307w1;
import Sb.EnumC2295u3;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import V.C2517h;
import V.InterfaceC2511b;
import V.InterfaceC2530v;
import V.Z;
import V.c0;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.a0;
import X.C2676c;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.viewmodel.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p079db.g;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p446w0.C1;
import p446w0.C6522w3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.P0;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.screens.SocialRoomScreenKt$LoadMoreEffect$1$1", f = "SocialRoomScreen.kt", l = {BR.isAvailable}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Integer> f36842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f36843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f36844d;

        /* JADX INFO: renamed from: cb.Y0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0448a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f36845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.a<Unit> f36846b;

            public C0448a(int i10, p308oi.a<Unit> aVar) {
                this.f36845a = i10;
                this.f36846b = aVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                if (((Number) obj).intValue() >= this.f36845a - 6) {
                    this.f36846b.invoke();
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p308oi.a<Integer> aVar, int i10, p308oi.a<Unit> aVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36842b = aVar;
            this.f36843c = i10;
            this.f36844d = aVar2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f36842b, this.f36843c, this.f36844d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f36841a;
            if (i10 == 0) {
                r.b(obj);
                m0 m0VarL = C4.f.l(this.f36842b);
                C0448a c0448a = new C0448a(this.f36843c, this.f36844d);
                this.f36841a = 1;
                if (m0VarL.collect(c0448a, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36847a;

        public b(String str) {
            this.f36847a = str;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.d(this.f36847a, 0, interfaceC6988n2, BR.showDescription, 2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<String, Unit> f36848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.g f36849b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(p308oi.l<? super String, Unit> lVar, p079db.g gVar) {
            this.f36848a = lVar;
            this.f36849b = gVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f36848a.invoke(this.f36849b.f56715a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p<Integer, List<? extends MediaEntity>, Unit> f36850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f36851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.c f36852c;

        /* JADX WARN: Multi-variable type inference failed */
        public d(p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar, int i10, com.apple.android.music.social.viewmodel.c cVar) {
            this.f36850a = pVar;
            this.f36851b = i10;
            this.f36852c = cVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f36850a.invoke(Integer.valueOf(this.f36851b), ((com.apple.android.music.social.viewmodel.c.e) this.f36852c).f50519b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p079db.g, Unit> f36853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.g f36854b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(p308oi.l<? super p079db.g, Unit> lVar, p079db.g gVar) {
            this.f36853a = lVar;
            this.f36854b = gVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f36853a.invoke(this.f36854b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36855a;

        public f(String str) {
            this.f36855a = str;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.d(this.f36855a, 0, interfaceC6988n2, BR.showDescription, 2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.r<InterfaceC2530v, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.c f36856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f36857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p<Integer, List<? extends MediaEntity>, Unit> f36858c;

        /* JADX WARN: Multi-variable type inference failed */
        public g(com.apple.android.music.social.viewmodel.c cVar, q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar) {
            this.f36856a = cVar;
            this.f36857b = qVar;
            this.f36858c = pVar;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2530v interfaceC2530v, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            InterfaceC2530v items = interfaceC2530v;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            kotlin.jvm.internal.l.g(items, "$this$items");
            if ((iIntValue2 & 48) == 0) {
                iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                ((Zb.g) interfaceC6988n2.y(n.f17013h)).a(O0.i.a.f14365a, iIntValue, ((com.apple.android.music.social.viewmodel.c.a) this.f36856a).f50514a, W8.d.Stacked, false, null, this.f36857b, this.f36858c, false, interfaceC6988n2, (iIntValue2 & 112) | 100887558);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f36859a;

        public h(p308oi.a<Unit> aVar) {
            this.f36859a = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.a(null, null, null, this.f36859a, interfaceC6988n2, 24576, 7);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W0 f36860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f36861b;

        public i(W0 w10, List list) {
            this.f36860a = w10;
            this.f36861b = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f36860a.invoke(Integer.valueOf(iIntValue), this.f36861b.get(iIntValue));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f36862a;

        public j(List list) {
            this.f36862a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f36862a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f36863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.c f36864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f36865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p f36866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f36867e;

        public k(List list, com.apple.android.music.social.viewmodel.c cVar, p308oi.l lVar, p pVar, p308oi.l lVar2) {
            this.f36863a = list;
            this.f36864b = cVar;
            this.f36865c = lVar;
            this.f36866d = pVar;
            this.f36867e = lVar2;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            boolean z10 = true;
            if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
                p079db.g gVar = (p079db.g) this.f36863a.get(iIntValue);
                interfaceC6988n2.P(-27546739);
                com.apple.android.music.social.viewmodel.c cVar = this.f36864b;
                boolean z11 = iIntValue < o.s(((com.apple.android.music.social.viewmodel.c.e) cVar).f50518a);
                interfaceC6988n2.P(-1524904053);
                p308oi.l lVar = this.f36865c;
                boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(gVar);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = new c(lVar, gVar);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar = (p308oi.a) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1524901731);
                p pVar = this.f36866d;
                boolean zO2 = interfaceC6988n2.O(pVar);
                if ((((i10 & 112) ^ 48) <= 32 || !interfaceC6988n2.e(iIntValue)) && (i10 & 48) != 32) {
                    z10 = false;
                }
                boolean zO3 = zO2 | z10 | interfaceC6988n2.O(cVar);
                Object objA2 = interfaceC6988n2.A();
                if (zO3 || objA2 == c0912a) {
                    objA2 = new d(pVar, iIntValue, cVar);
                    interfaceC6988n2.t(objA2);
                }
                p308oi.a aVar2 = (p308oi.a) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1524898775);
                p308oi.l lVar2 = this.f36867e;
                boolean zO4 = interfaceC6988n2.O(lVar2) | interfaceC6988n2.O(gVar);
                Object objA3 = interfaceC6988n2.A();
                if (zO4 || objA3 == c0912a) {
                    objA3 = new e(lVar2, gVar);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                Y0.d(gVar, z11, aVar, aVar2, (p308oi.a) objA3, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36868a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f36868a = iArr;
        }
    }

    public static final void a(final SocialProfileStatus socialProfileStatus, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String strC;
        EnumC2295u3 enumC2295u3;
        Pair pair;
        O0.i iVarB;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1725387272);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(socialProfileStatus) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            E1 e10 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e10)).f35652i;
            int[] iArr = l.f36868a;
            int i12 = iArr[socialProfileStatus.ordinal()];
            if (i12 != 1) {
                strC = i12 != 2 ? W.c(c6994qI, -1977278351, R.string.social_profile_state_not_following, c6994qI, false) : W.c(c6994qI, -1977280876, R.string.social_profile_state_follow_requested, c6994qI, false);
            } else {
                strC = W.c(c6994qI, -1977284467, R.string.social_profile_state_following, c6994qI, false);
            }
            int i13 = iArr[socialProfileStatus.ordinal()];
            if (i13 != 1) {
                enumC2295u3 = i13 != 2 ? EnumC2295u3.Filled : EnumC2295u3.OutlinedSecondary;
            } else {
                enumC2295u3 = EnumC2295u3.OutlinedKey;
            }
            c6994qI.P(-1977266056);
            if (enumC2295u3 == EnumC2295u3.Filled) {
                pair = new Pair(new C2558y(C2558y.f23307e), null);
            } else if (enumC2295u3 == EnumC2295u3.OutlinedKey) {
                pair = new Pair(new C2558y(j10), new C2558y(j10));
            } else {
                if (enumC2295u3 != EnumC2295u3.OutlinedSecondary) {
                    throw new p020ai.n();
                }
                pair = new Pair(new C2558y(((p036bc.a) c6994qI.y(e10)).f35614A), new C2558y(((p036bc.a) c6994qI.y(e10)).f35614A));
            }
            c6994qI.Y(false);
            long j11 = ((C2558y) pair.component1()).f23313a;
            C2558y c2558y = (C2558y) pair.component2();
            O0.i.a aVar2 = O0.i.a.f14365a;
            float f10 = B.f36668i;
            O0.i iVarF = Kf.f.f(aVar2, p003a0.h.a(f10));
            if (c2558y != null) {
                iVarB = E.a(B.f36669j, c2558y.f23313a, aVar2, p003a0.h.a(f10));
            } else {
                iVarB = C1565w.b(aVar2, j10, a0.f23213a);
            }
            O0.i iVarG = O0.g(U.c(iVarF.d1(iVarB), false, null, null, aVar, 15), B.f36670k, B.l);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            S5.b(strC, null, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35719x.d(c6994qI), c6994qI, 0, 24576, 114682);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.R0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Y0.a(socialProfileStatus, aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final int i10, final p308oi.a<Integer> aVar, final p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(129195190);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(aVar2) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Integer numValueOf = Integer.valueOf(i10);
            c6994qI.P(1189572847);
            boolean z10 = ((i12 & 14) == 4) | ((i12 & 112) == 32) | ((i12 & 896) == 256);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new a(aVar, i10, aVar2, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(numValueOf, (p) objA, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.V0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    Y0.b(i10, aVar, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(String str, String str2, InterfaceC6988n interfaceC6988n, int i10) {
        String strValueOf;
        C6994q c6994qI = interfaceC6988n.i(-1432993196);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarN = C2062f1.n(aVar, B.f36663d);
            p003a0.g gVar = p003a0.h.f28635a;
            O0.i iVarA = C1565w.a(Kf.f.f(iVarN, gVar), AbstractC2555v.a.g(o.t(new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_end)), new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14), null, 6);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            if (str2 != null) {
                c6994qI.P(-399138979);
                Y5.r.b(str2, null, Kf.f.f(C2062f1.d(aVar, 1.0f), gVar), InterfaceC5453k.a.f64979a, null, c6994qI, ((i11 >> 3) & 14) | 1572912, 4024);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-398851857);
                List listA0 = A.a0(A.k0(str).toString(), new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() >= 2) {
                    char upperCase = Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)));
                    char upperCase2 = Character.toUpperCase(B.n0((CharSequence) arrayList.get(1)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upperCase);
                    sb2.append(upperCase2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = arrayList.size() == 1 ? String.valueOf(Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)))) : "";
                }
                S5.b(strValueOf, null, C2558y.f23307e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35706i.d(c6994qI), c6994qI, BR.showDescription, 0, 131066);
                c6994qI.Y(false);
            }
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N.e(i10, 1, str, str2);
        }
    }

    public static final void d(final p079db.g gVar, final boolean z10, final p308oi.a<Unit> aVar, final p308oi.a<Unit> aVar2, final p308oi.a<Unit> aVar3, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1722501069);
        int i11 = i10 | (c6994qI.O(gVar) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(aVar) ? 256 : 128) | (c6994qI.C(aVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(aVar3) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p069d1.a aVar4 = (p069d1.a) c6994qI.y(C5675o0.l);
            O0.i.a aVar5 = O0.i.a.f14365a;
            C2057e.l lVar = C2057e.f18733c;
            O0.e.a aVar6 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar6, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar5, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar7 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i iVarE = C2062f1.e(aVar5, 1.0f);
            c6994qI.P(-1907216485);
            boolean zC = c6994qI.C(aVar4) | ((i11 & 7168) == 2048);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new N0.g(aVar4, 1, aVar2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarE2 = U.e(iVarE, (p308oi.a) objA, aVar);
            float f10 = B.f36660a;
            O0.i iVarG = O0.g(iVarE2, f10, B.f36662c);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarG, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            c(gVar.f56716b, gVar.f56718d, c6994qI, 0);
            float f11 = B.f36664e;
            M.c(C2062f1.s(aVar5, f11), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA2 = C2099x.a(lVar, aVar6, c6994qI, 0);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            E1 e10 = n.f17010e;
            X xD = ((p036bc.g) c6994qI.y(e10)).f35710n.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(gVar.f56716b, null, ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, xD, c6994qI, 0, 24960, 110586);
            c6994qI = c6994qI;
            c6994qI.P(836920709);
            String str = gVar.f56717c;
            if (str != null && str.length() != 0) {
                S5.b("@".concat(str), null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 0, 24960, 110586);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            c6994qI.P(-1911913049);
            SocialProfileStatus socialProfileStatus = gVar.f56720f;
            if (socialProfileStatus != null && socialProfileStatus != SocialProfileStatus.PROFILE_SELF) {
                M.c(C2062f1.s(aVar5, B.f36665f), c6994qI);
                a(socialProfileStatus, aVar3, c6994qI, (i11 >> 9) & 112);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            c6994qI.P(-1907161826);
            if (z10) {
                C1.a(O0.j(aVar5, f10 + B.f36663d + f11, 0.0f, 0.0f, 0.0f, 14), 0.0f, ((p036bc.a) c6994qI.y(e11)).f35620G, c6994qI, 6, 2);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, aVar, aVar2, aVar3, i10) { // from class: cb.X0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f36835b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f36836c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f36837d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f36838e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    a aVar8 = this.f36837d;
                    a aVar9 = this.f36838e;
                    Y0.d(this.f36834a, this.f36835b, this.f36836c, aVar8, aVar9, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(String title, final com.apple.android.music.social.viewmodel.c uiState, p308oi.a<Unit> aVar, final p308oi.l<? super String, Unit> onPersonClick, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onPersonLongClick, final p308oi.l<? super p079db.g, Unit> onFollowToggle, q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onContentClick, p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar, final p308oi.a<Unit> onLoadMore, InterfaceC6988n interfaceC6988n, final int i10) {
        final String str;
        final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar;
        p308oi.a<Unit> onBack = aVar;
        final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onContentLongClick = pVar;
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(uiState, "uiState");
        kotlin.jvm.internal.l.g(onBack, "onBack");
        kotlin.jvm.internal.l.g(onPersonClick, "onPersonClick");
        kotlin.jvm.internal.l.g(onPersonLongClick, "onPersonLongClick");
        kotlin.jvm.internal.l.g(onFollowToggle, "onFollowToggle");
        kotlin.jvm.internal.l.g(onContentClick, "onContentClick");
        kotlin.jvm.internal.l.g(onContentLongClick, "onContentLongClick");
        kotlin.jvm.internal.l.g(onLoadMore, "onLoadMore");
        C6994q c6994qI = interfaceC6988n.i(-1803532590);
        int i11 = i10 | (c6994qI.O(title) ? 4 : 2) | (c6994qI.O(uiState) ? 32 : 16) | (c6994qI.C(onBack) ? 256 : 128) | (c6994qI.C(onPersonClick) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onPersonLongClick) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onFollowToggle) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onContentClick) ? 1048576 : 524288) | (c6994qI.C(onContentLongClick) ? 8388608 : 4194304) | (c6994qI.C(onLoadMore) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            str = title;
            qVar = onContentClick;
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarB = C1565w.b(C2062f1.d(aVar2, 1.0f), p411u1.a.a(c6994qI, R.color.background_color), a0.f23213a);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            C2298v.f20504a.getClass();
            T0 t0G = C2298v.g(false, c6994qI, 54, 0);
            T0 t0D = C2298v.d(0.0f, c6994qI, 48, 1);
            C5525w c5525wM = Gj.f.m(c6994qI);
            if (uiState instanceof com.apple.android.music.social.viewmodel.c.d) {
                c6994qI.P(-1172226443);
                O0.i iVarD = C2062f1.d(aVar2, 1.0f);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarD, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC2, dVar, c6994qI);
                C6522w3.a(null, ((p036bc.a) c6994qI.y(n.f17009d)).f35623J, 0.0f, 0L, 0, 0.0f, c6994qI, 0, 61);
                c6994qI.Y(true);
                c6994qI.Y(false);
                qVar = onContentClick;
                onContentLongClick = pVar;
                str = title;
            } else {
                boolean z10 = uiState instanceof com.apple.android.music.social.viewmodel.c.e;
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                float f10 = t0G.f18671c;
                float f11 = t0D.f18673e;
                if (z10) {
                    c6994qI.P(-1171929556);
                    L lA = O.a(0, c6994qI, 3);
                    int size = ((com.apple.android.music.social.viewmodel.c.e) uiState).f50518a.size();
                    c6994qI.P(1347673728);
                    boolean zO = c6994qI.O(lA);
                    Object objA = c6994qI.A();
                    if (zO || objA == c0912a) {
                        objA = new T(lA, 3);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    b(size, (p308oi.a) objA, onLoadMore, c6994qI, (i11 >> 18) & 896);
                    O0.i iVarK = Gj.f.k(C2062f1.d(aVar2, 1.0f), c5525wM, 0.0f, 6);
                    T0 t0B = O0.b(0.0f, f10, 0.0f, f11 + B.f36661b, 5);
                    c6994qI.P(1347690611);
                    boolean z11 = ((i11 & 14) == 4) | ((i11 & 112) == 32) | ((i11 & 7168) == 2048) | ((57344 & i11) == 16384) | ((458752 & i11) == 131072);
                    Object objA2 = c6994qI.A();
                    if (z11 || objA2 == c0912a) {
                        str = title;
                        p308oi.l lVar = new p308oi.l() { // from class: cb.S0
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                U.E LazyColumn = (U.E) obj;
                                l.g(LazyColumn, "$this$LazyColumn");
                                U.E.f(LazyColumn, "room_title", new h(-778751402, new Y0.b(str), true), 2);
                                c cVar2 = uiState;
                                List<g> list = ((c.e) cVar2).f50518a;
                                W0 w10 = new W0();
                                LazyColumn.b(list.size(), new Y0.i(w10, list), new Y0.j(list), new h(2039820996, new Y0.k(list, cVar2, onPersonClick, onPersonLongClick, onFollowToggle), true));
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(lVar);
                        objA2 = lVar;
                    } else {
                        str = title;
                    }
                    c6994qI.Y(false);
                    C2403c.a(iVarK, lA, t0B, null, null, null, false, null, (p308oi.l) objA2, c6994qI, 0, 504);
                    c6994qI.Y(false);
                    qVar = onContentClick;
                    onContentLongClick = pVar;
                } else {
                    str = title;
                    if (uiState instanceof com.apple.android.music.social.viewmodel.c.a) {
                        c6994qI.P(-1170526403);
                        Z zA = c0.a(c6994qI);
                        int size2 = ((com.apple.android.music.social.viewmodel.c.a) uiState).f50514a.size();
                        c6994qI.P(1347718400);
                        boolean zO2 = c6994qI.O(zA);
                        Object objA3 = c6994qI.A();
                        if (zO2 || objA3 == c0912a) {
                            objA3 = new C2307w1(zA, 2);
                            c6994qI.t(objA3);
                        }
                        c6994qI.Y(false);
                        b(size2, (p308oi.a) objA3, onLoadMore, c6994qI, (i11 >> 18) & 896);
                        InterfaceC2511b.a aVar4 = new InterfaceC2511b.a(((Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c)).getInteger(R.integer.grid_b_column_count));
                        O0.i iVarK2 = Gj.f.k(C2062f1.d(aVar2, 1.0f), c5525wM, 0.0f, 6);
                        float f12 = B.f36666g;
                        T0 t9 = new T0(f12, f10, f12, f11 + f12);
                        C2057e.k kVar = C2057e.f18731a;
                        float f13 = B.f36667h;
                        C2057e.j jVarG = C2057e.g(f13);
                        C2057e.j jVarG2 = C2057e.g(f13);
                        c6994qI.P(1347749793);
                        boolean z12 = ((i11 & 14) == 4) | ((i11 & 112) == 32) | ((i11 & 3670016) == 1048576) | ((i11 & 29360128) == 8388608);
                        Object objA4 = c6994qI.A();
                        if (z12 || objA4 == c0912a) {
                            qVar = onContentClick;
                            onContentLongClick = pVar;
                            objA4 = new p308oi.l() { // from class: cb.T0
                                @Override // p308oi.l
                                public final Object invoke(Object obj) {
                                    V.M LazyVerticalGrid = (V.M) obj;
                                    l.g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                                    V.M.c(LazyVerticalGrid, "room_title", new C2676c(1), new h(1608030976, new Y0.f(str), true), 4);
                                    c cVar2 = uiState;
                                    LazyVerticalGrid.h(((c.a) cVar2).f50514a.size(), null, null, V.L.f23042a, new h(-23693785, new Y0.g(cVar2, qVar, onContentLongClick), true));
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA4);
                        } else {
                            qVar = onContentClick;
                            onContentLongClick = pVar;
                        }
                        c6994qI.Y(false);
                        C2517h.a(aVar4, iVarK2, zA, t9, jVarG2, jVarG, null, false, null, (p308oi.l) objA4, c6994qI, 1769472, 912);
                        c6994qI.Y(false);
                    } else {
                        qVar = onContentClick;
                        onContentLongClick = pVar;
                        if (!(uiState instanceof com.apple.android.music.social.viewmodel.c.b) && !(uiState instanceof com.apple.android.music.social.viewmodel.c.C0610c)) {
                            throw J3.A.a(1347661280, c6994qI, false);
                        }
                        c6994qI.P(-1168516022);
                        C2076l.a(C2062f1.d(aVar2, 1.0f), c6994qI, 6);
                        c6994qI.Y(false);
                    }
                }
            }
            P0 p0B = n.f17007b.b(c5525wM);
            onBack = aVar;
            F.a(p0B, H0.i.c(1514491724, true, new h(onBack), c6994qI), c6994qI, 56);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar2 = qVar;
            final String str2 = str;
            final p308oi.a<Unit> aVar5 = onBack;
            s0A0.f85921d = new p(str2, uiState, aVar5, onPersonClick, onPersonLongClick, onFollowToggle, qVar2, onContentLongClick, onLoadMore, i10) { // from class: cb.U0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36810a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f36811b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f36812c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f36813d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p f36814e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f36815f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ q f36816g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p f36817h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ a f36818j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p pVar2 = this.f36817h;
                    a aVar6 = this.f36818j;
                    Y0.e(this.f36810a, this.f36811b, this.f36812c, this.f36813d, this.f36814e, this.f36815f, this.f36816g, pVar2, aVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
