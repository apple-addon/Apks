package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3677b0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f44568b;

    public /* synthetic */ C3677b0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44567a = r2
            r0.f44568b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f44567a
            switch(r0) {
                case 0: goto L22;
                case 1: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f44568b
            yi.e0 r1 = (p503yi.e0) r1
            java.lang.reflect.Type r1 = r1.b()
            kotlin.jvm.internal.l.d(r1)
            java.util.List r1 = Ki.C1633f.c(r1)
            return r1
        L15:
            java.lang.Object r1 = r1.f44568b
            sj.j$a r1 = (sj.j.a) r1
            vj.g r0 = r1.f75741g
            sj.j r1 = r1.f75744j
            java.util.Collection r1 = r0.g(r1)
            return r1
        L22:
            java.lang.Object r1 = r1.f44568b
            X.g r1 = (X.C2680g) r1
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
