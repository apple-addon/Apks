package p024b0;

import C4.f;
import E1.C1058q;
import E1.N;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.m0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p311p0.p0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b0.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1", f = "CoreTextField.kt", l = {367}, m = "invokeSuspend", v = 1)
public final class C3049v0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U0 f34699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f34700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N f34701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f34702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1058q f34703f;

    /* JADX INFO: renamed from: b0.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U0 f34704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N f34705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p0 f34706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1058q f34707d;

        public a(U0 u9, N n10, p0 p0Var, C1058q c1058q) {
            this.f34704a = u9;
            this.f34705b = n10;
            this.f34706c = p0Var;
            this.f34707d = c1058q;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            U0 u9 = this.f34704a;
            if (zBooleanValue && u9.b()) {
                p0 p0Var = this.f34706c;
                B0.g(this.f34705b, u9, p0Var.n(), this.f34707d, p0Var.f67659b);
            } else {
                B0.e(u9);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3049v0(U0 u9, InterfaceC7000t0 interfaceC7000t0, N n10, p0 p0Var, C1058q c1058q, Continuation continuation) {
        super(2, continuation);
        this.f34699b = u9;
        this.f34700c = interfaceC7000t0;
        this.f34701d = n10;
        this.f34702e = p0Var;
        this.f34703f = c1058q;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3049v0(this.f34699b, this.f34700c, this.f34701d, this.f34702e, this.f34703f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3049v0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f34698a;
        U0 u9 = this.f34699b;
        try {
            if (i10 == 0) {
                r.b(obj);
                m0 m0VarL = f.l(new C3046u0(this.f34700c, 0));
                a aVar2 = new a(u9, this.f34701d, this.f34702e, this.f34703f);
                this.f34698a = 1;
                if (m0VarL.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            B0.e(u9);
            return Unit.f62964a;
        } catch (Throwable th2) {
            B0.e(u9);
            throw th2;
        }
    }
}
