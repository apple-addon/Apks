package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4130u0;
import p376Rj.C5486a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4837K implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16183b;

    /* JADX INFO: renamed from: Qj.K$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", m24904f = "Limit.kt", m24905l = {120}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16184a;

        /* JADX INFO: renamed from: b */
        public int f16185b;

        /* JADX INFO: renamed from: d */
        public C4838L f16187d;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16184a = obj;
            this.f16185b |= Integer.MIN_VALUE;
            return C4837K.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4837K(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p) {
        this.f16182a = interfaceC4864g;
        this.f16183b = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        a aVar;
        C4838L c4838l;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16185b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16185b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f16184a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16185b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4864g interfaceC4864g = this.f16182a;
            C4838L c4838l2 = new C4838L(interfaceC4866h, this.f16183b);
            try {
                aVar.f16187d = c4838l2;
                aVar.f16185b = 1;
                if (interfaceC4864g.collect(c4838l2, aVar) == enumC18475a) {
                    return enumC18475a;
                }
            } catch (C5486a e10) {
                e = e10;
                c4838l = c4838l2;
                if (e.f18702a == c4838l) {
                    throw e;
                }
                C4130u0.m6265i(aVar.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4838l = aVar.f16187d;
            try {
                C8541r.m11034b(obj);
            } catch (C5486a e11) {
                e = e11;
                if (e.f18702a == c4838l) {
                    throw e;
                }
                C4130u0.m6265i(aVar.getContext());
            }
        }
        return Unit.f64582a;
    }
}
