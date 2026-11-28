package p263mc;

import Nj.G;
import X2.r;
import Z2.AbstractC2753f0;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: mc.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$setDataSource$3", f = "BaseConfigurableWidgetRepository.kt", l = {96}, m = "invokeSuspend")
public final class C5488g extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5489h f65366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f65367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f65368d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5488g(AbstractC5489h abstractC5489h, Context context, r rVar, Continuation<? super C5488g> continuation) {
        super(2, continuation);
        this.f65366b = abstractC5489h;
        this.f65367c = context;
        this.f65368d = rVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5488g(this.f65366b, this.f65367c, this.f65368d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5488g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f65365a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            AbstractC2753f0 abstractC2753f0E = this.f65366b.e();
            this.f65365a = 1;
            if (abstractC2753f0E.f(this.f65367c, this.f65368d, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
