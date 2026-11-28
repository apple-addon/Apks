package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p201J9.InterfaceC2854a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$onDeleteTrackFromSession$1$1$1", m24904f = "PlaylistEditFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C11040y1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40511a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40512b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11040y1(PlaylistEditFragment playlistEditFragment, int i10, Continuation<? super C11040y1> continuation) {
        super(2, continuation);
        this.f40511a = playlistEditFragment;
        this.f40512b = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11040y1(this.f40511a, this.f40512b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11040y1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        HashMap<String, String> map = PlaylistEditFragment.f40032e;
        PlaylistEditFragment playlistEditFragment = this.f40511a;
        InterfaceC2854a playlistEditSession = playlistEditFragment.m15517A1().getPlaylistEditSession();
        int i10 = this.f40512b;
        MediaEntity mediaEntityMo3686k = playlistEditSession != null ? playlistEditSession.mo3686k(i10) : null;
        if (mediaEntityMo3686k != null) {
            if (playlistEditFragment.m15525y1().getItemPreviewed().getValue() == mediaEntityMo3686k) {
                playlistEditFragment.m15525y1().resetPreviewState();
            }
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DELETE;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
            PlaylistEditFragment.m15514C1(playlistEditFragment, clickTargetType, clickActionType, null, mediaEntityMo3686k.getId(), PlaylistEditFragment.m15516z1(mediaEntityMo3686k, clickTargetType, null), null, C13449BR.rtlMirror);
        }
        playlistEditFragment.m15517A1().removeItemAtIndex(i10);
        return Unit.f64582a;
    }
}
