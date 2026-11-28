package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ComponentCallbacksC9028o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p808p1.C21409Q;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10812E0 extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39890a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39891b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10812E0(Object obj, int i10) {
        super(0);
        this.f39890a = i10;
        this.f39891b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f39890a) {
            case 0:
                return (ComponentCallbacksC9028o) ((C10809D0) this.f39891b).f39886b;
            default:
                ((C21409Q) this.f39891b).getClass();
                return Unit.f64582a;
        }
    }
}
