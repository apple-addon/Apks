package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15462r implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52385a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f52386b;

    public /* synthetic */ C15462r(int i10, InterfaceC21222a interfaceC21222a) {
        this.f52385a = i10;
        this.f52386b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f52385a) {
            case 0:
                this.f52386b.invoke();
                return Unit.f64582a;
            default:
                float fFloatValue = ((Number) this.f52386b.invoke()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
        }
    }
}
