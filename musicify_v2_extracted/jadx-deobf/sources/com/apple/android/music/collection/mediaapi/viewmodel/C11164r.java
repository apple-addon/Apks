package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8541r;
import android.util.Log;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$2$2", m24904f = "PlaylistViewModel.kt", m24905l = {641}, m24906m = "invokeSuspend")
public final class C11164r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40817a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistViewModel f40818b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaApiResponse f40819c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaApiQueryCmd f40820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11164r(PlaylistViewModel playlistViewModel, MediaApiResponse mediaApiResponse, MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super C11164r> continuation) {
        super(2, continuation);
        this.f40818b = playlistViewModel;
        this.f40819c = mediaApiResponse;
        this.f40820d = mediaApiQueryCmd;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11164r(this.f40818b, this.f40819c, this.f40820d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11164r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40817a;
        PlaylistViewModel playlistViewModel = this.f40818b;
        MediaApiResponse mediaApiResponse = this.f40819c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            String unused = PlaylistViewModel.TAG;
            MediaEntity[] data = mediaApiResponse.getData();
            MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
            this.f40817a = 1;
            if (playlistViewModel.fetchLibraryArtworksIfNeeded(mediaEntity, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        String unused2 = PlaylistViewModel.TAG;
        Objects.toString(playlistViewModel.getIsCatalogSubmitted());
        if (playlistViewModel.getIsCatalogSubmitted().get()) {
            C4060K.m6151c(Log.d(PlaylistViewModel.TAG, "Skipping library response - catalog already submitted"));
        } else {
            String unused3 = PlaylistViewModel.TAG;
            playlistViewModel.submitPlaylistResponse(mediaApiResponse, this.f40820d);
        }
        return Unit.f64582a;
    }
}
