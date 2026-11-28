package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f51199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f51200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f51201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51202d;

    public /* synthetic */ W0(kotlin.jvm.internal.F r1, androidx.lifecycle.C r2, long r3, p308oi.a r5) {
            r0 = this;
            r0.<init>()
            r0.f51199a = r1
            r0.f51200b = r2
            r0.f51201c = r3
            r0.f51202d = r5
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            kotlin.jvm.internal.F r0 = r7.f51199a
            T r1 = r0.f62969a
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            r2 = 0
            if (r1 == 0) goto Lc
            r1.a(r2)
        Lc:
            androidx.lifecycle.C r1 = r7.f51200b
            androidx.lifecycle.x r1 = E.a.g(r1)
            com.apple.android.music.utils.a1 r3 = new com.apple.android.music.utils.a1
            oi.a r4 = r7.f51202d
            long r5 = r7.f51201c
            r3.<init>(r5, r4, r2)
            r7 = 3
            Nj.J0 r7 = Nj.C1699g.c(r1, r2, r2, r3, r7)
            r0.f62969a = r7
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
