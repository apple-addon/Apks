package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC10975f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40310a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11883a f40311b;

    public /* synthetic */ RunnableC10975f(C11883a c11883a, int i10) {
        this.f40310a = i10;
        this.f40311b = c11883a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        C11883a c11883a = this.f40311b;
        switch (this.f40310a) {
            case 0:
                int i10 = AlbumFragment.f39787a0;
                AlbumFragment albumFragment = (AlbumFragment) c11883a;
                if (albumFragment.isVisible() && (view = albumFragment.getView()) != null && view.isAttachedToWindow()) {
                    albumFragment.invalidateOptionsMenu();
                    break;
                }
                break;
            default:
                String str = PlayerSongViewFragment.f47959t0;
                ((PlayerSongViewFragment) c11883a).m17413O1();
                break;
        }
    }
}
