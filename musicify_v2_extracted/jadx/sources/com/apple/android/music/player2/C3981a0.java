package com.apple.android.music.player2;

import J4.C1483x;
import kotlin.Unit;
import p506z0.InterfaceC6998s0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3981a0 implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6998s0 f47370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f47371c;

    public C3981a0(FullScreenVideoViewModel fullScreenVideoViewModel, InterfaceC6998s0 interfaceC6998s0, InterfaceC7000t0<Boolean> interfaceC7000t0) {
        this.f47369a = fullScreenVideoViewModel;
        this.f47370b = interfaceC6998s0;
        this.f47371c = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        InterfaceC6998s0 interfaceC6998s0 = this.f47370b;
        long jM = interfaceC6998s0.m();
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f47369a;
        fullScreenVideoViewModel.notifyPlaybackPosition(jM);
        this.f47371c.setValue(Boolean.FALSE);
        fullScreenVideoViewModel.setArePlayerControlsVisible(true);
        C1483x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.seekTo(interfaceC6998s0.m());
        }
        return Unit.f62964a;
    }
}
