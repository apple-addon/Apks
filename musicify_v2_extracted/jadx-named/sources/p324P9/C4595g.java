package p324P9;

import ai.C8531h;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: P9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.notifications.NotificationCenter$startListeningAppEvents$1", m24904f = "NotificationCenter.kt", m24905l = {109}, m24906m = "invokeSuspend")
public final class C4595g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15536a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15537b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<C4589a, Unit> f15538c;

    /* JADX INFO: renamed from: P9.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4052G f15539a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<C4589a, Unit> f15540b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4052G interfaceC4052G, InterfaceC21233l<? super C4589a, Unit> interfaceC21233l) {
            this.f15539a = interfaceC4052G;
            this.f15540b = interfaceC21233l;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C4589a c4589a = (C4589a) obj;
            C4594f c4594f = C4594f.f15522a;
            Objects.toString(c4589a.f15516a);
            Objects.toString(c4589a.f15517b);
            if (C4054H.m6148g(this.f15539a)) {
                this.f15540b.invoke(c4589a);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4595g(InterfaceC21233l<? super C4589a, Unit> interfaceC21233l, Continuation<? super C4595g> continuation) {
        super(2, continuation);
        this.f15538c = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4595g c4595g = new C4595g(this.f15538c, continuation);
        c4595g.f15537b = obj;
        return c4595g;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4595g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15536a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f15537b;
            C4594f.f15522a.getClass();
            C4873k0 c4873k0 = C4594f.f15531j;
            a aVar = new a(interfaceC4052G, this.f15538c);
            this.f15536a = 1;
            if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
