package p428v0;

import F.H;
import H.C1151a;
import I.D;
import I.R0;
import Nj.C1699g;
import Nj.G;
import O0.i;
import Q.b;
import Q.c;
import Q.d;
import Q.g;
import Q.j;
import Q.k;
import Q.m;
import Qj.InterfaceC1833h;
import Qj.o0;
import Sa.C2145t;
import U0.f;
import V0.C;
import V0.C2537c;
import V0.C2558y;
import V0.InterfaceC2557x;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.v;
import p150gi.e;
import p291o1.A;
import p291o1.C5567i;
import p291o1.C5571k;
import p291o1.C5583s;
import p291o1.InterfaceC5565h;
import p291o1.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends i.c implements InterfaceC5565h, r, A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final k f77117L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f77118M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final float f77119Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C f77120T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p308oi.a<b> f77121U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public k f77122V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f77123W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f77125Y;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f77124X = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final H<m> f77126Z = new H<>((Object) null);

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material.ripple.RippleNode$onAttach$1", f = "Ripple.kt", l = {BR.rtlMirror}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f77128b;

        /* JADX INFO: renamed from: v0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0843a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h f77130a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ G f77131b;

            public C0843a(h hVar, G g10) {
                this.f77130a = hVar;
                this.f77131b = g10;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                float f10;
                j jVar = (j) obj;
                boolean z10 = jVar instanceof m;
                h hVar = this.f77130a;
                if (!z10) {
                    k kVar = hVar.f77122V;
                    if (kVar == null) {
                        kVar = new k(hVar.f77121U, hVar.f77118M);
                        C5583s.a(hVar);
                        hVar.f77122V = kVar;
                    }
                    boolean z11 = jVar instanceof g;
                    ArrayList arrayList = kVar.f77142d;
                    if (z11) {
                        arrayList.add(jVar);
                    } else if (jVar instanceof Q.h) {
                        arrayList.remove(((Q.h) jVar).f15569a);
                    } else if (jVar instanceof d) {
                        arrayList.add(jVar);
                    } else if (jVar instanceof Q.e) {
                        arrayList.remove(((Q.e) jVar).f15563a);
                    } else if (jVar instanceof b) {
                        arrayList.add(jVar);
                    } else if (jVar instanceof c) {
                        arrayList.remove(((c) jVar).f15562a);
                    } else if (jVar instanceof Q.a) {
                        arrayList.remove(((Q.a) jVar).f15561a);
                    }
                    j jVar2 = (j) v.m0(arrayList);
                    if (!l.c(kVar.f77143e, jVar2)) {
                        G g10 = this.f77131b;
                        if (jVar2 != null) {
                            b bVarInvoke = kVar.f77140b.invoke();
                            boolean z12 = jVar2 instanceof g;
                            if (z12) {
                                f10 = bVarInvoke.f77101c;
                            } else if (jVar2 instanceof d) {
                                f10 = bVarInvoke.f77100b;
                            } else {
                                f10 = jVar2 instanceof b ? bVarInvoke.f77099a : 0.0f;
                            }
                            R0<Float> r10 = g.f77116a;
                            if (!z12 && ((jVar2 instanceof d) || (jVar2 instanceof b))) {
                                r10 = new R0<>(45, D.f6597d, 2);
                            }
                            C1699g.c(g10, null, null, new i(kVar, f10, r10, null), 3);
                        } else {
                            j jVar3 = kVar.f77143e;
                            R0<Float> r11 = g.f77116a;
                            boolean z13 = jVar3 instanceof g;
                            R0<Float> r12 = g.f77116a;
                            if (!z13 && !(jVar3 instanceof d) && (jVar3 instanceof b)) {
                                r12 = new R0<>(BR.friendsSetting, D.f6597d, 2);
                            }
                            C1699g.c(g10, null, null, new j(kVar, r12, null), 3);
                        }
                        kVar.f77143e = jVar2;
                    }
                } else if (hVar.f77125Y) {
                    hVar.r2((m) jVar);
                } else {
                    hVar.f77126Z.g(jVar);
                }
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = h.this.new a(continuation);
            aVar.f77128b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f77127a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                G g10 = (G) this.f77128b;
                h hVar = h.this;
                o0 o0VarC = hVar.f77117L.c();
                C0843a c0843a = new C0843a(hVar, g10);
                this.f77127a = 1;
                o0VarC.getClass();
                if (o0.l(o0VarC, c0843a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public h(k kVar, boolean z10, float f10, C c10, p308oi.a aVar) {
        this.f77117L = kVar;
        this.f77118M = z10;
        this.f77119Q = f10;
        this.f77120T = c10;
        this.f77121U = aVar;
    }

    @Override // p291o1.A
    public final void f(long j10) {
        float fA1;
        this.f77125Y = true;
        O1.c cVar = C5571k.g(this).f66481b0;
        this.f77124X = O1.m.c(j10);
        float f10 = this.f77119Q;
        if (Float.isNaN(f10)) {
            long j11 = this.f77124X;
            float f11 = c.f77103a;
            float fD = f.d(j11);
            fA1 = U0.c.c((((long) Float.floatToRawIntBits(f.b(j11))) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32)) / 2.0f;
            if (this.f77118M) {
                fA1 += cVar.A1(c.f77103a);
            }
        } else {
            fA1 = cVar.A1(f10);
        }
        this.f77123W = fA1;
        H<m> h3 = this.f77126Z;
        Object[] objArr = h3.f3526a;
        int i10 = h3.f3527b;
        for (int i11 = 0; i11 < i10; i11++) {
            r2((m) objArr[i11]);
        }
        h3.j();
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.r
    public final void i(p291o1.H h3) throws Throwable {
        long j10;
        h3.Z1();
        k kVar = this.f77122V;
        X0.a aVar = h3.f66522a;
        if (kVar != null) {
            float f10 = this.f77123W;
            long jA = this.f77120T.a();
            float fFloatValue = kVar.f77141c.d().floatValue();
            if (fFloatValue > 0.0f) {
                long jB = C2558y.b(jA, fFloatValue);
                if (kVar.f77139a) {
                    float fD = f.d(aVar.c());
                    float fB = f.b(aVar.c());
                    X0.a.b bVar = aVar.f25367b;
                    long jD = bVar.d();
                    bVar.a().save();
                    try {
                        bVar.f25374a.g(0.0f, 0.0f, fD, fB, 1);
                        j10 = jD;
                        try {
                            X0.e.k1(h3, jB, f10, 0L, null, null, 0, 124);
                            C1151a.i(bVar, j10);
                        } catch (Throwable th2) {
                            th = th2;
                            C1151a.i(bVar, j10);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j10 = jD;
                    }
                } else {
                    X0.e.k1(h3, jB, f10, 0L, null, null, 0, 124);
                }
            }
        }
        p428v0.a aVar2 = (p428v0.a) this;
        InterfaceC2557x interfaceC2557xA = aVar.f25367b.a();
        f fVar = aVar2.f77098b0;
        if (fVar != null) {
            fVar.e(aVar2.f77124X, p347qi.a.b(aVar2.f77123W), aVar2.f77120T.a(), aVar2.f77121U.invoke().f77102d);
            fVar.draw(C2537c.b(interfaceC2557xA));
        }
    }

    @Override // O0.i.c
    public final void j2() {
        C1699g.c(f2(), null, null, new a(null), 3);
    }

    public final void r2(m mVar) {
        if (!(mVar instanceof m.b)) {
            if (mVar instanceof m.c) {
                m.b bVar = ((m.c) mVar).f15578a;
                f fVar = ((p428v0.a) this).f77098b0;
                if (fVar != null) {
                    fVar.d();
                    return;
                }
                return;
            }
            if (mVar instanceof m.a) {
                m.b bVar2 = ((m.a) mVar).f15576a;
                f fVar2 = ((p428v0.a) this).f77098b0;
                if (fVar2 != null) {
                    fVar2.d();
                    return;
                }
                return;
            }
            return;
        }
        m.b bVar3 = (m.b) mVar;
        long j10 = this.f77124X;
        float f10 = this.f77123W;
        p428v0.a aVar = (p428v0.a) this;
        d dVar = aVar.f77097a0;
        if (dVar == null) {
            Object obj = (View) C5567i.a(aVar, AndroidCompositionLocals_androidKt.f29976f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    throw new IllegalArgumentException(("Couldn't find a valid parent for " + obj + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    d dVar2 = new d(viewGroup.getContext());
                    viewGroup.addView(dVar2);
                    dVar = dVar2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt instanceof d) {
                        dVar = (d) childAt;
                        break;
                    }
                    i10++;
                }
            }
            aVar.f77097a0 = dVar;
            l.d(dVar);
        }
        p104ee.h hVar = dVar.f77107d;
        f fVar3 = (f) ((LinkedHashMap) hVar.f57256a).get(aVar);
        if (fVar3 == null) {
            ArrayList arrayList = dVar.f77106c;
            l.g(arrayList, "<this>");
            fVar3 = (f) (arrayList.isEmpty() ? null : arrayList.remove(0));
            LinkedHashMap linkedHashMap = (LinkedHashMap) hVar.f57257b;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) hVar.f57256a;
            if (fVar3 == null) {
                int i11 = dVar.f77108e;
                ArrayList arrayList2 = dVar.f77105b;
                if (i11 > o.s(arrayList2)) {
                    fVar3 = new f(dVar.getContext());
                    dVar.addView(fVar3);
                    arrayList2.add(fVar3);
                } else {
                    fVar3 = (f) arrayList2.get(dVar.f77108e);
                    e eVar = (e) linkedHashMap.get(fVar3);
                    if (eVar != null) {
                        eVar.n1();
                        f fVar4 = (f) linkedHashMap2.get(eVar);
                        if (fVar4 != null) {
                        }
                        linkedHashMap2.remove(eVar);
                        fVar3.c();
                    }
                }
                int i12 = dVar.f77108e;
                if (i12 < dVar.f77104a - 1) {
                    dVar.f77108e = i12 + 1;
                } else {
                    dVar.f77108e = 0;
                }
            }
            linkedHashMap2.put(aVar, fVar3);
            linkedHashMap.put(fVar3, aVar);
        }
        f fVar5 = fVar3;
        fVar5.b(bVar3, aVar.f77118M, j10, p347qi.a.b(f10), aVar.f77120T.a(), aVar.f77121U.invoke().f77102d, new C2145t(aVar, 9));
        aVar.f77098b0 = fVar5;
        C5583s.a(aVar);
    }
}
