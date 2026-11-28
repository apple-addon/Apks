package com.apple.android.music.utils;

import Qj.InterfaceC1833h;
import Sb.C2263p5;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.ExtensionsKt$observeNotification$1", f = "Extensions.kt", l = {BR.hideEndMargin}, m = "invokeSuspend")
public final class C4154i0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2263p5 f51299b;

    /* JADX INFO: renamed from: com.apple.android.music.utils.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2263p5 f51300a;

        public a(C2263p5 c2263p5) {
            this.f51300a = c2263p5;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            this.f51300a.invoke((P9.a) obj);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4154i0(C2263p5 c2263p5, Continuation continuation) {
        super(2, continuation);
        this.f51299b = c2263p5;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4154i0(this.f51299b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4154i0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51298a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            P9.f.f15333a.getClass();
            Qj.k0 k0Var = P9.f.f15342j;
            a aVar2 = new a(this.f51299b);
            this.f51298a = 1;
            if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }
}
