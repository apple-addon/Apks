package com.apple.android.music.common.activity;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainContentActivity f41329a;

    public p(MainContentActivity mainContentActivity) {
        this.f41329a = mainContentActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("dialog_overlay", NavigationIntentFragmentRequestCode.SETTINGS_DIAGNOSTICS);
        MainContentActivity mainContentActivity = this.f41329a;
        M9.i.a().getClass();
        M9.i.b(mainContentActivity, NavigationIntentFragmentRequestCode.getFragmentForRequestCode((NavigationIntentFragmentRequestCode) ExtensionsKt.l(bundle, "dialog_overlay", NavigationIntentFragmentRequestCode.class)), bundle, new M9.q(false));
    }
}
