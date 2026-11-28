package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library3.C12879B;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.profiles.GenericProfileFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10995k implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40381a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f40382b;

    public /* synthetic */ C10995k(BaseActivityFragment baseActivityFragment, int i10) {
        this.f40381a = i10;
        this.f40382b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f40382b;
        int i10 = 0;
        switch (this.f40381a) {
            case 0:
                ((Boolean) obj).getClass();
                int i11 = AlbumFragment.f39787a0;
                AlbumFragment albumFragment = (AlbumFragment) baseActivityFragment;
                View view = albumFragment.getView();
                if (view != null) {
                    view.postDelayed(new RunnableC10975f(albumFragment, i10), 700L);
                }
                break;
            case 1:
                Unit it = (Unit) obj;
                int i12 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(it, "it");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                C12879B c12879b = new C12879B(AppleMusicApplication.C10541a.m15193a().getString(R.string.menu_new_playlist));
                C11950t0 c11950t0 = ((LibraryComposeContentFragment) baseActivityFragment).f45613M;
                if (c11950t0 != null) {
                    c11950t0.mo15846s(0, null, c12879b);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i13 = GenericProfileFragment.f48895y;
                if (zBooleanValue) {
                    GenericProfileFragment genericProfileFragment = (GenericProfileFragment) baseActivityFragment;
                    genericProfileFragment.showLoader(false);
                    genericProfileFragment.invalidateOptionsMenu();
                }
                break;
        }
    }
}
