package com.apple.mediaservices.amsuikit.modalbottomsheet;

import Nj.G;
import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal$startClosing$1", f = "ModalBottomSheetState.kt", l = {BR.drawableResId}, m = "invokeSuspend")
public final class ModalBottomSheetState$Modal$startClosing$1 extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModalBottomSheetState.BeforeModalClose<R> $beforeModalClose;
    final /* synthetic */ R $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetState$Modal$startClosing$1(ModalBottomSheetState.BeforeModalClose<R> beforeModalClose, R r10, Continuation<? super ModalBottomSheetState$Modal$startClosing$1> continuation) {
        super(2, continuation);
        this.$beforeModalClose = beforeModalClose;
        this.$result = r10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModalBottomSheetState$Modal$startClosing$1(this.$beforeModalClose, this.$result, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((ModalBottomSheetState$Modal$startClosing$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                p308oi.p action = this.$beforeModalClose.getAction();
                R r10 = this.$result;
                this.label = 1;
                if (action.invoke(r10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
        }
        return Unit.f62964a;
    }
}
