package com.apple.android.music.storeapi.stores.proxy;

import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.UserProfileStore;
import com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "<init>", "()V", "userProfileStore", "getUserProfileStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "setUserProfileStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;)V", "userProfiles", "", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfile", AccountProperties.DSID, "", "addProfile", "", "profile", "removeProfile", "clear", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UserProfileStoreProxy implements UserProfileStoreInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;
    public UserProfileStoreInterface userProfileStore;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final UserProfileStoreInterface create() {
            String unused = UserProfileStoreProxy.TAG;
            return new UserProfileStore();
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public void addProfile(UserProfile profile) {
        C19981l.m26525g(profile, "profile");
        getUserProfileStore().addProfile(profile);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public void clear() {
        getUserProfileStore().clear();
    }

    public final UserProfileStoreInterface getUserProfileStore() {
        UserProfileStoreInterface userProfileStoreInterface = this.userProfileStore;
        if (userProfileStoreInterface != null) {
            return userProfileStoreInterface;
        }
        C19981l.m26531m("userProfileStore");
        throw null;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public void removeProfile(UserProfile profile) {
        C19981l.m26525g(profile, "profile");
        getUserProfileStore().removeProfile(profile);
    }

    public final void setUserProfileStore(UserProfileStoreInterface userProfileStoreInterface) {
        C19981l.m26525g(userProfileStoreInterface, "<set-?>");
        this.userProfileStore = userProfileStoreInterface;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public UserProfile userProfile(long dsid) {
        return getUserProfileStore().userProfile(dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public List<UserProfile> userProfiles() {
        return getUserProfileStore().userProfiles();
    }
}
