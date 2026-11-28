package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10946X implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40225a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f40226b;

    public /* synthetic */ ViewOnClickListenerC10946X(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f40225a = i10;
        this.f40226b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40225a) {
            case 0:
                ((ManageCollaboratorsFragment) this.f40226b).m15497d1().endCollaboration();
                break;
            default:
                NotificationsUpsellFragment.setupButtonViews$lambda$2((NotificationsUpsellFragment) this.f40226b, view);
                break;
        }
    }
}
