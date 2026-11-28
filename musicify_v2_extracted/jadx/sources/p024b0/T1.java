package p024b0;

import Ba.C0974q;
import C4.f;
import F.H;
import J3.C1344j;
import K.C1558s0;
import K.U;
import M0.q;
import Nj.B;
import Nj.G;
import O.z1;
import Q.k;
import Qj.o0;
import S.C2076l;
import V.C2534z;
import V0.L;
import W.s0;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p173i1.InterfaceC5062t;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.g1;
import p447w1.v;
import p506z0.A0;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.Q;
import p506z0.S0;
import p506z0.V;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.C7030s;
import p507z1.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C7015c f34377b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f34376a = f.h(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q<l<C3009h1, Unit>> f34378c = new q<>();

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1", f = "TextLinkScope.kt", l = {BR.isPreviewPlaying}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W0 f34380b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(W0 w10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34380b = w10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34380b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f34379a;
            if (i10 == 0) {
                r.b(obj);
                this.f34379a = 1;
                W0 w10 = this.f34380b;
                w10.getClass();
                H h3 = new H((Object) null);
                o0 o0VarC = w10.f34425a.c();
                V0 v9 = new V0(h3, w10);
                o0VarC.getClass();
                Object objL = o0.l(o0VarC, v9, this);
                if (objL != obj2) {
                    objL = Unit.f62964a;
                }
                if (objL == obj2) {
                    return obj2;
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
    public static final class b implements Q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l f34382b;

        public b(l lVar) {
            this.f34382b = lVar;
        }

        @Override // p506z0.Q
        public final void dispose() {
            T1.this.f34378c.remove(this.f34382b);
        }
    }

    public T1(C7015c c7015c) {
        this.f34377b = c7015c.a(new B(3));
    }

    public static C7015c.d c(C7015c.d dVar, p507z1.Q q2) {
        C7030s c7030s = q2.f86314b;
        int iC = c7030s.c(c7030s.f86402f - 1, false);
        if (dVar.f86358b < iC) {
            return C7015c.d.a(dVar, null, 0, Math.min(dVar.f86359c, iC), 11);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1154651354);
        char c10 = 2;
        int i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            g1 g1Var = (g1) c6994qI.y(C5675o0.f67975r);
            C7015c c7015c = this.f34377b;
            List listB = c7015c.b(c7015c.f86347b.length());
            int size = listB.size();
            int i12 = 0;
            while (i12 < size) {
                C7015c.d dVar = (C7015c.d) listB.get(i12);
                if (dVar.f86358b != dVar.f86359c) {
                    c6994qI.P(725478935);
                    Object objA = c6994qI.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = C1344j.c(c6994qI);
                    }
                    k kVar = (k) objA;
                    O0.i iVarA = L.a(O0.i.a.f14365a, new C2534z(this, 1, dVar));
                    Object objA2 = c6994qI.A();
                    if (objA2 == c0912a) {
                        objA2 = new C0974q(2);
                        c6994qI.t(objA2);
                    }
                    O0.i iVarA2 = C1558s0.a(v.b(iVarA, false, (l) objA2).d1(new Y1(new S1(this, dVar))), kVar);
                    InterfaceC5062t.f59526a.getClass();
                    O0.i iVarH = Qd.b.h(iVarA2, p173i1.v.f59530c);
                    boolean zC = c6994qI.C(this) | c6994qI.O(dVar) | c6994qI.C(g1Var);
                    Object objA3 = c6994qI.A();
                    if (zC || objA3 == c0912a) {
                        objA3 = new P1(this, dVar, g1Var, 0);
                        c6994qI.t(objA3);
                    }
                    C2076l.a(U.d(iVarH, kVar, null, false, null, (p308oi.a) objA3, 508), c6994qI, 0);
                    AbstractC7027o abstractC7027o = (AbstractC7027o) dVar.f86357a;
                    S sB = abstractC7027o.b();
                    if (sB == null || (sB.f86319a == null && sB.f86320b == null && sB.f86321c == null && sB.f86322d == null)) {
                        c6994qI.P(716130110);
                    } else {
                        c6994qI.P(726303039);
                        Object objA4 = c6994qI.A();
                        if (objA4 == c0912a) {
                            objA4 = new W0(kVar);
                            c6994qI.t(objA4);
                        }
                        W0 w10 = (W0) objA4;
                        Unit unit = Unit.f62964a;
                        Object objA5 = c6994qI.A();
                        if (objA5 == c0912a) {
                            objA5 = new a(w10, null);
                            c6994qI.t(objA5);
                        }
                        V.g(unit, (p) objA5, c6994qI);
                        Boolean boolValueOf = Boolean.valueOf((w10.f34426b.p() & 2) != 0);
                        A0 a10 = w10.f34426b;
                        Boolean boolValueOf2 = Boolean.valueOf((a10.p() & 1) != 0);
                        Boolean boolValueOf3 = Boolean.valueOf((a10.p() & 4) != 0);
                        S sB2 = abstractC7027o.b();
                        p507z1.L l = sB2 != null ? sB2.f86319a : null;
                        S sB3 = abstractC7027o.b();
                        p507z1.L l10 = sB3 != null ? sB3.f86320b : null;
                        S sB4 = abstractC7027o.b();
                        p507z1.L l11 = sB4 != null ? sB4.f86321c : null;
                        S sB5 = abstractC7027o.b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, l, l10, l11, sB5 != null ? sB5.f86322d : null};
                        boolean zC2 = c6994qI.C(this) | c6994qI.O(dVar);
                        Object objA6 = c6994qI.A();
                        if (zC2 || objA6 == c0912a) {
                            objA6 = new Q1(this, dVar, w10, 0);
                            c6994qI.t(objA6);
                        }
                        b(objArr, (l) objA6, c6994qI, (i11 << 6) & 896);
                    }
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(716130110);
                }
                c6994qI.Y(false);
                i12++;
                c10 = c10;
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new R1(i10, 0, this);
        }
    }

    public final void b(Object[] objArr, l<? super C3009h1, Unit> lVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2083052099);
        int i11 = (i10 & 48) == 0 ? (c6994qI.C(lVar) ? 32 : 16) | i10 : i10;
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(this) ? 256 : 128;
        }
        c6994qI.F(-358306546, Integer.valueOf(objArr.length));
        int i12 = i11 | (c6994qI.e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i12 |= c6994qI.C(obj) ? 4 : 0;
        }
        c6994qI.Y(false);
        if ((i12 & 14) == 0) {
            i12 |= 2;
        }
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            p178i6.q qVar = new p178i6.q(2);
            qVar.a(lVar);
            qVar.b(objArr);
            ArrayList arrayList = (ArrayList) qVar.f59666a;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zC = c6994qI.C(this) | ((i12 & 112) == 32);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new z1(this, 5, lVar);
                c6994qI.t(objA);
            }
            V.d(array, (l) objA, c6994qI);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new s0(this, objArr, lVar, i10, 1);
        }
    }
}
