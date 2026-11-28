package p456wa;

import C4.f;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.m0;
import U.L;
import com.apple.android.music.playback.BR;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p033b9.e0;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayUtil$transformTopBackgroundShaderOnListScroll$1$1", f = "ReplayUtil.kt", l = {BR.isPreviewPlaying}, m = "invokeSuspend")
public final class C0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f81867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f81868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6995q0 f81869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6995q0 f81870e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f81871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f81872b;

        public a(InterfaceC6995q0 interfaceC6995q0, InterfaceC6995q0 interfaceC6995q1) {
            this.f81871a = interfaceC6995q0;
            this.f81872b = interfaceC6995q1;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            this.f81871a.o(1.0f - fFloatValue);
            this.f81872b.o((-1) * fFloatValue2);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(L l, InterfaceC6996r0 interfaceC6996r0, InterfaceC6995q0 interfaceC6995q0, InterfaceC6995q0 interfaceC6995q1, Continuation continuation) {
        super(2, continuation);
        this.f81867b = l;
        this.f81868c = interfaceC6996r0;
        this.f81869d = interfaceC6995q0;
        this.f81870e = interfaceC6995q1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0(this.f81867b, this.f81868c, this.f81869d, this.f81870e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f81866a;
        if (i10 == 0) {
            r.b(obj);
            m0 m0VarL = f.l(new e0(this.f81867b, this.f81868c, 1));
            a aVar2 = new a(this.f81869d, this.f81870e);
            this.f81866a = 1;
            Object objCollect = m0VarL.collect(new D0(aVar2), this);
            if (objCollect != aVar) {
                objCollect = Unit.f62964a;
            }
            if (objCollect == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
