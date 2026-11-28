package com.apple.android.music.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class VideoDetailFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.ArrayList f51526h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f51527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f51528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f51529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f51530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f51531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.music.model.PageModule f51532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f51533g;

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.video.VideoDetailFragment.f51526h = r0
            h8.a r1 = new h8.a
            r2 = 0
            r3 = 2131363362(0x7f0a0622, float:1.834653E38)
            r4 = 2131363414(0x7f0a0656, float:1.8346636E38)
            r1.<init>(r3, r4, r2)
            r0.add(r1)
            return
    }

    public VideoDetailFragment() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            r1.f51532f = r0
            return
    }

    public static com.apple.android.music.model.PageModule r1(com.apple.android.music.video.VideoDetailFragment r1, java.util.List r2, java.util.Map r3, java.lang.String r4) {
            if (r2 == 0) goto L3d
            com.apple.android.music.model.PageModule r1 = new com.apple.android.music.model.PageModule
            r1.<init>()
            r0 = 326(0x146, float:4.57E-43)
            r1.setKind(r0)
            r1.setTitle(r4)
            r1.setContentIds(r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L1b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r3.get(r0)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L1b
            r4.add(r0)
            goto L1b
        L33:
            boolean r2 = r4.isEmpty()
            if (r2 != 0) goto L3d
            r1.setContentItems(r4)
            return r1
        L3d:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void autoPlayContent() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r0 = r2.f51533g
            if (r0 == 0) goto Le
            android.content.Context r2 = r2.getContext()
            r1 = 0
            android.util.Pair[] r1 = new android.util.Pair[r1]
            com.apple.android.music.player.L0.u(r0, r2, r1)
        Le:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r0 = r2.f51533g
            if (r0 == 0) goto L15
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.model.CollectionItemView r2 = r2.f51533g
            java.lang.String r2 = r2.getTitle()
            java.lang.String r1 = "name"
            r0.put(r1, r2)
            return r0
        L15:
            java.util.HashMap r2 = super.getMetricPageDetails()
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r1 = this;
            java.lang.String r0 = r1.f51527a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = super.getMetricPageId()
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageType r0 = com.apple.android.music.figarometrics.events.Event.PageType.MusicVideo
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r0.f51531e
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            java.util.ArrayList r0 = com.apple.android.music.video.VideoDetailFragment.f51526h
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            java.lang.String r3 = "music_video_detail"
            r2.pushPlayActivityFeatureName(r3)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L2c
            java.lang.String r0 = "url"
            java.lang.String r1 = r3.getString(r0)
            if (r1 == 0) goto L2c
            java.lang.String r0 = r3.getString(r0)
            r2.f51528b = r0
            java.lang.String r0 = "titleOfPage"
            java.lang.String r0 = r3.getString(r0)
            r2.f51529c = r0
            java.lang.String r0 = "adamId"
            java.lang.String r3 = r3.getString(r0)
            r2.f51527a = r3
        L2c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            super.onCreateView(r3, r4, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131560341(0x7f0d0795, float:1.8746052E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.If r3 = (p338q8.If) r3
            android.view.View r4 = r3.f30564d
            r5 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r4 = r4.findViewById(r5)
            com.apple.android.music.common.views.Loader r4 = (com.apple.android.music.common.views.Loader) r4
            r2.f51530d = r4
            androidx.recyclerview.widget.RecyclerView r4 = r3.f70203Y
            r2.f51531e = r4
            r4.setVisibility(r1)
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            androidx.recyclerview.widget.RecyclerView r5 = r2.f51531e
            r5.getContext()
            r5 = 1
            r4.<init>(r5)
            r4.v1(r5)
            androidx.recyclerview.widget.RecyclerView r5 = r2.f51531e
            r5.setLayoutManager(r4)
            r2.reload()
            android.view.View r2 = r3.f30564d
            return r2
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r4 = this;
            boolean r0 = r4.initLoadContent()
            if (r0 == 0) goto L27
            com.apple.android.music.common.views.Loader r0 = r4.f51530d
            r1 = 1
            r0.e(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = r4.f51528b
            r2 = 0
            java.lang.Class<com.apple.android.music.model.VideoPageResponse> r3 = com.apple.android.music.model.VideoPageResponse.class
            Mh.m r1 = p224kb.C5252f.a(r1, r2, r2, r3)
            hc.a r2 = new hc.a
            r2.<init>(r4, r0)
            A6.c r0 = new A6.c
            r0.<init>(r4)
            r4.bindToUIAndSubscribeSingle(r1, r2, r0)
        L27:
            return
    }
}
