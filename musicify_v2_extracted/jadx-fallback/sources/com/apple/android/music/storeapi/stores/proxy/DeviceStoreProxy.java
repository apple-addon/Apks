package com.apple.android.music.storeapi.stores.proxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/DeviceStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "<init>", "()V", "deviceStore", "getDeviceStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "setDeviceStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)V", "setValueForKey", "", "key", "", "value", "valueForKey", "removeKey", "clear", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceStoreProxy implements com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface {
    public static final com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy.Companion Companion = null;
    private static final java.lang.String TAG = null;
    public com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface deviceStore;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/DeviceStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface create() {
                r0 = this;
                com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy.access$getTAG$cp()
                com.apple.android.music.storeapi.stores.DeviceStore r0 = new com.apple.android.music.storeapi.stores.DeviceStore
                r0.<init>()
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy$Companion r0 = new com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy.TAG = r0
            return
    }

    public DeviceStoreProxy() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy.TAG
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public void clear() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r0 = r0.getDeviceStore()
            r0.clear()
            return
    }

    public final com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface getDeviceStore() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r0 = r0.deviceStore
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "deviceStore"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public void removeKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r1 = r1.getDeviceStore()
            r1.removeKey(r2)
            return
    }

    public final void setDeviceStore(com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.deviceStore = r2
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public void setValueForKey(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r1 = r1.getDeviceStore()
            r1.setValueForKey(r2, r3)
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface
    public java.lang.String valueForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r1 = r1.getDeviceStore()
            java.lang.String r1 = r1.valueForKey(r2)
            return r1
    }
}
