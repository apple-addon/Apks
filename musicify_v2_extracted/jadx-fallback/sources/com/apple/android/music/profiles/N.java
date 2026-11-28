package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47657b;

    public /* synthetic */ N(com.apple.android.music.profiles.D r2) {
            r1 = this;
            r0 = 0
            r1.f47656a = r0
            r1.<init>()
            r1.f47657b = r2
            return
    }

    public /* synthetic */ N(p263mc.AbstractC5499s r1, int r2) {
            r0 = this;
            r2 = 1
            r0.f47656a = r2
            r0.<init>()
            r0.f47657b = r1
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f47656a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f47657b
            mc.s r1 = (p263mc.AbstractC5499s) r1
            r1.f1(r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1b:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            java.util.List r3 = (java.util.List) r3
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r1 = r1.f47657b
            com.apple.android.music.profiles.D r1 = (com.apple.android.music.profiles.D) r1
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r1 = r1.f47589c
            r1.invoke(r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
