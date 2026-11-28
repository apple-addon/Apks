package com.apple.android.music.player.fragment;

import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.PlayerTransitionImageView;
import java.util.List;
import kotlin.Unit;
import p338q8.AbstractC5988l3;
import p338q8.Xf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewDataBinding f46913d;

    public /* synthetic */ z0(Object obj, Object obj2, ViewDataBinding viewDataBinding, int i10) {
        this.f46910a = i10;
        this.f46911b = obj;
        this.f46912c = obj2;
        this.f46913d = viewDataBinding;
    }

    @Override // p308oi.a
    public final Object invoke() {
        PlayerTransitionImageView playerTransitionImageView;
        ViewDataBinding viewDataBinding = this.f46913d;
        Object obj = this.f46912c;
        Object obj2 = this.f46911b;
        switch (this.f46910a) {
            case 0:
                String str = PlayerSongViewFragment.f46687t0;
                if (!((kotlin.jvm.internal.B) obj2).f62965a) {
                    p179i7.e.k((String) obj, p199j7.a.BOUNDED_BOX, BR.negativeOptionDrawable, BR.sidePadding);
                    Xf xf2 = (Xf) viewDataBinding;
                    if (xf2 != null && (playerTransitionImageView = xf2.f71591a0) != null) {
                        playerTransitionImageView.k();
                    }
                }
                break;
            default:
                NewPlaylistPageController newPlaylistPageController = (NewPlaylistPageController) obj2;
                int iC = 0;
                boolean z10 = newPlaylistPageController.getSession().playlistPersistentID() == 0;
                if (!newPlaylistPageController.isEditTextFocused || z10) {
                    kotlin.jvm.internal.D d10 = new kotlin.jvm.internal.D();
                    n7.a.d dVar = (n7.a.d) obj;
                    if (dVar == n7.a.d.FOUR_UP) {
                        String unused = NewPlaylistPageController.TAG;
                        d10.f62967a = 1;
                    } else if (z10) {
                        d10.f62967a = newPlaylistPageController.currentGeneratedArt != -1 ? newPlaylistPageController.currentGeneratedArt : 1;
                        String unused2 = NewPlaylistPageController.TAG;
                    } else if (dVar == n7.a.d.GENERATED_ARTWORK && newPlaylistPageController.currentGeneratedArt != 0) {
                        String unused3 = NewPlaylistPageController.TAG;
                        int unused4 = newPlaylistPageController.currentGeneratedArt;
                        List<p277n7.a.C0776a> coversList = newPlaylistPageController.viewModel.getCoversList();
                        if (coversList != null) {
                            p277n7.a aVar = p277n7.a.f65763a;
                            int i10 = newPlaylistPageController.currentGeneratedArt;
                            aVar.getClass();
                            iC = p277n7.a.c(i10, coversList);
                        }
                        d10.f62967a = iC;
                    } else if (dVar == n7.a.d.CUSTOM_ARTWORK) {
                        String unused5 = NewPlaylistPageController.TAG;
                        d10.f62967a = 0;
                    }
                    ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
                    RecyclerView.f adapter = viewPager2 != null ? viewPager2.getAdapter() : null;
                    NewPlaylistPageController.c cVar = adapter instanceof NewPlaylistPageController.c ? (NewPlaylistPageController.c) adapter : null;
                    if (cVar != null) {
                        cVar.t(new com.apple.android.music.collection.mediaapi.controller.e(cVar, d10, newPlaylistPageController, (AbstractC5988l3) viewDataBinding));
                    }
                }
                break;
        }
        return Unit.f62964a;
    }
}
