package com.apple.android.music.commerce.fragments;

import android.widget.ImageButton;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import p338q8.AbstractC5995la;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3387v implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40286b;

    public /* synthetic */ C3387v(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40285a = i10;
        this.f40286b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f40286b;
        Boolean bool = (Boolean) obj;
        switch (this.f40285a) {
            case 0:
                PlayBillingFragment playBillingFragment = (PlayBillingFragment) componentCallbacksC2867o;
                String str = playBillingFragment.f40116c;
                if (bool.booleanValue()) {
                    playBillingFragment.o1();
                    return;
                }
                return;
            default:
                String str2 = PlayerSongViewFragment.f46687t0;
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) componentCallbacksC2867o;
                if (bool.booleanValue()) {
                    AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
                    if (abstractC5995la == null) {
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw null;
                    }
                    abstractC5995la.f72885f0.setImportantForAccessibility(2);
                    AbstractC5995la abstractC5995la2 = playerSongViewFragment.f46690b0;
                    if (abstractC5995la2 != null) {
                        abstractC5995la2.f72885f0.setContentDescription(null);
                        return;
                    } else {
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw null;
                    }
                }
                AbstractC5995la abstractC5995la3 = playerSongViewFragment.f46690b0;
                if (abstractC5995la3 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                abstractC5995la3.f72885f0.setImportantForAccessibility(0);
                AbstractC5995la abstractC5995la4 = playerSongViewFragment.f46690b0;
                if (abstractC5995la4 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                ImageButton imageButton = abstractC5995la4.f72885f0;
                imageButton.setContentDescription(imageButton.getContext().getString(R.string.ax_fullscreen_on));
                return;
        }
    }
}
