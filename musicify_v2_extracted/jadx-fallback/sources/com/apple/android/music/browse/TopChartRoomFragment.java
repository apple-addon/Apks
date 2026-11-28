package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartRoomFragment extends com.apple.android.music.room.BaseRoomFragment<com.apple.android.music.model.TopChartRoomResponse> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f38342x = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f38343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.browse.TopChartRoomViewModel f38344k;
    public p010a8.a l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements a8.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f38345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.browse.TopChartRoomFragment f38346b;

        public a(com.apple.android.music.browse.TopChartRoomFragment r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f38346b = r1
                r0.f38345a = r2
                return
        }

        @Override // a8.d.a
        public final void a(p010a8.a r5, android.widget.PopupWindow r6) {
                r4 = this;
                int r0 = r5.f28852e
                com.apple.android.music.browse.TopChartRoomFragment r1 = r4.f38346b
                r2 = 1001(0x3e9, float:1.403E-42)
                if (r0 != r2) goto L13
                android.content.Context r4 = r1.getContext()
                r5 = 2131361932(0x7f0a008c, float:1.834363E38)
                M9.p.a(r4, r5)
                goto L56
            L13:
                boolean r0 = r5.f28853f
                if (r0 == 0) goto L56
                com.apple.android.music.browse.TopChartRoomViewModel r0 = r1.f38344k
                java.util.List r0 = r0.getChartGenreList()
                int r2 = r5.f28852e
                java.lang.Object r0 = r0.get(r2)
                com.apple.android.music.model.Link r0 = (com.apple.android.music.model.Link) r0
                com.apple.android.music.browse.TopChartRoomViewModel r2 = r1.f38344k
                java.lang.String r3 = r0.getUrl()
                r2.setRoomUrl(r3)
                com.apple.android.music.browse.TopChartRoomViewModel r2 = r1.f38344k
                r2.setSelectedChartGenre(r0)
                java.util.ArrayList r4 = r4.f38345a
                java.util.Iterator r4 = r4.iterator()
            L39:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L49
                java.lang.Object r0 = r4.next()
                a8.a r0 = (p010a8.a) r0
                r2 = 0
                r0.f28848a = r2
                goto L39
            L49:
                r4 = 1
                r5.f28848a = r4
                r1.f38343j = r4
                com.apple.android.music.browse.TopChartRoomViewModel r4 = r1.f38344k
                r4.invalidate()
                r1.reload()
            L56:
                r6.dismiss()
                return
        }
    }

    public TopChartRoomFragment() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f38343j = r0
            return
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final void B1(com.apple.android.music.common.w0 r2) {
            r1 = this;
            super.B1(r2)
            r2 = 22
            r0 = 0
            r1.notifyActivityOfEvent(r2, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689490(0x7f0f0012, float:1.9007997E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(android.view.Menu r6, android.view.MenuInflater r7) {
            r5 = this;
            super.onCreateOptionsMenu(r6, r7)
            com.apple.android.music.browse.TopChartRoomViewModel r6 = r5.f38344k
            java.util.List r6 = r6.getChartGenreList()
            com.apple.android.music.browse.TopChartRoomViewModel r7 = r5.f38344k
            com.apple.android.music.model.Link r7 = r7.getSelectedChartGenre()
            if (r6 == 0) goto L5d
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L5d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L1d:
            int r2 = r6.size()
            if (r1 >= r2) goto L4f
            a8.a r2 = new a8.a
            java.lang.Object r3 = r6.get(r1)
            com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
            java.lang.String r3 = r3.getTitle()
            r2.<init>(r1, r3)
            r3 = 1
            r2.f28853f = r3
            java.lang.String r3 = r7.getId()
            java.lang.Object r4 = r6.get(r1)
            com.apple.android.music.model.Link r4 = (com.apple.android.music.model.Link) r4
            java.lang.String r4 = r4.getId()
            boolean r3 = r3.equals(r4)
            r2.f28848a = r3
            r0.add(r2)
            int r1 = r1 + 1
            goto L1d
        L4f:
            a8.a r6 = new a8.a
            r7 = -10
            r1 = 2132018573(0x7f14058d, float:1.9675456E38)
            r6.<init>(r7, r1)
            r5.l = r6
            r6.f28850c = r0
        L5d:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            int r0 = r5.getItemId()
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            if (r0 != r1) goto L54
            androidx.fragment.app.t r5 = r4.getActivity()
            android.view.View r5 = r5.findViewById(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            a8.a r1 = new a8.a
            r2 = 2132019512(0x7f140938, float:1.967736E38)
            java.lang.String r2 = r4.getString(r2)
            r3 = 1001(0x3e9, float:1.403E-42)
            r1.<init>(r3, r2)
            r0.add(r1)
            a8.a r1 = r4.l
            if (r1 == 0) goto L46
            r0.add(r1)
            a8.a r1 = r4.l
            java.util.ArrayList r1 = r1.f28850c
            java.util.Iterator r1 = r1.iterator()
        L36:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r1.next()
            a8.a r2 = (p010a8.a) r2
            r0.add(r2)
            goto L36
        L46:
            android.content.Context r1 = r4.getContext()
            com.apple.android.music.browse.TopChartRoomFragment$a r2 = new com.apple.android.music.browse.TopChartRoomFragment$a
            r2.<init>(r4, r0)
            p010a8.b.a(r1, r5, r0, r2)
            r4 = 0
            return r4
        L54:
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
    }

    @Override // com.apple.android.music.room.BaseRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            super.onViewCreated(r2, r3)
            Qj.l0 r2 = com.apple.android.music.player.C3890e.f46365g
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = 3
            r0 = 0
            androidx.lifecycle.CoroutineLiveData r2 = androidx.lifecycle.C2916n.b(r2, r0, r3)
            androidx.lifecycle.C r3 = r1.getViewLifecycleOwner()
            com.apple.android.music.browse.f r0 = new com.apple.android.music.browse.f
            r0.<init>(r1)
            r2.observe(r3, r0)
            return
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final p338q8.InterfaceC6171w0 s1() {
            r0 = this;
            com.apple.android.music.browse.d r0 = new com.apple.android.music.browse.d
            r0.<init>()
            return r0
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final int u1() {
            r0 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r0.f48570g
            androidx.lifecycle.MutableLiveData r0 = r0.getPageResponse()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            T r0 = r0.f40704c
            com.apple.android.music.common.w0 r0 = (com.apple.android.music.common.w0) r0
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final androidx.recyclerview.widget.RecyclerView.m v1(com.apple.android.music.common.w0 r3, boolean r4) {
            r2 = this;
            boolean r0 = r2.f38343j
            if (r0 == 0) goto L8
            if (r4 == 0) goto L8
            r2 = 0
            return r2
        L8:
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r3.getItemAtIndex(r0)
            int r0 = r0.getContentType()
            r1 = 1
            if (r0 == r1) goto L1e
            r1 = 42
            if (r0 != r1) goto L19
            goto L1e
        L19:
            androidx.recyclerview.widget.RecyclerView$m r2 = super.v1(r3, r4)
            return r2
        L1e:
            com.apple.android.music.browse.g r3 = new com.apple.android.music.browse.g
            r3.<init>(r2)
            return r3
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final com.apple.android.music.common.C3568x y1() {
            r1 = this;
            com.apple.android.music.browse.h r1 = new com.apple.android.music.browse.h
            r0 = 0
            r1.<init>(r0)
            return r1
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final com.apple.android.music.room.BaseRoomViewModel z1() {
            r4 = this;
            ic.b r0 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r4.metricsPageRenderEvent
            r0.<init>(r1)
            androidx.lifecycle.f0 r1 = r4.getViewModelStore()
            s3.a r2 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "store"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r2, r3)
            u3.d r3 = new u3.d
            r3.<init>(r1, r0, r2)
            java.lang.Class<com.apple.android.music.browse.TopChartRoomViewModel> r0 = com.apple.android.music.browse.TopChartRoomViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L39
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r0 = r3.a(r1, r0)
            com.apple.android.music.browse.TopChartRoomViewModel r0 = (com.apple.android.music.browse.TopChartRoomViewModel) r0
            r4.f38344k = r0
            return r0
        L39:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r0)
            throw r4
    }
}
