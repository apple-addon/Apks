package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.C1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$saveSessionJob$1", m24904f = "PlaylistEditFragment.kt", m24905l = {1071}, m24906m = "invokeSuspend")
public final class C10790C1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f39856a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditFragment f39857b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10790C1(PlaylistEditFragment playlistEditFragment, Continuation continuation) {
        super(2, continuation);
        this.f39857b = playlistEditFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10790C1(this.f39857b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10790C1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f39856a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            PlaylistEditViewModel playlistEditViewModelM15517A1 = this.f39857b.m15517A1();
            this.f39856a = 1;
            if (PlaylistEditViewModel.savePlaylist$default(playlistEditViewModelM15517A1, null, true, this, 1, null) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
