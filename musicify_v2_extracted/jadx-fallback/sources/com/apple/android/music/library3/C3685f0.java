package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3685f0 extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f44621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.q f44622b;

    public C3685f0(p506z0.InterfaceC7000t0 r1, U1.q r2) {
            r0 = this;
            r0.f44621a = r1
            r0.f44622b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r3 = this;
            z0.t0 r0 = r3.f44621a
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r2 = 1
            r1 = r1 ^ r2
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            U1.q r3 = r3.f44622b
            r3.f21820d = r2
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
