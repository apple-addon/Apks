package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.D0;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.SocialProfileStatus;
import p202ja.T0;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3420l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseContentItem f40968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3413e f40970c;

    public ViewOnClickListenerC3420l(C3413e c3413e, BaseContentItem baseContentItem, int i10) {
        this.f40970c = c3413e;
        this.f40968a = baseContentItem;
        this.f40969b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Ah.a aVar = this.f40970c.f40953f0;
        final BaseContentItem baseContentItem = this.f40968a;
        String profileId = baseContentItem.getId();
        Xa.p pVar = Xa.p.f26160a;
        kotlin.jvm.internal.l.g(profileId, "profileId");
        Xa.i iVar = new Xa.i(profileId, null);
        Xa.p.f26160a.getClass();
        Mh.m mVarI = new Mh.a(new Xa.k(iVar, "block", profileId)).i(p502yh.a.a());
        final int i10 = this.f40969b;
        aVar.c(mVarI.j(new Dh.e() { // from class: com.apple.android.music.common.actionsheet.k
            @Override // Dh.e
            public final void accept(Object obj) {
                SocialProfileStatus socialProfileStatus = (SocialProfileStatus) obj;
                ViewOnClickListenerC3420l viewOnClickListenerC3420l = this.f40965a;
                p248lh.b bVarB = p248lh.b.b();
                W7.d.c cVar = W7.d.c.PROFILE_BLOCK;
                BaseContentItem baseContentItem2 = baseContentItem;
                bVarB.f(new SnackBarEvent(cVar, baseContentItem2.getTitle().trim()));
                if (socialProfileStatus != SocialProfileStatus.PROFILE_NONE) {
                    baseContentItem2.setSocialProfileFollowStatus(socialProfileStatus);
                }
                T0.e().h(T0.f60569m, Boolean.TRUE);
                viewOnClickListenerC3420l.f40970c.o(i10, baseContentItem2);
                P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED));
            }
        }, new D0().a()));
    }
}
