package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements com.airbnb.epoxy.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.listennow.ListenNowRoomFragment f45186a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowRoomFragment f45187a;

        public a(com.apple.android.music.listennow.ListenNowRoomFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f45187a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowRoomFragment r0 = r0.f45187a
                androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
                r0.S()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowRoomFragment f45188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f45189b;

        public b(com.apple.android.music.listennow.ListenNowRoomFragment r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f45188a = r1
                r0.f45189b = r2
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.listennow.ListenNowRoomFragment r1 = r0.f45188a
                androidx.recyclerview.widget.RecyclerView r2 = r1.getRecyclerView()
                com.apple.android.music.listennow.P$a r3 = new com.apple.android.music.listennow.P$a
                r3.<init>(r1)
                long r0 = r0.f45189b
                r2.postDelayed(r3, r0)
                return
        }
    }

    public P(com.apple.android.music.listennow.ListenNowRoomFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f45186a = r1
            return
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(com.airbnb.epoxy.C3238o r7) {
            r6 = this;
            r0 = 1
            java.lang.String r1 = "result"
            kotlin.jvm.internal.l.g(r7, r1)
            int r7 = com.apple.android.music.listennow.ListenNowRoomFragment.f45126j
            com.apple.android.music.listennow.ListenNowRoomFragment r7 = r6.f45186a
            U extends com.airbnb.epoxy.r r1 = r7.f48555c
            com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController r1 = (com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController) r1
            if (r1 == 0) goto L13
            r1.removeModelBuildListener(r6)
        L13:
            androidx.recyclerview.widget.RecyclerView r6 = r7.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r6 = r6.getItemAnimator()
            if (r6 == 0) goto L5f
            long r1 = r6.f33242c
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r2 = r6.f33244e
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            long r3 = r6.f33245f
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            long r4 = r6.f33243d
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            java.lang.Long[] r6 = new java.lang.Long[]{r1, r2, r3, r6}
            java.lang.Comparable[] r6 = (java.lang.Comparable[]) r6
            int r1 = r6.length
            if (r1 != 0) goto L40
            r6 = 0
            goto L56
        L40:
            r1 = 0
            r1 = r6[r1]
            int r2 = r6.length
            int r2 = r2 - r0
            if (r0 > r2) goto L55
            r3 = r0
        L48:
            r4 = r6[r3]
            int r5 = r1.compareTo(r4)
            if (r5 >= 0) goto L51
            r1 = r4
        L51:
            if (r3 == r2) goto L55
            int r3 = r3 + r0
            goto L48
        L55:
            r6 = r1
        L56:
            java.lang.Long r6 = (java.lang.Long) r6
            if (r6 == 0) goto L5f
            long r0 = r6.longValue()
            goto L61
        L5f:
            r0 = 500(0x1f4, double:2.47E-321)
        L61:
            androidx.recyclerview.widget.RecyclerView r6 = r7.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$k r6 = r6.getItemAnimator()
            if (r6 == 0) goto L73
            com.apple.android.music.listennow.O r2 = new com.apple.android.music.listennow.O
            r2.<init>(r7, r0)
            r6.h(r2)
        L73:
            return
    }
}
