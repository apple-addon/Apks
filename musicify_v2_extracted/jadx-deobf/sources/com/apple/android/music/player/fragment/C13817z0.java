package com.apple.android.music.player.fragment;

import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.collection.mediaapi.controller.C10749e;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.PlayerTransitionImageView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19962D;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p776n7.C20765a;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22275Xf;
import p829q8.AbstractC22512l3;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13817z0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48185b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48186c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewDataBinding f48187d;

    public /* synthetic */ C13817z0(Object obj, Object obj2, ViewDataBinding viewDataBinding, int i10) {
        this.f48184a = i10;
        this.f48185b = obj;
        this.f48186c = obj2;
        this.f48187d = viewDataBinding;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        PlayerTransitionImageView playerTransitionImageView;
        ViewDataBinding viewDataBinding = this.f48187d;
        Object obj = this.f48186c;
        Object obj2 = this.f48185b;
        switch (this.f48184a) {
            case 0:
                String str = PlayerSongViewFragment.f47959t0;
                if (!((C19960B) obj2).f64583a) {
                    C19120e.m25350k((String) obj, EnumC19326a.BOUNDED_BOX, C13449BR.negativeOptionDrawable, C13449BR.sidePadding);
                    AbstractC22275Xf abstractC22275Xf = (AbstractC22275Xf) viewDataBinding;
                    if (abstractC22275Xf != null && (playerTransitionImageView = abstractC22275Xf.f73299a0) != null) {
                        playerTransitionImageView.m15765k();
                    }
                }
                break;
            default:
                NewPlaylistPageController newPlaylistPageController = (NewPlaylistPageController) obj2;
                int iM27359c = 0;
                boolean z10 = newPlaylistPageController.getSession().playlistPersistentID() == 0;
                if (!newPlaylistPageController.isEditTextFocused || z10) {
                    C19962D c19962d = new C19962D();
                    C20765a.d dVar = (C20765a.d) obj;
                    if (dVar == C20765a.d.FOUR_UP) {
                        String unused = NewPlaylistPageController.TAG;
                        c19962d.f64585a = 1;
                    } else if (z10) {
                        c19962d.f64585a = newPlaylistPageController.currentGeneratedArt != -1 ? newPlaylistPageController.currentGeneratedArt : 1;
                        String unused2 = NewPlaylistPageController.TAG;
                    } else if (dVar == C20765a.d.GENERATED_ARTWORK && newPlaylistPageController.currentGeneratedArt != 0) {
                        String unused3 = NewPlaylistPageController.TAG;
                        int unused4 = newPlaylistPageController.currentGeneratedArt;
                        List<C20765a.a> coversList = newPlaylistPageController.viewModel.getCoversList();
                        if (coversList != null) {
                            C20765a c20765a = C20765a.f67419a;
                            int i10 = newPlaylistPageController.currentGeneratedArt;
                            c20765a.getClass();
                            iM27359c = C20765a.m27359c(i10, coversList);
                        }
                        c19962d.f64585a = iM27359c;
                    } else if (dVar == C20765a.d.CUSTOM_ARTWORK) {
                        String unused5 = NewPlaylistPageController.TAG;
                        c19962d.f64585a = 0;
                    }
                    ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
                    RecyclerView.AbstractC9405f adapter = viewPager2 != null ? viewPager2.getAdapter() : null;
                    NewPlaylistPageController.C10697c c10697c = adapter instanceof NewPlaylistPageController.C10697c ? (NewPlaylistPageController.C10697c) adapter : null;
                    if (c10697c != null) {
                        c10697c.m13538t(new C10749e(c10697c, c19962d, newPlaylistPageController, (AbstractC22512l3) viewDataBinding));
                    }
                }
                break;
        }
        return Unit.f64582a;
    }
}
