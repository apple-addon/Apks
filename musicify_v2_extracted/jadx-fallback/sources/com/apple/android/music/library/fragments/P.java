package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f43956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f43957b;

    public P(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f43956a = r1
            r0.f43957b = r2
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r1 = this;
            int r0 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            z0.t0 r0 = r1.f43956a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r0 = r0 ^ 1
            z0.t0<java.lang.Boolean> r1 = r1.f43957b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
