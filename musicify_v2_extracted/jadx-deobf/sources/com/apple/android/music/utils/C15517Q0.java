package com.apple.android.music.utils;

import java.util.List;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.utils.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15517Q0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52545a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f52546b;

    public /* synthetic */ C15517Q0(Object obj, int i10) {
        this.f52545a = i10;
        this.f52546b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f52545a) {
            case 0:
                ((C15518R0) this.f52546b).dispose();
                return Unit.f64582a;
            default:
                ((List) this.f52546b).get(((Number) obj).intValue());
                return Long.MIN_VALUE;
        }
    }
}
