package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$onDeleteTrackFromSession$1$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3337y1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39334b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3337y1(PlaylistEditFragment playlistEditFragment, int i10, Continuation<? super C3337y1> continuation) {
        super(2, continuation);
        this.f39333a = playlistEditFragment;
        this.f39334b = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3337y1(this.f39333a, this.f39334b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3337y1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        HashMap<String, String> map = PlaylistEditFragment.f38861e;
        PlaylistEditFragment playlistEditFragment = this.f39333a;
        J9.a playlistEditSession = playlistEditFragment.A1().getPlaylistEditSession();
        int i10 = this.f39334b;
        MediaEntity mediaEntityK = playlistEditSession != null ? playlistEditSession.k(i10) : null;
        if (mediaEntityK != null) {
            if (playlistEditFragment.y1().getItemPreviewed().getValue() == mediaEntityK) {
                playlistEditFragment.y1().resetPreviewState();
            }
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DELETE;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
            PlaylistEditFragment.C1(playlistEditFragment, clickTargetType, clickActionType, null, mediaEntityK.getId(), PlaylistEditFragment.z1(mediaEntityK, clickTargetType, null), null, BR.rtlMirror);
        }
        playlistEditFragment.A1().removeItemAtIndex(i10);
        return Unit.f62964a;
    }
}
