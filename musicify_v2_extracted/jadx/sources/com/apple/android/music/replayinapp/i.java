package com.apple.android.music.replayinapp;

import U.InterfaceC2404d;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p252m1.A;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f48514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f48515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<MediaEntity, Unit> f48516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<A, Unit> f48517d;

    /* JADX WARN: Multi-variable type inference failed */
    public i(s sVar, MediaEntity mediaEntity, p308oi.l<? super MediaEntity, Unit> lVar, p308oi.l<? super A, Unit> lVar2) {
        this.f48514a = sVar;
        this.f48515b = mediaEntity;
        this.f48516c = lVar;
        this.f48517d = lVar2;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            e.a((s.d) this.f48514a, this.f48515b, this.f48516c, this.f48517d, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
