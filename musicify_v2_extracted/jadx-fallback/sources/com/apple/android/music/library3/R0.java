package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R0 implements p308oi.l<java.lang.Integer, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X2.y f44509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44510b;

    public R0(X2.y r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f44509a = r1
            r0.f44510b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Integer r3) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.util.List r1 = r2.f44510b
            java.lang.Object r3 = r1.get(r3)
            X2.y r2 = r2.f44509a
            java.lang.Object r2 = r2.invoke(r0, r3)
            return r2
    }
}
