package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3931y extends androidx.recyclerview.widget.RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.C f46902b;

    public C3931y(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1, com.apple.android.music.player.fragment.C r2) {
            r0 = this;
            r0.f46901a = r1
            r0.f46902b = r2
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void a() {
            r7 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r7.f46901a
            com.apple.android.music.model.BaseContentItem r1 = r0.f46746Z
            r2 = 0
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.getId()
            goto Lf
        Le:
            r1 = r2
        Lf:
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1f
            java.lang.String r5 = r0.f46488E0
            if (r5 == 0) goto L1f
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L1f
            r5 = r4
            goto L20
        L1f:
            r5 = r3
        L20:
            if (r1 == 0) goto L26
            java.lang.String r6 = r0.f46488E0
            if (r6 != 0) goto L2d
        L26:
            java.lang.String r5 = r0.f46488E0
            if (r1 == r5) goto L2b
            goto L2c
        L2b:
            r4 = r3
        L2c:
            r5 = r4
        L2d:
            java.lang.String r4 = r0.f46488E0
            if (r4 != 0) goto L33
            r0.f46488E0 = r1
        L33:
            if (r5 == 0) goto L44
            android.view.View r1 = r0.S1()
            int r1 = r1.getVisibility()
            if (r1 == 0) goto L44
            int[] r1 = new int[r3]
            r0.N1(r3, r1)
        L44:
            boolean r1 = r0.f46493l0
            if (r1 != 0) goto L6b
            android.os.Parcelable r1 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46483K0
            if (r1 == 0) goto L6b
            java.lang.Boolean r1 = r0.f46496o0
            if (r1 == 0) goto L7d
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L7d
            r0.f46496o0 = r2
            androidx.recyclerview.widget.RecyclerView r1 = r0.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r1 = r1.getItemAnimator()
            if (r1 == 0) goto L7d
            com.apple.android.music.player.fragment.v r2 = new com.apple.android.music.player.fragment.v
            r2.<init>(r0)
            r1.h(r2)
            goto L7d
        L6b:
            androidx.recyclerview.widget.RecyclerView r1 = r0.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r1 = r1.getItemAnimator()
            if (r1 == 0) goto L7d
            com.apple.android.music.player.fragment.w r2 = new com.apple.android.music.player.fragment.w
            r2.<init>(r0)
            r1.h(r2)
        L7d:
            androidx.recyclerview.widget.RecyclerView r1 = r0.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r1 = r1.getItemAnimator()
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.music.player.fragment.x r2 = new com.apple.android.music.player.fragment.x
            com.apple.android.music.player.fragment.C r7 = r7.f46902b
            r2.<init>(r0, r7)
            r1.h(r2)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void b(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void c(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void e(int r1, int r2) {
            r0 = this;
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r0.f46901a
            android.animation.AnimatorSet r1 = r0.f46748b0
            if (r1 == 0) goto L7
            return
        L7:
            r1 = 0
            int[] r1 = new int[r1]
            r2 = 4
            r0.N1(r2, r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void f(int r1, int r2) {
            r0 = this;
            r1 = 1
            if (r2 != r1) goto L7
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r0.f46901a
            r0.f46505x0 = r1
        L7:
            return
    }
}
