package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1848x<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f16249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h<T> f16250b;

    /* JADX INFO: renamed from: Qj.x$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", f = "Emitters.kt", l = {BR.horizontalMarginOverride}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1848x<T> f16252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16253c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C1848x<? super T> c1848x, Continuation<? super a> continuation) {
            super(continuation);
            this.f16252b = c1848x;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16251a = obj;
            this.f16253c |= Integer.MIN_VALUE;
            return this.f16252b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1848x(kotlin.jvm.internal.B b10, InterfaceC1833h<? super T> interfaceC1833h) {
        this.f16249a = b10;
        this.f16250b = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16253c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16253c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16251a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16253c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            this.f16249a.f62965a = false;
            aVar.f16253c = 1;
            if (this.f16250b.emit(t9, aVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
