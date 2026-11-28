package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;", "Lcom/apple/android/music/library/LibraryBaseViewModelIMPL;", "<init>", "()V", "", "showSearchLibraryTabNoSignedUserError", "Lcom/apple/android/medialibrary/results/SVMediaError$a;", "errorCode", "showErrorView", "(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2LibraryTabViewModelImp extends com.apple.android.music.library.LibraryBaseViewModelIMPL {
    public static final int $stable = 0;
    public static final com.apple.android.music.library.Search2LibraryTabViewModelImp.a Companion = null;
    private static final java.lang.String TAG = "Search2LibraryTabViewModelImp";

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.library.Search2LibraryTabViewModelImp$a r0 = new com.apple.android.music.library.Search2LibraryTabViewModelImp$a
            r0.<init>()
            com.apple.android.music.library.Search2LibraryTabViewModelImp.Companion = r0
            return
    }

    public Search2LibraryTabViewModelImp() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void showSearchLibraryTabNoSignedUserError() {
            r2 = this;
            java.lang.String r0 = com.apple.android.music.library.Search2LibraryTabViewModelImp.TAG
            java.lang.String r1 = "showSearchLibraryTabNoSignedUserError()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            r2.initErrorLayout()
            androidx.lifecycle.MutableLiveData r0 = r2.getErrorTitleTextLiveData()
            r1 = 2132019441(0x7f1408f1, float:1.9677217E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData r0 = r2.getErrorDescriptionTextLiveData()
            r1 = 2132019440(0x7f1408f0, float:1.9677215E38)
            java.lang.String r2 = r2.getString(r1)
            r0.postValue(r2)
            return
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void showErrorView(com.apple.android.medialibrary.results.SVMediaError.a r3) {
            r2 = this;
            java.lang.String r0 = com.apple.android.music.library.Search2LibraryTabViewModelImp.TAG
            java.lang.String r1 = " showErrorView showErrorView"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            if (r0 == 0) goto L25
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L21
            goto L25
        L21:
            super.showErrorView(r3)
            return
        L25:
            r2.showSearchLibraryTabNoSignedUserError()
            return
    }
}
