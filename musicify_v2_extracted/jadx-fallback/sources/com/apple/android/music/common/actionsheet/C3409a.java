package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3409a extends p338q8.W2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40913b;

    public C3409a(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f40913b = r1
            return
    }

    @Override // p338q8.W2
    public final void C(android.widget.ImageView r1, com.apple.android.music.model.CollectionItemView r2, boolean r3) {
            r0 = this;
            return
    }

    @Override // p338q8.W2
    public final void K(android.widget.ImageView r1, com.apple.android.music.model.CollectionItemView r2, boolean r3, boolean r4) {
            r0 = this;
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void h(android.view.View r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0 = 8
            r1.setVisibility(r0)
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void s(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            boolean r0 = r2 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r0 == 0) goto L1e
            com.apple.android.music.model.CommonHeaderCollectionItem r2 = (com.apple.android.music.model.CommonHeaderCollectionItem) r2
            boolean r0 = r2.isEnabled()
            if (r0 != 0) goto L1e
            android.content.Context r0 = r1.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131100731(0x7f06043b, float:1.7813852E38)
            int r0 = r0.getColor(r2)
            r1.setTextColor(r0)
        L1e:
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void y(android.widget.ImageView r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            android.content.Context r0 = r3.getContext()
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto Le
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
        Le:
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r0 == 0) goto L1e
            boolean r4 = r4.isPlayableContent()
            if (r4 == 0) goto L1e
            boolean r2 = r2.f40913b
            if (r2 == 0) goto L1e
            r2 = 0
            goto L20
        L1e:
            r2 = 8
        L20:
            r3.setVisibility(r2)
            return
    }
}
