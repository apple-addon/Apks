package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3469h0 extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f41630a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3469h0(p020ai.k kVar) {
        super(0);
        this.f41630a = kVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final androidx.lifecycle.f0 invoke() {
        return ((androidx.lifecycle.g0) this.f41630a.getValue()).getViewModelStore();
    }
}
