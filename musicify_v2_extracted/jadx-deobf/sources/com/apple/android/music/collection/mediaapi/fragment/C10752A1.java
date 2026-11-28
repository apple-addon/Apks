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

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$updateSelectModeAtPosition$1$1$1", m24904f = "PlaylistEditFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C10752A1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f39764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f39765b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlaylistEditFragment f39766c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f39767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10752A1(int i10, PlaylistEditFragment playlistEditFragment, Continuation continuation, InterfaceC21233l interfaceC21233l, boolean z10) {
        super(2, continuation);
        this.f39764a = interfaceC21233l;
        this.f39765b = z10;
        this.f39766c = playlistEditFragment;
        this.f39767d = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10752A1(this.f39767d, this.f39766c, continuation, this.f39764a, this.f39765b);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10752A1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        boolean z10 = this.f39765b;
        this.f39764a.invoke(Boolean.valueOf(z10));
        HashMap<String, String> map = PlaylistEditFragment.f40032e;
        this.f39766c.m15517A1().selectTrackIndexForDeletion(z10, this.f39767d);
        return Unit.f64582a;
    }
}
