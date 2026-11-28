package com.apple.android.music.common.views;

import kotlin.Unit;
import p579c8.InterfaceC10159j;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12155r implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC10159j f43852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12157s f43853b;

    public C12155r(InterfaceC10159j interfaceC10159j, C12157s c12157s) {
        this.f43852a = interfaceC10159j;
        this.f43853b = c12157s;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f43852a.removeModelBuildListener(this.f43853b);
        return Unit.f64582a;
    }
}
