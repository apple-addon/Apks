package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f39050b;

    public /* synthetic */ X(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f39049a = r2
            r0.f39050b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f39049a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            androidx.fragment.app.o r1 = r1.f39050b
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r1 = (com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment) r1
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.t1(r1, r2)
            return
        Ld:
            androidx.fragment.app.o r1 = r1.f39050b
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.d1()
            r1.endCollaboration()
            return
    }
}
