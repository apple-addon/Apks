package com.apple.android.music.common;

import androidx.lifecycle.InterfaceC2919q;

/* JADX INFO: renamed from: com.apple.android.music.common.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3471i0 extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f41637a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3471i0(p020ai.k kVar) {
        super(0);
        this.f41637a = kVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final p374s3.a invoke() {
        androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f41637a.getValue();
        InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
        return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
    }
}
