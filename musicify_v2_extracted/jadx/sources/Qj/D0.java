package Qj;

import T4.C2355e;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0<T> implements n0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f15945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2355e f15946b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", l = {BR.spotlightTitle}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ D0<T> f15948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15949c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(D0<T> d10, Continuation<? super a> continuation) {
            super(continuation);
            this.f15948b = d10;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15947a = obj;
            this.f15949c |= Integer.MIN_VALUE;
            return this.f15948b.collect(null, this);
        }
    }

    public D0(o0 o0Var, C2355e c2355e) {
        this.f15945a = o0Var;
        this.f15946b = c2355e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<?> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15949c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15949c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f15947a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15949c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            C0 c10 = new C0(interfaceC1833h, this.f15946b);
            aVar.f15949c = 1;
            if (o0.l(this.f15945a, c10, aVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }

    @Override // Qj.n0
    public final List<T> d() {
        return this.f15945a.d();
    }
}
