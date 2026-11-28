package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f47775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47777d;

    public /* synthetic */ k0(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f47774a = r2
            r0.f47776c = r3
            r0.f47775b = r1
            r0.f47777d = r4
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f47774a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            r0 = 4
            java.lang.Object r1 = r3.f47776c
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            int r2 = r3.f47775b
            java.lang.Object r3 = r3.f47777d
            com.apple.android.music.common.activity.PlayerActivity r3 = (com.apple.android.music.common.activity.PlayerActivity) r3
            com.apple.android.music.player.L0.s(r0, r2, r3, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L16:
            int r0 = r3.f47775b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r3.f47776c
            oi.p r1 = (p308oi.p) r1
            java.lang.Object r3 = r3.f47777d
            java.util.List r3 = (java.util.List) r3
            r1.invoke(r0, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
