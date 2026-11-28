package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$ToolBar$8$1$1$1$1", m24904f = "PlaylistEditFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C11031v1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40486a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f40487b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11031v1(PlaylistEditFragment playlistEditFragment, InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, Continuation<? super C11031v1> continuation) {
        super(2, continuation);
        this.f40486a = playlistEditFragment;
        this.f40487b = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11031v1(this.f40486a, this.f40487b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11031v1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        HashMap<String, String> map = PlaylistEditFragment.f40032e;
        PlaylistEditFragment playlistEditFragment = this.f40486a;
        playlistEditFragment.m15517A1().removeSelectedTracks();
        playlistEditFragment.m15525y1().resetPreviewState();
        this.f40487b.invoke(Boolean.FALSE);
        return Unit.f64582a;
    }
}
