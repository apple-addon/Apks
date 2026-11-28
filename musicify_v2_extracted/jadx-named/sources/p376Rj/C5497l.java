package p376Rj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4040A;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p334Pj.C4685k;
import p334Pj.C4693s;
import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4694t;
import p334Pj.InterfaceC4696v;
import p355Qj.InterfaceC4864g;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5497l<T> extends AbstractC5492g<T> {

    /* JADX INFO: renamed from: d */
    public final Iterable<InterfaceC4864g<T>> f18741d;

    /* JADX INFO: renamed from: Rj.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", m24904f = "Merge.kt", m24905l = {92}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f18742a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4864g<T> f18743b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C5510y<T> f18744c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4864g<? extends T> interfaceC4864g, C5510y<T> c5510y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18743b = interfaceC4864g;
            this.f18744c = c5510y;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f18743b, this.f18744c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f18742a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f18742a = 1;
                if (this.f18743b.collect(this.f18744c, this) == enumC18475a) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public C5497l(Iterable<? extends InterfaceC4864g<? extends T>> iterable, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        super(interfaceC18310e, i10, enumC4675a);
        this.f18741d = iterable;
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: f */
    public final Object mo7099f(InterfaceC4694t<? super T> interfaceC4694t, Continuation<? super Unit> continuation) {
        C5510y c5510y = new C5510y(interfaceC4694t);
        Iterator<InterfaceC4864g<T>> it = this.f18741d.iterator();
        while (it.hasNext()) {
            C4101g.m6221c(interfaceC4694t, null, null, new a(it.next(), c5510y, null), 3);
        }
        return Unit.f64582a;
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: g */
    public final AbstractC5492g<T> mo7100g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return new C5497l(this.f18741d, interfaceC18310e, i10, enumC4675a);
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: j */
    public final InterfaceC4696v<T> mo7103j(InterfaceC4052G interfaceC4052G) {
        InterfaceC21237p c5491f = new C5491f(this, null);
        EnumC4675a enumC4675a = EnumC4675a.SUSPEND;
        EnumC4056I enumC4056I = EnumC4056I.DEFAULT;
        C4693s c4693s = new C4693s(C4040A.m6119b(interfaceC4052G, this.f18715a), C4685k.m6971a(this.f18716b, 4, enumC4675a));
        c4693s.m6201B0(enumC4056I, c4693s, c5491f);
        return c4693s;
    }
}
