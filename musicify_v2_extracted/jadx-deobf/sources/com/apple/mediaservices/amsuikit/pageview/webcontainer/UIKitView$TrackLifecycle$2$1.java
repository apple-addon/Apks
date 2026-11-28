package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p355Qj.C4828D;
import p355Qj.InterfaceC4866h;
import p377S.InterfaceC5631t1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1", m24904f = "UIKitView.kt", m24905l = {C13449BR.isInitialized}, m24906m = "invokeSuspend")
public final class UIKitView$TrackLifecycle$2$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC4289c $density;
    final /* synthetic */ InterfaceC5631t1 $insets;
    int label;
    final /* synthetic */ UIKitView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitView$TrackLifecycle$2$1(InterfaceC5631t1 interfaceC5631t1, InterfaceC4289c interfaceC4289c, UIKitView uIKitView, Continuation<? super UIKitView$TrackLifecycle$2$1> continuation) {
        super(2, continuation);
        this.$insets = interfaceC5631t1;
        this.$density = interfaceC4289c;
        this.this$0 = uIKitView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$0(InterfaceC5631t1 interfaceC5631t1, InterfaceC4289c interfaceC4289c) {
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
        return C10076o.m14390t(Integer.valueOf(interfaceC5631t1.mo8134c(interfaceC4289c, enumC4300n)), Integer.valueOf(interfaceC5631t1.mo8135d(interfaceC4289c)), Integer.valueOf(interfaceC5631t1.mo8133b(interfaceC4289c, enumC4300n)), Integer.valueOf(interfaceC5631t1.mo8132a(interfaceC4289c)));
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UIKitView$TrackLifecycle$2$1(this.$insets, this.$density, this.this$0, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((UIKitView$TrackLifecycle$2$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            final InterfaceC5631t1 interfaceC5631t1 = this.$insets;
            final InterfaceC4289c interfaceC4289c = this.$density;
            C4828D c4828dM16686p = C12947Q0.m16686p(C12947Q0.m16685o(C0558f.m1097l(new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Q
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return UIKitView$TrackLifecycle$2$1.invokeSuspend$lambda$0(interfaceC5631t1, interfaceC4289c);
                }
            })), 1);
            final UIKitView uIKitView = this.this$0;
            InterfaceC4866h<? super Object> interfaceC4866h = new InterfaceC4866h() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$TrackLifecycle$2$1.2
                @Override // p355Qj.InterfaceC4866h
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((List<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(List<Integer> list, Continuation<? super Unit> continuation) {
                    uIKitView.getEvents().viewSafeAreaInsetsDidChange();
                    return Unit.f64582a;
                }
            };
            this.label = 1;
            if (c4828dM16686p.collect(interfaceC4866h, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
