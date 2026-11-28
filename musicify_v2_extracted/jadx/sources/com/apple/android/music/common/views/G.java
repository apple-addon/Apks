package com.apple.android.music.common.views;

import J4.C1483x;
import Nj.C1709l;
import android.animation.Animator;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.player.C3890e;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {
    public static final Object a(C1483x c1483x, p150gi.i iVar) throws Throwable {
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
        c1709l.s();
        C3542h c3542h = new C3542h(c1483x, c1709l);
        C3540g c3540g = new C3540g(c3542h, c1709l);
        c1709l.u(new C3538f(c3542h, c3540g));
        C3890e.E(c3542h);
        C3890e.F(c3540g);
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public static final Object b(Animator animator, boolean z10, p150gi.i iVar) throws Throwable {
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
        c1709l.s();
        c1709l.u(new C3550l(animator, z10));
        animator.addListener(new C3552m(c1709l));
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    public static final Object c(RecyclerView.f fVar, long j10, p150gi.i iVar) throws Throwable {
        C3532c c3532c = new C3532c(fVar, j10);
        int iIntValue = ((Number) c3532c.invoke(new Integer(0), new Integer(fVar.d()))).intValue();
        if (iIntValue >= 0) {
            return new Integer(iIntValue);
        }
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
        c1709l.s();
        C3556o c3556o = new C3556o(fVar, c3532c, j10, c1709l);
        c1709l.u(new C3554n(fVar, c3556o));
        fVar.t(c3556o);
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public static final Object d(MusicContentFragment musicContentFragment, p150gi.i iVar) throws Throwable {
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f41444c;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f54409n0 == 3) {
            return Unit.f62964a;
        }
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
        c1709l.s();
        C3561u c3561u = new C3561u(c1709l);
        p248lh.b.b().j(0, c3561u, false);
        c1709l.u(new C3560t(c3561u));
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    public static final Object e(ViewDataBinding viewDataBinding, p150gi.i iVar) throws Throwable {
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
        c1709l.s();
        C3565y c3565y = new C3565y(viewDataBinding, c1709l);
        c1709l.u(new C3564x(viewDataBinding, c3565y));
        if (viewDataBinding.f30565e == null) {
            viewDataBinding.f30565e = new androidx.databinding.c<>(ViewDataBinding.f30557U);
        }
        viewDataBinding.f30565e.a(c3565y);
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(String str, p308oi.a aVar, p150gi.c cVar) {
        C3566z c3566z;
        if (cVar instanceof C3566z) {
            c3566z = (C3566z) cVar;
            int i10 = c3566z.f42684c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3566z.f42684c = i10 - Integer.MIN_VALUE;
            } else {
                c3566z = new C3566z(cVar);
            }
        } else {
            c3566z = new C3566z(cVar);
        }
        Object obj = c3566z.f42683b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3566z.f42684c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            c3566z.f42682a = aVar;
            c3566z.f42684c = 1;
            C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(c3566z));
            c1709l.s();
            B b10 = new B(str, c1709l);
            c1709l.u(new A(str, b10));
            C3890e.F(b10);
            try {
                aVar.invoke();
                if (c1709l.r() == aVar2) {
                    return aVar2;
                }
            } catch (Throwable th2) {
                C3890e.H(b10);
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.lifecycle.K, com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$2$observer$1] */
    public static final Object g(final androidx.lifecycle.H h3, androidx.lifecycle.C c10, p150gi.c cVar) throws Throwable {
        final C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(cVar));
        c1709l.s();
        ?? r10 = new androidx.lifecycle.K<Object>() { // from class: com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$2$observer$1
            @Override // androidx.lifecycle.K
            public void onChanged(Object value) {
                h3.removeObserver(this);
                c1709l.resumeWith(value);
            }
        };
        c1709l.u(new D(h3, r10));
        if (c10 != null) {
            h3.observe(c10, r10);
        } else {
            h3.observeForever(r10);
        }
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public static final Object h(final MutableLiveData mutableLiveData, androidx.lifecycle.C c10, p150gi.i iVar) throws Throwable {
        final Boolean bool = Boolean.TRUE;
        final C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
        c1709l.s();
        androidx.lifecycle.K<Object> k10 = new androidx.lifecycle.K<Object>() { // from class: com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitValue$4$observer$1
            @Override // androidx.lifecycle.K
            public void onChanged(Object value) {
                if (kotlin.jvm.internal.l.c(value, bool)) {
                    mutableLiveData.removeObserver(this);
                    c1709l.resumeWith(value);
                }
            }
        };
        c1709l.u(new E(mutableLiveData, 0, k10));
        if (c10 != null) {
            mutableLiveData.observe(c10, k10);
        } else {
            mutableLiveData.observeForever(k10);
        }
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.lifecycle.K, com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1] */
    public static final Object i(final ComponentCallbacksC2867o componentCallbacksC2867o, p150gi.i iVar) {
        androidx.lifecycle.C value = componentCallbacksC2867o.getViewLifecycleOwnerLiveData().getValue();
        if (value != null) {
            return value;
        }
        final C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(iVar));
        c1709l.s();
        ?? r10 = new androidx.lifecycle.K<androidx.lifecycle.C>() { // from class: com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1
            @Override // androidx.lifecycle.K
            public void onChanged(androidx.lifecycle.C value2) {
                if (value2 != null) {
                    componentCallbacksC2867o.getViewLifecycleOwnerLiveData().removeObserver(this);
                    if (c1709l.isActive()) {
                        c1709l.resumeWith(value2);
                    }
                }
            }
        };
        componentCallbacksC2867o.getViewLifecycleOwnerLiveData().observe(componentCallbacksC2867o, r10);
        c1709l.u(new F(componentCallbacksC2867o, r10));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }
}
