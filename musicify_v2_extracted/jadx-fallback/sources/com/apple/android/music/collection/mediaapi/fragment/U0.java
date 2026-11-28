package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39040c;

    public /* synthetic */ U0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39038a = r2
            r0.f39039b = r1
            r0.f39040c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            r0 = 0
            java.lang.Object r1 = r14.f39039b
            java.lang.Object r2 = r14.f39040c
            int r14 = r14.f39038a
            switch(r14) {
                case 0: goto Lad;
                case 1: goto L6e;
                case 2: goto L2b;
                default: goto La;
            }
        La:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            if (r2 == 0) goto L12
            java.lang.Integer r0 = r2.getHttpStatusCode()
        L12:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "declineFollowRequests rejected for "
            r14.<init>(r2)
            java.lang.String r1 = (java.lang.String) r1
            r14.append(r1)
            java.lang.String r1 = " httpStatusCode="
            r14.append(r1)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            return r14
        L2b:
            int r14 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r14 = r2.getValue()
            Q7.e r14 = (Q7.e) r14
            if (r14 == 0) goto L3e
            oi.a<kotlin.Unit> r14 = r14.f15704g
            if (r14 == 0) goto L3e
            r14.invoke()
        L3e:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.Object r14 = r2.getValue()
            Q7.e r14 = (Q7.e) r14
            if (r14 == 0) goto L4c
            java.lang.String r0 = r14.f15707j
        L4c:
            r7 = r0
            r3 = r1
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = (com.apple.android.music.library3.LibraryComposeContentFragment) r3
            r3.getClass()
            r9 = 0
            r13 = 512(0x200, float:7.17E-43)
            java.lang.String r6 = "GetStarted"
            r8 = 0
            r10 = 0
            java.lang.String r11 = "mli_start"
            r12 = 0
            com.apple.android.music.metrics.c.h(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.lifecycle.d0 r14 = r3.f44393g
            java.lang.Object r14 = r14.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r14 = (com.apple.android.music.common.banner.ActionBannerViewModel) r14
            r14.dismissBanner()
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L6e:
            int r14 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r14 = r2.getValue()
            java.util.List r14 = (java.util.List) r14
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
            r3 = 0
        L7f:
            boolean r4 = r14.hasNext()
            if (r4 == 0) goto L9b
            java.lang.Object r4 = r14.next()
            int r5 = r3 + 1
            if (r3 < 0) goto L97
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r4.getTitle()
            r4.getId()
            r3 = r5
            goto L7f
        L97:
            p042bi.o.z()
            throw r0
        L9b:
            com.apple.android.music.library.fragments.LibraryPinsFragment r1 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r1
            com.apple.android.music.library.LibraryPinsViewModel r14 = r1.z1()
            java.lang.Object r0 = r2.getValue()
            java.util.List r0 = (java.util.List) r0
            r14.cacheNewItemPositions(r0)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        Lad:
            java.util.HashMap<java.lang.String, java.lang.String> r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r3 = r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r3
            android.content.res.Resources r14 = r3.getResources()
            r0 = 2131427466(0x7f0b008a, float:1.847655E38)
            int r14 = r14.getInteger(r0)
            Ta.s r0 = Ta.C2393s.f21386a
            long r4 = (long) r14
            r0.getClass()
            Nj.G r2 = (Nj.G) r2
            Ta.C2393s.g(r2, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r14 = r3.A1()
            android.content.Context r0 = r3.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r14.goToEditCoverFragment(r0)
            r3.D1()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.EDIT_COVER
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r7 = r3.getMetricPageId()
            r8 = 0
            r9 = 0
            java.lang.String r6 = "contextualAction"
            r10 = 488(0x1e8, float:6.84E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
