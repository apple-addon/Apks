package W;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p447w1.C6546a;
import p447w1.C6549d;
import p447w1.C6559n;
import p447w1.C6561p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends O0.i.c implements p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p445vi.m f24568L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public o0 f24569M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.D0 f24570Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f24571T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C6559n f24572U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final F7.r f24573V = new F7.r(this, 3);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Aa.a f24574W;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", f = "LazyLayoutSemantics.kt", l = {BR.isDarkBackground}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24575a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f24577c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24577c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r0.this.new a(this.f24577c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24575a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                o0 o0Var = r0.this.f24569M;
                this.f24575a = 1;
                if (o0Var.d(this.f24577c, this) == aVar) {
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

    public r0(p445vi.m mVar, o0 o0Var, O.D0 d10, boolean z10) {
        this.f24568L = mVar;
        this.f24569M = o0Var;
        this.f24570Q = d10;
        this.f24571T = z10;
        r2();
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        p447w1.H.r(l);
        l.d(p447w1.D.f80062M, this.f24573V);
        if (this.f24570Q == O.D0.Vertical) {
            C6559n c6559n = this.f24572U;
            if (c6559n == null) {
                kotlin.jvm.internal.l.m("scrollAxisRange");
                throw null;
            }
            p447w1.K<C6559n> k10 = p447w1.D.f80086v;
            p445vi.l<Object> lVar = p447w1.H.f80111a[13];
            l.d(k10, c6559n);
        } else {
            C6559n c6559n2 = this.f24572U;
            if (c6559n2 == null) {
                kotlin.jvm.internal.l.m("scrollAxisRange");
                throw null;
            }
            p447w1.K<C6559n> k11 = p447w1.D.f80085u;
            p445vi.l<Object> lVar2 = p447w1.H.f80111a[12];
            l.d(k11, c6559n2);
        }
        Aa.a aVar = this.f24574W;
        if (aVar != null) {
            l.d(C6561p.f80158f, new C6546a(null, aVar));
        }
        l.d(C6561p.f80152C, new C6546a(null, new p447w1.G(new F7.v(this, 2))));
        C6549d c6549dC = this.f24569M.c();
        p447w1.K<C6549d> k12 = p447w1.D.f80071f;
        p445vi.l<Object> lVar3 = p447w1.H.f80111a[23];
        l.d(k12, c6549dC);
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    public final void r2() {
        this.f24572U = new C6559n(new O4.A(this, 2), new O4.B(this, 3));
        this.f24574W = this.f24571T ? new Aa.a(this, 4) : null;
    }
}
