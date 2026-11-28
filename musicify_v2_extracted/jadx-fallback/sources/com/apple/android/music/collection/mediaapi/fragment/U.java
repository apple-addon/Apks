package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.DialogFragment f39037b;

    public /* synthetic */ U(androidx.fragment.app.DialogFragment r1, int r2) {
            r0 = this;
            r0.f39036a = r2
            r0.f39037b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            r2 = 0
            androidx.fragment.app.DialogFragment r0 = r1.f39037b
            int r1 = r1.f39036a
            switch(r1) {
                case 0: goto L1b;
                case 1: goto L11;
                default: goto L8;
            }
        L8:
            com.apple.android.music.settings.fragment.q r0 = (com.apple.android.music.settings.fragment.q) r0
            r0.getClass()
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
        L11:
            r1 = 0
            com.apple.android.music.commerce.fragments.StorePageFragment r0 = (com.apple.android.music.commerce.fragments.StorePageFragment) r0
            r0.O1(r1, r2)
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
        L1b:
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r0
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            androidx.fragment.app.t r1 = r0.getActivity()
            boolean r0 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L2b
            r2 = r1
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
        L2b:
            if (r2 == 0) goto L30
            r2.O0()
        L30:
            return
    }
}
