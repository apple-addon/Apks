package p355Qj;

import ai.C8541r;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4130u0;
import p376Rj.C5486a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", m24904f = "Limit.kt", m24905l = {C13449BR.genre}, m24906m = "invokeSuspend")
public final class C4839M extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16195a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f16196b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4864g<Object> f16197c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ PlaylistViewModel.C11129p.a f16198d;

    /* JADX INFO: renamed from: Qj.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4866h<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlaylistViewModel.C11129p.a f16199a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4866h f16200b;

        /* JADX INFO: renamed from: Qj.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", m24904f = "Limit.kt", m24905l = {132}, m24906m = "emit")
        public static final class C26005a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public a f16201a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f16202b;

            /* JADX INFO: renamed from: c */
            public int f16203c;

            public C26005a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f16202b = obj;
                this.f16203c |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(PlaylistViewModel.C11129p.a aVar, InterfaceC4866h interfaceC4866h) {
            this.f16199a = aVar;
            this.f16200b = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            C26005a c26005a;
            if (continuation instanceof C26005a) {
                c26005a = (C26005a) continuation;
                int i10 = c26005a.f16203c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26005a.f16203c = i10 - Integer.MIN_VALUE;
                } else {
                    c26005a = new C26005a(continuation);
                }
            } else {
                c26005a = new C26005a(continuation);
            }
            Object objInvoke = c26005a.f16202b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26005a.f16203c;
            if (i11 == 0) {
                C8541r.m11034b(objInvoke);
                c26005a.f16201a = this;
                c26005a.f16203c = 1;
                objInvoke = this.f16199a.invoke(this.f16200b, obj, c26005a);
                if (objInvoke == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c26005a.f16201a;
                C8541r.m11034b(objInvoke);
            }
            if (((Boolean) objInvoke).booleanValue()) {
                return Unit.f64582a;
            }
            throw new C5486a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4839M(InterfaceC4864g interfaceC4864g, PlaylistViewModel.C11129p.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f16197c = interfaceC4864g;
        this.f16198d = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4839M c4839m = new C4839M(this.f16197c, this.f16198d, continuation);
        c4839m.f16196b = obj;
        return c4839m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C4839M) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        a aVar;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16195a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f16196b;
            InterfaceC4864g<Object> interfaceC4864g = this.f16197c;
            a aVar2 = new a(this.f16198d, interfaceC4866h);
            try {
                this.f16196b = aVar2;
                this.f16195a = 1;
                if (interfaceC4864g.collect(aVar2, this) == enumC18475a) {
                    return enumC18475a;
                }
            } catch (C5486a e10) {
                e = e10;
                aVar = aVar2;
                if (e.f18702a == aVar) {
                    throw e;
                }
                C4130u0.m6265i(getContext());
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) this.f16196b;
            try {
                C8541r.m11034b(obj);
            } catch (C5486a e11) {
                e = e11;
                if (e.f18702a == aVar) {
                    throw e;
                }
                C4130u0.m6265i(getContext());
            }
        }
        return Unit.f64582a;
    }
}
