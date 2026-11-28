package F7;

/* JADX INFO: renamed from: F7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1132k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4004a;

    public /* synthetic */ C1132k(int r1) {
            r0 = this;
            r0.f4004a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f4004a
            switch(r0) {
                case 0: goto L2e;
                case 1: goto L29;
                case 2: goto L20;
                case 3: goto L18;
                case 4: goto L13;
                case 5: goto Lc;
                default: goto L5;
            }
        L5:
            com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy$Companion r0 = com.apple.android.music.storeapi.stores.proxy.DeviceStoreProxy.Companion
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r0 = r0.create()
            return r0
        Lc:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            return r0
        L13:
            androidx.lifecycle.MediatorLiveData r0 = com.apple.android.music.listennow.ListenNowViewModel.a()
            return r0
        L18:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        L20:
            int r0 = com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment.f43335e
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            return r0
        L29:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.A()
            return r0
        L2e:
            Qj.j0 r0 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.f()
            return r0
    }
}
