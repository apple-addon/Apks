package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$bottomSheetValues$5$1$1", m24904f = "PlaylistEditFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C11037x1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40505a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f40506b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11037x1(PlaylistEditFragment playlistEditFragment, boolean z10, Continuation<? super C11037x1> continuation) {
        super(2, continuation);
        this.f40505a = playlistEditFragment;
        this.f40506b = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11037x1(this.f40505a, this.f40506b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11037x1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        HashMap<String, String> map = PlaylistEditFragment.f40032e;
        this.f40505a.m15517A1().playlistPublicStateUpdated(this.f40506b);
        return Unit.f64582a;
    }
}
