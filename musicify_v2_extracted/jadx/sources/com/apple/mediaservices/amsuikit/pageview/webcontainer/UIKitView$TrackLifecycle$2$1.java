package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Qj.InterfaceC1833h;
import S.t1;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1", f = "UIKitView.kt", l = {BR.isInitialized}, m = "invokeSuspend")
public final class UIKitView$TrackLifecycle$2$1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
    final /* synthetic */ O1.c $density;
    final /* synthetic */ t1 $insets;
    int label;
    final /* synthetic */ UIKitView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitView$TrackLifecycle$2$1(t1 t1Var, O1.c cVar, UIKitView uIKitView, Continuation<? super UIKitView$TrackLifecycle$2$1> continuation) {
        super(2, continuation);
        this.$insets = t1Var;
        this.$density = cVar;
        this.this$0 = uIKitView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$0(t1 t1Var, O1.c cVar) {
        O1.n nVar = O1.n.Ltr;
        return p042bi.o.t(Integer.valueOf(t1Var.c(cVar, nVar)), Integer.valueOf(t1Var.d(cVar)), Integer.valueOf(t1Var.b(cVar, nVar)), Integer.valueOf(t1Var.a(cVar)));
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitView$TrackLifecycle$2$1(this.$insets, this.$density, this.this$0, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((UIKitView$TrackLifecycle$2$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            p020ai.r.b(obj);
            final t1 t1Var = this.$insets;
            final O1.c cVar = this.$density;
            Qj.D dP = Q0.p(Q0.o(C4.f.l(new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Q
                @Override // p308oi.a
                public final Object invoke() {
                    return UIKitView$TrackLifecycle$2$1.invokeSuspend$lambda$0(t1Var, cVar);
                }
            })), 1);
            final UIKitView uIKitView = this.this$0;
            InterfaceC1833h<? super Object> interfaceC1833h = new InterfaceC1833h() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1.2
                @Override // Qj.InterfaceC1833h
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((List<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(List<Integer> list, Continuation<? super Unit> continuation) {
                    uIKitView.getEvents().viewSafeAreaInsetsDidChange();
                    return Unit.f62964a;
                }
            };
            this.label = 1;
            if (dP.collect(interfaceC1833h, this) == aVar) {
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
