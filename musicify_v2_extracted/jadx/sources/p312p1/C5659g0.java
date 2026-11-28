package p312p1;

import C4.f;
import Qj.m0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: p1.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", f = "PlatformTextInputModifierNode.kt", l = {BR.isLoading}, m = "invokeSuspend", v = 1)
public final class C5659g0 extends i implements p<Unit, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5663i0 f67910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0 f67911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V0 f67912d;

    /* JADX INFO: renamed from: p1.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<O0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5663i0 f67913a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5663i0 c5663i0) {
            super(0);
            this.f67913a = c5663i0;
        }

        @Override // p308oi.a
        public final O0 invoke() {
            this.f67913a.getClass();
            throw null;
        }
    }

    /* JADX INFO: renamed from: p1.g0$b */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", f = "PlatformTextInputModifierNode.kt", l = {BR.isLyricRtl}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<O0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f67915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ P0 f67916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ V0 f67917d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(P0 p8, V0 v9, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f67916c = p8;
            this.f67917d = v9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f67916c, this.f67917d, continuation);
            bVar.f67915b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
            return ((b) create(o10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f67914a;
            if (i10 == 0) {
                r.b(obj);
                O0 o10 = (O0) this.f67915b;
                this.f67914a = 1;
                if (o10.a() == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5659g0(C5663i0 c5663i0, P0 p8, V0 v9, Continuation<? super C5659g0> continuation) {
        super(2, continuation);
        this.f67910b = c5663i0;
        this.f67911c = p8;
        this.f67912d = v9;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5659g0(this.f67910b, this.f67911c, this.f67912d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Unit unit, Continuation<?> continuation) {
        return ((C5659g0) create(unit, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f67909a;
        if (i10 == 0) {
            r.b(obj);
            m0 m0VarL = f.l(new a(this.f67910b));
            b bVar = new b(this.f67911c, this.f67912d, null);
            this.f67909a = 1;
            if (Q0.k(m0VarL, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new IllegalStateException("Interceptors flow should never terminate.");
    }
}
