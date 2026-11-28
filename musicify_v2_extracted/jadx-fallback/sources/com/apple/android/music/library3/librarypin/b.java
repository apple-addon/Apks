package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f44673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44676e;

    public /* synthetic */ b(com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r2, android.content.Context r3, p308oi.a r4, p506z0.InterfaceC7000t0 r5) {
            r1 = this;
            r0 = 1
            r1.f44672a = r0
            r1.<init>()
            r1.f44675d = r2
            r1.f44673b = r3
            r1.f44674c = r4
            r1.f44676e = r5
            return
    }

    public /* synthetic */ b(p308oi.a r2, com.apple.android.music.mediaapi.models.MediaEntity r3, android.content.Context r4, com.apple.android.music.library.model.LibraryState r5) {
            r1 = this;
            r0 = 0
            r1.f44672a = r0
            r1.<init>()
            r1.f44674c = r2
            r1.f44675d = r3
            r1.f44673b = r4
            r1.f44676e = r5
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r12 = this;
            r0 = 1
            java.lang.Object r1 = r12.f44676e
            oi.a r2 = r12.f44674c
            java.lang.Object r3 = r12.f44675d
            int r4 = r12.f44672a
            switch(r4) {
                case 0: goto L44;
                default: goto Lc;
            }
        Lc:
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r3 = (com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment) r3
            boolean r4 = r3.i1()
            if (r4 == 0) goto L35
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.GridItemButton
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "title"
            java.lang.String r3 = "Done"
            r0.<init>(r1, r3)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0}
            java.util.HashMap r11 = p042bi.H.r(r0)
            r9 = 0
            r10 = 0
            android.content.Context r5 = r12.f44673b
            r8 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
            r2.invoke()
            goto L41
        L35:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment.g1(r1, r0)
            com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r12 = r3.h1()
            r12.fetchUserProfile(r0)
        L41:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L44:
            r2.invoke()
            java.lang.String r2 = "mediaEntity"
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "context"
            android.content.Context r12 = r12.f44673b
            kotlin.jvm.internal.l.g(r12, r2)
            r2 = 0
            com.apple.android.music.model.CollectionItemView r2 = r3.toCollectionItemView(r2)
            int r3 = r3.getContentType()
            r4 = 6
            com.apple.android.music.library.model.LibraryState r1 = (com.apple.android.music.library.model.LibraryState) r1
            if (r3 != r4) goto L67
            com.apple.android.music.library3.librarypin.LibraryPinKt.h(r2, r0, r12, r1)
            goto L73
        L67:
            F9.a r0 = com.apple.android.music.library3.librarypin.LibraryPinKt.c(r1)
            float r1 = com.apple.android.music.library3.librarypin.l.f44711a
            java.lang.String r1 = "library / pins"
            r3 = 0
            com.apple.android.music.player.L0.K(r2, r0, r12, r3, r1)
        L73:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
