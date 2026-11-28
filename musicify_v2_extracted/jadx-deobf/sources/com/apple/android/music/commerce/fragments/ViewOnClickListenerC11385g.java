package com.apple.android.music.commerce.fragments;

import android.view.View;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p343Q7.C4746e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11385g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41425a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41426b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f41427c;

    public /* synthetic */ ViewOnClickListenerC11385g(Object obj, int i10, Object obj2) {
        this.f41425a = i10;
        this.f41426b = obj;
        this.f41427c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f41427c;
        Object obj2 = this.f41426b;
        switch (this.f41425a) {
            case 0:
                GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) obj2;
                String str = googleWelcomeUpsellFragment.f41251M;
                googleWelcomeUpsellFragment.m15721n1().getPageType();
                if (C19981l.m26521c(googleWelcomeUpsellFragment.m15721n1().getPageType(), "studentreverification")) {
                    googleWelcomeUpsellFragment.m15721n1().setNoLongerStudentFlow(true);
                    EnumC13331b.m16921t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "NoLongerStudent", null, null, null);
                    FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                    C19981l.m26522d(fuseSkuDetailsResponse);
                    googleWelcomeUpsellFragment.m15689s1(fuseSkuDetailsResponse);
                }
                break;
            default:
                int i10 = LibraryTabbedContentFragment.f45366W;
                C4746e c4746e = (C4746e) obj2;
                EnumC13331b.m16922u(view.getContext(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.NAVIGATE, "GetStarted", null, null, null, "mli_start", c4746e.f15903j);
                InterfaceC21222a<Unit> interfaceC21222a = c4746e.f15900g;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                ((ActionBannerViewModel) ((LibraryTabbedContentFragment) obj).f45383k.getValue()).dismissBanner();
                break;
        }
    }
}
