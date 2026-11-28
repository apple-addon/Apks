package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f44517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f44518c;

    public /* synthetic */ S0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f44516a = r2
            r0.f44517b = r1
            r0.f44518c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f44516a
            switch(r0) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            Ei.k r3 = (Ei.InterfaceC1078k) r3
            Ei.k r4 = (Ei.InterfaceC1078k) r4
            java.lang.Object r0 = r2.f44517b
            Ei.a r0 = (Ei.InterfaceC1068a) r0
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L1f
            java.lang.Object r2 = r2.f44518c
            Ei.a r2 = (Ei.InterfaceC1068a) r2
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L1f
            r2 = 1
            goto L20
        L1f:
            r2 = 0
        L20:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L25:
            V.x r3 = (V.InterfaceC2532x) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r1 = r2.f44518c
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r4 = r1.get(r4)
            java.lang.Object r2 = r2.f44517b
            com.apple.android.music.library3.V r2 = (com.apple.android.music.library3.V) r2
            java.lang.Object r2 = r2.invoke(r3, r0, r4)
            V.c r2 = (V.C2512c) r2
            V.c r3 = new V.c
            long r0 = r2.f23115a
            r3.<init>(r0)
            return r3
    }
}
