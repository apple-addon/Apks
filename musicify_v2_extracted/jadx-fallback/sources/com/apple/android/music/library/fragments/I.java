package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3466g f43765T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryFragment f43766U;

    public I(com.apple.android.music.library.fragments.LibraryFragment r1, android.content.Context r2, com.apple.android.music.common.C3466g r3, com.apple.android.music.common.C3466g r4) {
            r0 = this;
            r0.f43766U = r1
            r0.f43765T = r4
            r0.<init>(r2, r3)
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r3, android.view.View r4, com.apple.android.music.model.CollectionItemView r5) {
            r2 = this;
            com.apple.android.music.common.g r0 = r2.f43765T
            int r0 = r0.f(r3)
            r1 = 52
            if (r0 == r1) goto Lf
            r0 = 0
            r2.a0(r5, r4, r3, r0)
            return
        Lf:
            Qb.a r3 = Qb.a.f15781a
            r3.getClass()
            boolean r3 = Qb.a.k()
            if (r3 == 0) goto L25
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r2 = com.apple.android.music.utils.StoreListener.f51171a
            com.apple.android.music.utils.StoreListener$c r2 = new com.apple.android.music.utils.StoreListener$c
            r2.<init>()
            com.apple.android.music.utils.StoreListener.c(r2)
            return
        L25:
            com.apple.android.music.library.fragments.LibraryFragment r3 = r2.f43766U
            boolean r4 = r3.canLoadContent()
            if (r4 == 0) goto L48
            java.util.ArrayList r4 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
            com.apple.android.music.common.ActivityViewModel r3 = r3.f45372a
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r4 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            java.lang.String r2 = r2.x0()
            java.lang.String r5 = "LibraryCTA"
            java.lang.String r0 = "subscriptionoffers"
            r4.<init>(r0, r2, r5)
            r2 = 15
            r3.notifyEvent(r2, r4)
            return
        L48:
            com.apple.android.music.library.LibraryPrimaryViewModel r2 = r3.f43863j0
            r3 = 1
            r2.showErrorView(r3)
            return
    }
}
