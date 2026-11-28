package com.apple.android.music.common;

import androidx.fragment.app.ActivityC2871t;

/* JADX INFO: renamed from: com.apple.android.music.common.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3487q0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41689b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3487q0(Object obj, int i10) {
        super(0);
        this.f41688a = i10;
        this.f41689b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f41688a) {
            case 0:
                return ((androidx.lifecycle.g0) this.f41689b.getValue()).getViewModelStore();
            default:
                return ((ActivityC2871t) this.f41689b).getViewModelStore();
        }
    }
}
