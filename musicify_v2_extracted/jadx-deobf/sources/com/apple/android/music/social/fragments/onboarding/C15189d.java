package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.social.viewmodel.SocialImportContactsViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p628f.C18351j;
import p658gc.C18715d;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$1$1", m24904f = "FollowFriendsStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15189d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f51546a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FollowFriendsStepFragment f51547b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18351j<String, Boolean> f51548c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51549d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51550e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15189d(Context context, FollowFriendsStepFragment followFriendsStepFragment, C18351j<String, Boolean> c18351j, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC25623t0<Boolean> interfaceC25623t1, Continuation<? super C15189d> continuation) {
        super(2, continuation);
        this.f51546a = context;
        this.f51547b = followFriendsStepFragment;
        this.f51548c = c18351j;
        this.f51549d = interfaceC25623t0;
        this.f51550e = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15189d(this.f51546a, this.f51547b, this.f51548c, this.f51549d, this.f51550e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15189d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Context context = this.f51546a;
        boolean z10 = context.checkSelfPermission("android.permission.READ_CONTACTS") == 0;
        this.f51549d.setValue(Boolean.TRUE);
        FollowFriendsStepFragment followFriendsStepFragment = this.f51547b;
        if (z10) {
            SocialImportContactsViewModel socialImportContactsViewModelM19147h1 = followFriendsStepFragment.m19147h1();
            C18715d.m24829d().getClass();
            if (!C18715d.m24831f(context)) {
                FollowFriendsStepFragment.m19146g1(this.f51550e, false);
                Unit unit = Unit.f64582a;
            } else if (socialImportContactsViewModelM19147h1.getContactsPageData() == null) {
                socialImportContactsViewModelM19147h1.loadListOfContacts(true);
            }
        } else {
            this.f51548c.mo12333a("android.permission.READ_CONTACTS", null);
        }
        followFriendsStepFragment.m19147h1().loadProfileShareUrl();
        ((PageRenderEvent) followFriendsStepFragment.f27292c.getValue()).setPrimaryDataRequestStartTime(System.currentTimeMillis());
        return Unit.f64582a;
    }
}
