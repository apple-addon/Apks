package com.apple.android.music.storeapi.stores.proxy;

import com.apple.android.music.storeapi.stores.DeviceStore;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/DeviceStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "<init>", "()V", "deviceStore", "getDeviceStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "setDeviceStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)V", "setValueForKey", "", "key", "", "value", "valueForKey", "removeKey", "clear", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DeviceStoreProxy implements DeviceStoreInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;
    public DeviceStoreInterface deviceStore;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/DeviceStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final DeviceStoreInterface create() {
            String unused = DeviceStoreProxy.TAG;
            return new DeviceStore();
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public void clear() {
        getDeviceStore().clear();
    }

    public final DeviceStoreInterface getDeviceStore() {
        DeviceStoreInterface deviceStoreInterface = this.deviceStore;
        if (deviceStoreInterface != null) {
            return deviceStoreInterface;
        }
        C19981l.m26531m("deviceStore");
        throw null;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public void removeKey(String key) {
        C19981l.m26525g(key, "key");
        getDeviceStore().removeKey(key);
    }

    public final void setDeviceStore(DeviceStoreInterface deviceStoreInterface) {
        C19981l.m26525g(deviceStoreInterface, "<set-?>");
        this.deviceStore = deviceStoreInterface;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public void setValueForKey(String key, String value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        getDeviceStore().setValueForKey(key, value);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public String valueForKey(String key) {
        C19981l.m26525g(key, "key");
        return getDeviceStore().valueForKey(key);
    }
}
