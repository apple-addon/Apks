package com.apple.android.music.storeapi.stores.interfaces;

import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H&J\b\u0010\f\u001a\u00020\tH&¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "", "userProfiles", "", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfile", AccountProperties.DSID, "", "addProfile", "", "profile", "removeProfile", "clear", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface UserProfileStoreInterface {
    void addProfile(UserProfile profile);

    void clear();

    void removeProfile(UserProfile profile);

    UserProfile userProfile(long dsid);

    List<UserProfile> userProfiles();
}
