package com.apple.android.music.library;

import D1.v;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;", "Lcom/apple/android/music/library/LibraryBaseViewModelIMPL;", "<init>", "()V", "", "showSearchLibraryTabNoSignedUserError", "Lcom/apple/android/medialibrary/results/SVMediaError$a;", "errorCode", "showErrorView", "(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2LibraryTabViewModelImp extends LibraryBaseViewModelIMPL {
    public static final int $stable = 0;
    private static final String TAG = "Search2LibraryTabViewModelImp";

    private final void showSearchLibraryTabNoSignedUserError() {
        Log.d(TAG, "showSearchLibraryTabNoSignedUserError()");
        initErrorLayout();
        getErrorTitleTextLiveData().postValue(getString(R.string.search_no_result_title));
        getErrorDescriptionTextLiveData().postValue(getString(R.string.search_no_result_body));
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void showErrorView(SVMediaError.a errorCode) {
        Log.d(TAG, " showErrorView showErrorView");
        if (v.e().a().isLoggedIn()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                super.showErrorView(errorCode);
                return;
            }
        }
        showSearchLibraryTabNoSignedUserError();
    }
}
