package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11382d implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41420a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f41421b;

    public /* synthetic */ C11382d(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f41420a = i10;
        this.f41421b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f41421b;
        switch (this.f41420a) {
            case 0:
                GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) componentCallbacksC9028o;
                String str = googleWelcomeUpsellFragment.f41251M;
                if (!((Boolean) obj).booleanValue()) {
                    AbstractC11394p.m15728d1(googleWelcomeUpsellFragment, 3);
                } else {
                    googleWelcomeUpsellFragment.m15688r1();
                    CustomTextButton customTextButton = googleWelcomeUpsellFragment.f41252Q;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(true);
                    }
                }
                break;
            default:
                Unit it = (Unit) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(it, "it");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                LibraryComposeContentFragment.C12924o c12924o = new LibraryComposeContentFragment.C12924o(AppleMusicApplication.C10541a.m15193a().getString(R.string.menu_new_playlist));
                C11950t0 c11950t0 = ((LibraryComposeContentFragment) componentCallbacksC9028o).f45613M;
                if (c11950t0 != null) {
                    c11950t0.mo15846s(0, null, c12924o);
                }
                break;
        }
    }
}
