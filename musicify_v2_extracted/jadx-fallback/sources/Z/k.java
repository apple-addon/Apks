package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27496b;

    public /* synthetic */ k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f27495a = r2
            r0.f27496b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f27496b
            int r3 = r3.f27495a
            switch(r3) {
                case 0: goto La3;
                case 1: goto L9c;
                case 2: goto L8b;
                case 3: goto L53;
                case 4: goto L4a;
                case 5: goto L41;
                case 6: goto L1d;
                case 7: goto L10;
                default: goto L7;
            }
        L7:
            java.lang.String r0 = (java.lang.String) r0
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener r4 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener) r4
            kotlin.Unit r3 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1.d(r0, r4)
            return r3
        L10:
            com.apple.android.music.storeapi.model.Cookie r0 = (com.apple.android.music.storeapi.model.Cookie) r0
            com.apple.android.music.storeapi.model.Cookie r4 = (com.apple.android.music.storeapi.model.Cookie) r4
            boolean r3 = com.apple.android.music.storeapi.stores.CookieStore.c(r0, r4)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L1d:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            int r3 = com.apple.android.music.common.MainActivity.f40503n1
            boolean r3 = r4.booleanValue()
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            if (r3 == 0) goto L38
            Qb.a r3 = Qb.a.f15781a
            r3.getClass()
            boolean r3 = Qb.a.j()
            if (r3 != 0) goto L38
            r0.finish()
            goto L3f
        L38:
            com.apple.android.music.common.MainActivityViewModel r3 = r0.i1()
            r3.onConsumptionOnlyResolved()
        L3f:
            r3 = 0
            return r3
        L41:
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel) r0
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            androidx.lifecycle.H r3 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.e(r0, r4)
            return r3
        L4a:
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r0
            kotlin.Pair r4 = (kotlin.Pair) r4
            kotlin.Unit r3 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.s1(r0, r4)
            return r3
        L53:
            dk.a r4 = (p088dk.a) r4
            java.lang.String r3 = "$this$buildSerialDescriptor"
            kotlin.jvm.internal.l.g(r4, r3)
            bk.g r0 = (p044bk.g) r0
            java.util.LinkedHashMap r3 = r0.f36354e
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L66:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            bk.c r0 = (p044bk.c) r0
            dk.e r0 = r0.getDescriptor()
            r2 = 12
            p088dk.a.b(r4, r1, r0, r2)
            goto L66
        L88:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L8b:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r4, r3)
            int r3 = com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.f43321f
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L9c:
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            kotlin.Unit r3 = androidx.lifecycle.Transformations$switchMap$2.a(r0, r4)
            return r3
        La3:
            P0.p r4 = (P0.p) r4
            java.lang.Boolean r3 = r4.b()
            if (r3 == 0) goto Lbd
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lb4
            y1.a r3 = p487y1.a.On
            goto Lb6
        Lb4:
            y1.a r3 = p487y1.a.Off
        Lb6:
            w1.L r0 = (p447w1.L) r0
            p447w1.H.q(r0, r3)
            r3 = 1
            goto Lbe
        Lbd:
            r3 = 0
        Lbe:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
