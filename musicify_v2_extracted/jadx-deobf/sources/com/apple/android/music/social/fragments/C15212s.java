package com.apple.android.music.social.fragments;

import ai.C8541r;
import com.apple.android.music.social.viewmodel.AbstractC15304c;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialProfileRoomFragment$PageContent$1$1$1", m24904f = "SocialProfileRoomFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15212s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialProfileRoomFragment f51642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3945q f51643b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f51644c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15212s(SocialProfileRoomFragment socialProfileRoomFragment, InterfaceC3945q interfaceC3945q, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f51642a = socialProfileRoomFragment;
        this.f51643b = interfaceC3945q;
        this.f51644c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15212s(this.f51642a, this.f51643b, this.f51644c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15212s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC25623t0 interfaceC25623t0 = this.f51644c;
        if ((((AbstractC15304c) interfaceC25623t0.getValue()) instanceof AbstractC15304c.e) || (((AbstractC15304c) interfaceC25623t0.getValue()) instanceof AbstractC15304c.a)) {
            int i10 = SocialProfileRoomFragment.f51451c;
            this.f51642a.m19145t1().logPageEventOnce(this.f51643b);
        }
        return Unit.f64582a;
    }
}
