package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class w0 extends com.apple.android.music.model.BaseCollectionItemView implements com.apple.android.music.L1, Z6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f42690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42691b;

    public w0() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f42691b = r0
            return
    }

    public w0(com.apple.android.music.model.BaseCollectionItemView r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f42690a = r1
            r0.f42691b = r2
            return
    }

    public void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, Z6.f
    public com.apple.android.music.model.CollectionItemView clone() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r0 = super.clone()
            com.apple.android.music.common.w0 r0 = (com.apple.android.music.common.w0) r0
            com.apple.android.music.model.CollectionItemView r2 = r2.f42690a
            boolean r1 = r2 instanceof com.apple.android.music.model.BaseCollectionItemView
            if (r1 == 0) goto L14
            com.apple.android.music.model.BaseCollectionItemView r2 = (com.apple.android.music.model.BaseCollectionItemView) r2
            com.apple.android.music.model.CollectionItemView r2 = r2.clone()
            r0.f42690a = r2
        L14:
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ java.lang.Object mo18clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    public int f(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.util.List<java.lang.String> getContentIds() {
            r2 = this;
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r1 = "Trying to use a pagination function but it hasn't been implemented for "
            java.lang.String r2 = r1.concat(r2)
            r0.<init>(r2)
            throw r0
    }

    public java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.f42690a
            return r0
    }

    public int getItemCount() {
            r1 = this;
            boolean r0 = r1.f42691b
            if (r0 == 0) goto La
            com.apple.android.music.model.CollectionItemView r1 = r1.f42690a
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public int getItemPosition(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0 = -1
            return r0
    }

    public boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.f42691b
            return r0
    }

    @Override // Z6.f
    public boolean isGroupedCollectionItemDataSource() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void k(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            return
    }

    public boolean l(int r1) {
            r0 = this;
            boolean r0 = r0 instanceof p120f9.a
            return r0
    }

    public void m(java.util.ArrayList r1, java.util.HashMap r2) {
            r0 = this;
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r2 = "Trying to use a pagination function but it hasn't been implemented for "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
    }

    public void release() {
            r0 = this;
            return
    }

    public void removeItem(int r1) {
            r0 = this;
            r0.removeItemAt(r1)
            return
    }

    public void removeItemAt(int r1) {
            r0 = this;
            return
    }

    public void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
