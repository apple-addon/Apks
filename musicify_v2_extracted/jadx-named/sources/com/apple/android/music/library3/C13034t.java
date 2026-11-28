package com.apple.android.music.library3;

import com.apple.android.music.library3.librarypin.C13014l;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13034t implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryComposeContentFragment f46008a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f46009b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f46010c;

    public C13034t(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC25623t0 interfaceC25623t0, boolean z10) {
        this.f46008a = libraryComposeContentFragment;
        this.f46009b = z10;
        this.f46010c = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        float f10 = C13014l.f45942a;
        this.f46008a.setPlayActivityFeatureName("library / pins");
        int i10 = LibraryComposeContentFragment.f45610U;
        if (!this.f46009b) {
            this.f46010c.setValue(Boolean.TRUE);
        }
        return Unit.f64582a;
    }
}
