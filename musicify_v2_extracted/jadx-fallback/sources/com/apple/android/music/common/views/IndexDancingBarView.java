package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class IndexDancingBarView extends com.apple.android.music.common.views.N {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.widget.TextView f42348c;

    public IndexDancingBarView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public IndexDancingBarView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public IndexDancingBarView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 2131363582(0x7f0a06fe, float:1.8346977E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0.f42348c = r1
            return
    }

    @Override // com.apple.android.music.common.views.N
    public final void a() {
            r1 = this;
            com.apple.android.music.common.views.DancingProgressBar r0 = r1.f42406a
            com.apple.android.music.utils.f1.m(r0)
            android.widget.TextView r1 = r1.f42348c
            com.apple.android.music.utils.f1.n(r1)
            return
    }

    @Override // com.apple.android.music.common.views.N
    public final void b() {
            r1 = this;
            com.apple.android.music.common.views.DancingProgressBar r0 = r1.f42406a
            com.apple.android.music.utils.f1.n(r0)
            android.widget.TextView r1 = r1.f42348c
            com.apple.android.music.utils.f1.m(r1)
            return
    }

    public android.widget.TextView getIndexView() {
            r0 = this;
            android.widget.TextView r0 = r0.f42348c
            return r0
    }

    @Override // com.apple.android.music.common.views.N
    public int getLayoutResource() {
            r0 = this;
            r0 = 2131560356(0x7f0d07a4, float:1.8746082E38)
            return r0
    }

    public void setContentItem(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            int r0 = p338q8.I8.f70159b
            if (r2 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r2.getPosition()
        La:
            java.lang.String r0 = java.lang.Integer.toString(r0)
            r1.setIndex(r0)
            java.lang.String r0 = r2.getId()
            r2.getPersistentId()
            r1.f42407b = r0
            android.widget.TextView r1 = r1.f42348c
            p338q8.G0.t(r1, r2)
            return
    }

    public void setDancingBarColor(int r1) {
            r0 = this;
            com.apple.android.music.common.views.DancingProgressBar r0 = r0.f42406a
            r0.setBarColor(r1)
            return
    }

    public void setIndex(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L13
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.text.NumberFormat r0 = java.text.NumberFormat.getInstance(r0)
            android.widget.TextView r1 = r1.f42348c
            java.lang.String r2 = r0.format(r2)
            r1.setText(r2)
        L13:
            return
    }
}
