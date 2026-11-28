package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f39050b;

    public /* synthetic */ X(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f39049a = i10;
        this.f39050b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39049a) {
            case 0:
                ((ManageCollaboratorsFragment) this.f39050b).d1().endCollaboration();
                break;
            default:
                NotificationsUpsellFragment.setupButtonViews$lambda$2((NotificationsUpsellFragment) this.f39050b, view);
                break;
        }
    }
}
