package com.apple.android.music.commerce.fragments;

import android.widget.ImageButton;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22519la;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11400v implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f41469b;

    public /* synthetic */ C11400v(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f41468a = i10;
        this.f41469b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f41469b;
        Boolean bool = (Boolean) obj;
        switch (this.f41468a) {
            case 0:
                PlayBillingFragment playBillingFragment = (PlayBillingFragment) componentCallbacksC9028o;
                String str = playBillingFragment.f41297c;
                if (bool.booleanValue()) {
                    playBillingFragment.m15696o1();
                    return;
                }
                return;
            default:
                String str2 = PlayerSongViewFragment.f47959t0;
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) componentCallbacksC9028o;
                if (bool.booleanValue()) {
                    AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
                    if (abstractC22519la == null) {
                        C19981l.m26531m("songViewBinding");
                        throw null;
                    }
                    abstractC22519la.f74593f0.setImportantForAccessibility(2);
                    AbstractC22519la abstractC22519la2 = playerSongViewFragment.f47962b0;
                    if (abstractC22519la2 != null) {
                        abstractC22519la2.f74593f0.setContentDescription(null);
                        return;
                    } else {
                        C19981l.m26531m("songViewBinding");
                        throw null;
                    }
                }
                AbstractC22519la abstractC22519la3 = playerSongViewFragment.f47962b0;
                if (abstractC22519la3 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                abstractC22519la3.f74593f0.setImportantForAccessibility(0);
                AbstractC22519la abstractC22519la4 = playerSongViewFragment.f47962b0;
                if (abstractC22519la4 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                ImageButton imageButton = abstractC22519la4.f74593f0;
                imageButton.setContentDescription(imageButton.getContext().getString(R.string.ax_fullscreen_on));
                return;
        }
    }
}
