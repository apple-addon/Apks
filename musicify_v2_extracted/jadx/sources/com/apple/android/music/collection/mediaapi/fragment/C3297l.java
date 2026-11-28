package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$addUpsellBanner$1", f = "AlbumFragment.kt", l = {752}, m = "invokeSuspend")
public final class C3297l extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlbumFragment f39213b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3297l(AlbumFragment albumFragment, Continuation<? super C3297l> continuation) {
        super(2, continuation);
        this.f39213b = albumFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3297l(this.f39213b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3297l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39212a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Q7.n.a aVar2 = Q7.n.f15730a;
            this.f39212a = 1;
            obj = aVar2.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        String str = (String) obj;
        AlbumFragment albumFragment = this.f39213b;
        if (str != null) {
            View view = albumFragment.getView();
            Toolbar toolbar = view != null ? (Toolbar) view.findViewById(R.id.toolbar_actionbar) : null;
            if (toolbar != null) {
                toolbar.setNavigationIcon(R.drawable.ic_dialog_close_dark);
            }
        }
        int i11 = AlbumFragment.f38618a0;
        albumFragment.w1().setUpsellBannerTitle(str);
        AlbumPageController albumPageController = albumFragment.f38637h;
        if (albumPageController != null) {
            albumPageController.setUpsellBannerTitle(str);
            return Unit.f62964a;
        }
        kotlin.jvm.internal.l.m("albumPageController");
        throw null;
    }
}
