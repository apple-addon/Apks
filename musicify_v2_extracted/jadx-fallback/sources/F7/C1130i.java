package F7;

/* JADX INFO: renamed from: F7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1130i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4001a;

    public /* synthetic */ C1130i(int r1) {
            r0 = this;
            r0.f4001a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f4001a
            switch(r0) {
                case 0: goto L2a;
                case 1: goto L24;
                case 2: goto L1f;
                case 3: goto L1a;
                case 4: goto L15;
                case 5: goto L12;
                case 6: goto Lb;
                default: goto L5;
            }
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        Lb:
            com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy$Companion r0 = com.apple.android.music.storeapi.stores.proxy.UserProfileStoreProxy.Companion
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r0.create()
            return r0
        L12:
            java.lang.String r0 = "Error loading more follow requests"
            return r0
        L15:
            android.os.Bundle r0 = com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.c()
            return r0
        L1a:
            Xa.c r0 = com.apple.android.music.listennow.ListenNowEpoxyController.x()
            return r0
        L1f:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.g()
            return r0
        L24:
            s2.a r0 = new s2.a
            r0.<init>()
            return r0
        L2a:
            Qj.j0 r0 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.l()
            return r0
    }
}
