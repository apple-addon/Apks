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
import p195J3.C2460I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22399eg;

/* JADX INFO: renamed from: com.apple.android.music.common.views.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOffFromDraggingState$1", m24904f = "VocalAttenuationControl.kt", m24905l = {532, 597}, m24906m = "invokeSuspend")
public final class C12095M0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f43576a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VocalAttenuationControl f43577b;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ VocalAttenuationControl f43578a;

        public a(VocalAttenuationControl vocalAttenuationControl) {
            this.f43578a = vocalAttenuationControl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f43578a.resetPivot();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.M0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ VocalAttenuationControl f43579a;

        public b(VocalAttenuationControl vocalAttenuationControl) {
            this.f43579a = vocalAttenuationControl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f43579a.f43708e.f73981a0.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f43579a.f43708e.f73980Z.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12095M0(VocalAttenuationControl vocalAttenuationControl, Continuation<? super C12095M0> continuation) {
        super(2, continuation);
        this.f43577b = vocalAttenuationControl;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12095M0(this.f43577b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12095M0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e0, code lost:
    
        if (com.apple.android.music.common.views.C12079G.m16142b(r8, true, r7) == r0) goto L34;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        VocalAttenuationControl.InterfaceC12108c onTouchStateListener;
        VocalAttenuationControl.InterfaceC12108c onTouchStateListener2;
        VocalAttenuationControl.InterfaceC12107b onStateTransitionListener;
        InterfaceC4124r0 interfaceC4124r0;
        ArrayList arrayListM16183i;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f43576a;
        VocalAttenuationControl vocalAttenuationControl = this.f43577b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
                if (((Boolean) obj).booleanValue()) {
                    vocalAttenuationControl.f43714l = false;
                    vocalAttenuationControl.setDraggingExpandCollapseComplete(false);
                    vocalAttenuationControl.setContentDescription(vocalAttenuationControl.getResources().getString(R.string.ax_va_control_off));
                    vocalAttenuationControl.setAccessibilityLiveRegion(0);
                    onTouchStateListener = vocalAttenuationControl.getOnTouchStateListener();
                    if (onTouchStateListener != null) {
                        ((C13760U) onTouchStateListener).m17429b(VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    onTouchStateListener2 = vocalAttenuationControl.getOnTouchStateListener();
                    if (onTouchStateListener2 != null) {
                        ((C13760U) onTouchStateListener2).m17428a(VocalAttenuationControl.EnumC12109d.OFF);
                    }
                    onStateTransitionListener = vocalAttenuationControl.getOnStateTransitionListener();
                    if (onStateTransitionListener != null) {
                        ((C13761V) onStateTransitionListener).m17431b(VocalAttenuationControl.EnumC12109d.OFF, VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
                    abstractC22399eg.f73981a0.setActivated(false);
                    abstractC22399eg.f73980Z.setActivated(false);
                    interfaceC4124r0 = vocalAttenuationControl.f43703Q;
                    if (interfaceC4124r0 != null) {
                        C2460I.m3873a(interfaceC4124r0, "Transitioning to OFF state; cancel the previous auto-off task");
                    }
                    vocalAttenuationControl.f43703Q = null;
                    arrayListM16183i = VocalAttenuationControl.m16183i(vocalAttenuationControl);
                    if (!arrayListM16183i.isEmpty()) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(arrayListM16183i);
                        animatorSet.addListener(new a(vocalAttenuationControl));
                        animatorSet.start();
                    }
                    ArrayList arrayListM16180f = VocalAttenuationControl.m16180f(vocalAttenuationControl, vocalAttenuationControl.f43711h, VocalAttenuationControl.f43689a0);
                    arrayListM16180f.addAll(VocalAttenuationControl.m16181g(vocalAttenuationControl, false));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(arrayListM16180f);
                    animatorSet2.addListener(new b(vocalAttenuationControl));
                    animatorSet2.start();
                    this.f43576a = 2;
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
            this.f43576a = 1;
            obj = C12079G.m16148h(mutableLiveData, lifecycleOwner, this);
            if (obj != enumC18475a) {
                if (((Boolean) obj).booleanValue()) {
                    vocalAttenuationControl.f43714l = false;
                    vocalAttenuationControl.setDraggingExpandCollapseComplete(false);
                    vocalAttenuationControl.setContentDescription(vocalAttenuationControl.getResources().getString(R.string.ax_va_control_off));
                    vocalAttenuationControl.setAccessibilityLiveRegion(0);
                    onTouchStateListener = vocalAttenuationControl.getOnTouchStateListener();
                    if (onTouchStateListener != null) {
                        ((C13760U) onTouchStateListener).m17429b(VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    onTouchStateListener2 = vocalAttenuationControl.getOnTouchStateListener();
                    if (onTouchStateListener2 != null) {
                        ((C13760U) onTouchStateListener2).m17428a(VocalAttenuationControl.EnumC12109d.OFF);
                    }
                    onStateTransitionListener = vocalAttenuationControl.getOnStateTransitionListener();
                    if (onStateTransitionListener != null) {
                        ((C13761V) onStateTransitionListener).m17431b(VocalAttenuationControl.EnumC12109d.OFF, VocalAttenuationControl.EnumC12109d.DRAGGING);
                    }
                    AbstractC22399eg abstractC22399eg2 = vocalAttenuationControl.f43708e;
                    abstractC22399eg2.f73981a0.setActivated(false);
                    abstractC22399eg2.f73980Z.setActivated(false);
                    interfaceC4124r0 = vocalAttenuationControl.f43703Q;
                    if (interfaceC4124r0 != null) {
                        C2460I.m3873a(interfaceC4124r0, "Transitioning to OFF state; cancel the previous auto-off task");
                    }
                    vocalAttenuationControl.f43703Q = null;
                    arrayListM16183i = VocalAttenuationControl.m16183i(vocalAttenuationControl);
                    if (!arrayListM16183i.isEmpty()) {
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(arrayListM16183i);
                        animatorSet3.addListener(new a(vocalAttenuationControl));
                        animatorSet3.start();
                    }
                    ArrayList arrayListM16180f2 = VocalAttenuationControl.m16180f(vocalAttenuationControl, vocalAttenuationControl.f43711h, VocalAttenuationControl.f43689a0);
                    arrayListM16180f2.addAll(VocalAttenuationControl.m16181g(vocalAttenuationControl, false));
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(arrayListM16180f2);
                    animatorSet4.addListener(new b(vocalAttenuationControl));
                    animatorSet4.start();
                    this.f43576a = 2;
                }
            }
            return enumC18475a;
        }
        return Unit.f64582a;
    }
}
