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
import p828q7.EnumC21868l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$onPositionSelectedForDeletion$1$1$1", m24904f = "PlaylistEditFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C11043z1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<EnumC21868l, Unit> f40516a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditFragment f40517b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f40518c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f40519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11043z1(int i10, PlaylistEditFragment playlistEditFragment, Continuation continuation, InterfaceC21233l interfaceC21233l, boolean z10) {
        super(2, continuation);
        this.f40516a = interfaceC21233l;
        this.f40517b = playlistEditFragment;
        this.f40518c = z10;
        this.f40519d = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        boolean z10 = this.f40518c;
        return new C11043z1(this.f40519d, this.f40517b, continuation, this.f40516a, z10);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11043z1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f40516a.invoke(EnumC21868l.NONE);
        HashMap<String, String> map = PlaylistEditFragment.f40032e;
        this.f40517b.m15517A1().selectTrackIndexForDeletion(this.f40518c, this.f40519d);
        return Unit.f64582a;
    }
}
