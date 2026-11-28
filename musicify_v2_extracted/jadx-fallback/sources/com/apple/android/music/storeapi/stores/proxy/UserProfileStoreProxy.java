package com.apple.android.music.storeapi.stores.proxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "<init>", "()V", "userProfileStore", "getUserProfileStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "setUserProfileStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;)V", "userProfiles", "", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfile", "dsid", "", "addProfile", "", "profile", "removeProfile", "clear", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserProfileStoreProxy implements com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface {
    public static final com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy.Companion Companion = null;
    private static final java.lang.String TAG = null;
    public com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface userProfileStore;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface create() {
                r0 = this;
                com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy.access$getTAG$cp()
                com.apple.android.music.storeapi.stores.UserProfileStore r0 = new com.apple.android.music.storeapi.stores.UserProfileStore
                r0.<init>()
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy$Companion r0 = new com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy.TAG = r0
            return
    }

    public UserProfileStoreProxy() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy.TAG
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public void addProfile(com.apple.android.music.storeapi.model.UserProfile r2) {
            r1 = this;
            java.lang.String r0 = "profile"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r1 = r1.getUserProfileStore()
            r1.addProfile(r2)
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public void clear() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.getUserProfileStore()
            r0.clear()
            return
    }

    public final com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface getUserProfileStore() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.userProfileStore
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "userProfileStore"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public void removeProfile(com.apple.android.music.storeapi.model.UserProfile r2) {
            r1 = this;
            java.lang.String r0 = "profile"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r1 = r1.getUserProfileStore()
            r1.removeProfile(r2)
            return
    }

    public final void setUserProfileStore(com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.userProfileStore = r2
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public com.apple.android.music.storeapi.model.UserProfile userProfile(long r1) {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.getUserProfileStore()
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.userProfile(r1)
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public java.util.List<com.apple.android.music.storeapi.model.UserProfile> userProfiles() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.getUserProfileStore()
            java.util.List r0 = r0.userProfiles()
            return r0
    }
}
