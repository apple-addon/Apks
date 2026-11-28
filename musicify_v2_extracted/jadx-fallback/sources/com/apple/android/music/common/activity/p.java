package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainContentActivity f41329a;

    public p(com.apple.android.music.common.MainContentActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f41329a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.SETTINGS_DIAGNOSTICS
            java.lang.String r1 = "dialog_overlay"
            r4.putSerializable(r1, r0)
            com.apple.android.music.common.MainContentActivity r3 = r3.f41329a
            M9.i r0 = M9.i.a()
            r0.getClass()
            java.lang.Class<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.class
            java.io.Serializable r0 = com.apple.android.music.utils.ExtensionsKt.l(r4, r1, r0)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r0 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode) r0
            androidx.fragment.app.o r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.getFragmentForRequestCode(r0)
            M9.q r1 = new M9.q
            r2 = 0
            r1.<init>(r2)
            M9.i.b(r3, r0, r4, r1)
            return
    }
}
