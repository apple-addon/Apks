package com.apple.android.music.library.fragments;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.appbar.AppBarLayout;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22636s8;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC12759p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45257b;

    public /* synthetic */ RunnableC12759p(Object obj, int i10) {
        this.f45256a = i10;
        this.f45257b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f45257b;
        switch (this.f45256a) {
            case 0:
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj;
                AbstractC22636s8 abstractC22636s8 = libraryDetailsPageFragment.f45046o0;
                if (abstractC22636s8 != null) {
                    int i10 = C15557f1.f52645a;
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    abstractC22636s8.mo29039s0(AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.margin_64));
                }
                AppBarLayout appBarLayout = libraryDetailsPageFragment.f45039h0;
                if (appBarLayout != null) {
                    appBarLayout.m22191f(false, true, true);
                }
                break;
            default:
                ((InterfaceC21222a) obj).invoke();
                break;
        }
    }
}
