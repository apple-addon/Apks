package H;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", f = "AnimatedVisibility.kt", l = {736}, m = "invokeSuspend", v = 1)
public final class C extends p150gi.i implements p308oi.p<p506z0.M0<Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.C0<EnumC1176m0> f5591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f5592d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.C0<EnumC1176m0> f5593a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(I.C0<EnumC1176m0> c10) {
            super(0);
            this.f5593a = c10;
        }

        @Override // p308oi.a
        public final Boolean invoke() {
            I.C0<EnumC1176m0> c10 = this.f5593a;
            T value = c10.f6558a.f6712b.getValue();
            EnumC1176m0 enumC1176m0 = EnumC1176m0.PostExit;
            return Boolean.valueOf(value == enumC1176m0 && c10.f6561d.getValue() == enumC1176m0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.M0<Boolean> f5594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C0<EnumC1176m0> f5595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f5596c;

        public b(p506z0.M0 m10, I.C0 c10, InterfaceC7000t0 interfaceC7000t0) {
            this.f5594a = m10;
            this.f5595b = c10;
            this.f5596c = interfaceC7000t0;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue;
            if (((Boolean) obj).booleanValue()) {
                p308oi.p pVar = (p308oi.p) this.f5596c.getValue();
                I.C0<EnumC1176m0> c10 = this.f5595b;
                zBooleanValue = ((Boolean) pVar.invoke(c10.f6558a.f6712b.getValue(), c10.f6561d.getValue())).booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.f5594a.setValue(Boolean.valueOf(zBooleanValue));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(I.C0 c10, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f5591c = c10;
        this.f5592d = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C c10 = new C(this.f5591c, this.f5592d, continuation);
        c10.f5590b = obj;
        return c10;
    }

    @Override // p308oi.p
    public final Object invoke(p506z0.M0<Boolean> m10, Continuation<? super Unit> continuation) {
        return ((C) create(m10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f5589a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            p506z0.M0 m10 = (p506z0.M0) this.f5590b;
            I.C0<EnumC1176m0> c10 = this.f5591c;
            Qj.m0 m0VarL = C4.f.l(new a(c10));
            b bVar = new b(m10, c10, this.f5592d);
            this.f5589a = 1;
            if (m0VarL.collect(bVar, this) == aVar) {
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
