package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f38683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38684b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(ComponentCallbacksC2867o componentCallbacksC2867o, p020ai.k kVar) {
        super(0);
        this.f38683a = componentCallbacksC2867o;
        this.f38684b = kVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final androidx.lifecycle.e0.c invoke() {
        androidx.lifecycle.e0.c defaultViewModelProviderFactory;
        androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38684b.getValue();
        InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
        if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
            return defaultViewModelProviderFactory;
        }
        androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = this.f38683a.getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory2;
    }
}
