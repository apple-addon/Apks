package p279N5;

import ai.C8537n;
import ai.C8541r;
import androidx.work.AbstractC9554c;
import androidx.work.C9553b;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p292Nj.C4101g;
import p292Nj.C4128t0;
import p292Nj.InterfaceC4052G;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6641b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: N5.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.WorkerWrapper$launch$1", m24904f = "WorkerWrapper.kt", m24905l = {98}, m24906m = "invokeSuspend")
public final class C3894l0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13243a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3890j0 f13244b;

    /* JADX INFO: renamed from: N5.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", m24904f = "WorkerWrapper.kt", m24905l = {98}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C3890j0.b>, Object> {

        /* JADX INFO: renamed from: a */
        public int f13245a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3890j0 f13246b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3890j0 c3890j0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13246b = c3890j0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13246b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C3890j0.b> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f13245a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f13245a = 1;
            Object objM5970a = C3890j0.m5970a(this.f13246b, this);
            return objM5970a == enumC18475a ? enumC18475a : objM5970a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3894l0(C3890j0 c3890j0, Continuation<? super C3894l0> continuation) {
        super(2, continuation);
        this.f13244b = c3890j0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3894l0(this.f13244b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C3894l0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        final C3890j0.b aVar;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13243a;
        final C3890j0 c3890j0 = this.f13244b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4128t0 c4128t0 = c3890j0.f13227m;
                a aVar2 = new a(c3890j0, null);
                this.f13243a = 1;
                obj = C4101g.m6224f(c4128t0, aVar2, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            aVar = (C3890j0.b) obj;
        } catch (C3878d0 e10) {
            aVar = new C3890j0.b.c(e10.f13190a);
        } catch (CancellationException unused) {
            aVar = new C3890j0.b.a(0);
        } catch (Throwable unused2) {
            int i11 = C3902p0.f13275a;
            AbstractC3639r.m5643a().getClass();
            aVar = new C3890j0.b.a(0);
        }
        Object objRunInTransaction = c3890j0.f13223i.runInTransaction((Callable<Object>) new Callable() { // from class: N5.k0
            /* JADX WARN: Code duplicated, block: B:14:0x003e  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C3890j0.b bVar = aVar;
                boolean z10 = bVar instanceof C3890j0.b.C25988b;
                C3890j0 c3890j1 = c3890j0;
                C6665z c6665z = c3890j1.f13215a;
                String str = c3890j1.f13217c;
                InterfaceC6617A interfaceC6617A = c3890j1.f13224j;
                boolean z11 = true;
                boolean z12 = false;
                if (z10) {
                    AbstractC9554c.a c26114a = ((C3890j0.b.C25988b) bVar).f13237a;
                    C3615C.b bVarMo8971h = interfaceC6617A.mo8971h(str);
                    c3890j1.f13223i.mo13939f().mo9019a(str);
                    if (bVarMo8971h == null) {
                        z11 = false;
                    } else if (bVarMo8971h == C3615C.b.RUNNING) {
                        if (c26114a instanceof AbstractC9554c.a.c) {
                            int i12 = C3902p0.f13275a;
                            AbstractC3639r.m5643a().getClass();
                            if (c6665z.m9024c()) {
                                c3890j1.m5972c();
                            } else {
                                interfaceC6617A.mo8978o(C3615C.b.SUCCEEDED, str);
                                C19981l.m26523e(c26114a, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
                                C9553b c9553b = ((AbstractC9554c.a.c) c26114a).f34587a;
                                C19981l.m26524f(c9553b, "getOutputData(...)");
                                interfaceC6617A.mo8984u(str, c9553b);
                                c3890j1.f13221g.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                InterfaceC6641b interfaceC6641b = c3890j1.f13225k;
                                for (String str2 : interfaceC6641b.mo9006a(str)) {
                                    if (interfaceC6617A.mo8971h(str2) == C3615C.b.BLOCKED && interfaceC6641b.mo9007b(str2)) {
                                        int i13 = C3902p0.f13275a;
                                        AbstractC3639r.m5643a().getClass();
                                        interfaceC6617A.mo8978o(C3615C.b.ENQUEUED, str2);
                                        interfaceC6617A.mo8983t(jCurrentTimeMillis, str2);
                                    }
                                }
                            }
                        } else if (c26114a instanceof AbstractC9554c.a.b) {
                            int i14 = C3902p0.f13275a;
                            AbstractC3639r.m5643a().getClass();
                            c3890j1.m5971b(-256);
                        } else {
                            int i15 = C3902p0.f13275a;
                            AbstractC3639r.m5643a().getClass();
                            if (c6665z.m9024c()) {
                                c3890j1.m5972c();
                            } else {
                                if (c26114a == null) {
                                    c26114a = new AbstractC9554c.a.C26114a();
                                }
                                c3890j1.m5973d(c26114a);
                            }
                        }
                        z11 = false;
                    } else if (bVarMo8971h.m5627a()) {
                        z11 = false;
                    } else {
                        c3890j1.m5971b(-512);
                    }
                    z12 = z11;
                } else if (bVar instanceof C3890j0.b.a) {
                    c3890j1.m5973d(((C3890j0.b.a) bVar).f13236a);
                } else {
                    if (!(bVar instanceof C3890j0.b.c)) {
                        throw new C8537n();
                    }
                    int i16 = ((C3890j0.b.c) bVar).f13238a;
                    if (C19981l.m26521c(c6665z.f22476y, Boolean.TRUE)) {
                        int i17 = C3902p0.f13275a;
                        AbstractC3639r.m5643a().getClass();
                        c3890j1.m5971b(i16);
                    } else {
                        C3615C.b bVarMo8971h2 = interfaceC6617A.mo8971h(str);
                        if (bVarMo8971h2 == null || bVarMo8971h2.m5627a()) {
                            int i18 = C3902p0.f13275a;
                            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                            Objects.toString(bVarMo8971h2);
                            abstractC3639rM5643a.getClass();
                            z11 = false;
                        } else {
                            int i19 = C3902p0.f13275a;
                            AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
                            bVarMo8971h2.toString();
                            abstractC3639rM5643a2.getClass();
                            interfaceC6617A.mo8978o(C3615C.b.ENQUEUED, str);
                            interfaceC6617A.setStopReason(str, i16);
                            interfaceC6617A.mo8966c(-1L, str);
                        }
                    }
                    z12 = z11;
                }
                return Boolean.valueOf(z12);
            }
        });
        C19981l.m26524f(objRunInTransaction, "runInTransaction(...)");
        return objRunInTransaction;
    }
}
