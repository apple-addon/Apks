package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38594b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A0(Object obj, int i10) {
        super(0);
        this.f38593a = i10;
        this.f38594b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f38593a) {
            case 0:
                return ((androidx.lifecycle.g0) this.f38594b.getValue()).getViewModelStore();
            default:
                Nj.H.d(((p312p1.P) this.f38594b).f67831c, null);
                return Unit.f62964a;
        }
    }
}
