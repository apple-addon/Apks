package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3939j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46969d;

    public /* synthetic */ C3939j(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f46966a = r4
            r0.f46967b = r1
            r0.f46968c = r2
            r0.f46969d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f46966a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f46969d
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            oi.p r0 = (p308oi.p) r0
            java.lang.Object r1 = r5.f46967b
            D7.n r1 = (D7.n) r1
            java.lang.Object r5 = r5.f46968c
            r0.invoke(r1, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L1b:
            java.lang.Object r0 = r5.f46967b
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r0.next()
            androidx.databinding.ViewDataBinding r1 = (androidx.databinding.ViewDataBinding) r1
            android.view.View r2 = r1.f30564d
            float r2 = r2.getTranslationY()
            java.lang.Object r3 = r5.f46968c
            com.apple.android.music.player.A r3 = (com.apple.android.music.player.A) r3
            float r4 = r3.f45819J
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L40
            goto L23
        L40:
            android.view.View r1 = r1.f30564d
            float r2 = r1.getTranslationY()
            android.view.View[] r1 = new android.view.View[]{r1}
            float r3 = r3.f45819J
            N7.b r1 = com.apple.android.music.player.A.f0(r2, r3, r1)
            if (r1 == 0) goto L23
            java.lang.Object r2 = r5.f46969d
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
            goto L23
        L5a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
