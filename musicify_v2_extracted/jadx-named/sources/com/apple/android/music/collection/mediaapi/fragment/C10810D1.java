package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0693h0;
import p292Nj.InterfaceC4052G;
import p408Ta.C6429s;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$triggerGenerationCancelAnimationOnBackPressed$1", m24904f = "PlaylistEditFragment.kt", m24905l = {1383}, m24906m = "invokeSuspend")
public final class C10810D1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f39887a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditFragment f39888b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10810D1(PlaylistEditFragment playlistEditFragment, Continuation<? super C10810D1> continuation) {
        super(2, continuation);
        this.f39888b = playlistEditFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10810D1(this.f39888b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10810D1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f39887a;
        PlaylistEditFragment playlistEditFragment = this.f39888b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C6429s c6429s = C6429s.f21652a;
            C0693h0 c0693h0 = new C0693h0(playlistEditFragment, 4);
            this.f39887a = 1;
            if (c6429s.m8677d(c0693h0, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        playlistEditFragment.finish();
        return Unit.f64582a;
    }
}
