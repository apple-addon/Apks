package com.apple.android.music.utils;

import Nj.C1709l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class R0 extends Sh.a<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f51167b;

    public R0(C1709l c1709l) {
        this.f51167b = c1709l;
    }

    @Override // p522zh.k
    public final void c(Object t9) {
        kotlin.jvm.internal.l.g(t9, "t");
        dispose();
        C1709l c1709l = this.f51167b;
        if (c1709l.isActive()) {
            c1709l.resumeWith(t9);
        }
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        C1709l c1709l = this.f51167b;
        if (c1709l.isActive()) {
            c1709l.resumeWith(p020ai.r.a(e10));
        } else {
            e10.getMessage();
        }
    }

    @Override // p522zh.k
    public final void b() {
    }
}
