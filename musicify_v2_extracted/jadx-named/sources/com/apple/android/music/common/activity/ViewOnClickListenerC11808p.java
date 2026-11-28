package com.apple.android.music.common.activity;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.utils.ExtensionsKt;
import p262M9.C3664i;
import p262M9.C3672q;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11808p implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainContentActivity f42521a;

    public ViewOnClickListenerC11808p(MainContentActivity mainContentActivity) {
        this.f42521a = mainContentActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("dialog_overlay", NavigationIntentFragmentRequestCode.SETTINGS_DIAGNOSTICS);
        MainContentActivity mainContentActivity = this.f42521a;
        C3664i.m5668a().getClass();
        C3664i.m5669b(mainContentActivity, NavigationIntentFragmentRequestCode.getFragmentForRequestCode((NavigationIntentFragmentRequestCode) ExtensionsKt.m19306l(bundle, "dialog_overlay", NavigationIntentFragmentRequestCode.class)), bundle, new C3672q(false));
    }
}
