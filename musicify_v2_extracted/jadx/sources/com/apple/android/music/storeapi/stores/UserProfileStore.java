package com.apple.android.music.storeapi.stores;

import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface;
import com.apple.android.music.storeapi.stores.migrators.StoreApiLogException;
import com.apple.android.music.storeapi.stores.migrators.UserProfileStoreMigrator;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import li.d;
import p033b9.C3099m;
import p042bi.s;
import p042bi.v;
import p203jb.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016R\u0018\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/storeapi/stores/UserProfileStore;", "Lcom/apple/android/music/storeapi/stores/BaseStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "store", "Lcom/apple/android/music/storeapi/stores/UserProfileStore$UserProfileTable;", "existsJsonPreferenceFile", "", "loadJsonPreferenceFile", "saveJsonPreferenceFile", "", "clearJsonPreferenceFile", "runMigration", "userProfiles", "", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfile", AccountProperties.DSID, "", "addProfile", "profile", "removeProfile", "clear", "UserProfileTable", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserProfileStore extends BaseStore implements UserProfileStoreInterface {
    private final String TAG = "UserProfileStore";
    private UserProfileTable store = new UserProfileTable();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/stores/UserProfileStore$UserProfileTable;", "", "<init>", "()V", "userProfiles", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "Lkotlin/collections/ArrayList;", "getUserProfiles", "()Ljava/util/ArrayList;", "setUserProfiles", "(Ljava/util/ArrayList;)V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserProfileTable {
        private ArrayList<UserProfile> userProfiles = new ArrayList<>();

        public final ArrayList<UserProfile> getUserProfiles() {
            return this.userProfiles;
        }

        public final void setUserProfiles(ArrayList<UserProfile> arrayList) {
            l.g(arrayList, "<set-?>");
            this.userProfiles = arrayList;
        }
    }

    public UserProfileStore() {
        constructStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addProfile$lambda$6$lambda$5(UserProfile userProfile, UserProfile it) {
        l.g(it, "it");
        return it.getProfileDSID() == userProfile.getProfileDSID();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized void addProfile(UserProfile profile) {
        l.g(profile, "profile");
        try {
            s.K(this.store.getUserProfiles(), new C3099m(profile, 7));
            this.store.getUserProfiles().add(profile);
            save();
            Unit unit = Unit.f62964a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            l.f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized void clear() {
        this.store.getUserProfiles().clear();
        save();
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void clearJsonPreferenceFile() {
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(UserProfileTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        synchronized (UserProfileTable.class) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean existsJsonPreferenceFile() {
        boolean zExists;
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(UserProfileTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (UserProfileTable.class) {
            zExists = file.exists();
        }
        return zExists;
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean loadJsonPreferenceFile() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = UserProfileTable.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(UserProfileTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (UserProfileTable.class) {
            try {
                if (file.exists()) {
                    try {
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        l.f(UTF_8, "UTF_8");
                        String strJ = d.j(file, UTF_8);
                        if (strJ.length() == 0) {
                            file.getAbsolutePath();
                        } else {
                            try {
                                Object objFromJson = n.c().fromJson(strJ, (Class<Object>) UserProfileTable.class);
                                if (objFromJson != null) {
                                    objNewInstance = objFromJson;
                                }
                            } catch (Exception e10) {
                                n.f61073a.getClass();
                                n.d("Failed to parse JSON", e10, file, true, strJ);
                                FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strJ), e10));
                                FirebaseCrashlytics.getInstance().sendUnsentReports();
                                E.a.e(file);
                                throw e10;
                            }
                        }
                    } catch (Exception e11) {
                        n.e(n.f61073a, "Failed to read preferences file", e11, file, 24);
                        E.a.e(file);
                        throw e11;
                    }
                } else {
                    file.getAbsolutePath();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        UserProfileTable userProfileTable = (UserProfileTable) objNewInstance;
        if (userProfileTable == null) {
            return false;
        }
        this.store = userProfileTable;
        return true;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized void removeProfile(UserProfile profile) {
        l.g(profile, "profile");
        try {
            this.store.getUserProfiles().remove(profile);
            save();
            Unit unit = Unit.f62964a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            l.f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void runMigration() throws Exception {
        try {
            this.store.setUserProfiles(new UserProfileStoreMigrator().convert());
            Unit unit = Unit.f62964a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            l.f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void saveJsonPreferenceFile() {
        UserProfileTable userProfileTable = this.store;
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(UserProfileTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        String strConcat = strI.concat(".json");
        File file = new File(fileI, strConcat);
        File file2 = new File(fileI, A.c.d(strConcat, ".tmp"));
        File file3 = new File(fileI, A.c.d(strConcat, ".bak"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (UserProfileTable.class) {
            String json = n.c().toJson(userProfileTable, UserProfileTable.class);
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        l.d(json);
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        l.f(UTF_8, "UTF_8");
                        byte[] bytes = json.getBytes(UTF_8);
                        l.f(bytes, "getBytes(...)");
                        fileOutputStream.write(bytes);
                        fileOutputStream.getFD().sync();
                        Unit unit = Unit.f62964a;
                        fileOutputStream.close();
                        if (file.exists()) {
                            try {
                                n.b(file, file3);
                            } catch (Exception unused) {
                                n.f61073a.getClass();
                            }
                            try {
                                n.f61073a.getClass();
                                n.a(file2, file);
                            } catch (Exception e10) {
                                n.e(n.f61073a, "Atomic move failed", e10, file2, 16);
                                E.a.e(file2);
                            }
                            n.f61073a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit2 = Unit.f62964a;
                        } else {
                            n.f61073a.getClass();
                            n.a(file2, file);
                            n.f61073a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit3 = Unit.f62964a;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            Bd.c.g(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e11) {
                    n.e(n.f61073a, "Failed to write temp file", e11, file2, 24);
                    E.a.e(file2);
                    throw e11;
                }
            } catch (Throwable th4) {
                n.f61073a.getClass();
                Files.deleteIfExists(file2.toPath());
                throw th4;
            }
            throw th;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized UserProfile userProfile(long dsid) {
        Object next;
        try {
            try {
                Iterator<T> it = this.store.getUserProfiles().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((UserProfile) next).getProfileDSID() != dsid);
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                l.f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (UserProfile) next;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized List<UserProfile> userProfiles() {
        try {
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            l.f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return v.M0(this.store.getUserProfiles());
    }
}
