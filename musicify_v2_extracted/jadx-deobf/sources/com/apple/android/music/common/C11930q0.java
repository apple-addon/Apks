package com.apple.android.music.common;

import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.InterfaceC9169g0;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11930q0 extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42881a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42882b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11930q0(Object obj, int i10) {
        super(0);
        this.f42881a = i10;
        this.f42882b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f42881a) {
            case 0:
                return ((InterfaceC9169g0) this.f42882b.getValue()).getViewModelStore();
            default:
                return ((ActivityC9033t) this.f42882b).getViewModelStore();
        }
    }
}
