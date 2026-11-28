package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4694t;
import p376Rj.AbstractC5492g;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4854b<T> extends C4858d<T> {

    /* JADX INFO: renamed from: e */
    public final AbstractC18781i f16263e;

    /* JADX INFO: renamed from: Qj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.CallbackFlowBuilder", m24904f = "Builders.kt", m24905l = {330}, m24906m = "collectTo")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC4694t f16264a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16265b;

        /* JADX INFO: renamed from: d */
        public int f16267d;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16265b = obj;
            this.f16267d |= Integer.MIN_VALUE;
            return C4854b.this.mo7099f(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4854b(InterfaceC21237p<? super InterfaceC4694t<? super T>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        super(interfaceC21237p, interfaceC18310e, i10, enumC4675a);
        this.f16263e = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.C4858d, p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: f */
    public final Object mo7099f(InterfaceC4694t<? super T> interfaceC4694t, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16267d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16267d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((AbstractC18775c) continuation);
            }
        } else {
            aVar = new a((AbstractC18775c) continuation);
        }
        Object obj = aVar.f16265b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16267d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            aVar.f16264a = interfaceC4694t;
            aVar.f16267d = 1;
            if (super.mo7099f(interfaceC4694t, aVar) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4694t = aVar.f16264a;
            C8541r.m11034b(obj);
        }
        if (interfaceC4694t.mo6943J()) {
            return Unit.f64582a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p355Qj.C4858d, p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: g */
    public final AbstractC5492g<T> mo7100g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return new C4854b(this.f16263e, interfaceC18310e, i10, enumC4675a);
    }
}
