package com.apple.android.music.common.views;

import ai.C8541r;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.C13760U;
import com.apple.android.music.player.fragment.C13761V;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22399eg;
import p837qi.C22829a;

/* JADX INFO: renamed from: com.apple.android.music.common.views.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$collapseFromDraggingState$1", m24904f = "VocalAttenuationControl.kt", m24905l = {1150, 1196}, m24906m = "invokeSuspend")
public final class C12082H0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f43540a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VocalAttenuationControl f43541b;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.H0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ VocalAttenuationControl f43542a;

        public a(VocalAttenuationControl vocalAttenuationControl) {
            this.f43542a = vocalAttenuationControl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f43542a.resetPivot();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12082H0(VocalAttenuationControl vocalAttenuationControl, Continuation<? super C12082H0> continuation) {
        super(2, continuation);
        this.f43541b = vocalAttenuationControl;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12082H0(this.f43541b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12082H0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d5, code lost:
    
        if (com.apple.android.music.common.views.C12079G.m16142b(r1, true, r7) == r0) goto L28;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        VocalAttenuationControl.InterfaceC12108c onTouchStateListener;
        VocalAttenuationControl.InterfaceC12107b onStateTransitionListener;
        ArrayList arrayListM16183i;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f43540a;
        VocalAttenuationControl vocalAttenuationControl = this.f43541b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
                if (((Boolean) obj).booleanValue()) {
                    vocalAttenuationControl.f43714l = false;
                    vocalAttenuationControl.setDraggingExpandCollapseComplete(false);
                    vocalAttenuationControl.setContentDescription(vocalAttenuationControl.getResources().getString(R.string.ax_va_control_on_percent, new Integer(C22829a.m29134b(vocalAttenuationControl.sliderFraction * 100))));
                    vocalAttenuationControl.setAccessibilityLiveRegion(0);
                    onTouchStateListener = vocalAttenuationControl.getOnTouchStateListener();
                    if (onTouchStateListener != null) {
                        ((C13760U) onTouchStateListener).m17429b(VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    onStateTransitionListener = vocalAttenuationControl.getOnStateTransitionListener();
                    if (onStateTransitionListener != null) {
                        ((C13761V) onStateTransitionListener).m17431b(VocalAttenuationControl.EnumC12109d.f43717ON, VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
                    abstractC22399eg.f73981a0.setActivated(false);
                    abstractC22399eg.f73980Z.setActivated(false);
                    arrayListM16183i = VocalAttenuationControl.m16183i(vocalAttenuationControl);
                    if (!arrayListM16183i.isEmpty()) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(arrayListM16183i);
                        animatorSet.addListener(new a(vocalAttenuationControl));
                        animatorSet.start();
                    }
                    ArrayList arrayListM16180f = VocalAttenuationControl.m16180f(vocalAttenuationControl, vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on), VocalAttenuationControl.f43690b0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(arrayListM16180f);
                    animatorSet2.start();
                    this.f43540a = 2;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        int i11 = VocalAttenuationControl.f43685T;
        if (vocalAttenuationControl.f43714l) {
            MutableLiveData<Boolean> mutableLiveData = vocalAttenuationControl.f43716y;
            InterfaceC9131C lifecycleOwner = vocalAttenuationControl.getLifecycleOwner();
            this.f43540a = 1;
            obj = C12079G.m16148h(mutableLiveData, lifecycleOwner, this);
            if (obj != enumC18475a) {
                if (((Boolean) obj).booleanValue()) {
                    vocalAttenuationControl.f43714l = false;
                    vocalAttenuationControl.setDraggingExpandCollapseComplete(false);
                    vocalAttenuationControl.setContentDescription(vocalAttenuationControl.getResources().getString(R.string.ax_va_control_on_percent, new Integer(C22829a.m29134b(vocalAttenuationControl.sliderFraction * 100))));
                    vocalAttenuationControl.setAccessibilityLiveRegion(0);
                    onTouchStateListener = vocalAttenuationControl.getOnTouchStateListener();
                    if (onTouchStateListener != null) {
                        ((C13760U) onTouchStateListener).m17429b(VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    onStateTransitionListener = vocalAttenuationControl.getOnStateTransitionListener();
                    if (onStateTransitionListener != null) {
                        ((C13761V) onStateTransitionListener).m17431b(VocalAttenuationControl.EnumC12109d.f43717ON, VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    AbstractC22399eg abstractC22399eg2 = vocalAttenuationControl.f43708e;
                    abstractC22399eg2.f73981a0.setActivated(false);
                    abstractC22399eg2.f73980Z.setActivated(false);
                    arrayListM16183i = VocalAttenuationControl.m16183i(vocalAttenuationControl);
                    if (!arrayListM16183i.isEmpty()) {
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(arrayListM16183i);
                        animatorSet3.addListener(new a(vocalAttenuationControl));
                        animatorSet3.start();
                    }
                    ArrayList arrayListM16180f2 = VocalAttenuationControl.m16180f(vocalAttenuationControl, vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on), VocalAttenuationControl.f43690b0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(arrayListM16180f2);
                    animatorSet4.start();
                    this.f43540a = 2;
                }
            }
            return enumC18475a;
        }
        return Unit.f64582a;
    }
}
