package com.apple.android.music.settings2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p567b9.C9892m;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14870D extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        SDKLinkedAppsSettingsFragment sDKLinkedAppsSettingsFragment = (SDKLinkedAppsSettingsFragment) this.receiver;
        int i10 = SDKLinkedAppsSettingsFragment.f50851b;
        sDKLinkedAppsSettingsFragment.m19004s1().revokeSelectedApps(new C9892m(sDKLinkedAppsSettingsFragment, 6));
        return Unit.f64582a;
    }
}
