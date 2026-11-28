package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51284b;

    public /* synthetic */ h1(android.content.Context r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f51283a = r1
            r0.f51284b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            android.graphics.fonts.Font$Builder r2 = new android.graphics.fonts.Font$Builder
            android.content.Context r0 = r1.f51283a
            android.content.res.Resources r0 = r0.getResources()
            int r1 = r1.f51284b
            r2.<init>(r0, r1)
            android.graphics.fonts.Font r1 = r2.build()
            return r1
    }
}
