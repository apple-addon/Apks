package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Z0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39074b;

    public /* synthetic */ Z0(com.apple.android.music.profiles.d0 r1, int r2) {
            r0 = this;
            r2 = 1
            r0.f39073a = r2
            r0.<init>()
            r0.f39074b = r1
            return
    }

    public /* synthetic */ Z0(p506z0.InterfaceC7000t0 r2) {
            r1 = this;
            r0 = 0
            r1.f39073a = r0
            r1.<init>()
            r1.f39074b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f39073a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r3 = r3.f39074b
            com.apple.android.music.profiles.d0 r3 = (com.apple.android.music.profiles.d0) r3
            com.apple.android.music.profiles.e0.b(r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1b:
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            java.lang.Object r3 = r3.f39074b
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r0 = r3.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L4b
            java.lang.Object r0 = r3.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            r1 = 2
            kotlin.Pair r4 = kotlin.Pair.copy$default(r0, r4, r2, r1, r2)
            r3.setValue(r4)
        L4b:
            java.lang.Object r4 = r3.getValue()
            kotlin.Pair r4 = (kotlin.Pair) r4
            r0 = 1
            kotlin.Pair r4 = kotlin.Pair.copy$default(r4, r2, r5, r0, r2)
            r3.setValue(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
