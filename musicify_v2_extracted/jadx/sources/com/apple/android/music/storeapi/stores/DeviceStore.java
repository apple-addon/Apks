package com.apple.android.music.storeapi.stores;

import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.storeapi.model.UserProfileKt;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import com.apple.android.music.storeapi.stores.migrators.DeviceStoreMigrator;
import com.apple.android.music.storeapi.stores.migrators.StoreApiLogException;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import li.d;
import p203jb.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016R\u0018\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/stores/DeviceStore;", "Lcom/apple/android/music/storeapi/stores/BaseStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "store", "Lcom/apple/android/music/storeapi/stores/DeviceStore$DeviceStoreTable;", "existsJsonPreferenceFile", "", "loadJsonPreferenceFile", "saveJsonPreferenceFile", "", "clearJsonPreferenceFile", "runMigration", "setValueForKey", "key", "value", "valueForKey", "removeKey", "clear", "DeviceStoreTable", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceStore extends BaseStore implements DeviceStoreInterface {
    private final String TAG = "DeviceStore";
    private DeviceStoreTable store = new DeviceStoreTable();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/storeapi/stores/DeviceStore$DeviceStoreTable;", "", "<init>", "()V", "keyVals", "Ljava/util/concurrent/ConcurrentHashMap;", "", "getKeyVals", "()Ljava/util/concurrent/ConcurrentHashMap;", "setKeyVals", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeviceStoreTable {
        private ConcurrentHashMap<String, String> keyVals = new ConcurrentHashMap<>();

        public final ConcurrentHashMap<String, String> getKeyVals() {
            return this.keyVals;
        }

        public final void setKeyVals(ConcurrentHashMap<String, String> concurrentHashMap) {
            l.g(concurrentHashMap, "<set-?>");
            this.keyVals = concurrentHashMap;
        }
    }

    public DeviceStore() {
        constructStore();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public synchronized void clear() {
        try {
            this.store.getKeyVals().clear();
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
    public void clearJsonPreferenceFile() {
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(DeviceStoreTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        synchronized (DeviceStoreTable.class) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean existsJsonPreferenceFile() {
        boolean zExists;
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(DeviceStoreTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (DeviceStoreTable.class) {
            zExists = file.exists();
        }
        return zExists;
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean loadJsonPreferenceFile() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = DeviceStoreTable.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(DeviceStoreTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (DeviceStoreTable.class) {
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
                                Object objFromJson = n.c().fromJson(strJ, (Class<Object>) DeviceStoreTable.class);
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
        DeviceStoreTable deviceStoreTable = (DeviceStoreTable) objNewInstance;
        if (deviceStoreTable == null) {
            return false;
        }
        this.store = deviceStoreTable;
        return true;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public synchronized void removeKey(String key) {
        l.g(key, "key");
        try {
            this.store.getKeyVals().remove(key);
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
            this.store.setKeyVals(new ConcurrentHashMap<>(new DeviceStoreMigrator().convert()));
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
        DeviceStoreTable deviceStoreTable = this.store;
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(DeviceStoreTable.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        String strConcat = strI.concat(".json");
        File file = new File(fileI, strConcat);
        File file2 = new File(fileI, A.c.d(strConcat, ".tmp"));
        File file3 = new File(fileI, A.c.d(strConcat, ".bak"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (DeviceStoreTable.class) {
            String json = n.c().toJson(deviceStoreTable, DeviceStoreTable.class);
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

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public synchronized void setValueForKey(String key, String value) {
        l.g(key, "key");
        l.g(value, "value");
        try {
            this.store.getKeyVals().put(key, value);
            save();
            Unit unit = Unit.f62964a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            l.f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public synchronized String valueForKey(String key) {
        l.g(key, "key");
        try {
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            l.f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return (String) UserProfileKt.valueForKey(this.store.getKeyVals(), key, null);
    }
}
