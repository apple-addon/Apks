package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3487q0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41689b;

    public /* synthetic */ C3487q0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f41688a = r2
            r0.f41689b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f41688a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f41689b
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            androidx.lifecycle.f0 r1 = r1.getViewModelStore()
            return r1
        Le:
            java.lang.Object r1 = r1.f41689b
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            androidx.lifecycle.f0 r1 = r1.getViewModelStore()
            return r1
    }
}
