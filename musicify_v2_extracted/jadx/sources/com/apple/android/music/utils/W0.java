package com.apple.android.music.utils;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f51199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f51200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f51201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51202d;

    public /* synthetic */ W0(kotlin.jvm.internal.F f10, androidx.lifecycle.C c10, long j10, p308oi.a aVar) {
        this.f51199a = f10;
        this.f51200b = c10;
        this.f51201c = j10;
        this.f51202d = aVar;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [Nj.J0, T] */
    @Override // p308oi.a
    public final Object invoke() {
        kotlin.jvm.internal.F f10 = this.f51199a;
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) f10.f62969a;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        f10.f62969a = C1699g.c(E.a.g(this.f51200b), null, null, new a1(this.f51201c, this.f51202d, null), 3);
        return Unit.f62964a;
    }
}
