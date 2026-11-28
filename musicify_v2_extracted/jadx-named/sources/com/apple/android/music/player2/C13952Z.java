package com.apple.android.music.player2;

import kotlin.Unit;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p984z0.InterfaceC25620s0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13952Z implements InterfaceC21233l<Float, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoViewModel f48637a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f48638b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f48639c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f48640d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25620s0 f48641e;

    public C13952Z(FullScreenVideoViewModel fullScreenVideoViewModel, long j10, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC25623t0<Boolean> interfaceC25623t1, InterfaceC25620s0 interfaceC25620s0) {
        this.f48637a = fullScreenVideoViewModel;
        this.f48638b = j10;
        this.f48639c = interfaceC25623t0;
        this.f48640d = interfaceC25623t1;
        this.f48641e = interfaceC25620s0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Float f10) {
        float fFloatValue = f10.floatValue();
        InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f48639c;
        interfaceC25623t0.getValue().booleanValue();
        InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f48640d;
        Boolean bool = Boolean.TRUE;
        interfaceC25623t1.setValue(bool);
        interfaceC25623t0.setValue(bool);
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f48637a;
        fullScreenVideoViewModel.setArePlayerControlsVisible(false);
        this.f48641e.mo31953r(C22829a.m29135c(fFloatValue * this.f48638b));
        fullScreenVideoViewModel.cancelIncrementPlaybackPositionJob();
        return Unit.f64582a;
    }
}
