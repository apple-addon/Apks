package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileFollowResponse;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.viewmodel.EnumC15618e;
import p017Ah.C0135a;
import p083Dh.InterfaceC0873e;
import p324P9.C4589a;
import p324P9.C4594f;
import p465W7.C7422d;
import p487Xa.C7754c;
import p753lh.C20390b;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11715m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseContentItem f42287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11663e f42288b;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0873e<SocialProfileFollowResponse> {
        public a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(SocialProfileFollowResponse socialProfileFollowResponse) throws Throwable {
            C20390b c20390bM26863b = C20390b.m26863b();
            C7422d.c cVar = C7422d.c.PROFILE_REMOVE;
            ViewOnClickListenerC11715m viewOnClickListenerC11715m = ViewOnClickListenerC11715m.this;
            c20390bM26863b.m26867f(new SnackBarEvent(cVar, viewOnClickListenerC11715m.f42287a.getTitle().trim()));
            ((SocialProfile) viewOnClickListenerC11715m.f42287a).setReverseFollowState(SocialProfileStatus.PROFILE_NOT_FOLLOWING);
            C4594f.m6896a(new C4589a(EnumC15618e.SOCIAL_PROFILE_FOLLOWER_REMOVED));
        }
    }

    public ViewOnClickListenerC11715m(C11663e c11663e, BaseContentItem baseContentItem) {
        this.f42288b = c11663e;
        this.f42287a = baseContentItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C0135a c0135a = this.f42288b.f42144f0;
        new C7754c();
        c0135a.mo316c(C7754c.m10238f(this.f42287a.getId(), "removeFollower").m32294i(C25431a.m31570a()).m32295j(new a(), new C11497D0().m15767a()));
    }
}
