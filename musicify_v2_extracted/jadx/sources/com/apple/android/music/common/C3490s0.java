package com.apple.android.music.common;

import androidx.lifecycle.InterfaceC2919q;

/* JADX INFO: renamed from: com.apple.android.music.common.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3490s0 extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f41764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41765b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3490s0(BaseActivityFragment baseActivityFragment, p020ai.k kVar) {
        super(0);
        this.f41764a = baseActivityFragment;
        this.f41765b = kVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final androidx.lifecycle.e0.c invoke() {
        androidx.lifecycle.e0.c defaultViewModelProviderFactory;
        androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f41765b.getValue();
        InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
        if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
            return defaultViewModelProviderFactory;
        }
        androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = this.f41764a.getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory2;
    }
}
