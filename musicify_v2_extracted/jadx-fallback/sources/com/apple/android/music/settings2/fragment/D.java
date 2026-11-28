package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r3 = this;
            java.lang.Object r3 = r3.receiver
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r3 = (com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment) r3
            int r0 = com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment.f49481b
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0 = r3.s1()
            b9.m r1 = new b9.m
            r2 = 6
            r1.<init>(r3, r2)
            r0.revokeSelectedApps(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
