package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3542h implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1483x f42589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42590b;

    public C3542h(J4.C1483x r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42589a = r1
            r0.f42590b = r2
            return
    }

    @Override // z3.F.c
    public final void onMediaMetadataChanged(p509z3.y r2) {
            r1 = this;
            java.lang.String r0 = "metadata"
            kotlin.jvm.internal.l.g(r2, r0)
            J4.x r2 = r1.f42589a
            z3.w r2 = r2.c()
            if (r2 == 0) goto L10
            java.lang.String r2 = r2.f86989a
            goto L11
        L10:
            r2 = 0
        L11:
            com.apple.android.music.player.C3890e.G(r1)
            Nj.l r1 = r1.f42590b
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L1f
            r1.resumeWith(r2)
        L1f:
            return
    }
}
