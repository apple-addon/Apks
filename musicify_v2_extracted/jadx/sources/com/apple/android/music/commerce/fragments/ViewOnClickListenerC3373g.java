package com.apple.android.music.commerce.fragments;

import android.view.View;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3373g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40244c;

    public /* synthetic */ ViewOnClickListenerC3373g(Object obj, int i10, Object obj2) {
        this.f40242a = i10;
        this.f40243b = obj;
        this.f40244c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f40244c;
        Object obj2 = this.f40243b;
        switch (this.f40242a) {
            case 0:
                GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) obj2;
                String str = googleWelcomeUpsellFragment.f40071M;
                googleWelcomeUpsellFragment.n1().getPageType();
                if (kotlin.jvm.internal.l.c(googleWelcomeUpsellFragment.n1().getPageType(), "studentreverification")) {
                    googleWelcomeUpsellFragment.n1().setNoLongerStudentFlow(true);
                    com.apple.android.music.metrics.b.t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "NoLongerStudent", null, null, null);
                    FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                    kotlin.jvm.internal.l.d(fuseSkuDetailsResponse);
                    googleWelcomeUpsellFragment.s1(fuseSkuDetailsResponse);
                }
                break;
            default:
                int i10 = LibraryTabbedContentFragment.f44138W;
                Q7.e eVar = (Q7.e) obj2;
                com.apple.android.music.metrics.b.u(view.getContext(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.NAVIGATE, "GetStarted", null, null, null, "mli_start", eVar.f15707j);
                p308oi.a<Unit> aVar = eVar.f15704g;
                if (aVar != null) {
                    aVar.invoke();
                }
                ((ActionBannerViewModel) ((LibraryTabbedContentFragment) obj).f44155k.getValue()).dismissBanner();
                break;
        }
    }
}
