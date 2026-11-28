package com.apple.android.music.commerce.fragments;

import android.view.View;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.utils.StoreListener;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40204a;

    public /* synthetic */ X(int i10) {
        this.f40204a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40204a) {
            case 0:
                StoreListener.c(new StoreListener.c(null));
                com.apple.android.music.metrics.b.t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "SignIn", null, null, null);
                break;
            default:
                com.apple.android.music.download.controller.a.a();
                break;
        }
    }
}
