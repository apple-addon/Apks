package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41610c;

    public /* synthetic */ x(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f41608a = r2
            r0.f41609b = r1
            r0.f41610c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f41608a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f41609b
            la.d r0 = (p242la.C5328d) r0
            Gj.l r0 = r0.f63896e
            java.lang.Object r1 = r1.f41610c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r0.invoke(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L15:
            java.lang.Object r0 = r1.f41609b
            com.apple.android.music.common.fragment.NavHostContainerFragment r0 = (com.apple.android.music.common.fragment.NavHostContainerFragment) r0
            boolean r0 = r0.isHidden()
            if (r0 != 0) goto L28
            java.lang.Object r1 = r1.f41610c
            O4.J r1 = (O4.J) r1
            boolean r1 = r1.f()
            goto L29
        L28:
            r1 = 0
        L29:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
