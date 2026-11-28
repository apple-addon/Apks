package com.apple.android.music.library3;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3711t implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f44778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f44779c;

    public C3711t(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC7000t0 interfaceC7000t0, boolean z10) {
        this.f44777a = libraryComposeContentFragment;
        this.f44778b = z10;
        this.f44779c = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        float f10 = com.apple.android.music.library3.librarypin.l.f44711a;
        this.f44777a.setPlayActivityFeatureName("library / pins");
        int i10 = LibraryComposeContentFragment.f44381U;
        if (!this.f44778b) {
            this.f44779c.setValue(Boolean.TRUE);
        }
        return Unit.f62964a;
    }
}
