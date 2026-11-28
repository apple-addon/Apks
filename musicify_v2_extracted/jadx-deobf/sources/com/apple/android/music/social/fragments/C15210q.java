package com.apple.android.music.social.fragments;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p550ab.AbstractC8473g;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialProfileFragment$PageContent$1$1$1", m24904f = "SocialProfileFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15210q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialProfileFragment f51638a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3945q f51639b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f51640c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15210q(SocialProfileFragment socialProfileFragment, InterfaceC3945q interfaceC3945q, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f51638a = socialProfileFragment;
        this.f51639b = interfaceC3945q;
        this.f51640c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15210q(this.f51638a, this.f51639b, this.f51640c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15210q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        if (((AbstractC8473g) this.f51640c.getValue()) instanceof AbstractC8473g.c) {
            int i10 = SocialProfileFragment.f51437g;
            this.f51638a.m19142t1().logPageEventOnce(this.f51639b);
        }
        return Unit.f64582a;
    }
}
