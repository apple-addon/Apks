package com.apple.android.music.player.fragment;

import android.graphics.Bitmap;
import com.apple.android.music.player.PlayerTransitionImageView;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3911i0 implements PlayerTransitionImageView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46792a;

    public C3911i0(PlayerMainFragment playerMainFragment) {
        this.f46792a = playerMainFragment;
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public final void f(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            String str = PlayerMainFragment.f46629g0;
            Objects.toString(bitmap.getConfig());
            bitmap = bitmap.copy(config2, true);
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
        }
        String str2 = PlayerMainFragment.f46629g0;
        PlayerMainFragment playerMainFragment = this.f46792a;
        playerMainFragment.f46640V.submitBitmap(bitmap, playerMainFragment.getMediaBrowser());
    }
}
