package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3548k implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1483x f42604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42605b;

    public C3548k(J4.C1483x r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42604a = r1
            r0.f42605b = r2
            return
    }

    @Override // z3.F.c
    public final void onTimelineChanged(p509z3.M r4, int r5) {
            r3 = this;
            java.lang.String r5 = "timeline"
            kotlin.jvm.internal.l.g(r4, r5)
            r4.o()
            com.apple.android.music.player.C3890e.G(r3)
            J4.x r4 = r3.f42604a
            z3.M r5 = r4.getCurrentTimeline()
            r0 = 0
            z3.M$d r4 = r4.f7994a
            r2 = 1
            z3.M$d r4 = r5.m(r2, r4, r0)
            z3.w r4 = r4.f86534c
            java.lang.String r5 = "getMediaItemAt(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            z3.y r5 = r4.f86992d
            java.lang.CharSequence r5 = r5.f87169a
            java.util.Objects.toString(r5)
            Nj.l r3 = r3.f42605b
            boolean r5 = r3.isActive()
            if (r5 == 0) goto L33
            r3.resumeWith(r4)
        L33:
            return
    }
}
