package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3704p implements p308oi.p<V.InterfaceC2532x, java.lang.Integer, V.C2512c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.C3692j f44749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44750b;

    public C3704p(com.apple.android.music.library3.C3692j r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f44749a = r1
            r0.f44750b = r2
            return
    }

    @Override // p308oi.p
    public final V.C2512c invoke(V.InterfaceC2532x r3, java.lang.Integer r4) {
            r2 = this;
            V.x r3 = (V.InterfaceC2532x) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.util.List r1 = r2.f44750b
            java.lang.Object r4 = r1.get(r4)
            com.apple.android.music.library3.j r2 = r2.f44749a
            java.lang.Object r2 = r2.invoke(r3, r0, r4)
            V.c r2 = (V.C2512c) r2
            V.c r3 = new V.c
            long r0 = r2.f23115a
            r3.<init>(r0)
            return r3
    }
}
