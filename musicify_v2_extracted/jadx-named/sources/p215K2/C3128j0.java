package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0958S;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3128j0 implements InterfaceC3107Y {

    /* JADX INFO: renamed from: a */
    public final C8348c f10134a = C8349d.m10877a();

    /* JADX INFO: renamed from: b */
    public final C0958S f10135b = new C0958S();

    /* JADX INFO: renamed from: c */
    public final C4877m0 f10136c = new C4877m0(new a(2, null));

    /* JADX INFO: renamed from: K2.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", m24904f = "SingleProcessCoordinator.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {
        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    public C3128j0(String str) {
    }

    @Override // p215K2.InterfaceC3107Y
    /* JADX INFO: renamed from: a */
    public final Integer mo4909a() {
        return new Integer(((AtomicInteger) this.f10135b.f3100a).incrementAndGet());
    }

    @Override // p215K2.InterfaceC3107Y
    /* JADX INFO: renamed from: b */
    public final C4877m0 mo4910b() {
        return this.f10136c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [K2.j0] */
    /* JADX WARN: Type inference failed for: r6v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // p215K2.InterfaceC3107Y
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo4911c(InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) throws Throwable {
        C3124h0 c3124h0;
        C8348c c8348c;
        if (abstractC18775c instanceof C3124h0) {
            c3124h0 = (C3124h0) abstractC18775c;
            int i10 = c3124h0.f10124e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3124h0.f10124e = i10 - Integer.MIN_VALUE;
            } else {
                c3124h0 = new C3124h0(this, abstractC18775c);
            }
        } else {
            c3124h0 = new C3124h0(this, abstractC18775c);
        }
        Object objInvoke = c3124h0.f10122c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3124h0.f10124e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objInvoke);
                c3124h0.f10120a = interfaceC21233l;
                C8348c c8348c2 = this.f10134a;
                c3124h0.f10121b = c8348c2;
                c3124h0.f10124e = 1;
                Object objMo10873a = c8348c2.mo10873a(c3124h0);
                c8348c = c8348c2;
                if (objMo10873a != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                C8348c c8348c3 = c3124h0.f10121b;
                interfaceC21233l = (InterfaceC21233l) c3124h0.f10120a;
                C8541r.m11034b(objInvoke);
                c8348c = c8348c3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC8346a interfaceC8346a = (InterfaceC8346a) c3124h0.f10120a;
                C8541r.m11034b(objInvoke);
                this = interfaceC8346a;
            }
            this.mo10874b(null);
            return objInvoke;
            c3124h0.f10120a = c8348c;
            c3124h0.f10121b = null;
            c3124h0.f10124e = 2;
            objInvoke = interfaceC21233l.invoke(c3124h0);
            this = c8348c;
        } catch (Throwable th2) {
            this.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p215K2.InterfaceC3107Y
    /* JADX INFO: renamed from: d */
    public final Object mo4912d(InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) throws Throwable {
        C3126i0 c3126i0;
        C8348c c8348c;
        boolean z10;
        Throwable th2;
        if (abstractC18775c instanceof C3126i0) {
            c3126i0 = (C3126i0) abstractC18775c;
            int i10 = c3126i0.f10129e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3126i0.f10129e = i10 - Integer.MIN_VALUE;
            } else {
                c3126i0 = new C3126i0(this, abstractC18775c);
            }
        } else {
            c3126i0 = new C3126i0(this, abstractC18775c);
        }
        Object obj = c3126i0.f10127c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3126i0.f10129e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c3126i0.f10126b;
            c8348c = c3126i0.f10125a;
            try {
                C8541r.m11034b(obj);
                if (z10) {
                    c8348c.mo10874b(null);
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (z10) {
                    c8348c.mo10874b(null);
                }
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        C8348c c8348c2 = this.f10134a;
        boolean zM10876f = c8348c2.m10876f();
        try {
            Boolean boolValueOf = Boolean.valueOf(zM10876f);
            c3126i0.f10125a = c8348c2;
            c3126i0.f10126b = zM10876f;
            c3126i0.f10129e = 1;
            Object objInvoke = interfaceC21237p.invoke(boolValueOf, c3126i0);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
            c8348c = c8348c2;
            z10 = zM10876f;
            obj = objInvoke;
            if (z10) {
                c8348c.mo10874b(null);
            }
            return obj;
        } catch (Throwable th4) {
            c8348c = c8348c2;
            z10 = zM10876f;
            th2 = th4;
            if (z10) {
                c8348c.mo10874b(null);
            }
            throw th2;
        }
    }

    @Override // p215K2.InterfaceC3107Y
    public final Integer getVersion() {
        return new Integer(((AtomicInteger) this.f10135b.f3100a).get());
    }
}
