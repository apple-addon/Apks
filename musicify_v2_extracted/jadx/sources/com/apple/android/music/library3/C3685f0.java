package com.apple.android.music.library3;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3685f0 extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.q f44622b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3685f0(InterfaceC7000t0 interfaceC7000t0, U1.q qVar) {
        super(0);
        this.f44621a = interfaceC7000t0;
        this.f44622b = qVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Unit invoke() {
        InterfaceC7000t0 interfaceC7000t0 = this.f44621a;
        interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
        this.f44622b.f21820d = true;
        return Unit.f62964a;
    }
}
