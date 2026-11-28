package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class G extends com.apple.android.music.common.fragment.C3464a implements p077d9.h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f43754k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>> f43755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Thread f43756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.ArrayList f43757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p120f9.a f43758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile com.apple.android.music.storeapi.model.BagConfig f43759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f43760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f43761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.recyclerview.widget.p f43762h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.common.C3466g f43763j;

    public G() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f43760f = r0
            return
    }

    @Override // p077d9.h
    public final void L0(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            androidx.recyclerview.widget.p r0 = r0.f43762h
            r0.t(r1)
            return
    }

    public final android.util.Pair<java.util.List<android.util.Pair<com.apple.android.music.library.model.LibrarySections, java.lang.Boolean>>, java.util.List<android.util.Pair<java.lang.Integer, java.lang.Boolean>>> f1(boolean r9) {
            r8 = this;
            java.util.List r0 = p202ja.Y.l()
            com.apple.android.music.storeapi.model.BagConfig r1 = r8.f43759e
            if (r1 != 0) goto Le
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            r8.f43759e = r1
        Le:
            com.apple.android.music.storeapi.model.BagConfig r1 = r8.f43759e
            if (r1 == 0) goto L1a
            com.apple.android.music.storeapi.model.BagConfig r1 = r8.f43759e
            boolean r1 = r1.isVideoSupported()
            r8.f43760f = r1
        L1a:
            java.util.Set r1 = com.apple.android.music.library.model.LibrarySections.getDefaultEnabledSections(r9)
            if (r0 != 0) goto L66
            java.util.ArrayList r0 = new java.util.ArrayList
            com.apple.android.music.library.model.LibrarySections[] r2 = com.apple.android.music.library.model.LibrarySections.values()
            int r2 = r2.length
            r0.<init>(r2)
            com.apple.android.music.library.model.LibrarySections[] r2 = com.apple.android.music.library.model.LibrarySections.values()
            int r3 = r2.length
            r4 = 0
        L30:
            r5 = 0
            if (r4 >= r3) goto L60
            r6 = r2[r4]
            boolean r7 = r8.f43760f
            if (r7 != 0) goto L42
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            if (r6 == r7) goto L5d
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r6 != r7) goto L42
            goto L5d
        L42:
            if (r9 == 0) goto L49
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r6 != r7) goto L49
            goto L5d
        L49:
            boolean r7 = r1.contains(r6)
            if (r7 == 0) goto L53
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r6 != r7) goto L55
        L53:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L55:
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r6, r5)
            r0.add(r7)
        L5d:
            int r4 = r4 + 1
            goto L30
        L60:
            android.util.Pair r8 = new android.util.Pair
            r8.<init>(r0, r5)
            return r8
        L66:
            java.util.ArrayList r9 = new java.util.ArrayList
            com.apple.android.music.library.model.LibrarySections[] r1 = com.apple.android.music.library.model.LibrarySections.values()
            int r1 = r1.length
            r9.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        L74:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lae
            java.lang.Object r2 = r1.next()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r3 = r2.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r3)
            if (r3 != 0) goto L8f
            goto L74
        L8f:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r3 != r4) goto L94
            goto L74
        L94:
            boolean r4 = r8.f43760f
            if (r4 != 0) goto La1
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            if (r3 == r4) goto L74
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r3 != r4) goto La1
            goto L74
        La1:
            android.util.Pair r4 = new android.util.Pair
            java.lang.Object r2 = r2.second
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r4.<init>(r3, r2)
            r9.add(r4)
            goto L74
        Lae:
            android.util.Pair r8 = new android.util.Pair
            r8.<init>(r9, r0)
            return r8
    }

    public final void g1() {
            r2 = this;
            f9.a r0 = r2.f43758d
            java.util.ArrayList r0 = r0.n()
            r2.f43755a = r0
            p202ja.Y.y(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            f9.a r2 = r2.f43758d
            java.util.List r2 = r2.o()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r2.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r1)
            r0.add(r1)
            goto L1c
        L34:
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.NORMAL
            p202ja.Y.r(r0, r2)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            android.view.ViewGroup r4 = r1.rootView
            if (r4 == 0) goto L5
            return r4
        L5:
            r4 = 2131559415(0x7f0d03f7, float:1.8744173E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r1.rootView = r2
            r3 = 2131362619(0x7f0a033b, float:1.8345024E38)
            android.view.View r2 = r2.findViewById(r3)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r1.f43761g = r2
            r2 = 1
            r1.setHasOptionsMenu(r2)
            r1.setRetainInstance(r2)
            android.view.ViewGroup r1 = r1.rootView
            return r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            java.lang.Thread r0 = r1.f43756b
            if (r0 == 0) goto La
            r0.interrupt()
            r0 = 0
            r1.f43756b = r0
        La:
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r1) {
            r0 = this;
            r1.clear()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            super.onViewCreated(r3, r4)
            if (r4 != 0) goto L1e
            android.content.Context r4 = r2.getContext()
            boolean r4 = com.apple.android.music.utils.f1.j(r4)
            java.lang.Thread r0 = new java.lang.Thread
            com.apple.android.music.library.fragments.E r1 = new com.apple.android.music.library.fragments.E
            r1.<init>(r2, r4, r3)
            java.lang.String r3 = "LibraryEditSections-load"
            r0.<init>(r1, r3)
            r2.f43756b = r0
            r0.start()
        L1e:
            return
    }

    @Override // p077d9.h
    public final void v0() {
            r0 = this;
            return
    }
}
