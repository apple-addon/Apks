package com.apple.android.music.common;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p958xh.C25150P;

/* JADX INFO: renamed from: com.apple.android.music.common.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11910g0 extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42814a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42815b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11910g0(Object obj, int i10) {
        super(0);
        this.f42814a = i10;
        this.f42815b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f42814a) {
            case 0:
                return ((C11844f0) this.f42815b).f42624a;
            default:
                return Float.valueOf(((C25150P) this.f42815b).f85823a.f85825a.m31303g());
        }
    }
}
