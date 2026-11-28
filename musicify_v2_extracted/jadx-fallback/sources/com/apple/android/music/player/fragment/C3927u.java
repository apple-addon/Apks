package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3927u extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p433v5.p f46890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46891b;

    public C3927u(p433v5.p r1, com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f46890a = r1
            r0.f46891b = r2
            return
    }

    @Override // v5.p.d
    public final void e(p433v5.p r4) {
            r3 = this;
            java.lang.String r0 = "transition"
            kotlin.jvm.internal.l.g(r4, r0)
            v5.p r4 = r3.f46890a
            r4.y(r3)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r3 = r3.f46891b
            java.util.LinkedList r4 = r3.f46497p0
            if (r4 == 0) goto L31
        L10:
            java.lang.Object r0 = r4.peek()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r4.poll()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 == 0) goto L10
            androidx.recyclerview.widget.RecyclerView r1 = r3.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r1 = r1.getItemAnimator()
            if (r1 == 0) goto L10
            com.apple.android.music.player.fragment.t r2 = new com.apple.android.music.player.fragment.t
            r2.<init>(r3, r0)
            r1.h(r2)
            goto L10
        L31:
            r4 = 0
            r3.f46497p0 = r4
            return
    }
}
