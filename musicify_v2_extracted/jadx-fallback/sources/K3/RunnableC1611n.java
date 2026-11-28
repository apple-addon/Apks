package K3;

/* JADX INFO: renamed from: K3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1611n implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10412c;

    public /* synthetic */ RunnableC1611n(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f10410a = r2
            r0.f10411b = r1
            r0.f10412c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            java.lang.Object r0 = r7.f10412c
            java.lang.Object r1 = r7.f10411b
            int r7 = r7.f10410a
            switch(r7) {
                case 0: goto L119;
                case 1: goto L108;
                default: goto L9;
            }
        L9:
            com.apple.android.music.library.fragments.G r1 = (com.apple.android.music.library.fragments.G) r1
            boolean r7 = r1.isAdded()
            if (r7 != 0) goto L13
            goto L107
        L13:
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r7 = r0.second
            java.util.List r7 = (java.util.List) r7
            r1.f43755a = r7
            java.util.ArrayList r7 = new java.util.ArrayList
            java.lang.Object r2 = r0.first
            java.util.List r2 = (java.util.List) r2
            int r2 = r2.size()
            r7.<init>(r2)
            java.lang.Object r0 = r0.first
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L55
            java.lang.Object r2 = r0.next()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r3 = r2.second
            if (r3 == 0) goto L4d
            java.lang.Object r4 = r2.first
            com.apple.android.music.library.model.LibrarySections r4 = (com.apple.android.music.library.model.LibrarySections) r4
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4.setEnabled(r3)
        L4d:
            java.lang.Object r2 = r2.first
            com.apple.android.music.library.model.LibrarySections r2 = (com.apple.android.music.library.model.LibrarySections) r2
            r7.add(r2)
            goto L30
        L55:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r7.size()
            r0.<init>(r2)
            r1.f43757c = r0
            java.util.Iterator r7 = r7.iterator()
        L64:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r7.next()
            com.apple.android.music.library.model.LibrarySections r0 = (com.apple.android.music.library.model.LibrarySections) r0
            java.util.ArrayList r2 = r1.f43757c
            com.apple.android.music.library.fragments.F r3 = new com.apple.android.music.library.fragments.F
            int r4 = r0.getTitleResourceId()
            java.lang.String r4 = r1.getString(r4)
            android.content.Context r5 = r1.getContext()
            int r6 = r0.getIconResource()
            android.graphics.drawable.Drawable r5 = r5.getDrawable(r6)
            r3.<init>(r4, r5, r0)
            r2.add(r3)
            goto L64
        L8f:
            java.util.ArrayList r7 = r1.f43757c
            r1.f43757c = r7
            f9.a r0 = new f9.a
            r0.<init>(r7)
            r1.f43758d = r0
            com.apple.android.music.common.g r7 = new com.apple.android.music.common.g
            r7.<init>()
            r1.f43763j = r7
            java.util.ArrayList r0 = new java.util.ArrayList
            f9.a r2 = r1.f43758d
            f9.a[] r2 = new p120f9.a[]{r2}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            r7.f41620c = r0
            i9.c r7 = new i9.c
            r7.<init>()
            com.apple.android.music.common.g r0 = r1.f43763j
            r7.f42693b = r0
            d9.d r0 = new d9.d
            androidx.fragment.app.t r2 = r1.getActivity()
            com.apple.android.music.common.g r3 = r1.f43763j
            r0.<init>(r2, r3, r7)
            r7 = 1
            r0.B(r7)
            q8.W2 r2 = new q8.W2
            r2.<init>()
            r0.l = r2
            h9.d r2 = new h9.d
            android.content.Context r3 = r1.getContext()
            com.apple.android.music.common.g r4 = r1.f43763j
            com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r6 = 0
            r2.<init>(r3, r4, r5, r6)
            r0.z(r2)
            r0.f56674t = r1
            d9.e r2 = new d9.e
            r2.<init>(r0)
            androidx.recyclerview.widget.p r3 = new androidx.recyclerview.widget.p
            r3.<init>(r2)
            r1.f43762h = r3
            androidx.recyclerview.widget.RecyclerView r2 = r1.f43761g
            r3.i(r2)
            androidx.recyclerview.widget.RecyclerView r2 = r1.f43761g
            androidx.recyclerview.widget.LinearLayoutManager r3 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r3.<init>(r7)
            r2.setLayoutManager(r3)
            androidx.recyclerview.widget.RecyclerView r7 = r1.f43761g
            r7.setAdapter(r0)
        L107:
            return
        L108:
            java.util.UUID r0 = (java.util.UUID) r0
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            N5.Z r1 = (N5.Z) r1
            androidx.work.impl.utils.c.a(r1, r7)
            return
        L119:
            K3.q r1 = (K3.C1614q) r1
            r1.getClass()
            int r7 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r7 = r1.f10419b
            androidx.media3.exoplayer.c r7 = r7.f31752a
            r7.getClass()
            J3.a r7 = r7.f31743s
            I3.e r0 = (I3.C1284e) r0
            r7.g(r0)
            return
    }
}
