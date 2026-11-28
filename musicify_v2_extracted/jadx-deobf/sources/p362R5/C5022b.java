package p362R5;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p258M5.AbstractC3639r;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p341Q5.AbstractC4729b;
import p341Q5.InterfaceC4728a;
import p383S5.AbstractC5742i;
import p383S5.C5743j;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: R5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", m24904f = "ContraintControllers.kt", m24905l = {63}, m24906m = "invokeSuspend")
public final class C5022b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super AbstractC4729b>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f17147a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17148b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC5023c<Object> f17149c;

    /* JADX INFO: renamed from: R5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4728a<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC5023c<Object> f17150a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4694t<AbstractC4729b> f17151b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC5023c<Object> abstractC5023c, InterfaceC4694t<? super AbstractC4729b> interfaceC4694t) {
            this.f17150a = abstractC5023c;
            this.f17151b = interfaceC4694t;
        }

        @Override // p341Q5.InterfaceC4728a
        /* JADX INFO: renamed from: a */
        public final void mo7023a(Object obj) {
            AbstractC5023c<Object> abstractC5023c = this.f17150a;
            this.f17151b.mo6984j().mo6950e(abstractC5023c.mo7326d(obj) ? new AbstractC4729b.b(abstractC5023c.mo7325c()) : AbstractC4729b.a.f15854a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5022b(AbstractC5023c<Object> abstractC5023c, Continuation<? super C5022b> continuation) {
        super(2, continuation);
        this.f17149c = abstractC5023c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5022b c5022b = new C5022b(this.f17149c, continuation);
        c5022b.f17148b = obj;
        return c5022b;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super AbstractC4729b> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C5022b) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.lang.Object] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f17147a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f17148b;
            AbstractC5023c<Object> abstractC5023c = this.f17149c;
            a aVar = new a(abstractC5023c, interfaceC4694t);
            AbstractC5742i<Object> abstractC5742i = abstractC5023c.f17152a;
            abstractC5742i.getClass();
            synchronized (abstractC5742i.f19375c) {
                try {
                    if (abstractC5742i.f19376d.add(aVar)) {
                        if (abstractC5742i.f19376d.size() == 1) {
                            abstractC5742i.f19377e = abstractC5742i.mo8294a();
                            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                            int i11 = C5743j.f19378a;
                            Objects.toString(abstractC5742i.f19377e);
                            abstractC3639rM5643a.getClass();
                            abstractC5742i.mo8297c();
                        }
                        aVar.mo7023a(abstractC5742i.f19377e);
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C5021a c5021a = new C5021a(this.f17149c, 0, aVar);
            this.f17147a = 1;
            if (C4692r.m6982a(interfaceC4694t, c5021a, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
