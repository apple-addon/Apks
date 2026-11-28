package com.apple.android.music.common.views;

import ai.C8541r;
import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import bi.C10076o;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p281N7.C3926b;
import p292Nj.InterfaceC4052G;
import p338Q2.AbstractC4721b;
import p338Q2.C4722c;
import p338Q2.C4723d;
import p338Q2.C4724e;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22399eg;
import p837qi.C22829a;

/* JADX INFO: renamed from: com.apple.android.music.common.views.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$expandToDraggingState$1", m24904f = "VocalAttenuationControl.kt", m24905l = {1117, 1134}, m24906m = "invokeSuspend")
public final class C12090L0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f43557a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VocalAttenuationControl f43558b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12090L0(VocalAttenuationControl vocalAttenuationControl, Continuation continuation) {
        super(2, continuation);
        this.f43558b = vocalAttenuationControl;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12090L0(this.f43558b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12090L0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0187, code lost:
    
        if (com.apple.android.music.common.views.C12079G.m16142b(r3, true, r16) == r1) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f43557a;
        final VocalAttenuationControl vocalAttenuationControl = this.f43558b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        MaskingView vocalOn = vocalAttenuationControl.f43708e.f73981a0;
        C19981l.m26524f(vocalOn, "vocalOn");
        ArrayList arrayListM16184j = VocalAttenuationControl.m16184j(vocalAttenuationControl, 1.0f, 0.95f, vocalOn, 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayListM16184j);
        animatorSet.start();
        this.f43557a = 1;
        if (C12079G.m16142b(animatorSet, true, this) != enumC18475a) {
        }
        return enumC18475a;
        MaskingView vocalOn2 = vocalAttenuationControl.f43708e.f73981a0;
        C19981l.m26524f(vocalOn2, "vocalOn");
        ArrayList arrayListM16184j2 = VocalAttenuationControl.m16184j(vocalAttenuationControl, 0.95f, 1.0f, vocalOn2, 1.0f, 1.0f);
        AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
        C4722c c4722c = new C4722c(abstractC22399eg.f73979Y.getHeight());
        C4724e c4724e = new C4724e(VocalAttenuationControl.f43694f0);
        c4724e.m7020a(0.78f);
        c4724e.m7021b(750.0f);
        C4723d c4723d = new C4723d(c4722c);
        c4723d.f15823a = 0.0f;
        c4723d.f15830h = 0.0f;
        c4723d.f15839s = c4724e;
        c4723d.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.F0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11) {
                ConstraintLayout imageContainer = vocalAttenuationControl.f43708e.f73979Y;
                C19981l.m26524f(imageContainer, "imageContainer");
                ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = C22829a.m29134b(f10);
                imageContainer.setLayoutParams(layoutParams);
            }
        });
        C3926b c3926b = new C3926b(c4723d, null);
        C4722c c4722c2 = new C4722c(abstractC22399eg.f73979Y.getWidth());
        C4724e c4724e2 = new C4724e(VocalAttenuationControl.f43695g0);
        c4724e2.m7020a(0.78f);
        c4724e2.m7021b(750.0f);
        C4723d c4723d2 = new C4723d(c4722c2);
        c4723d2.f15823a = 0.0f;
        c4723d2.f15830h = 0.0f;
        c4723d2.f15839s = c4724e2;
        c4723d2.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.G0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11) {
                ConstraintLayout imageContainer = vocalAttenuationControl.f43708e.f73979Y;
                C19981l.m26524f(imageContainer, "imageContainer");
                ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = C22829a.m29134b(f10);
                imageContainer.setLayoutParams(layoutParams);
            }
        });
        C3926b c3926b2 = new C3926b(c4723d2, null);
        C4722c c4722c3 = new C4722c(abstractC22399eg.f73978X.getRadius());
        C4724e c4724e3 = new C4724e(VocalAttenuationControl.f43691c0);
        c4724e3.m7020a(0.78f);
        c4724e3.m7021b(750.0f);
        C4723d c4723d3 = new C4723d(c4722c3);
        c4723d3.f15823a = 0.0f;
        c4723d3.f15830h = 0.0f;
        c4723d3.f15839s = c4724e3;
        c4723d3.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.u0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11) {
                vocalAttenuationControl.f43708e.f73978X.setRadius(f10);
            }
        });
        C3926b c3926b3 = new C3926b(c4723d3, null);
        Drawable drawableMask = abstractC22399eg.f73981a0.getDrawableMask();
        C4722c c4722c4 = new C4722c(drawableMask != null ? drawableMask.getIntrinsicHeight() : 0.0f);
        C4724e c4724e4 = new C4724e(VocalAttenuationControl.f43693e0);
        c4724e4.m7020a(0.78f);
        c4724e4.m7021b(750.0f);
        C4723d c4723d4 = new C4723d(c4722c4);
        c4723d4.f15823a = 0.0f;
        c4723d4.f15830h = 0.0f;
        c4723d4.f15839s = c4724e4;
        c4723d4.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.v0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11) {
                MaskingView maskingView = vocalAttenuationControl.f43708e.f73981a0;
                maskingView.setMaskWidth(Integer.valueOf(C22829a.m29134b(f10)));
                maskingView.setMaskHeight(Integer.valueOf(C22829a.m29134b(f10)));
            }
        });
        C3926b c3926b4 = new C3926b(c4723d4, null);
        C4722c c4722c5 = new C4722c(0.0f);
        C4724e c4724e5 = new C4724e(1.0f);
        c4724e5.m7020a(1.0f);
        c4724e5.m7021b(750.0f);
        C4723d c4723d5 = new C4723d(c4722c5);
        c4723d5.f15832j = 0.00390625f;
        c4723d5.f15823a = 0.0f;
        c4723d5.f15830h = 0.0f;
        c4723d5.f15829g = 1.0f;
        c4723d5.f15839s = c4724e5;
        c4723d5.m7012b(new C12088K0(vocalAttenuationControl));
        arrayListM16184j2.addAll(C10076o.m14390t(c3926b2, c3926b, c3926b3, c3926b4, new C3926b(c4723d5, null)));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayListM16184j2);
        animatorSet2.start();
        this.f43557a = 2;
    }
}
