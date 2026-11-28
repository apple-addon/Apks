package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51166b;

    public /* synthetic */ Q0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f51165a = r2
            r0.f51166b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f51165a
            switch(r0) {
                case 0: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.f51166b
            java.util.List r1 = (java.util.List) r1
            r1.get(r2)
            r1 = -9223372036854775808
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            return r1
        L19:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f51166b
            com.apple.android.music.utils.R0 r1 = (com.apple.android.music.utils.R0) r1
            r1.dispose()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
