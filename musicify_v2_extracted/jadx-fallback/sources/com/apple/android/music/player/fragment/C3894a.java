package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3894a extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3902e f46726a;

    public C3894a(com.apple.android.music.player.fragment.AbstractC3902e r1) {
            r0 = this;
            r0.f46726a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
            r0 = this;
            com.apple.android.music.player.fragment.e r0 = r0.f46726a
            if (r2 == 0) goto Lc
            r1 = 1
            if (r2 == r1) goto L8
            return
        L8:
            r0.O1()
            return
        Lc:
            r0.a2()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
            r4 = this;
            com.apple.android.music.player.fragment.e r4 = r4.f46726a
            android.animation.AnimatorSet r5 = r4.f46748b0
            if (r5 == 0) goto L8
            goto L9d
        L8:
            android.view.View r5 = r4.S1()
            int r6 = r4.f46755i0
            r0 = 0
            if (r6 <= 0) goto L13
            if (r7 < 0) goto L17
        L13:
            if (r6 >= 0) goto L19
            if (r7 <= 0) goto L19
        L17:
            r4.f46755i0 = r0
        L19:
            boolean r6 = r4.f46753g0
            r1 = -1
            r2 = 4
            if (r6 != 0) goto L48
            if (r7 <= 0) goto L32
            int r6 = r5.getVisibility()
            if (r6 == r2) goto L32
            int r5 = r4.f46755i0
            if (r5 < 0) goto L2f
            int r5 = r5 + r7
            r4.f46755i0 = r5
            goto L6e
        L2f:
            r4.f46755i0 = r7
            goto L6e
        L32:
            if (r7 >= 0) goto L46
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L46
            int r5 = r4.f46755i0
            if (r5 > 0) goto L42
            int r5 = r5 + r7
            r4.f46755i0 = r5
            goto L44
        L42:
            r4.f46755i0 = r7
        L44:
            r2 = r0
            goto L6e
        L46:
            r2 = r1
            goto L6e
        L48:
            if (r7 >= 0) goto L5b
            int r6 = r5.getVisibility()
            if (r6 == r2) goto L5b
            int r5 = r4.f46755i0
            if (r5 > 0) goto L58
            int r5 = r5 + r7
            r4.f46755i0 = r5
            goto L6e
        L58:
            r4.f46755i0 = r7
            goto L6e
        L5b:
            if (r7 <= 0) goto L46
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L46
            int r5 = r4.f46755i0
            if (r5 < 0) goto L6b
            int r5 = r5 + r7
            r4.f46755i0 = r5
            goto L44
        L6b:
            r4.f46755i0 = r7
            goto L44
        L6e:
            boolean r5 = r4.f46753g0
            r6 = 250(0xfa, float:3.5E-43)
            r7 = 150(0x96, float:2.1E-43)
            if (r5 == 0) goto L78
            r3 = r7
            goto L79
        L78:
            r3 = r6
        L79:
            if (r5 == 0) goto L7c
            goto L7d
        L7c:
            r6 = r7
        L7d:
            int r5 = r4.f46755i0
            int r5 = java.lang.Math.abs(r5)
            int r7 = r4.f46755i0
            if (r7 <= 0) goto L88
            goto L89
        L88:
            r3 = r6
        L89:
            if (r5 <= r3) goto L8d
            r5 = 1
            goto L8e
        L8d:
            r5 = r0
        L8e:
            if (r2 == r1) goto L9d
            if (r5 == 0) goto L9d
            r4.f46755i0 = r0
            r5 = 100
            int[] r5 = new int[]{r5}
            r4.N1(r2, r5)
        L9d:
            return
    }
}
