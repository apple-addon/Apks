package com.apple.android.music.player2;

import kotlin.Unit;
import p506z0.InterfaceC6998s0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements p308oi.l<Float, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f47354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f47355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f47356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6998s0 f47357e;

    public Z(FullScreenVideoViewModel fullScreenVideoViewModel, long j10, InterfaceC7000t0<Boolean> interfaceC7000t0, InterfaceC7000t0<Boolean> interfaceC7000t1, InterfaceC6998s0 interfaceC6998s0) {
        this.f47353a = fullScreenVideoViewModel;
        this.f47354b = j10;
        this.f47355c = interfaceC7000t0;
        this.f47356d = interfaceC7000t1;
        this.f47357e = interfaceC6998s0;
    }

    @Override // p308oi.l
    public final Unit invoke(Float f10) {
        float fFloatValue = f10.floatValue();
        InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f47355c;
        interfaceC7000t0.getValue().booleanValue();
        InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f47356d;
        Boolean bool = Boolean.TRUE;
        interfaceC7000t1.setValue(bool);
        interfaceC7000t0.setValue(bool);
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f47353a;
        fullScreenVideoViewModel.setArePlayerControlsVisible(false);
        this.f47357e.r(p347qi.a.c(fFloatValue * this.f47354b));
        fullScreenVideoViewModel.cancelIncrementPlaybackPositionJob();
        return Unit.f62964a;
    }
}
