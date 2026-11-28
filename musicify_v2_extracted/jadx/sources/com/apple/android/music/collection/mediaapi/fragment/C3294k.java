package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.profiles.GenericProfileFragment;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3294k implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f39204b;

    public /* synthetic */ C3294k(BaseActivityFragment baseActivityFragment, int i10) {
        this.f39203a = i10;
        this.f39204b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f39204b;
        int i10 = 0;
        switch (this.f39203a) {
            case 0:
                ((Boolean) obj).getClass();
                int i11 = AlbumFragment.f38618a0;
                AlbumFragment albumFragment = (AlbumFragment) baseActivityFragment;
                View view = albumFragment.getView();
                if (view != null) {
                    view.postDelayed(new RunnableC3279f(albumFragment, i10), 700L);
                }
                break;
            case 1:
                Unit it = (Unit) obj;
                int i12 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(it, "it");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                com.apple.android.music.library3.B b10 = new com.apple.android.music.library3.B(AppleMusicApplication.a.a().getString(R.string.menu_new_playlist));
                C3492t0 c3492t0 = ((LibraryComposeContentFragment) baseActivityFragment).f44384M;
                if (c3492t0 != null) {
                    c3492t0.s(0, null, b10);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i13 = GenericProfileFragment.f47608y;
                if (zBooleanValue) {
                    GenericProfileFragment genericProfileFragment = (GenericProfileFragment) baseActivityFragment;
                    genericProfileFragment.showLoader(false);
                    genericProfileFragment.invalidateOptionsMenu();
                }
                break;
        }
    }
}
