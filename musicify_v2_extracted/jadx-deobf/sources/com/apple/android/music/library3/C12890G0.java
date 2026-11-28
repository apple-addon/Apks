package com.apple.android.music.library3;

import p343Q7.C4746e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library3.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12890G0 implements InterfaceC21222a<Float> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4746e f45569a;

    public C12890G0(C4746e c4746e) {
        this.f45569a = c4746e;
    }

    @Override // p803oi.InterfaceC21222a
    public final Float invoke() {
        Float f10 = this.f45569a.f15899f;
        return Float.valueOf((f10 != null ? f10.floatValue() : 0.0f) / 100.0f);
    }
}
