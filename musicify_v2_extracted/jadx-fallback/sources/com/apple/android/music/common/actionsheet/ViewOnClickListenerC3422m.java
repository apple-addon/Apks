package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3422m implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.BaseContentItem f41095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.C3413e f41096b;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<com.apple.android.music.model.SocialProfileFollowResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ViewOnClickListenerC3422m f41097a;

        public a(com.apple.android.music.common.actionsheet.ViewOnClickListenerC3422m r1) {
                r0 = this;
                r0.<init>()
                r0.f41097a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.model.SocialProfileFollowResponse r4) throws java.lang.Throwable {
                r3 = this;
                com.apple.android.music.model.SocialProfileFollowResponse r4 = (com.apple.android.music.model.SocialProfileFollowResponse) r4
                lh.b r4 = p248lh.b.b()
                com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
                W7.d$c r1 = W7.d.c.PROFILE_REMOVE
                com.apple.android.music.common.actionsheet.m r3 = r3.f41097a
                com.apple.android.music.model.BaseContentItem r2 = r3.f41095a
                java.lang.String r2 = r2.getTitle()
                java.lang.String r2 = r2.trim()
                r0.<init>(r1, r2)
                r4.f(r0)
                com.apple.android.music.model.BaseContentItem r3 = r3.f41095a
                com.apple.android.music.model.SocialProfile r3 = (com.apple.android.music.model.SocialProfile) r3
                com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
                r3.setReverseFollowState(r4)
                P9.a r3 = new P9.a
                com.apple.android.music.viewmodel.e r4 = com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_FOLLOWER_REMOVED
                r3.<init>(r4)
                P9.f.a(r3)
                return
        }
    }

    public ViewOnClickListenerC3422m(com.apple.android.music.common.actionsheet.C3413e r1, com.apple.android.music.model.BaseContentItem r2) {
            r0 = this;
            r0.<init>()
            r0.f41096b = r1
            r0.f41095a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.actionsheet.e r3 = r2.f41096b
            Ah.a r3 = r3.f40953f0
            Xa.c r0 = new Xa.c
            r0.<init>()
            com.apple.android.music.model.BaseContentItem r0 = r2.f41095a
            java.lang.String r0 = r0.getId()
            java.lang.String r1 = "removeFollower"
            Mh.a r0 = Xa.c.f(r0, r1)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            com.apple.android.music.common.actionsheet.m$a r1 = new com.apple.android.music.common.actionsheet.m$a
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.f r2 = r0.j(r1, r2)
            r3.c(r2)
            return
    }
}
