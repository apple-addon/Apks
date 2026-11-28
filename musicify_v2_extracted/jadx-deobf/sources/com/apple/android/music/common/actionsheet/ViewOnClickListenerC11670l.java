package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.viewmodel.EnumC15618e;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p083Dh.InterfaceC0873e;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p324P9.C4589a;
import p324P9.C4594f;
import p465W7.C7422d;
import p487Xa.C7760i;
import p487Xa.C7762k;
import p487Xa.C7767p;
import p712ja.C19403T0;
import p753lh.C20390b;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11670l implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseContentItem f42159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f42160b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11663e f42161c;

    public ViewOnClickListenerC11670l(C11663e c11663e, BaseContentItem baseContentItem, int i10) {
        this.f42161c = c11663e;
        this.f42159a = baseContentItem;
        this.f42160b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C0135a c0135a = this.f42161c.f42144f0;
        final BaseContentItem baseContentItem = this.f42159a;
        String profileId = baseContentItem.getId();
        C7767p c7767p = C7767p.f26509a;
        C19981l.m26525g(profileId, "profileId");
        C7760i c7760i = new C7760i(profileId, null);
        C7767p.f26509a.getClass();
        C3759m c3759mM32294i = new C3747a(new C7762k(c7760i, "block", profileId)).m32294i(C25431a.m31570a());
        final int i10 = this.f42160b;
        c0135a.mo316c(c3759mM32294i.m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.common.actionsheet.k
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                SocialProfileStatus socialProfileStatus = (SocialProfileStatus) obj;
                ViewOnClickListenerC11670l viewOnClickListenerC11670l = this.f42156a;
                C20390b c20390bM26863b = C20390b.m26863b();
                C7422d.c cVar = C7422d.c.PROFILE_BLOCK;
                BaseContentItem baseContentItem2 = baseContentItem;
                c20390bM26863b.m26867f(new SnackBarEvent(cVar, baseContentItem2.getTitle().trim()));
                if (socialProfileStatus != SocialProfileStatus.PROFILE_NONE) {
                    baseContentItem2.setSocialProfileFollowStatus(socialProfileStatus);
                }
                C19403T0.m25717e().m25683h(C19403T0.f62145m, Boolean.TRUE);
                viewOnClickListenerC11670l.f42161c.mo15473o(i10, baseContentItem2);
                C4594f.m6896a(new C4589a(EnumC15618e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED));
            }
        }, new C11497D0().m15767a()));
    }
}
