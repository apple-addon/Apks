package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3279f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3464a f39134b;

    public /* synthetic */ RunnableC3279f(C3464a c3464a, int i10) {
        this.f39133a = i10;
        this.f39134b = c3464a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        C3464a c3464a = this.f39134b;
        switch (this.f39133a) {
            case 0:
                int i10 = AlbumFragment.f38618a0;
                AlbumFragment albumFragment = (AlbumFragment) c3464a;
                if (albumFragment.isVisible() && (view = albumFragment.getView()) != null && view.isAttachedToWindow()) {
                    albumFragment.invalidateOptionsMenu();
                    break;
                }
                break;
            default:
                String str = PlayerSongViewFragment.f46687t0;
                ((PlayerSongViewFragment) c3464a).O1();
                break;
        }
    }
}
