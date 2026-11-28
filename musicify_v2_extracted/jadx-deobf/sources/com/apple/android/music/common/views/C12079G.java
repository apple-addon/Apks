package com.apple.android.music.common.views;

import ai.C8541r;
import android.animation.Animator;
import android.view.View;
import androidx.databinding.C8874c;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.player.C13653e;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p292Nj.C4111l;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.views.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12079G {
    /* JADX INFO: renamed from: a */
    public static final Object m16141a(C2806x c2806x, AbstractC18781i abstractC18781i) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        C12135h c12135h = new C12135h(c2806x, c4111l);
        C12133g c12133g = new C12133g(c12135h, c4111l);
        c4111l.m6247u(new C12131f(c12135h, c12133g));
        C13653e.m17282E(c12135h);
        C13653e.m17283F(c12133g);
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m16142b(Animator animator, boolean z10, AbstractC18781i abstractC18781i) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        c4111l.m6247u(new C12143l(animator, z10));
        animator.addListener(new C12145m(c4111l));
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m16143c(RecyclerView.AbstractC9405f abstractC9405f, long j10, AbstractC18781i abstractC18781i) throws Throwable {
        C12125c c12125c = new C12125c(abstractC9405f, j10);
        int iIntValue = ((Number) c12125c.invoke(new Integer(0), new Integer(abstractC9405f.mo8627d()))).intValue();
        if (iIntValue >= 0) {
            return new Integer(iIntValue);
        }
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        C12149o c12149o = new C12149o(abstractC9405f, c12125c, j10, c4111l);
        c4111l.m6247u(new C12147n(abstractC9405f, c12149o));
        abstractC9405f.m13538t(c12149o);
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m16144d(MusicContentFragment musicContentFragment, AbstractC18781i abstractC18781i) throws Throwable {
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f42636c;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f55859n0 == 3) {
            return Unit.f64582a;
        }
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        C12161u c12161u = new C12161u(c4111l);
        C20390b.m26863b().m26871j(0, c12161u, false);
        c4111l.m6247u(new C12159t(c12161u));
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m16145e(ViewDataBinding viewDataBinding, AbstractC18781i abstractC18781i) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        C12169y c12169y = new C12169y(viewDataBinding, c4111l);
        c4111l.m6247u(new C12167x(viewDataBinding, c12169y));
        if (viewDataBinding.f31018e == null) {
            viewDataBinding.f31018e = new C8874c<>(ViewDataBinding.f31010U);
        }
        viewDataBinding.f31018e.m11702a(c12169y);
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m16146f(String str, InterfaceC21222a interfaceC21222a, AbstractC18775c abstractC18775c) {
        C12171z c12171z;
        if (abstractC18775c instanceof C12171z) {
            c12171z = (C12171z) abstractC18775c;
            int i10 = c12171z.f43890c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12171z.f43890c = i10 - Integer.MIN_VALUE;
            } else {
                c12171z = new C12171z(abstractC18775c);
            }
        } else {
            c12171z = new C12171z(abstractC18775c);
        }
        Object obj = c12171z.f43889b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12171z.f43890c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c12171z.f43888a = interfaceC21222a;
            c12171z.f43890c = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(c12171z));
            c4111l.m6245s();
            C12043B c12043b = new C12043B(str, c4111l);
            c4111l.m6247u(new C12040A(str, c12043b));
            C13653e.m17283F(c12043b);
            try {
                interfaceC21222a.invoke();
                if (c4111l.m6244r() == enumC18475a) {
                    return enumC18475a;
                }
            } catch (Throwable th2) {
                C13653e.m17285H(c12043b);
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.lifecycle.K, com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$2$observer$1] */
    /* JADX INFO: renamed from: g */
    public static final Object m16147g(final AbstractC9138H abstractC9138H, InterfaceC9131C interfaceC9131C, AbstractC18775c abstractC18775c) throws Throwable {
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        ?? r10 = new InterfaceC9141K<Object>() { // from class: com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$2$observer$1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Object value) {
                abstractC9138H.removeObserver(this);
                c4111l.resumeWith(value);
            }
        };
        c4111l.m6247u(new C12055D(abstractC9138H, r10));
        if (interfaceC9131C != null) {
            abstractC9138H.observe(interfaceC9131C, r10);
        } else {
            abstractC9138H.observeForever(r10);
        }
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m16148h(final MutableLiveData mutableLiveData, InterfaceC9131C interfaceC9131C, AbstractC18781i abstractC18781i) throws Throwable {
        final Boolean bool = Boolean.TRUE;
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        InterfaceC9141K<Object> interfaceC9141K = new InterfaceC9141K<Object>() { // from class: com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$4$observer$1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Object value) {
                if (C19981l.m26521c(value, bool)) {
                    mutableLiveData.removeObserver(this);
                    c4111l.resumeWith(value);
                }
            }
        };
        c4111l.m6247u(new C12058E(mutableLiveData, 0, interfaceC9141K));
        if (interfaceC9131C != null) {
            mutableLiveData.observe(interfaceC9131C, interfaceC9141K);
        } else {
            mutableLiveData.observeForever(interfaceC9141K);
        }
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.lifecycle.K, com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1] */
    /* JADX INFO: renamed from: i */
    public static final Object m16149i(final ComponentCallbacksC9028o componentCallbacksC9028o, AbstractC18781i abstractC18781i) {
        InterfaceC9131C value = componentCallbacksC9028o.getViewLifecycleOwnerLiveData().getValue();
        if (value != null) {
            return value;
        }
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        ?? r10 = new InterfaceC9141K<InterfaceC9131C>() { // from class: com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(InterfaceC9131C value2) {
                if (value2 != null) {
                    componentCallbacksC9028o.getViewLifecycleOwnerLiveData().removeObserver(this);
                    if (c4111l.isActive()) {
                        c4111l.resumeWith(value2);
                    }
                }
            }
        };
        componentCallbacksC9028o.getViewLifecycleOwnerLiveData().observe(componentCallbacksC9028o, r10);
        c4111l.m6247u(new C12075F(componentCallbacksC9028o, r10));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }
}
