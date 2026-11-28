package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9169g0;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4054H;
import p803oi.InterfaceC21222a;
import p808p1.C21407P;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10751A0 extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39762a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39763b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10751A0(Object obj, int i10) {
        super(0);
        this.f39762a = i10;
        this.f39763b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f39762a) {
            case 0:
                return ((InterfaceC9169g0) this.f39763b.getValue()).getViewModelStore();
            default:
                C4054H.m6145d(((C21407P) this.f39763b).f69515c, null);
                return Unit.f64582a;
        }
    }
}
