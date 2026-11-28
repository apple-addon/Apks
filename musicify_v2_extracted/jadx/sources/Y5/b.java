package Y5;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.L0;
import Nj.Y;
import Qj.InterfaceC1833h;
import Qj.y0;
import Qj.z0;
import Uj.C2505d;
import V0.C2541g;
import V0.C2559z;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5257a;
import kotlin.jvm.internal.InterfaceC5264h;
import p020ai.InterfaceC2826f;
import p252m1.InterfaceC5453k;
import p506z0.C0;
import p506z0.C7012z0;
import p506z0.InterfaceC6961c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Z0.c implements InterfaceC6961c1 {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final a f26711W = a.f26726a;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p308oi.l<? super AbstractC0289b, Unit> f26712H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public InterfaceC5453k f26713L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f26714M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f26715Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C0 f26716T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final C0 f26717U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final C0 f26718V;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2505d f26719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y0 f26720g = z0.a(new U0.f(0));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0 f26721h = C4.f.h(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C7012z0 f26722j = new C7012z0(1.0f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0 f26723k = C4.f.h(null);
    public AbstractC0289b l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Z0.c f26724x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p308oi.l<? super AbstractC0289b, ? extends AbstractC0289b> f26725y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<AbstractC0289b, AbstractC0289b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f26726a = new a(1);

        @Override // p308oi.l
        public final AbstractC0289b invoke(AbstractC0289b abstractC0289b) {
            return abstractC0289b;
        }
    }

    /* JADX INFO: renamed from: Y5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0289b {

        /* JADX INFO: renamed from: Y5.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f26727a = new a();

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                return null;
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public final int hashCode() {
                return -1515560141;
            }

            public final String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0290b extends AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Z0.c f26728a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p178i6.e f26729b;

            public C0290b(Z0.c cVar, p178i6.e eVar) {
                this.f26728a = cVar;
                this.f26729b = eVar;
            }

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                return this.f26728a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0290b)) {
                    return false;
                }
                C0290b c0290b = (C0290b) obj;
                return kotlin.jvm.internal.l.c(this.f26728a, c0290b.f26728a) && kotlin.jvm.internal.l.c(this.f26729b, c0290b.f26729b);
            }

            public final int hashCode() {
                Z0.c cVar = this.f26728a;
                return this.f26729b.hashCode() + ((cVar == null ? 0 : cVar.hashCode()) * 31);
            }

            public final String toString() {
                return "Error(painter=" + this.f26728a + ", result=" + this.f26729b + ')';
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Z0.c f26730a;

            public c(Z0.c cVar) {
                this.f26730a = cVar;
            }

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                return this.f26730a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f26730a, ((c) obj).f26730a);
            }

            public final int hashCode() {
                Z0.c cVar = this.f26730a;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            public final String toString() {
                return "Loading(painter=" + this.f26730a + ')';
            }
        }

        /* JADX INFO: renamed from: Y5.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends AbstractC0289b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Z0.c f26731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p178i6.o f26732b;

            public d(Z0.c cVar, p178i6.o oVar) {
                this.f26731a = cVar;
                this.f26732b = oVar;
            }

            @Override // Y5.b.AbstractC0289b
            public final Z0.c a() {
                return this.f26731a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return kotlin.jvm.internal.l.c(this.f26731a, dVar.f26731a) && kotlin.jvm.internal.l.c(this.f26732b, dVar.f26732b);
            }

            public final int hashCode() {
                return this.f26732b.hashCode() + (this.f26731a.hashCode() * 31);
            }

            public final String toString() {
                return "Success(painter=" + this.f26731a + ", result=" + this.f26732b + ')';
            }
        }

        public abstract Z0.c a();
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "coil.compose.AsyncImagePainter$onRemembered$1", f = "AsyncImagePainter.kt", l = {BR.nrPlayShareParticipantsText}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26733a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.a<p178i6.g> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f26735a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.f26735a = bVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.a
            public final p178i6.g invoke() {
                return (p178i6.g) this.f26735a.f26717U.getValue();
            }
        }

        /* JADX INFO: renamed from: Y5.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "coil.compose.AsyncImagePainter$onRemembered$1$2", f = "AsyncImagePainter.kt", l = {BR.nrPlayShareParticipants}, m = "invokeSuspend")
        public static final class C0291b extends p150gi.i implements p308oi.p<p178i6.g, Continuation<? super AbstractC0289b>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26736a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f26737b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ b f26738c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0291b(b bVar, Continuation<? super C0291b> continuation) {
                super(2, continuation);
                this.f26738c = bVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0291b c0291b = new C0291b(this.f26738c, continuation);
                c0291b.f26737b = obj;
                return c0291b;
            }

            @Override // p308oi.p
            public final Object invoke(p178i6.g gVar, Continuation<? super AbstractC0289b> continuation) {
                return ((C0291b) create(gVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                b bVar;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f26736a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p178i6.g gVar = (p178i6.g) this.f26737b;
                    b bVar2 = this.f26738c;
                    X5.g gVar2 = (X5.g) bVar2.f26718V.getValue();
                    i6.g.a aVarA = p178i6.g.a(gVar);
                    aVarA.f59617d = new Y5.c(bVar2);
                    aVarA.c();
                    p178i6.d dVar = gVar.f59588D;
                    if (dVar.f59575a == null) {
                        aVarA.f59631s = new e(bVar2);
                        aVarA.c();
                    }
                    if (dVar.f59576b == null) {
                        InterfaceC5453k interfaceC5453k = bVar2.f26713L;
                        p198j6.d dVar2 = w.f26788b;
                        aVarA.f59632t = kotlin.jvm.internal.l.c(interfaceC5453k, InterfaceC5453k.a.f64980b) ? true : kotlin.jvm.internal.l.c(interfaceC5453k, InterfaceC5453k.a.f64983e) ? p198j6.f.FIT : p198j6.f.FILL;
                    }
                    if (dVar.f59578d != p198j6.c.EXACT) {
                        aVarA.f59619f = p198j6.c.INEXACT;
                    }
                    p178i6.g gVarA = aVarA.a();
                    this.f26737b = bVar2;
                    this.f26736a = 1;
                    obj = gVar2.b(gVarA, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    bVar = bVar2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (b) this.f26737b;
                    p020ai.r.b(obj);
                }
                p178i6.h hVar = (p178i6.h) obj;
                a aVar2 = b.f26711W;
                bVar.getClass();
                if (hVar instanceof p178i6.o) {
                    p178i6.o oVar = (p178i6.o) hVar;
                    return new AbstractC0289b.d(bVar.j(oVar.f59657a), oVar);
                }
                if (!(hVar instanceof p178i6.e)) {
                    throw new p020ai.n();
                }
                Drawable drawable = ((p178i6.e) hVar).f59580a;
                return new AbstractC0289b.C0290b(drawable != null ? bVar.j(drawable) : null, (p178i6.e) hVar);
            }
        }

        /* JADX INFO: renamed from: Y5.b$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0292c implements InterfaceC1833h, InterfaceC5264h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f26739a;

            public C0292c(b bVar) {
                this.f26739a = bVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                a aVar = b.f26711W;
                this.f26739a.k((AbstractC0289b) obj);
                Unit unit = Unit.f62964a;
                p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
                return unit;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC1833h) && (obj instanceof InterfaceC5264h)) {
                    return getFunctionDelegate().equals(((InterfaceC5264h) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.InterfaceC5264h
            public final InterfaceC2826f<?> getFunctionDelegate() {
                return new C5257a(2, this.f26739a, b.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26733a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                b bVar = b.this;
                Rj.k kVarC = Q0.C(C4.f.l(new a(bVar)), new C0291b(bVar, null));
                C0292c c0292c = new C0292c(bVar);
                this.f26733a = 1;
                if (kVarC.collect(c0292c, this) == aVar) {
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

    public b(p178i6.g gVar, X5.g gVar2) {
        AbstractC0289b.a aVar = AbstractC0289b.a.f26727a;
        this.l = aVar;
        this.f26725y = f26711W;
        this.f26713L = InterfaceC5453k.a.f64980b;
        this.f26714M = 1;
        this.f26716T = C4.f.h(aVar);
        this.f26717U = C4.f.h(gVar);
        this.f26718V = C4.f.h(gVar2);
    }

    @Override // Z0.c
    public final boolean a(float f10) {
        this.f26722j.o(f10);
        return true;
    }

    @Override // Z0.c
    public final boolean b(C2559z c2559z) {
        this.f26723k.setValue(c2559z);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        if (this.f26719f != null) {
            return;
        }
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        C2505d c2505dA = H.a(ei.e.a.C0675a.c(l0C, Uj.q.f22955a.z0()));
        this.f26719f = c2505dA;
        Object obj = this.f26724x;
        InterfaceC6961c1 interfaceC6961c1 = obj instanceof InterfaceC6961c1 ? (InterfaceC6961c1) obj : null;
        if (interfaceC6961c1 != null) {
            interfaceC6961c1.d();
        }
        if (!this.f26715Q) {
            C1699g.c(c2505dA, null, null, new c(null), 3);
            return;
        }
        i6.g.a aVarA = p178i6.g.a((p178i6.g) this.f26717U.getValue());
        aVarA.f59615b = ((X5.g) this.f26718V.getValue()).a();
        aVarA.w = null;
        p178i6.g gVarA = aVarA.a();
        gVarA.f59589E.getClass();
        Drawable drawableB = p276n6.f.b(gVarA, gVarA.f59585A, gVarA.f59613z);
        k(new AbstractC0289b.c(drawableB != null ? j(drawableB) : null));
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
        C2505d c2505d = this.f26719f;
        if (c2505d != null) {
            H.d(c2505d, null);
        }
        this.f26719f = null;
        Object obj = this.f26724x;
        InterfaceC6961c1 interfaceC6961c1 = obj instanceof InterfaceC6961c1 ? (InterfaceC6961c1) obj : null;
        if (interfaceC6961c1 != null) {
            interfaceC6961c1.e();
        }
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
        C2505d c2505d = this.f26719f;
        if (c2505d != null) {
            H.d(c2505d, null);
        }
        this.f26719f = null;
        Object obj = this.f26724x;
        InterfaceC6961c1 interfaceC6961c1 = obj instanceof InterfaceC6961c1 ? (InterfaceC6961c1) obj : null;
        if (interfaceC6961c1 != null) {
            interfaceC6961c1.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z0.c
    public final long h() {
        Z0.c cVar = (Z0.c) this.f26721h.getValue();
        if (cVar != null) {
            return cVar.h();
        }
        return 9205357640488583168L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z0.c
    public final void i(X0.e eVar) {
        U0.f fVar = new U0.f(eVar.c());
        y0 y0Var = this.f26720g;
        y0Var.getClass();
        y0Var.j(null, fVar);
        Z0.c cVar = (Z0.c) this.f26721h.getValue();
        if (cVar != null) {
            cVar.g(eVar, eVar.c(), this.f26722j.a(), (C2559z) this.f26723k.getValue());
        }
    }

    public final Z0.c j(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? Z0.b.a(new C2541g(((BitmapDrawable) drawable).getBitmap()), this.f26714M) : new Cd.a(drawable.mutate());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public final void k(AbstractC0289b abstractC0289b) {
        p178i6.h hVar;
        Z0.c cVarA;
        p308oi.l<? super AbstractC0289b, Unit> lVar;
        Object objA;
        InterfaceC6961c1 interfaceC6961c1;
        InterfaceC6961c1 interfaceC6961c2;
        AbstractC0289b abstractC0289b2 = this.l;
        AbstractC0289b abstractC0289bInvoke = this.f26725y.invoke(abstractC0289b);
        this.l = abstractC0289bInvoke;
        this.f26716T.setValue(abstractC0289bInvoke);
        if (!(abstractC0289bInvoke instanceof AbstractC0289b.d)) {
            if (abstractC0289bInvoke instanceof AbstractC0289b.C0290b) {
                hVar = ((AbstractC0289b.C0290b) abstractC0289bInvoke).f26729b;
            } else {
                cVarA = null;
            }
            if (cVarA == null) {
                cVarA = abstractC0289bInvoke.a();
            }
            this.f26724x = cVarA;
            this.f26721h.setValue(cVarA);
            if (this.f26719f != null && abstractC0289b2.a() != abstractC0289bInvoke.a()) {
                objA = abstractC0289b2.a();
                if (objA instanceof InterfaceC6961c1) {
                    interfaceC6961c1 = (InterfaceC6961c1) objA;
                } else {
                    interfaceC6961c1 = null;
                }
                if (interfaceC6961c1 != null) {
                    interfaceC6961c1.f();
                }
                Object objA2 = abstractC0289bInvoke.a();
                interfaceC6961c2 = objA2 instanceof InterfaceC6961c1 ? (InterfaceC6961c1) objA2 : null;
                if (interfaceC6961c2 != null) {
                    interfaceC6961c2.d();
                }
            }
            lVar = this.f26712H;
            if (lVar != null) {
                lVar.invoke(abstractC0289bInvoke);
            }
        }
        hVar = ((AbstractC0289b.d) abstractC0289bInvoke).f26732b;
        p257m6.c cVarA2 = hVar.b().f59597h.a(f.f26747a, hVar);
        if (cVarA2 instanceof p257m6.a) {
            cVarA = new l(abstractC0289b2 instanceof AbstractC0289b.c ? abstractC0289b2.a() : null, abstractC0289bInvoke.a(), this.f26713L, ((p257m6.a) cVarA2).f65107c, ((hVar instanceof p178i6.o) && ((p178i6.o) hVar).f59663g) ? false : true);
        } else {
            cVarA = null;
        }
        if (cVarA == null) {
            cVarA = abstractC0289bInvoke.a();
        }
        this.f26724x = cVarA;
        this.f26721h.setValue(cVarA);
        if (this.f26719f != null) {
            objA = abstractC0289b2.a();
            if (objA instanceof InterfaceC6961c1) {
                interfaceC6961c1 = (InterfaceC6961c1) objA;
            } else {
                interfaceC6961c1 = null;
            }
            if (interfaceC6961c1 != null) {
                interfaceC6961c1.f();
            }
            Object objA3 = abstractC0289bInvoke.a();
            if (objA3 instanceof InterfaceC6961c1) {
            }
            if (interfaceC6961c2 != null) {
                interfaceC6961c2.d();
            }
        }
        lVar = this.f26712H;
        if (lVar != null) {
            lVar.invoke(abstractC0289bInvoke);
        }
    }
}
