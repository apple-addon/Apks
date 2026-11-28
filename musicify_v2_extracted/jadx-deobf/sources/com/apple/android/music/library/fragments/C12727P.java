package com.apple.android.music.library.fragments;

import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12727P implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f45182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f45183b;

    public C12727P(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f45182a = interfaceC25623t0;
        this.f45183b = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        int i10 = LibraryPinsFragment.f45101Q;
        this.f45183b.setValue(Boolean.valueOf(!((Boolean) this.f45182a.getValue()).booleanValue()));
        return Unit.f64582a;
    }
}
