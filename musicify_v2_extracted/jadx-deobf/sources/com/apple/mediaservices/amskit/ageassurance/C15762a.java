package com.apple.mediaservices.amskit.ageassurance;

import android.content.Context;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15762a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53206a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f53207b;

    public /* synthetic */ C15762a(int i10, InterfaceC21222a interfaceC21222a) {
        this.f53206a = i10;
        this.f53207b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f53206a) {
            case 0:
                return GoogleAgeSignalsProvider._init_$lambda$0(this.f53207b, (Context) obj);
            default:
                this.f53207b.invoke();
                return Unit.f64582a;
        }
    }
}
