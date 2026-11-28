package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45960b;

    public /* synthetic */ H(int r1, int r2) {
            r0 = this;
            r0.f45959a = r2
            r0.f45960b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f45959a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r4 = r4.f45960b
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.e(r4, r5, r6)
            return r4
        L14:
            int[] r5 = (int[]) r5
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = "gradientToUse"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "highlightIndices"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L2a:
            if (r1 >= r0) goto L3d
            java.lang.Object r2 = r6.get(r1)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r3 = r4.f45960b
            r5[r2] = r3
            int r1 = r1 + 1
            goto L2a
        L3d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
