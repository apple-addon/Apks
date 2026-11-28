package com.apple.android.music.library.fragments;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f43956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f43957b;

    public P(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f43956a = interfaceC7000t0;
        this.f43957b = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Unit invoke() {
        int i10 = LibraryPinsFragment.f43875Q;
        this.f43957b.setValue(Boolean.valueOf(!((Boolean) this.f43956a.getValue()).booleanValue()));
        return Unit.f62964a;
    }
}
