package com.apple.android.music.common;

import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;

/* JADX INFO: renamed from: com.apple.android.music.common.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3473j0 extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f41643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41644b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3473j0(ComponentCallbacksC2867o componentCallbacksC2867o, p020ai.k kVar) {
        super(0);
        this.f41643a = componentCallbacksC2867o;
        this.f41644b = kVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final androidx.lifecycle.e0.c invoke() {
        androidx.lifecycle.e0.c defaultViewModelProviderFactory;
        androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f41644b.getValue();
        InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
        if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
            return defaultViewModelProviderFactory;
        }
        androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = this.f41643a.getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory2;
    }
}
