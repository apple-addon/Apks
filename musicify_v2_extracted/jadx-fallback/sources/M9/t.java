package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends com.apple.android.music.model.BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.UserProfile f12369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f12370b;

    public t() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof M9.t
            r1 = 0
            if (r0 == 0) goto L1d
            java.lang.String r0 = r3.f12370b
            M9.t r4 = (M9.t) r4
            java.lang.String r2 = r4.f12370b
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L1d
            com.apple.android.music.storeapi.model.UserProfile r3 = r3.f12369a
            com.apple.android.music.storeapi.model.UserProfile r4 = r4.f12369a
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L1d
            r3 = 1
            return r3
        L1d:
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getCaption() {
            r1 = this;
            java.lang.String r0 = r1.f12370b
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto La
            r1 = 0
            return r1
        La:
            java.lang.String r1 = r1.f12370b
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getImageUrl() {
            r1 = this;
            com.apple.android.music.storeapi.model.UserProfile r0 = r1.f12369a
            if (r0 == 0) goto L15
            com.apple.android.music.storeapi.model.UserProfileImage r0 = r0.getProfileImage()
            if (r0 == 0) goto L15
            com.apple.android.music.storeapi.model.UserProfile r1 = r1.f12369a
            com.apple.android.music.storeapi.model.UserProfileImage r1 = r1.getProfileImage()
            java.lang.String r1 = r1.getUrl()
            return r1
        L15:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getSubTitle() {
            r2 = this;
            com.apple.android.music.storeapi.model.UserProfile r0 = r2.f12369a
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.getHandle()
            if (r0 == 0) goto L3e
            com.apple.android.music.storeapi.model.UserProfile r0 = r2.f12369a
            java.lang.String r0 = r0.getHandle()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3e
            com.apple.android.music.storeapi.model.UserProfile r0 = r2.f12369a
            java.lang.String r0 = r0.getHandle()
            java.lang.String r1 = "@"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L2b
            com.apple.android.music.storeapi.model.UserProfile r2 = r2.f12369a
            java.lang.String r2 = r2.getHandle()
            return r2
        L2b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.UserProfile r2 = r2.f12369a
            java.lang.String r2 = r2.getHandle()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L3e:
            java.lang.String r2 = ""
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.f12369a
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getName()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f12370b
            com.apple.android.music.storeapi.model.UserProfile r1 = r1.f12369a
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isAvailable() {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.f12369a
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public final void setCaption(java.lang.String r1) {
            r0 = this;
            r0.f12370b = r1
            r1 = 68
            r0.notifyPropertyChanged(r1)
            return
    }
}
