package com.apple.mediaservices.amsuikit.modalbottomsheet;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal$startClosing$1", m24904f = "ModalBottomSheetState.kt", m24905l = {C13449BR.drawableResId}, m24906m = "invokeSuspend")
public final class ModalBottomSheetState$Modal$startClosing$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModalBottomSheetState.BeforeModalClose<R> $beforeModalClose;
    final /* synthetic */ R $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetState$Modal$startClosing$1(ModalBottomSheetState.BeforeModalClose<R> beforeModalClose, R r10, Continuation<? super ModalBottomSheetState$Modal$startClosing$1> continuation) {
        super(2, continuation);
        this.$beforeModalClose = beforeModalClose;
        this.$result = r10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModalBottomSheetState$Modal$startClosing$1(this.$beforeModalClose, this.$result, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((ModalBottomSheetState$Modal$startClosing$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC21237p action = this.$beforeModalClose.getAction();
                R r10 = this.$result;
                this.label = 1;
                if (action.invoke(r10, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
        }
        return Unit.f64582a;
    }
}
