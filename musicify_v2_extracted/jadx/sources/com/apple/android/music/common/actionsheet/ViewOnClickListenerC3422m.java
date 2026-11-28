package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.D0;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileFollowResponse;
import com.apple.android.music.model.SocialProfileStatus;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3422m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseContentItem f41095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3413e f41096b;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<SocialProfileFollowResponse> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(SocialProfileFollowResponse socialProfileFollowResponse) throws Throwable {
            p248lh.b bVarB = p248lh.b.b();
            W7.d.c cVar = W7.d.c.PROFILE_REMOVE;
            ViewOnClickListenerC3422m viewOnClickListenerC3422m = ViewOnClickListenerC3422m.this;
            bVarB.f(new SnackBarEvent(cVar, viewOnClickListenerC3422m.f41095a.getTitle().trim()));
            ((SocialProfile) viewOnClickListenerC3422m.f41095a).setReverseFollowState(SocialProfileStatus.PROFILE_NOT_FOLLOWING);
            P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_FOLLOWER_REMOVED));
        }
    }

    public ViewOnClickListenerC3422m(C3413e c3413e, BaseContentItem baseContentItem) {
        this.f41096b = c3413e;
        this.f41095a = baseContentItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Ah.a aVar = this.f41096b.f40953f0;
        new Xa.c();
        aVar.c(Xa.c.f(this.f41095a.getId(), "removeFollower").i(p502yh.a.a()).j(new a(), new D0().a()));
    }
}
