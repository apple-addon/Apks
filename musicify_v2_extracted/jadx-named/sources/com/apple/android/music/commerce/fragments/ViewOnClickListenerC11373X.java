package com.apple.android.music.commerce.fragments;

import android.view.View;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.utils.StoreListener;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11373X implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41387a;

    public /* synthetic */ ViewOnClickListenerC11373X(int i10) {
        this.f41387a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f41387a) {
            case 0:
                StoreListener.m19379c(new StoreListener.C15523c(null));
                EnumC13331b.m16921t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "SignIn", null, null, null);
                break;
            default:
                C12357a.m16305a();
                break;
        }
    }
}
