package com.apple.android.music.settings2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p033b9.C3099m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        SDKLinkedAppsSettingsFragment sDKLinkedAppsSettingsFragment = (SDKLinkedAppsSettingsFragment) this.receiver;
        int i10 = SDKLinkedAppsSettingsFragment.f49481b;
        sDKLinkedAppsSettingsFragment.s1().revokeSelectedApps(new C3099m(sDKLinkedAppsSettingsFragment, 6));
        return Unit.f62964a;
    }
}
