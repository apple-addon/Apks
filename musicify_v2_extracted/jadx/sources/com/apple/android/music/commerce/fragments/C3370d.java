package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3370d implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40238b;

    public /* synthetic */ C3370d(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40237a = i10;
        this.f40238b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f40238b;
        switch (this.f40237a) {
            case 0:
                GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) componentCallbacksC2867o;
                String str = googleWelcomeUpsellFragment.f40071M;
                if (!((Boolean) obj).booleanValue()) {
                    AbstractC3382p.d1(googleWelcomeUpsellFragment, 3);
                } else {
                    googleWelcomeUpsellFragment.r1();
                    CustomTextButton customTextButton = googleWelcomeUpsellFragment.f40072Q;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(true);
                    }
                }
                break;
            default:
                Unit it = (Unit) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(it, "it");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                LibraryComposeContentFragment.o oVar = new LibraryComposeContentFragment.o(AppleMusicApplication.a.a().getString(R.string.menu_new_playlist));
                C3492t0 c3492t0 = ((LibraryComposeContentFragment) componentCallbacksC2867o).f44384M;
                if (c3492t0 != null) {
                    c3492t0.s(0, null, oVar);
                }
                break;
        }
    }
}
