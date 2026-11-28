package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.B f40324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p452w6.c, kotlin.Unit> f40325b;

    public A(com.apple.android.music.common.B r1, p308oi.l<? super p452w6.c, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f40324a = r1
            r0.f40325b = r2
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r2) {
            r1 = this;
            w6.c r2 = (p452w6.c) r2
            com.apple.android.music.common.B r0 = r1.f40324a
            java.lang.String r0 = r0.f40332d
            if (r2 == 0) goto Lb
            w6.c$a r0 = r2.f80338a
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.util.Objects.toString(r0)
            oi.l<w6.c, kotlin.Unit> r1 = r1.f40325b
            r1.invoke(r2)
            return
    }
}
