package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f51190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C2925x f51191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f51192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f51193d;

    public /* synthetic */ V0(kotlin.jvm.internal.F r1, androidx.lifecycle.C2925x r2, long r3, p308oi.l r5) {
            r0 = this;
            r0.<init>()
            r0.f51190a = r1
            r0.f51191b = r2
            r0.f51192c = r3
            r0.f51193d = r5
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            kotlin.jvm.internal.F r0 = r9.f51190a
            T r1 = r0.f62969a
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            r2 = 0
            if (r1 == 0) goto Lc
            r1.a(r2)
        Lc:
            com.apple.android.music.utils.Y0 r3 = new com.apple.android.music.utils.Y0
            oi.l r6 = r9.f51193d
            long r4 = r9.f51192c
            r8 = 0
            r7 = r10
            r3.<init>(r4, r6, r7, r8)
            androidx.lifecycle.x r9 = r9.f51191b
            r10 = 3
            Nj.J0 r9 = Nj.C1699g.c(r9, r2, r2, r3, r10)
            r0.f62969a = r9
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
