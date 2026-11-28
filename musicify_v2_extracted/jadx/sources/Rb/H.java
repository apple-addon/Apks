package Rb;

import Qj.InterfaceC1833h;
import android.content.Context;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$systemMotionEnabledFlow$2", f = "Utils.kt", l = {BR.isTrackActionVisible}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f16988c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(Context context, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f16988c = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        H h3 = new H(this.f16988c, continuation);
        h3.f16987b = obj;
        return h3;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((H) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16986a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f16987b;
            Context context = this.f16988c;
            kotlin.jvm.internal.l.d(context);
            Boolean boolValueOf = Boolean.valueOf(I.b(context));
            this.f16986a = 1;
            if (interfaceC1833h.emit(boolValueOf, this) == aVar) {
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
