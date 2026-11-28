package com.apple.android.music.player.fragment;

import android.graphics.Bitmap;
import com.apple.android.music.player.PlayerTransitionImageView;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13783i0 implements PlayerTransitionImageView.InterfaceC13620b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerMainFragment f48064a;

    public C13783i0(PlayerMainFragment playerMainFragment) {
        this.f48064a = playerMainFragment;
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13620b
    /* JADX INFO: renamed from: f */
    public final void mo2618f(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            String str = PlayerMainFragment.f47900g0;
            Objects.toString(bitmap.getConfig());
            bitmap = bitmap.copy(config2, true);
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
        }
        String str2 = PlayerMainFragment.f47900g0;
        PlayerMainFragment playerMainFragment = this.f48064a;
        playerMainFragment.f47911V.submitBitmap(bitmap, playerMainFragment.getMediaBrowser());
    }
}
