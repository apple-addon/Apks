package Qj;

import Nj.C1727u0;
import Rj.C2043a;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", l = {BR.genre}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<InterfaceC1833h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<Object> f15998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlaylistViewModel.p.a f15999d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1833h<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlaylistViewModel.p.a f16000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f16001b;

        /* JADX INFO: renamed from: Qj.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "Limit.kt", l = {132}, m = "emit")
        public static final class C0172a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f16002a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f16003b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f16004c;

            public C0172a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f16003b = obj;
                this.f16004c |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(PlaylistViewModel.p.a aVar, InterfaceC1833h interfaceC1833h) {
            this.f16000a = aVar;
            this.f16001b = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            C0172a c0172a;
            if (continuation instanceof C0172a) {
                c0172a = (C0172a) continuation;
                int i10 = c0172a.f16004c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0172a.f16004c = i10 - Integer.MIN_VALUE;
                } else {
                    c0172a = new C0172a(continuation);
                }
            } else {
                c0172a = new C0172a(continuation);
            }
            Object objInvoke = c0172a.f16003b;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0172a.f16004c;
            if (i11 == 0) {
                p020ai.r.b(objInvoke);
                c0172a.f16002a = this;
                c0172a.f16004c = 1;
                objInvoke = this.f16000a.invoke(this.f16001b, obj, c0172a);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c0172a.f16002a;
                p020ai.r.b(objInvoke);
            }
            if (((Boolean) objInvoke).booleanValue()) {
                return Unit.f62964a;
            }
            throw new C2043a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(InterfaceC1832g interfaceC1832g, PlaylistViewModel.p.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f15998c = interfaceC1832g;
        this.f15999d = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M m10 = new M(this.f15998c, this.f15999d, continuation);
        m10.f15997b = obj;
        return m10;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((M) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15996a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f15997b;
            InterfaceC1832g<Object> interfaceC1832g = this.f15998c;
            a aVar3 = new a(this.f15999d, interfaceC1833h);
            try {
                this.f15997b = aVar3;
                this.f15996a = 1;
                if (interfaceC1832g.collect(aVar3, this) == aVar2) {
                    return aVar2;
                }
            } catch (C2043a e10) {
                e = e10;
                aVar = aVar3;
                if (e.f18461a == aVar) {
                    throw e;
                }
                C1727u0.i(getContext());
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) this.f15997b;
            try {
                p020ai.r.b(obj);
            } catch (C2043a e11) {
                e = e11;
                if (e.f18461a == aVar) {
                    throw e;
                }
                C1727u0.i(getContext());
            }
        }
        return Unit.f62964a;
    }
}
