package com.apple.android.music.social.fragments.onboarding;

import Nj.G;
import android.content.Context;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.social.viewmodel.SocialImportContactsViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$1$1", f = "FollowFriendsStepFragment.kt", l = {}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f50175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FollowFriendsStepFragment f50176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p110f.j<String, Boolean> f50177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, FollowFriendsStepFragment followFriendsStepFragment, p110f.j<String, Boolean> jVar, InterfaceC7000t0<Boolean> interfaceC7000t0, InterfaceC7000t0<Boolean> interfaceC7000t1, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f50175a = context;
        this.f50176b = followFriendsStepFragment;
        this.f50177c = jVar;
        this.f50178d = interfaceC7000t0;
        this.f50179e = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f50175a, this.f50176b, this.f50177c, this.f50178d, this.f50179e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Context context = this.f50175a;
        boolean z10 = context.checkSelfPermission("android.permission.READ_CONTACTS") == 0;
        this.f50178d.setValue(Boolean.TRUE);
        FollowFriendsStepFragment followFriendsStepFragment = this.f50176b;
        if (z10) {
            SocialImportContactsViewModel socialImportContactsViewModelH1 = followFriendsStepFragment.h1();
            p144gc.d.d().getClass();
            if (!p144gc.d.f(context)) {
                FollowFriendsStepFragment.g1(this.f50179e, false);
                Unit unit = Unit.f62964a;
            } else if (socialImportContactsViewModelH1.getContactsPageData() == null) {
                socialImportContactsViewModelH1.loadListOfContacts(true);
            }
        } else {
            this.f50177c.a("android.permission.READ_CONTACTS", null);
        }
        followFriendsStepFragment.h1().loadProfileShareUrl();
        ((PageRenderEvent) followFriendsStepFragment.f26926c.getValue()).setPrimaryDataRequestStartTime(System.currentTimeMillis());
        return Unit.f62964a;
    }
}
