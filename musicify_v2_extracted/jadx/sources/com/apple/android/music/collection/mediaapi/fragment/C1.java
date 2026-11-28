package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$saveSessionJob$1", f = "PlaylistEditFragment.kt", l = {1071}, m = "invokeSuspend")
public final class C1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f38686b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1(PlaylistEditFragment playlistEditFragment, Continuation continuation) {
        super(2, continuation);
        this.f38686b = playlistEditFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1(this.f38686b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f38685a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            PlaylistEditViewModel playlistEditViewModelA1 = this.f38686b.A1();
            this.f38685a = 1;
            if (PlaylistEditViewModel.savePlaylist$default(playlistEditViewModelA1, null, true, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
