package com.apple.android.music.library.fragments;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.utils.f1;
import com.google.android.material.appbar.AppBarLayout;
import p338q8.AbstractC6111s8;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3633p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44031b;

    public /* synthetic */ RunnableC3633p(Object obj, int i10) {
        this.f44030a = i10;
        this.f44031b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f44031b;
        switch (this.f44030a) {
            case 0:
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj;
                AbstractC6111s8 abstractC6111s8 = libraryDetailsPageFragment.f43820o0;
                if (abstractC6111s8 != null) {
                    int i10 = f1.f51264a;
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    abstractC6111s8.s0(AppleMusicApplication.a.a().getResources().getDimension(R.dimen.margin_64));
                }
                AppBarLayout appBarLayout = libraryDetailsPageFragment.f43813h0;
                if (appBarLayout != null) {
                    appBarLayout.f(false, true, true);
                }
                break;
            default:
                ((p308oi.a) obj).invoke();
                break;
        }
    }
}
