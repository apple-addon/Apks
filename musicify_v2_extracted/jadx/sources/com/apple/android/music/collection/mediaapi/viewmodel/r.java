package com.apple.android.music.collection.mediaapi.viewmodel;

import Nj.G;
import Nj.K;
import android.util.Log;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$2$2", f = "PlaylistViewModel.kt", l = {641}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistViewModel f39640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaApiResponse f39641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaApiQueryCmd f39642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(PlaylistViewModel playlistViewModel, MediaApiResponse mediaApiResponse, MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super r> continuation) {
        super(2, continuation);
        this.f39640b = playlistViewModel;
        this.f39641c = mediaApiResponse;
        this.f39642d = mediaApiQueryCmd;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r(this.f39640b, this.f39641c, this.f39642d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39639a;
        PlaylistViewModel playlistViewModel = this.f39640b;
        MediaApiResponse mediaApiResponse = this.f39641c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            String unused = PlaylistViewModel.TAG;
            MediaEntity[] data = mediaApiResponse.getData();
            MediaEntity mediaEntity = data != null ? (MediaEntity) p042bi.n.S(data) : null;
            this.f39639a = 1;
            if (playlistViewModel.fetchLibraryArtworksIfNeeded(mediaEntity, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        String unused2 = PlaylistViewModel.TAG;
        Objects.toString(playlistViewModel.getIsCatalogSubmitted());
        if (playlistViewModel.getIsCatalogSubmitted().get()) {
            K.c(Log.d(PlaylistViewModel.TAG, "Skipping library response - catalog already submitted"));
        } else {
            String unused3 = PlaylistViewModel.TAG;
            playlistViewModel.submitPlaylistResponse(mediaApiResponse, this.f39642d);
        }
        return Unit.f62964a;
    }
}
